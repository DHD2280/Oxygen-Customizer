package it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen

import android.annotation.SuppressLint
import android.app.Application
import android.app.PendingIntent
import android.appwidget.AppWidgetHost
import android.appwidget.AppWidgetHostView
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProviderInfo
import android.content.BroadcastReceiver
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.IntentSender
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.InsetDrawable
import android.graphics.drawable.LayerDrawable
import android.graphics.drawable.RippleDrawable
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.os.UserManager
import android.util.Pair
import android.util.SizeF
import android.util.TypedValue
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.RemoteViews
import dalvik.system.BaseDexClassLoader
import io.github.libxposed.api.XposedModuleInterface
import it.dhd.oxygencustomizer.utils.Constants.Packages.SYSTEM_UI
import it.dhd.oxygencustomizer.utils.Constants.Packages.WALLPAPERS
import it.dhd.oxygencustomizer.utils.Constants.Preferences.Lockscreen.LOCKSCREEN_THIRD_PARTY_WIDGETS
import it.dhd.oxygencustomizer.xposed.XPrefs.Xprefs
import it.dhd.oxygencustomizer.xposed.XposedMods
import it.dhd.oxygencustomizer.xposed.utils.toolkit.DexIndex
import it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectedClass
import java.io.File
import java.io.FileOutputStream
import java.lang.reflect.Constructor
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.lang.reflect.Proxy
import java.util.Collections
import java.util.WeakHashMap
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicInteger

/**
 * Integrates third-party 1x1 and 2x1 Android AppWidgets into ColorOS/OxygenOS 16+
 * native lockscreen widget grid (KeyguardStyleWidget) and native "Add widget" picker.
 */
@SuppressLint("BlockedPrivateApi", "DiscouragedPrivateApi", "PrivateApi")
class LockscreenThirdPartyWidgets(context: Context) : XposedMods(context) {

    companion object {
        private const val KSW_APK_MARKER = "KeyguardStyleWidget"
        private const val KSW_PACKAGE = "com.oplus.keyguard.style.widgets"
        private const val INSTANT_CARD_CONTROLLER = "$KSW_PACKAGE.container.controller.InstantCardController"
        private const val INSTANT_CARD_VIEW = "$KSW_PACKAGE.container.view.InstantCardView"
        private const val CARD_CENTER_CONTAINER = "$KSW_PACKAGE.cardcenter.view.CardCenterCardContainer"
        private const val CARD_CONFIG_INFO = "pantanal.app.bean.CardConfigInfo"
        private const val CARD_CONFIGS_DATA = "pantanal.app.bean.CardConfigsData"
        private const val CARD_CONFIG_CALLBACK = "pantanal.app.bean.CardConfigCallback"
        private const val APPWIDGET_SCHEME = "appwidget://"
        private const val HOST_ID = 0x4F435731 // "OCW1"
        private const val ACTION_CONFIGURE_WIDGET = "it.dhd.oxygencustomizer.ACTION_CONFIGURE_LS_WIDGET"
        private const val EXTRA_SLOT_KEY = "slot_key"
        private const val EXTRA_PROVIDER = "provider"
        private const val PREFS_WIDGET_IDS = "oc_lockscreen_widget_ids"
        private const val CARD_CENTER_CHILD_CARD_ID = 100_000
        private const val SIZE_1X1 = 10
        private const val SIZE_2X1 = 5
    }

    @Volatile
    private var enabled = false

    @Volatile
    private var currentPackage = ""

    @Volatile
    private var appWidgetHost: AppWidgetHost? = null

    @Volatile
    private var systemUiClassLoader: ClassLoader? = null

    @Volatile
    private var cachedCatalogCl: ClassLoader? = null

    @Volatile
    private var cachedCatalogTimeMs: Long = 0L

    @Volatile
    private var cachedCatalog: List<Any>? = null

    @Volatile
    private var configureReceiverRegistered = false

    @Volatile
    private var pendingConfigureUrl: String? = null

    @Volatile
    private var pendingConfigureTimeMs: Long = 0L

