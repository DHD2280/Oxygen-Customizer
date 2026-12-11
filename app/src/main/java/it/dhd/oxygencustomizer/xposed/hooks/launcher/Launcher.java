package it.dhd.oxygencustomizer.xposed.hooks.launcher;

import static it.dhd.oxygencustomizer.utils.Constants.Packages.LAUNCHER;
import static it.dhd.oxygencustomizer.xposed.XPrefs.Xprefs;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.callMethod;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.findClassIfExists;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.findMethodExact;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.getAdditionalInstanceField;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.getIntField;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.getObjectField;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.getStaticIntField;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.removeAdditionalInstanceField;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.setAdditionalInstanceField;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.setBooleanField;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.setIntField;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.setObjectField;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

import io.github.libxposed.api.XposedModuleInterface;
import io.github.neonorbit.dexplore.DexFactory;
import io.github.neonorbit.dexplore.Dexplore;
import io.github.neonorbit.dexplore.filter.ClassFilter;
import io.github.neonorbit.dexplore.filter.DexFilter;
import io.github.neonorbit.dexplore.filter.MethodFilter;
import io.github.neonorbit.dexplore.filter.ReferenceTypes;
import io.github.neonorbit.dexplore.reference.MethodRefData;
import io.github.neonorbit.dexplore.result.ClassData;
import io.github.neonorbit.dexplore.result.MethodData;
import it.dhd.oxygencustomizer.utils.Constants;
import it.dhd.oxygencustomizer.xposed.XposedMods;
import it.dhd.oxygencustomizer.xposed.utils.toolkit.Logger;
import it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectedClass;
import it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers;

public class Launcher extends XposedMods {

    private static final int TYPE_FOLDER = 1;

    private static final String listenPackage = Constants.Packages.LAUNCHER;
    private int mFolderRows, mFolderColumns, mDrawerColumns;
    private boolean mRearrangeHome = false, mFolderRearrange = false, mFolderPreview = false, mDrawerRearrange = false, mOpenAppDetails;
    private boolean mRemoveFolderPagination = false, mRemoveHomePagination = false;
    private int mMaxRows = 6, mMaxColumns = 4;
    private boolean mForceDockAsColumns = false;
    private int mDockColumns = 0;
    private boolean mHideScroller = false;
    private boolean mHideDesktopLabels = false, mHideDrawerLabels = false;
    private boolean mDisablePreviousRecents = false;
    private boolean mReplaceLock = false;
    private int mTypeFolder = TYPE_FOLDER;
    private boolean mDragEndHooked = false;
    private boolean mCustomShelfBehavior = false;
    private int mShelfBehavior = 2;
    // 0 disable discover
    // 1 replace discover with shelf
    // 2 enable discover

    private boolean mCustomGlobalSearch = false;
    private String mCustomGlobalSearchInt = "app:it.dhd.oxygencustomizer";
    private boolean mCustomPageIndicatorTap = false;
    private String mCustomPageIndicatorTapInt = "app:it.dhd.oxygencustomizer";

    private boolean mSearchDisableGB, mSearchKeyboard, mSearchEnter;
    private boolean mAutoCloseFolder = false;

    private View OplusFastScroll;

    private ContentObserver assistScreenSwitchObserverExp, shelfSupportAssistScreenObserver;

    private boolean pendingSearchFocus = false;
    private static final String TAG = "OplusAllAppsSearchBarController";

    public Launcher(Context context) {
        super(context);
    }

    @Override
    public void onPreferenceUpdated(String... Key) {
        if (Xprefs == null) return;

        mFolderRows = Xprefs.getSliderInt("folder_max_rows", 3);
        mFolderColumns = Xprefs.getSliderInt("folder_max_columns", 3);
        mDrawerColumns = Xprefs.getSliderInt("drawer_columns_new", 4);
        mMaxRows = Xprefs.getSliderInt("launcher_rows", 6);
        mMaxColumns = Xprefs.getSliderInt("launcher_columns", 5);
        mForceDockAsColumns = Xprefs.getBoolean("force_dock_as_columns", false);
        mRearrangeHome = Xprefs.getBoolean("rearrange_home", false);
        mFolderRearrange = Xprefs.getBoolean("rearrange_folder", false);
        mFolderPreview = Xprefs.getBoolean("rearrange_preview", false);
        mDrawerRearrange = Xprefs.getBoolean("rearrange_drawer", false);
        mOpenAppDetails = Xprefs.getBoolean("launcher_open_app_details", false);
        mRemoveFolderPagination = Xprefs.getBoolean("remove_folder_pagination", false);
        mRemoveHomePagination = Xprefs.getBoolean("remove_home_pagination", false);
        mHideScroller = Xprefs.getBoolean("hide_scroller", false);
        mHideDesktopLabels = Xprefs.getBoolean("desktop_hide_app_labels", false);
        mHideDrawerLabels = Xprefs.getBoolean("drawer_hide_app_labels", false);
        mDisablePreviousRecents = Xprefs.getBoolean("disable_previous_recents", false);
        mReplaceLock = Xprefs.getBoolean("replace_lock", false);
        mCustomGlobalSearch = Xprefs.getBoolean("launcher_custom_search_switch", false);
        mCustomGlobalSearchInt = Xprefs.getString("launcher_global_search_launch", "app:it.dhd.oxygencustomizer");
        mCustomPageIndicatorTap = Xprefs.getBoolean("launcher_custom_tap_page_indicator_switch", false);
        mCustomPageIndicatorTapInt = Xprefs.getString("launcher_page_indicator_tap_launch", "app:it.dhd.oxygencustomizer");
        mSearchDisableGB = Xprefs.getBoolean("searchbar_disable_globalsearch", false);
        mSearchKeyboard = Xprefs.getBoolean("searchbar_show_keyboard", false);
        mSearchEnter = Xprefs.getBoolean("searchbar_enter_to_open", false);
        mAutoCloseFolder = Xprefs.getBoolean("auto_close_folder", false);

        // shelf behavior
        mCustomShelfBehavior = Xprefs.getBoolean("launcher_custom_shelf_switch", false);
        mShelfBehavior = Xprefs.getInt("laucher_shelf_custom", 2);

        if (Key.length > 0) {
            if (Key[0].equals("hide_scroller")) {
                updateFastScroll();
            } else if (Key[0].equals("launcher_custom_shelf_switch") || Key[0].equals("laucher_shelf_custom")) {
                callChanges();
            }
        }

    }

    @Override
    public void onPackageLoaded(XposedModuleInterface.PackageReadyParam PRParam) throws Throwable {
        if (!PRParam.getPackageName().equals(listenPackage)) return;

        ReflectedClass GridOption = ReflectedClass.of("com.android.launcher3.InvariantDeviceProfile$GridOption");
        GridOption
                .afterConstruction()
                .run(param -> {
                    if (mFolderRearrange) {
                        setIntField(param.thisObject, "numFolderColumns", mFolderColumns);
                        setIntField(param.thisObject, "numFolderRows", mFolderRows);
                    }
                    if (mFolderPreview && mFolderColumns > 3)
                        setIntField(param.thisObject, "numFolderPreview", mFolderColumns);
                    if (mDrawerRearrange)
                        setIntField(param.thisObject, "numAllAppsColumns", mDrawerColumns);
                });

        ReflectedClass FolderInfo = ReflectedClass.ofIfPossible("com.android.launcher3.model.data.FolderInfo");
        FolderInfo
                .before("getPreviewRow")
                .run(param -> {
                    try {
                        int spanX = getIntField(param.thisObject, "spanX");
                        int spanY = getIntField(param.thisObject, "spanY");
                        if (spanX == 1 && spanY == 1 && mFolderPreview) {
                            param.setResult(mFolderRows);
                        }
                    } catch (Throwable t) {
                        log(t);
                    }
                });

        FolderInfo
                .before("getPreviewColumn")
                .run(param -> {
                    try {
                        int spanX = getIntField(param.thisObject, "spanX");
                        int spanY = getIntField(param.thisObject, "spanY");
                        if (spanX == 1 && spanY == 1 && mFolderPreview) {
                            param.setResult(mFolderColumns);
                        }
                    } catch (Throwable t) {
                        log(t);
                    }
                });

        for (Method method : findAllAppsColumnsMethods()) {
            ReflectedClass.of(method.getDeclaringClass())
                    .after(method)
                    .run(param -> {
                        if (mDrawerRearrange)
                            param.setResult(mDrawerColumns);
                    });
        }

        ReflectedClass OplusTaskHeaderView = ReflectedClass.ofIfPossible("com.oplus.quickstep.views.OplusTaskHeaderView");
        if (OplusTaskHeaderView.getClazz() != null && hasMethod(OplusTaskHeaderView.getClazz(), "setTitle")) {
            OplusTaskHeaderView
                    .after("setTitle")
                    .run(param -> {
                        if (param.args.length == 0) return;
                        bindAppDetails(param.args[0],
                                (View) callMethod(param.thisObject, "getTaskIcon"),
                                (View) callMethod(param.thisObject, "getTitleTv"));
                    });
        } else {
            ReflectedClass OplusTaskViewImpl = ReflectedClass.ofIfPossible("com.android.quickstep.views.OplusTaskViewImpl");
            OplusTaskViewImpl
                    .after("setIcon")
                    .run(param -> {
                        Object headerView = callMethod(param.thisObject, "getHeaderView");
                        if (headerView == null) return;
                        View titleView;
                        try {
                            titleView = (View) callMethod(headerView, "getTitleTv");
                        } catch (Throwable ignored) {
                            titleView = (View) getObjectField(headerView, "mTitleView");
                        }
                        bindAppDetails(callMethod(param.thisObject, "getTask"),
                                (View) callMethod(headerView, "getTaskIcon"),
                                titleView);
                    });
        }

        ReflectedClass DockIconView = ReflectedClass.ofIfPossible("com.oplus.quickstep.dock.DockIconView");
        DockIconView
                .after("setIcon")
                .run(param -> bindAppDetails(callMethod(param.thisObject, "getTask"), (View) param.thisObject));

        try {
            ReflectedClass.ReflectionConsumer pageIndicator = param -> {
                if (!mRemoveHomePagination && !mRemoveFolderPagination) return;
                View v = (View) param.thisObject;
                if (v.getParent() == null) return;
                switch (v.getParent().getClass().getCanonicalName()) {
                    case "com.android.launcher3.OplusDragLayer":
                        if (mRemoveHomePagination) {
                            v.setVisibility(View.GONE);
                            param.setResult(null);
                        }
                        break;
                    case "android.widget.FrameLayout":
                        if (mRemoveFolderPagination) {
                            v.setVisibility(View.GONE);
                            param.setResult(null);
                        }
                        break;
                    default:
                        break;
                }
            };
            ReflectedClass OplusPageIndicator = ReflectedClass.of("com.android.launcher.pageindicators.OplusPageIndicator");
            OplusPageIndicator
                    .before("dispatchDraw")
                    .run(pageIndicator);
            OplusPageIndicator
                    .before("onDraw")
                    .run(pageIndicator);
            OplusPageIndicator
                    .before("dispatchTouchEvent")
                    .run(param -> {
                        if (!mRemoveHomePagination) return;
                        View v = (View) param.thisObject;
                        if (v.getParent() != null && v.getParent().getClass().getName().equals("com.android.launcher3.OplusDragLayer")) {
                            param.setResult(false);
                        }
                    });
        } catch (Throwable t) {
            log(t);
        }

        try {
            ReflectedClass PageIndicatorTouchHelper = ReflectedClass.ofIfPossible("com.android.launcher.pageindicators.PageIndicatorTouchHelper");
            if (PageIndicatorTouchHelper != null) {
                PageIndicatorTouchHelper
                        .before("dispatchTouchEvent")
                        .run(param -> {
                            if (mRemoveHomePagination) param.setResult(false);
                        });
            } else {
                hookObfuscatedIndicatorTouch();
            }
        } catch (Throwable t) {
            log(t);
        }

        try {
            ReflectedClass UiConfig = ReflectedClass.of("com.android.launcher.UiConfig");
            UiConfig
                    .before("isSupportLayout")
                    .run(param -> {
                        if (mRearrangeHome) param.setResult(true);
                    });

            if (Build.VERSION.SDK_INT >= 36) { //OOS16
                UiConfig
                        .before("getSupportLayout")
                        .run(param -> {
                            if (mRearrangeHome) param.setResult(buildSupportLayouts());
                        });
            }

            ReflectedClass ToggleBarLayoutAdapter = ReflectedClass.of("com.android.launcher.togglebar.adapter.ToggleBarLayoutAdapter");
            ToggleBarLayoutAdapter
                    .before("initToggleBarLayoutConfigs")
                    .run(param -> {
                        if (!mRearrangeHome) return;
                        int[] mMinMaxRows = (int[]) getObjectField(param.thisObject, "MIN_MAX_ROW");
                        int[] mMinMaxColumns = (int[]) getObjectField(param.thisObject, "MIN_MAX_COLUMN");
                        mMinMaxRows[1] = mMaxRows;
                        mMinMaxColumns[1] = mMaxColumns;
                        setObjectField(param.thisObject, "MIN_MAX_ROW", mMinMaxRows);
                        setObjectField(param.thisObject, "MIN_MAX_COLUMN", mMinMaxColumns);
                    });
        } catch (Throwable t) {
            log("Error in Launcher Layout " + t);
        }

        if (Build.VERSION.SDK_INT >= 37) {
            try {
                hookObfuscatedUiConfig(PRParam);
            } catch (Throwable t) {
                log(t);
            }
            try {
                hookPredefinedDeviceProfiles();
            } catch (Throwable t) {
                log(t);
            }
        }

        ReflectedClass OplusFastScrollLayoutClass = ReflectedClass.of(
                "com.android.launcher3.allapps.OplusFastScrollLayout", /* OOS 14-15 */
                "com.android.launcher3.allapps.LetterIndexFastScrollHelper" // OOS 13
        );
        if (OplusFastScrollLayoutClass.getClazz() != null) {
            OplusFastScrollLayoutClass
                    .afterConstruction()
                    .run(param -> {
                        if (param.getClass().getSimpleName().contains("LetterIndexFastScrollHelper")) { // OOS13
                            OplusFastScroll = (View) getObjectField(param.thisObject, "mFastScroll");
                        } else {
                            OplusFastScroll = (View) param.thisObject;
                        }
                        updateFastScroll();
                    });
        }

        // App Labels
        ReflectedClass BubbleTextView = ReflectedClass.of("com.android.launcher3.BubbleTextView");
        BubbleTextView
                .before("applyLabel")
                .run(param -> {
                    int mDisplay = getIntField(param.thisObject, "mDisplay");
                    int DRAWER_DISPLAY = 1;
                    try {
                        DRAWER_DISPLAY = getStaticIntField(BubbleTextView.getClazz(), "DISPLAY_ALL_APPS");
                    } catch (Throwable ignored) {
                    }
                    if (mDisplay == DRAWER_DISPLAY) {
                        if (mHideDrawerLabels) {
                            param.setResult(null);
                        }
                    } else {
                        if (mHideDesktopLabels) {
                            param.setResult(null);
                        }
                    }
                });

        ReflectedClass FeatureOption = ReflectedClass.ofIfPossible("com.android.common.config.FeatureOption");
        FeatureOption
                .before("isDockerMax5")
                .run(param -> {
                    if (!mForceDockAsColumns) return;
                    param.setResult(false);
                });

        ReflectedClass.ReflectionConsumer forceDockColumns = param -> {
            if (!mForceDockAsColumns) return;
            mDockColumns = (int) callMethod(param.thisObject, "getNumColumns");
            setIntField(param.thisObject, "numShownHotseatIcons", mDockColumns);
            setIntField(param.thisObject, "numRealTimeShownHotseatIcons", mDockColumns);
        };
        ReflectedClass OplusInvariantDeviceProfile = ReflectedClass.ofIfPossible("com.android.launcher3.OplusInvariantDeviceProfile");
        OplusInvariantDeviceProfile
                .after("initGridExt")
                .run(forceDockColumns);
        OplusInvariantDeviceProfile
                .after("updateNumShownHotseatIcons")
                .run(forceDockColumns);
        ReflectedClass.ofIfPossible("com.android.launcher3.hotseat.expand.ExpandConfig")
                .after("getHotseatNormalItemsMaxCountBy")
                .run(param -> {
                    if (!mForceDockAsColumns || mDockColumns <= 0 || (boolean) param.args[1]) return;
                    param.setResult(mDockColumns);
                });

        ReflectedClass AppFeatureUtils = ReflectedClass.ofIfPossible("com.android.common.util.AppFeatureUtils");
        ReflectedClass.ReflectionConsumer disableAutoFocus = param -> {
            if (mDisablePreviousRecents) param.setResult(false);
        };
        if (AppFeatureUtils.getClazz() != null) {
            AppFeatureUtils
                    .before("isSupportAutoFocusToNextPageInOverviewState")
                    .run(disableAutoFocus);
        } else {
            try {
                Method autoFocus = findObfuscatedAutoFocusCheck(PRParam);
                if (autoFocus != null) {
                    ReflectedClass.of(autoFocus.getDeclaringClass())
                            .before(autoFocus)
                            .run(disableAutoFocus);
                }
            } catch (Throwable t) {
                log(t);
            }
        }

        ReflectedClass RecentInterruptAnimUtilKt = ReflectedClass.ofIfPossible("com.oplus.quickstep.utils.RecentInterruptAnimUtilKt");
        RecentInterruptAnimUtilKt
                .before("computeNonInterruptFocusToNextPageTarget")
                .run(param -> {
                    if (!mDisablePreviousRecents) return;
                    param.setResult(-1);
                });

        ReflectedClass TileCardFirstInterruptFocusPolicy = ReflectedClass.ofIfPossible("com.oplus.quickstep.utils.tilecardfirst.policy.TileCardFirstInterruptFocusPolicy");
        TileCardFirstInterruptFocusPolicy
                .before("resolveFocusPageFallback")
                .run(param -> {
                    if (!mDisablePreviousRecents) return;
                    param.setResult(-1);
                });

        Method searchIntentMethod = findSearchIntentMethod();
        if (searchIntentMethod != null) {
            ReflectedClass.of(searchIntentMethod.getDeclaringClass())
                    .before(searchIntentMethod)
                    .run(param -> {
                        if (!mCustomGlobalSearch) return;
                        PackageManager mPackageManager = mContext.getPackageManager();
                        Intent launchIntent;
                        if (mCustomGlobalSearchInt.contains("app:")) {
                            launchIntent = mPackageManager.getLaunchIntentForPackage(mCustomGlobalSearchInt.replace("app:", ""));
                            launchIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP + Intent.FLAG_ACTIVITY_SINGLE_TOP);
                        } else {
                            String[] parts = mCustomGlobalSearchInt.replace("activity:", "").split("/");
                            launchIntent = new Intent(Intent.ACTION_MAIN);
                            launchIntent.setComponent(new ComponentName(parts[0], parts[1]));
                        }
                        param.setResult(launchIntent);
                    });
        }