    private val mainHandler = Handler(Looper.getMainLooper())
    private val hookedClassLoaders = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<ClassLoader, Boolean>()))
    private val pendingPlugins = Collections.synchronizedMap(WeakHashMap<ClassLoader, String>())
    private val managedHostViews = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<AppWidgetHostView, Boolean>()))
    private var suppressDoubleClickSleep = false
    private val slotKeyToWidgetId = ConcurrentHashMap<String, Int>()
    private val providerInfoCache = ConcurrentHashMap<ComponentName, AppWidgetProviderInfo>()
    private val iconCache = ConcurrentHashMap<String, Drawable>()
    private val iconUriCache = ConcurrentHashMap<String, String>()
    private val previewCache = ConcurrentHashMap<String, Bitmap>()
    private val failedPreviewKeys = ConcurrentHashMap.newKeySet<String>()
    private val previewStaggerCounter = AtomicInteger(0)
    private val previewExecutor = Executors.newFixedThreadPool(2)

    override fun onPreferenceUpdated(vararg Key: String?) {
        enabled = Xprefs.getBoolean(LOCKSCREEN_THIRD_PARTY_WIDGETS, false)
        if (enabled) {
            val pending = synchronized(pendingPlugins) { pendingPlugins.toMap().also { pendingPlugins.clear() } }
            pending.forEach { (cl, dexPath) -> hookKeyguardStyleWidgetPlugin(cl, dexPath) }
        }
    }

    override fun listensTo(packageName: String?): Boolean =
        packageName == SYSTEM_UI || packageName == WALLPAPERS

    override fun onPackageLoaded(PRParam: XposedModuleInterface.PackageReadyParam) {
        if (Build.VERSION.SDK_INT < 36) return
        currentPackage = PRParam.packageName
        if (currentPackage != SYSTEM_UI && currentPackage != WALLPAPERS) return

        if (currentPackage == SYSTEM_UI) {
            systemUiClassLoader = PRParam.classLoader
            hookAppWidgetHostView()
            hookDoubleClickSleep(PRParam.classLoader)
            mainHandler.post { currentApplication()?.let { ensureConfigureReceiver(it) } }
        }
        hookPluginClassLoader()
    }

    private fun hookAppWidgetHostView() {
        val xposed = ReflectedClass.getDefaultXposedInterface() ?: return
        runCatching {
            val m = AppWidgetHostView::class.java
                .getDeclaredMethod("updateAppWidget", RemoteViews::class.java)
                .apply { isAccessible = true }
            xposed.hook(m).intercept { chain ->
                val res = chain.proceed()
                val hv = chain.thisObject as? AppWidgetHostView
                if (enabled && hv != null && managedHostViews.contains(hv)) {
                    flattenWidgetCorners(hv)
                }
                res
            }
        }
        runCatching {
            val enforceMethod = AppWidgetHostView::class.java.declaredMethods.firstOrNull {
                it.name == "enforceRoundedCorner" || it.name == "computeRoundedCornerRadius"
            } ?: return
            enforceMethod.isAccessible = true
            xposed.hook(enforceMethod).intercept { chain ->
                val hv = chain.thisObject as? AppWidgetHostView
                if (enabled && hv != null && managedHostViews.contains(hv)) {
                    if (enforceMethod.returnType == Float::class.javaPrimitiveType) 0f else null
                } else {
                    chain.proceed()
                }
            }
        }
    }

    private fun isTouchInsideManagedWidget(ev: MotionEvent): Boolean {
        val rawX = ev.rawX.toInt()
        val rawY = ev.rawY.toInt()
        val loc = IntArray(2)
        val snapshot = synchronized(managedHostViews) { managedHostViews.toList() }
        for (hv in snapshot) {
            if (!hv.isAttachedToWindow || !hv.isShown) continue
            if (hv.width <= 0 || hv.height <= 0) continue
            hv.getLocationOnScreen(loc)
            val x = loc[0]
            val y = loc[1]
            if (rawX in x until (x + hv.width) && rawY in y until (y + hv.height)) {
                return true
            }
        }
        return false
    }

    private fun hookDoubleClickSleep(cl: ClassLoader) {
        val xposed = ReflectedClass.getDefaultXposedInterface() ?: return
        runCatching {
            val cls = cl.loadClass("com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep")
            val m = cls.getDeclaredMethod("onTouchEvent", MotionEvent::class.java)
                .apply { isAccessible = true }
            xposed.hook(m).intercept { chain ->
                if (!enabled) return@intercept chain.proceed()
                val ev = chain.args.firstOrNull() as? MotionEvent ?: return@intercept chain.proceed()
                when (ev.actionMasked) {
                    MotionEvent.ACTION_DOWN -> {
                        suppressDoubleClickSleep = isTouchInsideManagedWidget(ev)
                        if (suppressDoubleClickSleep) return@intercept null
                    }
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        if (suppressDoubleClickSleep) {
                            suppressDoubleClickSleep = false
                            return@intercept null
                        }
                    }
                    else -> {
                        if (suppressDoubleClickSleep) return@intercept null
                    }
                }
                chain.proceed()
            }
        }
    }

    private fun hookPluginClassLoader() {
        val xposed = ReflectedClass.getDefaultXposedInterface() ?: return
        runCatching {
            BaseDexClassLoader::class.java.declaredConstructors.forEach { ctor ->
                ctor.isAccessible = true
                xposed.hook(ctor).intercept { chain ->
                    val res = chain.proceed()
                    val dexPath = chain.args.firstOrNull() as? String
                    val cl = chain.thisObject as? ClassLoader
                    if (cl != null && dexPath != null &&
                        (dexPath.contains(KSW_APK_MARKER) || dexPath.contains(KSW_PACKAGE))
                    ) {
                        hookKeyguardStyleWidgetPlugin(cl, dexPath)
                    }
                    res
                }
            }
        }
    }

    private fun hookKeyguardStyleWidgetPlugin(cl: ClassLoader, dexPath: String) {
        if (!enabled) {
            pendingPlugins[cl] = dexPath
            return
        }
        if (!hookedClassLoaders.add(cl)) return
        if (runCatching { Class.forName(INSTANT_CARD_CONTROLLER, false, cl) }.isSuccess) {
            hookCatalogCallback(cl)
            hookLoadSingleView(cl)
            if (currentPackage == WALLPAPERS) hookPickerCardClick(cl)
        } else {
            runCatching { hookObfuscatedPlugin(cl, DexIndex.open(dexPath)) }.onFailure { log(it) }
        }
    }

    private fun hookObfuscatedPlugin(cl: ClassLoader, dex: DexIndex) {
        runCatching { hookObfuscatedCatalog(cl, dex) }.onFailure { log(it) }
        runCatching { hookObfuscatedLoadView(cl, dex) }.onFailure { log(it) }
        if (currentPackage == WALLPAPERS) {
            runCatching { hookObfuscatedCardClick(cl, dex) }.onFailure { log(it) }
        }
    }

    private fun hookObfuscatedCatalog(cl: ClassLoader, dex: DexIndex) {
        val xposed = ReflectedClass.getDefaultXposedInterface() ?: return
        val dataClass = Class.forName(CARD_CONFIGS_DATA, false, cl)
        val dataCtor = dataClass.getConstructor(List::class.java, Int::class.javaPrimitiveType)
        val getList = dataClass.getMethod("getCardConfigList")
        val getStatus = dataClass.getMethod("getCardConfigStatus")
        val callback = Class.forName(dex.findImplementers(CARD_CONFIG_CALLBACK).single(), false, cl)
        val onChanged = callback.getDeclaredMethod("onCardConfigChanged", dataClass).apply { isAccessible = true }
        xposed.hook(onChanged).intercept { chain ->
            val data = chain.getArg(0)
            if (!enabled || data == null) return@intercept chain.proceed()
            val merged = mergeCatalog(cl, getList.invoke(data) as? List<*> ?: emptyList<Any>())
                ?: return@intercept chain.proceed()
            chain.proceed(arrayOf(dataCtor.newInstance(merged, getStatus.invoke(data))))
        }
    }

    private fun hookObfuscatedLoadView(cl: ClassLoader, dex: DexIndex) {
        val target = dex.findMethods(
            "V",
            "Landroid/content/Context;", "I", DexIndex.descriptor(CARD_CONFIG_INFO),
            "I", "I", "Z", "Z", "I", "Lkotlin/jvm/functions/Function2;",
        ).single()
        val loadMethod = Class.forName(target.className, false, cl).declaredMethods.first {
            it.name == target.methodName && it.parameterCount == 9
        }
        val widgetCtor = Class.forName(INSTANT_CARD_VIEW, false, cl).declaredFields.firstNotNullOf { field ->
            field.type.declaredConstructors.firstOrNull { ctor ->
                val p = ctor.parameterTypes
                p.size == 4 && p[0].name == "pantanal.app.Card" && p[1] == String::class.java &&
                    p[2] == Int::class.javaPrimitiveType && p[3] == Int::class.javaPrimitiveType
            }
        }.apply { isAccessible = true }
        val widgetFields = widgetCtor.declaringClass.declaredFields.filterNot { Modifier.isStatic(it.modifiers) }
        val viewField = widgetFields.single { it.type == View::class.java }.apply { isAccessible = true }
        val loadedField = widgetFields.single {
            it.type == Int::class.javaPrimitiveType && !Modifier.isFinal(it.modifiers)
        }.apply { isAccessible = true }
        hookLoadView(loadMethod) { view, url, type, cardId ->
            widgetCtor.newInstance(null, url, type, cardId).also {
                viewField.set(it, view)
                loadedField.setInt(it, 1)
            }
        }
    }

    private fun hookObfuscatedCardClick(cl: ClassLoader, dex: DexIndex) {
        val xposed = ReflectedClass.getDefaultXposedInterface() ?: return
        val itemClass = Class.forName(CARD_CENTER_CONTAINER, false, cl).declaredMethods.firstNotNullOf {
            val p = it.parameterTypes
            if (p.size == 3 && p[2] == ImageView::class.java) p[1] else null
        }
        val stringGetters = itemClass.declaredMethods.filter {
            it.parameterCount == 0 && it.returnType == String::class.java && it.name != "toString"
        }.onEach { it.isAccessible = true }
        val listeners = dex.findImplementers("android.view.View\$OnClickListener").toSet()
        dex.findFieldOwners(itemClass.name).filter { it in listeners }.forEach { name ->
            val listener = Class.forName(name, false, cl)
            val itemField = listener.declaredFields.first { it.type == itemClass }.apply { isAccessible = true }
            val onClick = listener.getDeclaredMethod("onClick", View::class.java).apply { isAccessible = true }
            xposed.hook(onClick).intercept { chain ->
                if (enabled) {
                    runCatching {
                        val item = itemField.get(chain.thisObject)
                        rememberPickedCard(
                            stringGetters.firstNotNullOfOrNull { getter ->
                                (getter.invoke(item) as? String)?.takeIf { it.startsWith(APPWIDGET_SCHEME) }
                            },
                        )
                    }
                }
                chain.proceed()
            }
        }
    }

    private fun rememberPickedCard(url: String?) {
        if (url == null || !url.startsWith(APPWIDGET_SCHEME)) return
        pendingConfigureUrl = url.substringBefore("?")
        pendingConfigureTimeMs = SystemClock.elapsedRealtime()
    }

    private fun mergeCatalog(cl: ClassLoader, original: List<*>): List<Any?>? {
        val ctx = currentApplication() ?: return null
        val synthetic = runCatching { buildSyntheticCardConfigs(cl, ctx) }.onFailure { log(it) }.getOrDefault(emptyList())
        return if (synthetic.isEmpty()) null else original + synthetic
    }

    private fun hookCatalogCallback(cl: ClassLoader) {
        val xposed = ReflectedClass.getDefaultXposedInterface() ?: return
        runCatching {
            val cbClass = Class.forName(
                "com.oplus.keyguard.style.widgets.container.viewmodel.InstantCardViewModel\$2",
                false,
                cl,
            )
            val invokeMethod = cbClass.declaredMethods.firstOrNull {
                it.name == "invoke" &&
                    it.parameterCount == 2 &&
                    it.parameterTypes[0] == Int::class.javaPrimitiveType &&
                    List::class.java.isAssignableFrom(it.parameterTypes[1])
            } ?: return
            invokeMethod.isAccessible = true
            xposed.hook(invokeMethod).intercept { chain ->
                if (!enabled) return@intercept chain.proceed()
                val status = chain.getArg(0) as? Int ?: 0
                @Suppress("UNCHECKED_CAST")
                val origList = chain.getArg(1) as? List<Any?> ?: emptyList()
                val merged = mergeCatalog(cl, origList) ?: return@intercept chain.proceed()
                chain.proceed(arrayOf(status, merged))
            }
        }.onFailure { log(it) }
    }

    private fun hookLoadSingleView(cl: ClassLoader) {
        runCatching {
            val ctrlClass = Class.forName(INSTANT_CARD_CONTROLLER, false, cl)
            val loadMethod = ctrlClass.declaredMethods.firstOrNull {
                it.name == "loadSingleView" && it.parameterCount == 9
            } ?: return

            val widgetClass = Class.forName(
                "com.oplus.keyguard.style.widgets.container.data.InstantCardWidget",
                false,
                cl,
            )
            val widgetCtor = widgetClass.declaredConstructors.first { it.parameterCount == 6 }.apply {
                isAccessible = true
            }

            hookLoadView(loadMethod) { view, url, type, cardId ->
                widgetCtor.newInstance(view, null, url, type, cardId, 1)
            }
        }.onFailure { log(it) }
    }

    private fun hookLoadView(loadMethod: Method, createWidget: (View, String, Int, Int) -> Any) {
        val xposed = ReflectedClass.getDefaultXposedInterface() ?: return
        loadMethod.isAccessible = true
        xposed.hook(loadMethod).intercept { chain ->
            if (!enabled) return@intercept chain.proceed()
            val cardConfig = chain.getArg(2) ?: return@intercept chain.proceed()
            val url = runCatching {
                cardConfig.javaClass.getMethod("getInstantCardUrl").invoke(cardConfig) as? String
            }.getOrNull()
            if (url == null || !url.startsWith(APPWIDGET_SCHEME)) {
                return@intercept chain.proceed()
            }

            val userAgentContext = chain.getArg(0) as Context
            val cardId = chain.getArg(1) as Int
            val cardWidth = chain.getArg(3) as Int
            val cardHeight = chain.getArg(4) as Int
            val onCardLoaded = chain.getArg(8)
            val cardType = runCatching {
                cardConfig.javaClass.getMethod("getType").invoke(cardConfig) as Int
            }.getOrDefault(0)

            mainHandler.post {
                runCatching {
                    val view = createNativeCellView(userAgentContext, cardId, url, cardWidth, cardHeight)
                    val instantWidget = createWidget(view, url, cardType, cardId)
                    val invokeFn = onCardLoaded.javaClass.methods.first {
                        it.name == "invoke" && it.parameterCount == 2
                    }.apply { isAccessible = true }
                    invokeFn.invoke(onCardLoaded, 200, instantWidget)
                    invokeFn.invoke(onCardLoaded, 201, instantWidget)
                }.onFailure { log(it) }
            }
            null
        }
    }

    private fun hookPickerCardClick(cl: ClassLoader) {
        val xposed = ReflectedClass.getDefaultXposedInterface() ?: return
        runCatching {
            val containerClass = Class.forName(CARD_CENTER_CONTAINER, false, cl)
            val clickMethod = containerClass.declaredMethods.firstOrNull {
                it.name.startsWith("initInstantCardView\$lambda") && it.parameterCount == 5
            } ?: return
            clickMethod.isAccessible = true
            xposed.hook(clickMethod).intercept { chain ->
                if (enabled) {
                    val itemData = chain.getArg(0)
                    val url = runCatching {
                        itemData?.javaClass?.getMethod("getInstantCardUrl")?.invoke(itemData) as? String
                    }.getOrNull()
                    rememberPickedCard(url)
                }
                chain.proceed()
            }
        }
    }

    private fun buildSyntheticCardConfigs(cl: ClassLoader, ctx: Context): List<Any> {
        val um = ctx.getSystemService(UserManager::class.java)
        if (um != null && !um.isUserUnlocked) return emptyList()

        val now = SystemClock.elapsedRealtime()
        val cached = cachedCatalog
        if (cached != null && cachedCatalogCl === cl && (now - cachedCatalogTimeMs) < 30_000L) {
            return cached
        }

        val cardConfigClass = Class.forName(CARD_CONFIG_INFO, false, cl)
        val defaultCtor = findDefaultCardConfigCtor(cardConfigClass) ?: return emptyList()

        val setType = cardConfigClass.getMethod("setType", Int::class.javaPrimitiveType)
        val setSize = cardConfigClass.getMethod("setSize", Int::class.javaPrimitiveType)
        val setGroupTitle = cardConfigClass.getMethod("setGroupTitle", String::class.java)
        val setGroupIcon = cardConfigClass.getMethod("setGroupIcon", String::class.java)
        val setName = cardConfigClass.getMethod("setName", String::class.java)
        val setPackageName = cardConfigClass.getMethod("setPackageName", String::class.java)
        val setComponentName = cardConfigClass.getMethod("setComponentName", String::class.java)
        val setInstantCardUrl = cardConfigClass.getMethod("setInstantCardUrl", String::class.java)
        val setMaterialPreview = cardConfigClass.getMethod("setMaterialPreview", String::class.java)
        val setReservedFlag = cardConfigClass.getMethod("setReservedFlag", Int::class.javaPrimitiveType)
        val setShowWhenLocked = cardConfigClass.getMethod("setShowWhenLocked", Boolean::class.javaPrimitiveType)
        val setGroupId = cardConfigClass.getMethod("setGroupId", Int::class.javaPrimitiveType)

        val pm = ctx.packageManager
        val allProviders = AppWidgetManager.getInstance(ctx).installedProviders
        providerInfoCache.clear()
        for (p in allProviders) providerInfoCache[p.provider] = p

        val filtered = allProviders.filter { info ->
            val pkg = info.provider.packageName
            if (pkg.startsWith("com.oplus.keyguard")) return@filter false
            val fitsHeight = info.targetCellHeight == 1 ||
                info.minHeight <= 120 ||
                ((info.resizeMode and AppWidgetProviderInfo.RESIZE_VERTICAL) != 0 && info.minResizeHeight in 1..120)
            val fitsWidth = info.targetCellWidth in 1..2 ||
                info.minWidth <= 220 ||
                ((info.resizeMode and AppWidgetProviderInfo.RESIZE_HORIZONTAL) != 0 && info.minResizeWidth in 1..220)
            fitsHeight && fitsWidth
        }

        val appLabelMap = HashMap<String, String>(filtered.size)
        for (info in filtered) {
            val pkg = info.provider.packageName
            if (!appLabelMap.containsKey(pkg)) {
                val appInfo = runCatching { pm.getApplicationInfo(pkg, 0) }.getOrNull()
                if (appInfo != null) {
                    appLabelMap[pkg] = runCatching { pm.getApplicationLabel(appInfo).toString() }.getOrDefault(pkg)
                }
            }
        }
        val providers = filtered.sortedBy { info ->
            val pkg = info.provider.packageName
            "${appLabelMap[pkg] ?: pkg}|${info.provider.shortClassName}".lowercase()
        }

        val out = ArrayList<Any>(providers.size)
        val seenTypes = HashSet<Int>()

        for (info in providers) {
            val pkg = info.provider.packageName
            val appLabel = appLabelMap[pkg] ?: continue
            val widgetLabel = runCatching { info.loadLabel(pm) }.getOrDefault(info.provider.shortClassName)
            val groupIconUri = iconUriCache.getOrPut(pkg) { ensureAppIconFileUri(ctx, pm, pkg) }
            val groupId = 700_000 + (pkg.hashCode() and 0x000FFFFF)

            val is1x1 = info.targetCellWidth == 1 || info.minWidth <= 110
            val sizeCode = if (is1x1) SIZE_1X1 else SIZE_2X1

            val url = "$APPWIDGET_SCHEME${info.provider.flattenToShortString()}|$sizeCode"
            val typeId = syntheticTypeId(url)
            if (!seenTypes.add(typeId)) continue

            val cfg = newDefaultCardConfig(defaultCtor)
            setType.invoke(cfg, typeId)
            setGroupId.invoke(cfg, groupId)
            setSize.invoke(cfg, sizeCode)
            setGroupTitle.invoke(cfg, appLabel)
            setGroupIcon.invoke(cfg, groupIconUri)
            setName.invoke(cfg, widgetLabel)
            setPackageName.invoke(cfg, pkg)
            setComponentName.invoke(cfg, info.provider.className)
            setInstantCardUrl.invoke(cfg, url)
            setMaterialPreview.invoke(cfg, groupIconUri)
            setReservedFlag.invoke(cfg, 0)
            setShowWhenLocked.invoke(cfg, true)
            out.add(cfg)
        }
        cachedCatalog = out
        cachedCatalogCl = cl
        cachedCatalogTimeMs = now
        return out
    }

    private fun createNativeCellView(
        ctx: Context,
        cardId: Int,
        url: String,
        cardWidth: Int,
        cardHeight: Int,
    ): View {
        val payload = url.removePrefix(APPWIDGET_SCHEME)
        val comp = ComponentName.unflattenFromString(payload.substringBefore("|"))
        val appCtx = currentApplication() ?: ctx.applicationContext

        val wrapper = FrameLayout(ctx).apply {
            layoutParams = ViewGroup.LayoutParams(
                if (cardWidth > 0) cardWidth else ViewGroup.LayoutParams.MATCH_PARENT,
                if (cardHeight > 0) cardHeight else ViewGroup.LayoutParams.MATCH_PARENT,
            )
            background = GradientDrawable().apply {
                setColor(Color.argb(68, 22, 22, 26))
            }
        }
        if (comp == null) return wrapper

        val awm = AppWidgetManager.getInstance(appCtx)
        val info = providerInfoCache[comp] ?: run {
            for (p in awm.installedProviders) providerInfoCache[p.provider] = p
            providerInfoCache[comp]
        } ?: return wrapper

        val canonicalUrl = url.substringBefore("?")

        if (currentPackage == SYSTEM_UI) {
            ensureConfigureReceiver(appCtx)
            val um = appCtx.getSystemService(UserManager::class.java)
            if (um == null || um.isUserUnlocked) {
                val live = runCatching {
                    createLiveWidgetView(appCtx, ctx, awm, info, canonicalUrl, cardWidth, cardHeight)
                }.onFailure { log(it) }.getOrNull()
                if (live != null) {
                    wrapper.background = null
                    wrapper.clipChildren = true
                    wrapper.addView(live)
                    return wrapper
                }
            }
        }

        if (currentPackage == WALLPAPERS &&
            cardId != CARD_CENTER_CHILD_CARD_ID &&
            !url.contains("__PREVIEW__") &&
            info.configure != null
        ) {
            val now = SystemClock.elapsedRealtime()
            if (pendingConfigureUrl == canonicalUrl && (now - pendingConfigureTimeMs) < 5_000L) {
                pendingConfigureUrl = null
                runCatching {
                    val intent = Intent(ACTION_CONFIGURE_WIDGET).apply {
                        setPackage(SYSTEM_UI)
                        putExtra(EXTRA_SLOT_KEY, canonicalUrl)
                        putExtra(EXTRA_PROVIDER, comp.flattenToShortString())
                    }
                    appCtx.sendBroadcast(intent)
                }
            }
        }

        val preview = buildStaticPreview(ctx, info, cardWidth, cardHeight)
        wrapper.background = null
        wrapper.addView(
            preview,
            FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
            ),
        )
        return wrapper
    }

    private fun createLiveWidgetView(
        appCtx: Context,
        viewCtx: Context,
        awm: AppWidgetManager,
        info: AppWidgetProviderInfo,
        slotKey: String,
        cardWidthPx: Int,
        cardHeightPx: Int,
    ): AppWidgetHostView? {
        val host = ensureHost(appCtx)
        val widgetId = getOrAllocateWidgetId(appCtx, host, awm, info, slotKey) ?: return null

        val hostView = host.createView(viewCtx, widgetId, info)
        managedHostViews.add(hostView)
        hostView.setAppWidget(widgetId, info)
        hostView.setPadding(0, 0, 0, 0)
        attachInteractionHandler(hostView)
        hostView.post { flattenWidgetCorners(hostView) }

        val density = viewCtx.resources.displayMetrics.density.coerceAtLeast(1f)
        val cellWDp = if (cardWidthPx > 0) (cardWidthPx / density).toInt() else 60
        val cellHDp = if (cardHeightPx > 0) (cardHeightPx / density).toInt() else 60

        val targetVirtualHDp = 96f
        val scale = (cellHDp / targetVirtualHDp).coerceIn(0.55f, 1.0f)
        val virtualWDp = (cellWDp / scale).toInt()
        val virtualHDp = (cellHDp / scale).toInt()
        val virtualWPx = (virtualWDp * density).toInt()
        val virtualHPx = (virtualHDp * density).toInt()

        hostView.layoutParams = FrameLayout.LayoutParams(virtualWPx, virtualHPx, Gravity.CENTER)
        hostView.scaleX = scale
        hostView.scaleY = scale

        hostView.updateAppWidgetSize(
            Bundle(),
            listOf(SizeF(virtualWDp.toFloat(), virtualHDp.toFloat())),
        )
        return hostView
    }

    private fun flattenWidgetCorners(hostView: AppWidgetHostView) {
        runCatching {
            hostView.setPadding(0, 0, 0, 0)
            if (hostView.childCount == 0) return
            val root = hostView.getChildAt(0) ?: return
            stretchToFill(root)
            flattenViewBackground(root)

            if (root is ViewGroup) {
                val singleChildWrapper = root.childCount == 1
                var hasPhotoContentChild = false
                for (i in 0 until root.childCount) {
                    val child = root.getChildAt(i) ?: continue
                    val childLp = child.layoutParams
                    val childIsFullBleed = childLp != null &&
                        childLp.width == ViewGroup.LayoutParams.MATCH_PARENT &&
                        childLp.height == ViewGroup.LayoutParams.MATCH_PARENT
                    val resName = if (child.id != View.NO_ID) {
                        runCatching { child.resources.getResourceEntryName(child.id) }.getOrNull().orEmpty()
                    } else ""
                    val isWidgetPhotoLayer = child is ImageView &&
                        (resName == "widget_image" || resName == "widget_gradient")
                    if (isWidgetPhotoLayer) hasPhotoContentChild = true

                    if (singleChildWrapper || childIsFullBleed || isWidgetPhotoLayer) {
                        stretchToFill(child)
                    }
                    flattenViewBackground(child)
                    if (isWidgetPhotoLayer) {
                        ((child as ImageView).drawable as? GradientDrawable)?.let { flattenDrawable(it) }
                    }
                    if (child is ViewGroup && child.childCount >= 2) {
                        val first = child.getChildAt(0)
                        val firstLp = first?.layoutParams
                        val firstIsFullBleed = firstLp != null &&
                            firstLp.width == ViewGroup.LayoutParams.MATCH_PARENT &&
                            firstLp.height == ViewGroup.LayoutParams.MATCH_PARENT
                        if (first is ImageView && firstIsFullBleed && first.drawable != null &&
                            first.drawable !is BitmapDrawable
                        ) {
                            val sampled = sampleGlanceBackground(first.drawable)
                            if (sampled != null) {
                                val (bgColor, isCompletelyUniform) = sampled
                                root.background = ColorDrawable(bgColor)
                                if (isCompletelyUniform) {
                                    first.setImageDrawable(ColorDrawable(bgColor))
                                    stretchToFill(first)
                                }
                            }
                        } else if (first != null && firstIsFullBleed) {
                            flattenViewBackground(first)
                        }
                    }
                }
                if (hasPhotoContentChild) {
                    root.setPadding(0, 0, 0, 0)
                }
                flattenFullBleedSubtree(root)
            }
        }
    }

    private fun flattenFullBleedSubtree(group: ViewGroup) {
        for (i in 0 until group.childCount) {
            val child = group.getChildAt(i) ?: continue
            val lp = child.layoutParams
            val isFullBleed = (lp != null &&
                lp.width == ViewGroup.LayoutParams.MATCH_PARENT &&
                lp.height == ViewGroup.LayoutParams.MATCH_PARENT) ||
                child.id == android.R.id.background
            if (isFullBleed) {
                flattenViewBackground(child)
            }
            if (child is ViewGroup) {
                flattenFullBleedSubtree(child)
            }
        }
    }

    private fun stretchToFill(v: View) {
        v.clipToOutline = false
        val lp = v.layoutParams ?: return
        var changed = false
        if (lp.width != ViewGroup.LayoutParams.MATCH_PARENT) {
            lp.width = ViewGroup.LayoutParams.MATCH_PARENT
            changed = true
        }
        if (lp.height != ViewGroup.LayoutParams.MATCH_PARENT) {
            lp.height = ViewGroup.LayoutParams.MATCH_PARENT
            changed = true
        }
        if (lp is ViewGroup.MarginLayoutParams &&
            (lp.leftMargin != 0 || lp.topMargin != 0 || lp.rightMargin != 0 || lp.bottomMargin != 0)
        ) {
            lp.setMargins(0, 0, 0, 0)
            changed = true
        }
        if (changed) v.layoutParams = lp
    }

    private fun flattenViewBackground(v: View) {
        v.clipToOutline = false
        val bg = v.background ?: return
        flattenDrawable(bg)
    }

    private fun flattenDrawable(d: Drawable) {
        when (d) {
            is GradientDrawable -> {
                d.mutate()
                d.cornerRadius = 0f
                d.cornerRadii = null
            }
            is RippleDrawable -> {
                d.mutate()
                for (i in 0 until d.numberOfLayers) flattenDrawable(d.getDrawable(i))
            }
            is LayerDrawable -> {
                d.mutate()
                for (i in 0 until d.numberOfLayers) flattenDrawable(d.getDrawable(i))
            }
            is InsetDrawable -> {
                d.drawable?.let { flattenDrawable(it) }
            }
        }
    }

    private fun sampleGlanceBackground(d: Drawable): kotlin.Pair<Int, Boolean>? {
        return runCatching {
            val size = 32
            val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bmp)
            val oldBounds = d.copyBounds()
            d.setBounds(0, 0, size, size)
            d.draw(canvas)
            d.bounds = oldBounds
            val center = bmp.getPixel(16, 16)
            val q1 = bmp.getPixel(10, 10)
            val q2 = bmp.getPixel(22, 10)
            val q3 = bmp.getPixel(10, 22)
            val q4 = bmp.getPixel(22, 22)
            bmp.recycle()
            if (Color.alpha(q1) > 200 && q1 == q2 && q1 == q3 && q1 == q4) {
                q1 to (center == q1)
            } else {
                null
            }
        }.getOrNull()
    }

    private fun createInteractionHandlerProxy(): Any? {
        return runCatching {
            val handlerInterface = Class.forName("android.widget.RemoteViews\$InteractionHandler")
            Proxy.newProxyInstance(
                handlerInterface.classLoader,
                arrayOf(handlerInterface),
            ) { _, method, args ->
                if (method.name == "onInteraction" && args != null && args.size >= 3) {
                    val view = args[0] as? View
                    val pendingIntent = args[1] as? PendingIntent
                    val response = args[2]
                    if (pendingIntent != null) {
                        handleWidgetClick(view, pendingIntent, response)
                        return@newProxyInstance true
                    }
                }
                false
            }
        }.getOrNull()
    }

    private fun attachInteractionHandler(hostView: AppWidgetHostView) {
        runCatching {
            val handlerInterface = Class.forName("android.widget.RemoteViews\$InteractionHandler")
            val proxy = createInteractionHandlerProxy() ?: return
            AppWidgetHostView::class.java
                .getMethod("setInteractionHandler", handlerInterface)
                .invoke(hostView, proxy)
        }
    }

    private fun handleWidgetClick(view: View?, pendingIntent: PendingIntent, response: Any?) {
        val launchOptions: Pair<*, *>? = if (view != null && response != null) {
            runCatching {
                response.javaClass.getMethod("getLaunchOptions", View::class.java).invoke(response, view) as? Pair<*, *>
            }.getOrNull()
        } else null

        val fireAction = Runnable {
            val started = if (view != null && launchOptions != null) {
                runCatching {
                    RemoteViews::class.java
                        .getMethod("startPendingIntent", View::class.java, PendingIntent::class.java, Pair::class.java)
                        .invoke(null, view, pendingIntent, launchOptions) as? Boolean
                }.getOrNull() == true
            } else false

            if (!started) {
                runCatching { pendingIntent.send() }
            }
        }

        if (!shouldDismissKeyguardForPendingIntent(pendingIntent)) {
            fireAction.run()
            return
        }

        val starter = getActivityStarter()
        if (starter != null) {
            val fillIn = launchOptions?.first as? Intent
            val hasRealFillIn = fillIn != null && (
                fillIn.action != null ||
                    fillIn.data != null ||
                    fillIn.component != null ||
                    (fillIn.extras != null && !fillIn.extras!!.isEmpty)
                )
            if (pendingIntent.isActivity && !hasRealFillIn) {
                val sent = runCatching {
                    starter.javaClass.getMethod("startPendingIntentDismissingKeyguard", PendingIntent::class.java)
                        .invoke(starter, pendingIntent)
                    true
                }.getOrDefault(false)
                if (sent) return
            }
            val dispatched = runCatching {
                starter.javaClass.getMethod(
                    "executeRunnableDismissingKeyguard",
                    Runnable::class.java,
                    Runnable::class.java,
                    Boolean::class.javaPrimitiveType,
                    Boolean::class.javaPrimitiveType,
                    Boolean::class.javaPrimitiveType,
                ).invoke(starter, fireAction, null, true, true, false)
                true
            }.getOrDefault(false)
            if (dispatched) return
        }

        fireAction.run()
    }

    private fun shouldDismissKeyguardForPendingIntent(pendingIntent: PendingIntent): Boolean {
        if (pendingIntent.isActivity) return true
        if (pendingIntent.isService || pendingIntent.isForegroundService) return false
        if (pendingIntent.isBroadcast) {
            val intent = runCatching {
                PendingIntent::class.java.getMethod("getIntent").invoke(pendingIntent) as? Intent
            }.getOrNull() ?: return true
            val action = intent.action.orEmpty().lowercase()
            val cmp = intent.component?.className.orEmpty().lowercase()
            if (cmp.contains("glance") || cmp.contains("trampoline") ||
                action.contains("glance") || action.contains("trampoline") ||
                action.contains("start_activity") || action.contains("open_") || action.contains("launch_")
            ) {
                return true
            }
            return false
        }
        return true
    }

    private fun getActivityStarter(): Any? {
        val cl = systemUiClassLoader ?: return null
        return runCatching {
            val depClass = Class.forName("com.android.systemui.Dependency", false, cl)
            val starterClass = Class.forName("com.android.systemui.plugins.ActivityStarter", false, cl)
            runCatching {
                depClass.getMethod("get", Class::class.java).invoke(null, starterClass)
            }.getOrNull() ?: run {
                val sDep = depClass.getDeclaredField("sDependency").apply { isAccessible = true }.get(null)
                sDep?.javaClass?.getMethod("getDependencyInner", Object::class.java)?.invoke(sDep, starterClass)
            }
        }.getOrNull()
    }

    private fun getOrAllocateWidgetId(
        appCtx: Context,
        host: AppWidgetHost,
        awm: AppWidgetManager,
        info: AppWidgetProviderInfo,
        slotKey: String,
    ): Int? {
        val existing = slotKeyToWidgetId[slotKey]
        if (existing != null && awm.getAppWidgetInfo(existing)?.provider == info.provider) {
            return existing
        }
        slotKeyToWidgetId.remove(slotKey)?.let { old -> runCatching { host.deleteAppWidgetId(old) } }
        val allocated = host.allocateAppWidgetId()
        if (!awm.bindAppWidgetIdIfAllowed(allocated, info.provider)) {
            host.deleteAppWidgetId(allocated)
            return null
        }
        slotKeyToWidgetId[slotKey] = allocated
        runCatching {
            appCtx.getSharedPreferences(PREFS_WIDGET_IDS, Context.MODE_PRIVATE)
                .edit()
                .putInt(slotKey, allocated)
                .apply()
        }
        return allocated
    }

    private fun ensureConfigureReceiver(appCtx: Context) {
        if (configureReceiverRegistered) return
        synchronized(this) {
            if (configureReceiverRegistered) return
            runCatching {
                val receiver = object : BroadcastReceiver() {
                    override fun onReceive(context: Context, intent: Intent) {
                        if (!enabled) return
                        val slotKey = intent.getStringExtra(EXTRA_SLOT_KEY) ?: return
                        val providerStr = intent.getStringExtra(EXTRA_PROVIDER) ?: return
                        val comp = ComponentName.unflattenFromString(providerStr) ?: return
                        handleConfigureRequest(appCtx, slotKey, comp)
                    }
                }
                appCtx.registerReceiver(
                    receiver,
                    IntentFilter(ACTION_CONFIGURE_WIDGET),
                    Context.RECEIVER_EXPORTED,
                )
                configureReceiverRegistered = true
            }
        }
    }

    private fun handleConfigureRequest(appCtx: Context, slotKey: String, comp: ComponentName) {
        runCatching {
            val awm = AppWidgetManager.getInstance(appCtx)
            val info = providerInfoCache[comp] ?: run {
                for (p in awm.installedProviders) providerInfoCache[p.provider] = p
                providerInfoCache[comp]
            } ?: return
            val configureComp = info.configure ?: return

            val host = ensureHost(appCtx)
            val widgetId = getOrAllocateWidgetId(appCtx, host, awm, info, slotKey) ?: return

            val configIntent = Intent(AppWidgetManager.ACTION_APPWIDGET_CONFIGURE).apply {
                component = configureComp
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, widgetId)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            try {
                appCtx.startActivity(configIntent)
            } catch (_: SecurityException) {
                launchConfigureViaIntentSender(appCtx, widgetId)
            }
        }
    }

    private fun launchConfigureViaIntentSender(appCtx: Context, widgetId: Int) {
        runCatching {
            val sServiceField = AppWidgetHost::class.java.getDeclaredField("sService").apply { isAccessible = true }
            val service = sServiceField.get(null) ?: return
            val m = service.javaClass.methods.firstOrNull {
                it.name == "createAppWidgetConfigIntentSender"
            } ?: return
            val args = arrayOfNulls<Any>(m.parameterCount)
            for (i in m.parameterTypes.indices) {
                args[i] = when (m.parameterTypes[i]) {
                    String::class.java -> appCtx.opPackageName
                    Int::class.javaPrimitiveType -> if (i == 1) widgetId else Intent.FLAG_ACTIVITY_NEW_TASK
                    else -> null
                }
            }
            val sender = m.invoke(service, *args) as? IntentSender ?: return
            sender.sendIntent(appCtx, 0, null, null, null)
        }
    }

    private fun ensureAppIconFileUri(ctx: Context, pm: android.content.pm.PackageManager, pkg: String): String {
        val dir = File(ctx.cacheDir, "oc_lsw_icons").apply { mkdirs() }
        val file = File(dir, "$pkg.png")
        if (!file.exists() || file.length() == 0L) {
            runCatching {
                val drawable = pm.getApplicationIcon(pkg)
                val size = 96
                val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
                val canvas = Canvas(bmp)
                drawable.setBounds(0, 0, size, size)
                drawable.draw(canvas)
                FileOutputStream(file).use { out ->
                    bmp.compress(Bitmap.CompressFormat.PNG, 90, out)
                }
                bmp.recycle()
            }
        }
        return if (file.exists() && file.length() > 0L) "file://${file.absolutePath}" else ""
    }

    private fun buildStaticPreview(
        ctx: Context,
        info: AppWidgetProviderInfo,
        cardWidthPx: Int,
        cardHeightPx: Int,
    ): View {
        val isNight = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val container = FrameLayout(ctx).apply {
            background = GradientDrawable().apply {
                setColor(if (isNight) Color.argb(30, 255, 255, 255) else Color.argb(26, 0, 0, 0))
            }
            clipChildren = true
        }

        val pm = ctx.packageManager
        val pkg = info.provider.packageName
        val cacheKey = "${info.provider.flattenToShortString()}|${cardWidthPx}x${cardHeightPx}|$isNight"

        val imageView = ImageView(ctx).apply {
            scaleType = ImageView.ScaleType.FIT_CENTER
        }

        val cached = previewCache[cacheKey]
        if (cached != null && !cached.isRecycled) {
            if (info.previewLayout != 0) container.background = null
            imageView.setImageBitmap(cached)
            container.addView(
                imageView,
                FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT,
                ),
            )
            return container
        }

        val icon = iconCache.getOrPut(pkg) {
            runCatching { pm.getApplicationIcon(pkg) }.getOrNull() ?: ColorDrawable(Color.TRANSPARENT)
        }
        imageView.setImageDrawable(icon.constantState?.newDrawable(ctx.resources) ?: icon)
        val iconSize = dp(ctx, 32)
        container.addView(imageView, FrameLayout.LayoutParams(iconSize, iconSize, Gravity.CENTER))

        var loadStarted = false
        val startPreviewLoad = {
            if (!loadStarted && !failedPreviewKeys.contains(cacheKey)) {
                loadStarted = true
                if (info.previewLayout != 0) {
                    val delayMs = 220L + (previewStaggerCounter.getAndIncrement() % 8) * 35L
                    previewExecutor.execute {
                        runCatching { ctx.createPackageContext(pkg, 0).resources }
                        mainHandler.postDelayed({
                            if (!container.isAttachedToWindow) return@postDelayed
                            val existing = previewCache[cacheKey]
                            if (existing != null && !existing.isRecycled) {
                                container.background = null
                                imageView.layoutParams = FrameLayout.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                )
                                imageView.scaleType = ImageView.ScaleType.FIT_CENTER
                                imageView.setImageBitmap(existing)
                                return@postDelayed
                            }
                            val bmp = runCatching {
                                val density = ctx.resources.displayMetrics.density.coerceAtLeast(1f)
                                val outW = (if (cardWidthPx > 0) cardWidthPx else dp(ctx, 60)).coerceAtMost(600)
                                val outH = (if (cardHeightPx > 0) cardHeightPx else dp(ctx, 60)).coerceAtMost(400)
                                val cellWDp = outW / density
                                val cellHDp = outH / density
                                val scale = (cellHDp / 96f).coerceIn(0.55f, 1.0f)
                                val virtualWPx = ((cellWDp / scale) * density).toInt().coerceAtLeast(1)
                                val virtualHPx = ((cellHDp / scale) * density).toInt().coerceAtLeast(1)

                                val host = FrameLayout(ctx)
                                val rv = RemoteViews(pkg, info.previewLayout)
                                val v = rv.apply(ctx, host)
                                stretchToFill(v)
                                flattenViewBackground(v)
                                host.addView(v, FrameLayout.LayoutParams(virtualWPx, virtualHPx))
                                host.measure(
                                    View.MeasureSpec.makeMeasureSpec(virtualWPx, View.MeasureSpec.EXACTLY),
                                    View.MeasureSpec.makeMeasureSpec(virtualHPx, View.MeasureSpec.EXACTLY),
                                )
                                host.layout(0, 0, virtualWPx, virtualHPx)

                                val out = Bitmap.createBitmap(outW, outH, Bitmap.Config.ARGB_8888)
                                val canvas = Canvas(out)
                                canvas.scale(outW.toFloat() / virtualWPx, outH.toFloat() / virtualHPx)
                                host.draw(canvas)
                                out
                            }.getOrNull()
                            if (bmp != null) {
                                previewCache[cacheKey] = bmp
                                container.background = null
                                imageView.layoutParams = FrameLayout.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                )
                                imageView.scaleType = ImageView.ScaleType.FIT_CENTER
                                imageView.setImageBitmap(bmp)
                            } else {
                                failedPreviewKeys.add(cacheKey)
                            }
                        }, delayMs)
                    }
                } else if (info.previewImage != 0) {
                    previewExecutor.execute {
                        val bmp = runCatching {
                            val d = info.loadPreviewImage(ctx, 0) ?: return@runCatching null
                            val iw = d.intrinsicWidth
                            val ih = d.intrinsicHeight
                            val maxW = 320f
                            val maxH = 200f
                            val (tw, th) = if (iw > 0 && ih > 0) {
                                val scale = minOf(maxW / iw, maxH / ih, 1f)
                                (iw * scale).toInt().coerceAtLeast(1) to (ih * scale).toInt().coerceAtLeast(1)
                            } else {
                                (if (cardWidthPx > 0) cardWidthPx else 180).coerceAtMost(320) to
                                    (if (cardHeightPx > 0) cardHeightPx else 180).coerceAtMost(200)
                            }
                            val out = Bitmap.createBitmap(tw, th, Bitmap.Config.ARGB_8888)
                            val c = Canvas(out)
                            d.setBounds(0, 0, tw, th)
                            d.draw(c)
                            out
                        }.getOrNull()
                        if (bmp != null) {
                            previewCache[cacheKey] = bmp
                            mainHandler.post {
                                imageView.layoutParams = FrameLayout.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                    ViewGroup.LayoutParams.MATCH_PARENT,
                                )
                                imageView.scaleType = ImageView.ScaleType.FIT_CENTER
                                imageView.setImageBitmap(bmp)
                            }
                        } else {
                            failedPreviewKeys.add(cacheKey)
                        }
                    }
                }
            }
        }

        if (container.isAttachedToWindow) {
            startPreviewLoad()
        } else {
            container.addOnAttachStateChangeListener(object : View.OnAttachStateChangeListener {
                override fun onViewAttachedToWindow(v: View) {
                    v.removeOnAttachStateChangeListener(this)
                    startPreviewLoad()
                }
                override fun onViewDetachedFromWindow(v: View) {}
            })
        }
        return container
    }

    private fun ensureHost(appCtx: Context): AppWidgetHost {
        appWidgetHost?.let { return it }
        synchronized(this) {
            appWidgetHost?.let { return it }
            val host = object : AppWidgetHost(appCtx, HOST_ID) {
                override fun onCreateView(
                    context: Context,
                    appWidgetId: Int,
                    appWidget: AppWidgetProviderInfo?,
                ): AppWidgetHostView {
                    val hv = super.onCreateView(context, appWidgetId, appWidget)
                    managedHostViews.add(hv)
                    return hv
                }
            }
            runCatching {
                val proxy = createInteractionHandlerProxy()
                if (proxy != null) {
                    val field = AppWidgetHost::class.java.getDeclaredField("mInteractionHandler")
                    field.isAccessible = true
                    field.set(host, proxy)
                }
            }
            runCatching {
                val activeIds = host.appWidgetIds.toHashSet()
                val prefs = appCtx.getSharedPreferences(PREFS_WIDGET_IDS, Context.MODE_PRIVATE)
                val staleKeys = ArrayList<String>()
                for ((k, v) in prefs.all) {
                    val id = v as? Int ?: continue
                    if (id in activeIds) {
                        slotKeyToWidgetId[k] = id
                    } else {
                        staleKeys.add(k)
                    }
                }
                if (staleKeys.isNotEmpty()) {
                    prefs.edit().apply { staleKeys.forEach { remove(it) } }.apply()
                }
            }
            host.startListening()
            appWidgetHost = host
            return host
        }
    }

    private fun findDefaultCardConfigCtor(clazz: Class<*>): Constructor<*>? {
        return clazz.declaredConstructors.firstOrNull { ctor ->
            val p = ctor.parameterTypes
            p.size == 42 &&
                p[p.size - 1].name == "kotlin.jvm.internal.DefaultConstructorMarker" &&
                p[p.size - 2] == Int::class.javaPrimitiveType &&
                p[p.size - 3] == Int::class.javaPrimitiveType
        }?.apply { isAccessible = true }
    }

    private fun newDefaultCardConfig(ctor: Constructor<*>): Any {
        val types = ctor.parameterTypes
        val args = arrayOfNulls<Any>(types.size)
        for (i in 0 until types.size - 3) {
            args[i] = when (types[i]) {
                Int::class.javaPrimitiveType -> 0
                Boolean::class.javaPrimitiveType -> false
                Long::class.javaPrimitiveType -> 0L
                Float::class.javaPrimitiveType -> 0f
                else -> null
            }
        }
        args[types.size - 3] = -1
        args[types.size - 2] = 127
        args[types.size - 1] = null
        return ctor.newInstance(*args)
    }

    private fun syntheticTypeId(url: String): Int =
        700_000_000 + (url.hashCode() and 0x05FFFFFF)

    private fun currentApplication(): Application? =
        runCatching {
            val at = Class.forName("android.app.ActivityThread")
            at.getMethod("currentApplication").invoke(null) as? Application
        }.getOrNull()

    private fun dp(ctx: Context, v: Int): Int =
        TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v.toFloat(), ctx.resources.displayMetrics).toInt()
}