        ReflectedClass OplusStackTaskViewTouchCtrl = ReflectedClass.ofIfPossible("com.android.quickstep.uioverrides.touchcontrollers.OplusStackTaskViewTouchCtrl");
        OplusStackTaskViewTouchCtrl
                .before("onDragEnd")
                .run(param -> {
                    if (!mReplaceLock) return;
                    // check orientation first
                    Object recentsView = getObjectField(param.thisObject, "mRecentsView");
                    Object pagedOrientationHandler = callMethod(recentsView, "getPagedOrientationHandler");
                    int rotation = (Integer) callMethod(pagedOrientationHandler, "getRotation");
                    float mDisplacement = (float) getObjectField(param.thisObject, "mDisplacement");
                    boolean mIsRtl = (boolean) getObjectField(param.thisObject, "mIsRtl");

                    boolean shouldLock = false;
                    if (rotation == 1) {
                        shouldLock = mIsRtl ? (mDisplacement > 100.0f) : (mDisplacement < -100.0f);
                    } else if (rotation == 3) {
                        shouldLock = mIsRtl ? (mDisplacement < -100.0f) : (mDisplacement > 100.0f);
                    } else {
                        // Rotation 0 o 2 (Portrait)
                        shouldLock = (mDisplacement > 200.0f);
                    }

                    if (!shouldLock) {
                        return;
                    }
                    param.setResult(null);
                    Object task = null;
                    Object taskView = getObjectField(param.thisObject, "mTaskBeingDragged");
                    if (taskView != null) task = callMethod(taskView, "getTask");
                    if (taskView == null && task == null) return;
                    String packageName = (String) callMethod(task, "getPackageName");
                    callMethod(mContext.getSystemService(Context.ACTIVITY_SERVICE),
                            "forceStopPackageAsUser",
                            packageName,
                            callMethod(Process.myUserHandle(), "getIdentifier"));
                    callMethod(taskView, "performAccessibilityAction", mContext.getResources().getIdentifier("accessibility_close", "string", LAUNCHER), null);
                    Toast.makeText(mContext, "App Killed", Toast.LENGTH_SHORT).show();

                });

        ReflectedClass OplusTaskViewTouchControllerImpl = ReflectedClass.ofIfPossible("com.android.quickstep.uioverrides.touchcontrollers.OplusTaskViewTouchControllerImpl");
        OplusTaskViewTouchControllerImpl
                .before("onDragEnd")
                .run(param -> {
                    if (!mReplaceLock) return;
                    setAdditionalInstanceField(getObjectField(param.thisObject, "mTaskBeingDragged"), "mShouldKill", true);
                });

        ReflectedClass TaskViewTouchController = ReflectedClass.ofIfPossible("com.android.launcher3.uioverrides.touchcontrollers.TaskViewTouchController");
        TaskViewTouchController
                .afterConstruction()
                .run(param -> {
                    if (mDragEndHooked) return;
                    Method onDragEnd = findDragEnd(param.thisObject.getClass());
                    if (onDragEnd == null) {
                        log("TaskViewTouchController: onDragEnd(float) not found in " + param.thisObject.getClass().getName());
                        return;
                    }
                    mDragEndHooked = true;
                    ReflectedClass.of(onDragEnd.getDeclaringClass())
                            .hook(onDragEnd)
                            .run(mp -> {
                                if (!mReplaceLock) return;
                                Object taskView = getObjectField(mp.thisObject, "mTaskBeingDragged");
                                if (taskView != null)
                                    setAdditionalInstanceField(taskView, "mShouldKill", true);
                            }, mp -> {
                                Object taskView = getObjectField(mp.thisObject, "mTaskBeingDragged");
                                if (taskView != null)
                                    removeAdditionalInstanceField(taskView, "mShouldKill");
                            });
                    log("TaskViewTouchController: hooked " + onDragEnd);
                });

        ReflectedClass.ReflectionConsumer killHook = param -> {
            if (!mReplaceLock) return;

            Object task = null;
            Object TaskView = param.args[0];
            boolean shouldLock = false;
            try {
                shouldLock = (boolean) getAdditionalInstanceField(TaskView, "mShouldKill");
            } catch (Throwable ignored) {
            }
            if (!shouldLock) shouldLock = calledFromDragEnd();

            if (!shouldLock) return;
            param.setResult(null);
            if (TaskView != null) task = callMethod(TaskView, "getTask");
            if (TaskView == null && task == null) return;
            String packageName = (String) callMethod(task, "getPackageName");
            callMethod(mContext.getSystemService(Context.ACTIVITY_SERVICE),
                    "forceStopPackageAsUser",
                    packageName,
                    callMethod(Process.myUserHandle(), "getIdentifier"));
            callMethod(TaskView, "performAccessibilityAction", mContext.getResources().getIdentifier("accessibility_close", "string", LAUNCHER), null);
            Toast.makeText(mContext, "App Killed", Toast.LENGTH_SHORT).show();
        };


        ReflectedClass OplusLockManager = ReflectedClass.ofIfPossible("com.oplus.quickstep.applock.OplusLockManager");
        if (OplusLockManager.getClazz() != null) {
            OplusLockManager
                    .before("unLockForPullDown")
                    .run(killHook);
            OplusLockManager
                    .before("lockForPullDown")
                    .run(killHook);
        } else {
            for (Method pullDown : findPullDownLockMethods()) {
                ReflectedClass.of(pullDown.getDeclaringClass())
                        .before(pullDown)
                        .run(killHook);
            }
        }


        ReflectedClass LauncherClient = ReflectedClass.ofIfPossible("com.google.android.libraries.gsa.launcherclient.LauncherClient");
        LauncherClient
                .afterConstruction()
                .run(param -> {
                    try {
                        assistScreenSwitchObserverExp = (ContentObserver) getObjectField(param.thisObject, "mAssistScreenSwitchObserverExp");
                    } catch (Throwable ignored) {
                    }
                    try {
                        shelfSupportAssistScreenObserver = (ContentObserver) getObjectField(param.thisObject, "mShelfSupportAssistScreenObserver");
                    } catch (Throwable ignored) {
                    }

                });


        ReflectedClass OverlayProxy = ReflectedClass.ofIfPossible("com.android.overlay.OverlayProxy");
        OverlayProxy
                .before("getAssistScreenType")
                .run(param -> {
                    if (!mCustomShelfBehavior) return;
                    param.setResult(mShelfBehavior);
                });
        OverlayProxy
                .before("setAssistScreenType")
                .run(param -> {
                    if (!mCustomShelfBehavior) return;
                    param.args[0] = mShelfBehavior;
                });
        FeatureOption
                .before("getSShelfAssistantEnable")
                .run(param -> {
                    if (!mCustomShelfBehavior) return;
                    param.setResult(mShelfBehavior == 0);
                });
        FeatureOption
                .before("updateSupportShelfAssistant")
                .run(param -> {
                    if (!mCustomShelfBehavior) return;
                    String[] objects = new String[]{"sShelfAssistantEnable", "sSupportShelfAssistant"};
                    for (String obj : objects) {
                        try {
                            setBooleanField(param.thisObject, obj, mShelfBehavior == 0);
                        } catch (Throwable ignored) {
                        }
                    }
                });

        ReflectedClass IndicatorEntry = ReflectedClass.of("com.android.launcher3.search.IndicatorEntry$Companion");
        IndicatorEntry
                .before("getIndicatorAppLaunchIntent")
                .run(param -> {
                    if (!mCustomPageIndicatorTap) return;
                    PackageManager mPackageManager = mContext.getPackageManager();
                    Intent launchIntent;
                    if (mCustomPageIndicatorTapInt.contains("app:")) {
                        launchIntent = mPackageManager.getLaunchIntentForPackage(mCustomPageIndicatorTapInt.replace("app:", ""));
                        launchIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP + Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    } else {
                        String[] parts = mCustomPageIndicatorTapInt.replace("activity:", "").split("/");
                        launchIntent = new Intent(Intent.ACTION_MAIN);
                        launchIntent.setComponent(new ComponentName(parts[0], parts[1]));
                    }
                    param.setResult(launchIntent);
                });

        ReflectedClass LauncherAppsSearchContainerLayout = ReflectedClass.of("com.android.launcher3.allapps.search.LauncherAppsSearchContainerLayout");
        LauncherAppsSearchContainerLayout
                .before("onSearchBarClick")
                .run(param -> {
                    if (!mSearchDisableGB) return;
                    param.setResult(null);
                    ReflectionHelpers.callMethod(param.thisObject, "onSearchBarClickInternal");
                });

        LauncherAppsSearchContainerLayout
                .before("shouldInterceptTouchEventToStartBranch")
                .run(param -> {
                    if (mSearchDisableGB) param.setResult(false);
                });


        ReflectedClass OplusAllAppsTransitionController = ReflectedClass.of("com.android.launcher3.allapps.OplusAllAppsTransitionController");
        OplusAllAppsTransitionController
                .after("setStateWithAnimation")
                .run(param -> {
                    if (!mSearchKeyboard) return;
                    Object toState = param.args[0];
                    if (toState == null) return;
                    if (!toState.toString().contains("AllApps")) return;
                    float progress = ReflectionHelpers.getFloatField(
                            param.thisObject, "mProgress");
                    if (progress == 1.0f) {
                        pendingSearchFocus = true;
                    }
                    Object searchContainer = ReflectionHelpers.getObjectField(
                            param.thisObject, "mSearchViewContainer");
                    ReflectionHelpers.callMethod(searchContainer, "onSearchBarClickInternal");
                });

        OplusAllAppsTransitionController
                .after("onProgressAnimationEnd")
                .run(param -> {
                    if (!mSearchKeyboard) return;
                    if (!pendingSearchFocus) return;
                    float progress = ReflectionHelpers.getFloatField(
                            param.thisObject, "mProgress");
                    if (progress != 0.0f) return;
                    pendingSearchFocus = true;
                    Object searchContainer = ReflectionHelpers.getObjectField(
                            param.thisObject, "mSearchViewContainer");
                    if (searchContainer != null) {
                        retrySearchFocus(param.thisObject, 0);
                    }
                });

        OplusAllAppsTransitionController
                .after("setProgress")
                .run(param -> {
                    if (!mSearchKeyboard) return;
                    if (!pendingSearchFocus) return;
                    float progress = (float) param.args[0];

                    if (progress > 0.05f || progress < 0.0f) return;
                    pendingSearchFocus = false;
                    Object container = ReflectionHelpers.getObjectField(
                            param.thisObject, "mSearchViewContainer"
                    );
                    retrySearchFocus(container, 0);
                });

        ReflectedClass OplusAllAppsSearchBarController = ReflectedClass.of("com.android.launcher3.allapps.search.OplusAllAppsSearchBarController");
        OplusAllAppsSearchBarController
                .after("initialize")
                .run(param -> {
                    EditText mSearchView = (EditText) getObjectField(param.thisObject, "mSearchView");
                    final Object launcher = ReflectionHelpers.getObjectField(param.thisObject, "mLauncher");
                    mSearchView.setOnEditorActionListener((textView, actionId, keyEvent) -> {
                        if (actionId != 3 && actionId != 2) return false;

                        try {
                            if (mSearchEnter) launchFirstResult(launcher);
                        } catch (Throwable t) {
                            Logger.log(TAG + " launch failed:\n"
                                    + Log.getStackTraceString(t));
                        }
                        return true;
                    });
                });

        ReflectedClass AbstractFloatingView = ReflectedClass.ofIfPossible("com.android.launcher3.AbstractFloatingView");
        try {
            mTypeFolder = getStaticIntField(AbstractFloatingView.getClazz(), "TYPE_FOLDER");
        } catch (Throwable ignored) {
        }
        AbstractFloatingView
                .before("closeOpenViews")
                .run(param -> {
                    if (!mAutoCloseFolder) return;
                    if (param.args.length != 4) return;
                    if (!(param.args[1] instanceof Boolean) || !(param.args[2] instanceof Integer))
                        return;

                    boolean animate = (Boolean) param.args[1];
                    int type = (Integer) param.args[2];

                    if ((type & mTypeFolder) == 0) return;

                    Object activityContext = param.args[0];
                    Object dragLayerObj = callMethod(activityContext, "getDragLayer");

                    if (!(dragLayerObj instanceof ViewGroup dragLayer)) return;

                    for (int i = 0; i < dragLayer.getChildCount(); i++) {
                        View child = dragLayer.getChildAt(i);

                        if (!AbstractFloatingView.getClazz().isInstance(child)) continue;

                        Object isFolderObj = callMethod(child, "isOfType", mTypeFolder);
                        if (Boolean.TRUE.equals(isFolderObj)) {
                            callMethod(child, "close", animate);
                        }
                    }
                });

    }

    private static Method findDragEnd(Class<?> cls) {
        for (Class<?> c = cls; c != null && c != Object.class; c = c.getSuperclass()) {
            try {
                return c.getDeclaredMethod("onDragEnd", float.class);
            } catch (NoSuchMethodException ignored) {
            }
        }
        return null;
    }

    private static boolean hasMethod(Class<?> clazz, String name) {
        for (Method m : clazz.getDeclaredMethods()) {
            if (m.getName().equals(name)) return true;
        }
        return false;
    }

    private void bindAppDetails(Object task, View... views) {
        if (task == null) return;
        Object key;
        try {
            key = getObjectField(task, "key");
        } catch (Throwable ignored) {
            key = null;
        }
        String pkgName = null;
        try {
            pkgName = (String) callMethod(task, "getPackageName");
        } catch (Throwable ignored) {
        }
        if (TextUtils.isEmpty(pkgName == null ? null : pkgName.trim()) && key != null) {
            Intent intent = findIntentField(key);
            if (intent != null) {
                pkgName = intent.getComponent() != null ? intent.getComponent().getPackageName() : intent.getPackage();
            }
        }
        if (TextUtils.isEmpty(pkgName)) return;
        int userId = 0;
        try {
            userId = (int) callMethod(task, "getUserId");
        } catch (Throwable ignored) {
            if (key != null) {
                try {
                    userId = getIntField(key, "userId");
                } catch (Throwable ignored2) {
                }
            }
        }
        ClickListener listener = new ClickListener(pkgName, userId);
        for (View v : views) {
            if (v != null) v.setOnLongClickListener(listener);
        }
    }

    private static Intent findIntentField(Object obj) {
        for (Class<?> c = obj.getClass(); c != null; c = c.getSuperclass()) {
            for (Field f : c.getDeclaredFields()) {
                if (f.getType() == Intent.class) {
                    try {
                        f.setAccessible(true);
                        return (Intent) f.get(obj);
                    } catch (Throwable ignored) {
                    }
                }
            }
        }
        return null;
    }

    private void hookObfuscatedIndicatorTouch() throws NoSuchMethodException {
        ReflectedClass dragLayer = ReflectedClass.ofIfPossible("com.android.launcher3.OplusDragLayer");
        if (dragLayer == null) return;
        Class<?> helperClass = dragLayer.getClazz().getMethod("getPageIndicatorTouchHelper").getReturnType();
        for (Method method : helperClass.getDeclaredMethods()) {
            if (Modifier.isStatic(method.getModifiers())
                    || method.getReturnType() != void.class
                    || method.getName().startsWith("on")
                    || method.getParameterCount() != 1
                    || method.getParameterTypes()[0] != MotionEvent.class) continue;
            ReflectedClass.of(helperClass)
                    .before(method)
                    .run(param -> {
                        if (mRemoveHomePagination) param.setResult(null);
                    });
        }
    }

    //COS17 changed everything
    private void hookObfuscatedUiConfig(XposedModuleInterface.PackageReadyParam PRParam) {
        ClassLoader classLoader = PRParam.getClassLoader();
        Dexplore dexplore = DexFactory.load(PRParam.getApplicationInfo().sourceDir);

        MethodRefData supportLayoutRef = findSupportLayoutFromAdapter(dexplore);
        if (supportLayoutRef == null) supportLayoutRef = findSupportLayoutFromLayoutCompat(dexplore);
        if (supportLayoutRef == null) {
            log("UiConfig.getSupportLayout not found");
            return;
        }

        String supportLayoutSignature = supportLayoutRef.getSignature();
        MethodFilter isSupportLayoutFilter = MethodFilter.builder()
                .setParamList(List.of("int", "int"))
                .setReturnType("boolean")
                .setReferenceTypes(ReferenceTypes.builder().addMethodWithDetails().build())
                .setReferenceFilter(pool -> pool.methodSignaturesContain(supportLayoutSignature))
                .build();
        MethodData isSupportLayout = dexplore.findMethod(
                ClassFilter.builder().setClasses(supportLayoutRef.getDeclaringClass()).build(),
                isSupportLayoutFilter);

        Class<?> uiConfigClass = ReflectedClass.of(supportLayoutRef.getDeclaringClass(), classLoader).getClazz();
        ReflectedClass UiConfig = ReflectedClass.of(uiConfigClass);
        UiConfig
                .before(findMethodExact(uiConfigClass, supportLayoutRef.getName()))
                .run(param -> {
                    if (mRearrangeHome) param.setResult(buildSupportLayouts());
                });

        if (isSupportLayout == null) {
            log("UiConfig.isSupportLayout not found");
            return;
        }
        UiConfig
                .before(isSupportLayout.loadMethod(classLoader))
                .run(param -> {
                    if (mRearrangeHome) param.setResult(true);
                });
    }

    private MethodRefData findSupportLayoutFromAdapter(Dexplore dexplore) {
        ClassFilter adapterFilter = ClassFilter.builder()
                .setClasses("com.android.launcher.togglebar.adapter.ToggleBarDialogLayoutAdapter")
                .build();
        MethodFilter adapterConstructorFilter = MethodFilter.builder()
                .setMethodNames("<init>")
                .setReferenceTypes(ReferenceTypes.builder().addMethodWithDetails().build())
                .build();
        MethodData adapterConstructor = dexplore.findMethod(adapterFilter, adapterConstructorFilter);
        if (adapterConstructor == null) return null;

        for (MethodRefData ref : adapterConstructor.getReferencePool().getMethodSection()) {
            if (!ref.getParameterTypes().isEmpty() || !ArrayList.class.getName().equals(ref.getReturnType()))
                continue;
            ClassFilter uiConfigFilter = ClassFilter.builder()
                    .setClasses(ref.getDeclaringClass())
                    .setSourceNames("UiConfig.java")
                    .build();
            if (dexplore.findClass(uiConfigFilter) != null) return ref;
        }
        return null;
    }

    private MethodRefData findSupportLayoutFromLayoutCompat(Dexplore dexplore) {
        ClassData compat = dexplore.findClass(ClassFilter.builder()
                .setClasses("com.android.launcher.backup.backrestore.restore.OplusLayoutCompatManager")
                .setReferenceTypes(ReferenceTypes.builder().addMethodWithDetails().build())
                .build());
        if (compat == null) return null;
        for (MethodRefData ref : compat.getReferencePool().getMethodSection()) {
            if (!List.of("int", "int").equals(ref.getParameterTypes()) || !"boolean".equals(ref.getReturnType()))
                continue;
            MethodData isSupport = dexplore.findMethod(
                    ClassFilter.builder().setClasses(ref.getDeclaringClass()).build(),
                    MethodFilter.builder()
                            .setMethodNames(ref.getName())
                            .setParamList(List.of("int", "int"))
                            .setReferenceTypes(ReferenceTypes.builder().addMethodWithDetails().build())
                            .build());
            if (isSupport == null) continue;
            for (MethodRefData inner : isSupport.getReferencePool().getMethodSection()) {
                if (ref.getDeclaringClass().equals(inner.getDeclaringClass()) && inner.getParameterTypes().isEmpty()
                        && ArrayList.class.getName().equals(inner.getReturnType())) {
                    return inner;
                }
            }
        }
        return null;
    }

    private void hookPredefinedDeviceProfiles() {
        ReflectedClass InvariantDeviceProfile = ReflectedClass.of("com.android.launcher3.InvariantDeviceProfile");
        InvariantDeviceProfile
                .after("getPredefinedDeviceProfiles")
                .run(param -> {
                    if (!mRearrangeHome || param.args.length < 2 || !(param.args[1] instanceof String gridName))
                        return;
                    String[] shape = gridName.split("_by_");
                    if (shape.length != 2) return;
                    int columns, rows;
                    try {
                        columns = Integer.parseInt(shape[0]);
                        rows = Integer.parseInt(shape[1]);
                    } catch (NumberFormatException ignored) {
                        return;
                    }
                    if (columns < 3 || columns > mMaxColumns || rows < 4 || rows > mMaxRows) return;
                    if (!(param.getResult() instanceof ArrayList<?> options) || options.isEmpty())
                        return;
                    Object option = options.get(0);
                    Object gridOption = getObjectField(option, "grid");
                    if (gridOption == null || gridName.equals(getObjectField(gridOption, "name")))
                        return;
                    setObjectField(gridOption, "name", gridName);
                    setIntField(gridOption, "numColumns", columns);
                    setIntField(gridOption, "numRows", rows);
                    setBooleanField(gridOption, "isEnabled", true);
                    ArrayList<Object> result = new ArrayList<>();
                    result.add(option);
                    param.setResult(result);
                });
    }

    private ArrayList<Pair<Integer, Pair<Integer, Integer>>> buildSupportLayouts() {
        ArrayList<Pair<Integer, Pair<Integer, Integer>>> layouts = new ArrayList<>();
        for (int col = 3; col <= mMaxColumns; col++) {
            for (int row = 4; row <= mMaxRows; row++) {
                layouts.add(Pair.create(col, Pair.create(row, row)));
            }
        }
        return layouts;
    }

    private void launchFirstResult(Object launcher) throws Throwable {
        Object appsView = ReflectionHelpers.callMethod(launcher, "getAppsView");
        Object rvObj = ReflectionHelpers.callMethod(appsView, "getActiveSearchRecyclerView");
        if (rvObj == null) {
            Logger.log(TAG + " rvObj is null");
            return;
        }
        int childCount = (int) ReflectionHelpers.callMethod(rvObj, "getChildCount");

        for (int i = 0; i < childCount; i++) {
            Object childObj = ReflectionHelpers.callMethod(rvObj, "getChildAt", i);
            if (!(childObj instanceof View child)) continue;
            if (child.getVisibility() != View.VISIBLE) continue;
            Object vh = ReflectionHelpers.callMethod(rvObj, "getChildViewHolder", child);
            if (vh == null) continue;
            Object typeObj = ReflectionHelpers.callMethod(vh, "getItemViewType");
            int itemViewType = (typeObj instanceof Integer) ? (Integer) typeObj : -1;

            if ((itemViewType == 2 || itemViewType == 256) && child.isClickable()) {
                Logger.log(TAG + " performing click on child " + i);
                child.performClick();
                return;
            }
        }

        // Fallback
        Logger.log(TAG + " no typed child found, fallback click");
        for (int i = 0; i < childCount; i++) {
            Object childObj = ReflectionHelpers.callMethod(rvObj, "getChildAt", i);
            if (!(childObj instanceof View child)) continue;
            if (child.getVisibility() == View.VISIBLE && child.isClickable()) {
                child.performClick();
                return;
            }
        }

        // Fallback again
        Logger.log(TAG + " no clickable child, manual intent");
        launchViaIntent(launcher, rvObj);
    }

    private void launchViaIntent(Object launcher, Object rvObj) {
        Object resultsObj = ReflectionHelpers.callMethod(rvObj, "getSearchResults");
        if (!(resultsObj instanceof List)) return;

        List<?> results = (List<?>) resultsObj;
        if (results.isEmpty()) {
            Logger.log(TAG + " results empty");
            return;
        }

        Object first = results.get(0);
        Object itemInfo = ReflectionHelpers.getObjectField(first, "itemInfo");
        if (itemInfo == null) return;

        Object componentName = ReflectionHelpers.getObjectField(itemInfo, "componentName");
        Object user = ReflectionHelpers.getObjectField(itemInfo, "user");

        Intent intent = new Intent(Intent.ACTION_MAIN)
                .addCategory(Intent.CATEGORY_LAUNCHER)
                .setComponent((android.content.ComponentName) componentName)
                .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED);

        android.content.Context ctx = (android.content.Context) launcher;

        if (user != null) {
            try {
                ReflectionHelpers.callMethod(ctx, "startActivityAsUser", intent, user);
                Logger.log(TAG + " started via startActivityAsUser");
                return;
            } catch (Throwable ignored) {
            }
        }

        ctx.startActivity(intent);
        Logger.log(TAG + " started via startActivity");
    }

    private void retrySearchFocus(Object container, int attempt) {
        if (attempt > 5) return;
        Object listener = ReflectionHelpers.getObjectField(container, "animationControlListener");
        boolean hideRunning = listener != null && (Boolean) ReflectionHelpers.callMethod(listener, "isHideImeAnimationRunning");

        if (hideRunning) {
            new Handler(Looper.getMainLooper()).postDelayed(
                    () -> retrySearchFocus(container, attempt + 1), 60
            );
            return;
        }
        ReflectionHelpers.callMethod(container, "onSearchBarClickInternal");
    }

    private void updateFastScroll() {
        if (OplusFastScroll == null) return;
        OplusFastScroll.setVisibility(mHideScroller ? View.GONE : View.VISIBLE);
    }

    private void callChanges() {
        if (assistScreenSwitchObserverExp != null)
            assistScreenSwitchObserverExp.onChange(true);
        if (shelfSupportAssistScreenObserver != null)
            shelfSupportAssistScreenObserver.onChange(true);
    }

    private static Method findObfuscatedAutoFocusCheck(XposedModuleInterface.PackageReadyParam PRParam) {
        ClassLoader classLoader = PRParam.getClassLoader();
        Dexplore dexplore = DexFactory.load(PRParam.getApplicationInfo().sourceDir);
        ClassFilter filter = ClassFilter.builder()
                .setReferenceTypes(ReferenceTypes.builder().addString().build())
                .setReferenceFilter(pool -> pool.stringsContain("folder_sort"))
                .build();
        for (ClassData data : dexplore.findClasses(DexFilter.MATCH_ALL, filter, -1)) {
            Class<?> clazz = findClassIfExists(data.getClazz(), classLoader);
            if (clazz == null) continue;
            Method match = null;
            for (Method method : clazz.getDeclaredMethods()) {
                if (!Modifier.isStatic(method.getModifiers()) || method.getReturnType() != boolean.class)
                    continue;
                Class<?>[] params = method.getParameterTypes();
                if (params.length != 1 || params[0] != boolean.class) continue;
                if (match != null) {
                    match = null;
                    break;
                }
                match = method;
            }
            if (match != null) return match;
        }
        return null;
    }

    private static boolean calledFromDragEnd() {
        for (StackTraceElement element : Thread.currentThread().getStackTrace()) {
            if (element.getMethodName().equals("onDragEnd")) return true;
        }
        return false;
    }

    private List<Method> findPullDownLockMethods() {
        List<Method> methods = new ArrayList<>();
        Class<?> lockManager = findObfuscatedLockManager();
        if (lockManager == null) return methods;
        for (Method method : lockManager.getDeclaredMethods()) {
            if (!Modifier.isStatic(method.getModifiers()) || method.getReturnType() != void.class)
                continue;
            Class<?>[] params = method.getParameterTypes();
            if (params.length == 1 && View.class.isAssignableFrom(params[0])) methods.add(method);
        }
        return methods;
    }

    private static Class<?> findObfuscatedLockManager() {
        for (char first = 'a'; first <= 'z'; first++) {
            Class<?> clazz = ReflectedClass.ofIfPossible("com.oplus.quickstep.applock." + first).getClazz();
            if (clazz == null) continue;
            for (Method method : clazz.getDeclaredMethods()) {
                if (method.getReturnType().getSimpleName().equals("IAppLockDataHandler"))
                    return clazz;
            }
        }
        return null;
    }

    @Override
    public boolean listensTo(String packageName) {
        return listenPackage.equals(packageName);
    }

    class ClickListener implements View.OnLongClickListener {

        final String pkgName;
        final int userId;

        public ClickListener(String pkgName, int userId) {
            this.pkgName = pkgName;
            this.userId = userId;
        }

        @Override
        public boolean onLongClick(View v) {
            if (!mOpenAppDetails) return false;
            Intent appDetails = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", pkgName, null));
            appDetails.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            appDetails.addFlags(Intent.FLAG_ACTIVITY_MULTIPLE_TASK);
            appDetails.putExtra("userId", userId);
            mContext.startActivity(appDetails);
            return true;
        }
    }

    private static List<Method> findAllAppsColumnsMethods() {
        List<Method> result = new ArrayList<>();
        Class<?> allAppsParam = ReflectedClass.ofIfPossible("com.android.launcher.layoutparam.AllAppsParam").getClazz();
        if (allAppsParam == null) {
            Class<?> deviceProfile = ReflectedClass.ofIfPossible("com.android.launcher3.DeviceProfile").getClazz();
            if (deviceProfile == null) return result;
            try {
                allAppsParam = deviceProfile.getDeclaredField("mAllAppsParam").getType();
            } catch (NoSuchFieldException ignored) {
                return result;
            }
        }
        Class<?> activityContext = ReflectedClass.ofIfPossible("com.android.launcher3.views.ActivityContext").getClazz();
        for (Method m : allAppsParam.getDeclaredMethods()) {
            if (m.getName().equals("getNumAllAppsColumns")) result.add(m);
        }
        if (!result.isEmpty()) return result;
        for (Method m : allAppsParam.getDeclaredMethods()) {
            if (m.getReturnType() != int.class || Modifier.isStatic(m.getModifiers())) continue;
            Class<?>[] types = m.getParameterTypes();
            if (types.length == 0 || (types.length == 1 && activityContext != null && types[0] == activityContext)) {
                result.add(m);
            }
        }
        return result;
    }

    private static Method findSearchIntentMethod() {
        Class<?> manager = ReflectedClass.ofIfPossible("com.oplus.quickstep.integration.ui.IntegrationUIManager").getClazz();
        if (manager == null) {
            Class<?> launcher = ReflectedClass.ofIfPossible("com.android.launcher.Launcher").getClazz();
            if (launcher == null) return null;
            for (Method m : launcher.getMethods()) {
                if (m.getName().equals("getIntegrationUIManager") && m.getParameterCount() == 0) {
                    manager = m.getReturnType();
                    break;
                }
            }
        }
        if (manager == null) return null;
        for (Method m : manager.getDeclaredMethods()) {
            if (m.getName().equals("createSearchIntent")) return m;
        }
        for (Method m : manager.getDeclaredMethods()) {
            Class<?>[] types = m.getParameterTypes();
            if (Modifier.isStatic(m.getModifiers()) && m.getReturnType() == Intent.class
                    && types.length == 2 && types[0] == Context.class && types[1] == Bundle.class) {
                return m;
            }
        }
        return null;
    }
}
