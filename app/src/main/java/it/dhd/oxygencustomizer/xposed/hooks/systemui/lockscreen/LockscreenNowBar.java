package it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen;

import static it.dhd.oxygencustomizer.utils.Constants.ACTIONS_NOW_BAR_EXPANDED_CHANGED;
import static it.dhd.oxygencustomizer.utils.Constants.Packages.SYSTEM_UI;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Lockscreen.LOCKSCREEN_REMOVE_LEFT_AFFORDANCE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Lockscreen.LOCKSCREEN_REMOVE_RIGHT_AFFORDANCE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_CHARGING_ICON_STYLE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_CHARGING_ICON_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_COLOR_1;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_COLOR_2;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_COLOR_3;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_COLOR_4;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_CUSTOM_COLORS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_FAST_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_INDICATE_FAST;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_INDICATE_POWERSAVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_POWERSAVE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_PREFS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_SHOW_TIME_REMAINING;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_SHOW_VOLTAGE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BATTERY_TEXT_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_BOTTOM_MARGIN;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_CLOCK_CUSTOM_FONT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_CLOCK_TOP_MARGIN;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_GLASS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_GLASS_RIM;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_GLASS_TINT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_CLOCK_FORMAT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_CLOCK_POSITION;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_CLOCK_TEXT_SCALING;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_EXDENDED_MODE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_EXTENDED_BACKGROUND;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_EXTENDED_CLOCK;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_EXTENDED_PLAYER;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_PREFS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATIONS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATIONS_PREFS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_1LINE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_2LINE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_BG_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_CUSTOM_COLORS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_ICON_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_IGNORE_SECURITY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_USE_APP_ICON;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_SIDE_MARGIN;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_WEATHER;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_WEATHER_BACKGROUND_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_WEATHER_CUSTOM_COLORS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_WEATHER_TEXT_COLOR;
import static it.dhd.oxygencustomizer.xposed.XPrefs.Xprefs;
import static it.dhd.oxygencustomizer.xposed.hooks.systemui.OpUtils.isLeftAffordanceHidden;
import static it.dhd.oxygencustomizer.xposed.utils.ReflectionTools.findClassInArray;
import static it.dhd.oxygencustomizer.xposed.utils.ViewHelper.dp2px;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.callMethod;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.getObjectField;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import io.github.libxposed.api.XposedModuleInterface;
import it.dhd.oxygencustomizer.BuildConfig;
import it.dhd.oxygencustomizer.xposed.XposedMods;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.ControllersProvider;
import it.dhd.oxygencustomizer.xposed.utils.toolkit.Logger;
import it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectedClass;
import it.dhd.oxygencustomizer.xposed.views.nowbar.NowBarController;
import it.dhd.oxygencustomizer.xposed.views.nowbar.NowBarHolder;
import it.dhd.oxygencustomizer.xposed.views.nowbar.NowBarMusic;

public class LockscreenNowBar extends XposedMods {

    private final static String listenPackage = SYSTEM_UI;

    private ViewGroup mNotificationPanelView = null;
    private final FrameLayout mNowBarLayout = new FrameLayout(mContext);
    private View mKeyguardTipView = null;

    private final ControllersProvider.OnDozingChanged mDozingChanged = isDozing -> NowBarController.getInstance().setDozing(isDozing);

    private boolean mNowBarEnabled = true;
    private boolean mNowBarPlaced = false;
    private boolean mHideLeftAfforfance = false, mHideRightAffordance = false;
    private int mNowBarBottomMargin = 0;
    private int mNowBarSideMargin = 0;
    private boolean mNowBarWeather = false;
    private boolean mNowBarNotification = false;
    private boolean mExpanded = false;
    private boolean mNowBarGlass = false;
    private int mNowBarGlassTint = 40;
    private boolean mNowBarGlassRim = false;

    // Music
    private boolean mShowExtendedPlayer = true;
    private int mBackgroundMode = 0;
    private int mExtendedPlayerMode = 0;
    private boolean mExtendedPlayerShowClock = false;
    private int mExtendedPlayerClockPosition = 1;
    private float mExtendedPlayerClockTextScaling = 1.0f;
    private boolean mExtendedPlayerClockCustomFont = false;
    private String mExtendedPlayerClockDateFormat = "";
    private int mExtendedPlayerClockTopMargin = 38;

    // Battery
    private boolean mNowBarBatteryCustomColors = false;
    private int mNowBarBatteryColor1 = Color.parseColor("#FFFF0000"),
            mNowBarBatteryColor2 = Color.parseColor("#FFFFA500"),
            mNowBarBatteryColor3 = Color.parseColor("#FF48D5C4"),
            mNowBarBatteryColor4 = Color.parseColor("#FF4CAF50");
    private boolean mNowBarCustomChargingIcon = false;
    private int mNowBarBatteryChargingIconStyle = -1;
    private boolean mNowBarBatteryIndicateFastCharging = false, mNowBarBatteryIndicatePowerSave = false;
    private int mNowBarBatteryFastChargingColor, mNowBarBatteryPowerSaveColor;
    private int mNowBarBatteryTextColor = Color.WHITE;
    private boolean mNowBarBatteryShowVoltage = false;
    private boolean mNowBarBatteryShowTimeRemaining = false;

    // Weather
    private boolean mNowBarWeatherCustomColors = false;
    private int mNowBarWeatherBackgroundColor = Color.parseColor("#0D47A1");
    private int mNowBarWeatherTextColor = Color.WHITE;

    // Notification
    private boolean mNowBarNotificationIgnoreSecurity = false;
    private boolean mNowBarNotificationCustomColors = false, mNowBarNotificationUseAppIcon = false;
    private int mNowBarNotificationBgColor = Color.BLACK,
            mNowBarNotification1LineColor = Color.WHITE,
            mNowBarNotification2LineColor = Color.WHITE,
            mNowBarNotificationIconColor = Color.WHITE;

    private static final int AFFORDANCE_GAP_DP = 8;
    private int mAffordanceWidth = 0;

    public LockscreenNowBar(Context context) {
        super(context);
        int buttonWidth = systemUiDimen("keyguard_affordance_width", 80);
        int innerPadding = systemUiDimen("keyguard_affordance_far_screen_edge_padding", 8);
        mAffordanceWidth = buttonWidth - innerPadding + dp2px(mContext, AFFORDANCE_GAP_DP);
    }

    private int systemUiDimen(String name, int fallbackDp) {
        int resId = mContext.getResources().getIdentifier(name, "dimen", SYSTEM_UI);
        return resId != 0 ? mContext.getResources().getDimensionPixelSize(resId) : dp2px(mContext, fallbackDp);
    }

    @Override
    public void onPreferenceUpdated(String... Key) {

        mNowBarEnabled = Xprefs.getBoolean(NOW_BAR_ENABLED, false);
        mHideLeftAfforfance = Xprefs.getBoolean(LOCKSCREEN_REMOVE_LEFT_AFFORDANCE, false);
        mHideRightAffordance = Xprefs.getBoolean(LOCKSCREEN_REMOVE_RIGHT_AFFORDANCE, false);
        mNowBarBottomMargin = Xprefs.getSliderInt(NOW_BAR_BOTTOM_MARGIN, 12);
        mNowBarSideMargin = Xprefs.getSliderInt(NOW_BAR_SIDE_MARGIN, 0);
        mNowBarWeather = Xprefs.getBoolean(NOW_BAR_WEATHER, false);
        mNowBarNotification = Xprefs.getBoolean(NOW_BAR_NOTIFICATIONS, false);
        mNowBarGlass = Build.VERSION.SDK_INT >= 37 && Xprefs.getBoolean(NOW_BAR_GLASS, false);
        mNowBarGlassTint = Xprefs.getSliderInt(NOW_BAR_GLASS_TINT, 40);
        mNowBarGlassRim = Xprefs.getBoolean(NOW_BAR_GLASS_RIM, false);

        // Music
        mShowExtendedPlayer = Xprefs.getBoolean(NOW_BAR_MUSIC_EXTENDED_PLAYER, true);
        mBackgroundMode = Integer.parseInt(Xprefs.getString(NOW_BAR_MUSIC_EXTENDED_BACKGROUND, "0"));
        mExtendedPlayerMode = Integer.parseInt(Xprefs.getString(NOW_BAR_MUSIC_EXDENDED_MODE, "0"));
        mExtendedPlayerShowClock = Xprefs.getBoolean(NOW_BAR_MUSIC_EXTENDED_CLOCK, false);
        mExtendedPlayerClockPosition = Integer.parseInt(Xprefs.getString(NOW_BAR_MUSIC_CLOCK_POSITION, "1"));
        mExtendedPlayerClockTextScaling = Xprefs.getSliderFloat(NOW_BAR_MUSIC_CLOCK_TEXT_SCALING, 1.0f);
        mExtendedPlayerClockCustomFont = Xprefs.getBoolean(NOW_BAR_CLOCK_CUSTOM_FONT, false);
        mExtendedPlayerClockDateFormat = Xprefs.getString(NOW_BAR_MUSIC_CLOCK_FORMAT, "");
        mExtendedPlayerClockTopMargin = Xprefs.getSliderInt(NOW_BAR_CLOCK_TOP_MARGIN, 38);

        // Battery
        mNowBarBatteryCustomColors = Xprefs.getBoolean(NOW_BAR_BATTERY_CUSTOM_COLORS, false);
        mNowBarBatteryColor1 = Xprefs.getInt(NOW_BAR_BATTERY_COLOR_1, Color.parseColor("#FFFF0000"));
        mNowBarBatteryColor2 = Xprefs.getInt(NOW_BAR_BATTERY_COLOR_2, Color.parseColor("#FFFFA500"));
        mNowBarBatteryColor3 = Xprefs.getInt(NOW_BAR_BATTERY_COLOR_3, Color.parseColor("#FF48D5C4"));
        mNowBarBatteryColor4 = Xprefs.getInt(NOW_BAR_BATTERY_COLOR_4, Color.parseColor("#FF4CAF50"));
        mNowBarCustomChargingIcon = Xprefs.getBoolean(NOW_BAR_BATTERY_CHARGING_ICON_SWITCH, false);
        mNowBarBatteryChargingIconStyle = Integer.parseInt(Xprefs.getString(NOW_BAR_BATTERY_CHARGING_ICON_STYLE, "-1"));
        mNowBarBatteryIndicateFastCharging = Xprefs.getBoolean(NOW_BAR_BATTERY_INDICATE_FAST, false);
        mNowBarBatteryIndicatePowerSave = Xprefs.getBoolean(NOW_BAR_BATTERY_INDICATE_POWERSAVE, false);
        mNowBarBatteryFastChargingColor = Xprefs.getInt(NOW_BAR_BATTERY_FAST_COLOR, Color.parseColor("#FF247CFF"));
        mNowBarBatteryPowerSaveColor = Xprefs.getInt(NOW_BAR_BATTERY_POWERSAVE_COLOR, Color.parseColor("#FFA500"));
        mNowBarBatteryTextColor = Xprefs.getInt(NOW_BAR_BATTERY_TEXT_COLOR, Color.WHITE);
        mNowBarBatteryShowVoltage = Xprefs.getBoolean(NOW_BAR_BATTERY_SHOW_VOLTAGE, false);
        mNowBarBatteryShowTimeRemaining = Xprefs.getBoolean(NOW_BAR_BATTERY_SHOW_TIME_REMAINING, false);

        // Weather
        mNowBarWeatherCustomColors = Xprefs.getBoolean(NOW_BAR_WEATHER_CUSTOM_COLORS, false);
        mNowBarWeatherBackgroundColor = Xprefs.getInt(NOW_BAR_WEATHER_BACKGROUND_COLOR, Color.parseColor("#0D47A1"));
        mNowBarWeatherTextColor = Xprefs.getInt(NOW_BAR_WEATHER_TEXT_COLOR, Color.WHITE);

        // Notification
        mNowBarNotificationIgnoreSecurity = Xprefs.getBoolean(NOW_BAR_NOTIFICATION_IGNORE_SECURITY, false);
        mNowBarNotificationCustomColors = Xprefs.getBoolean(NOW_BAR_NOTIFICATION_CUSTOM_COLORS, false);
        mNowBarNotificationUseAppIcon = Xprefs.getBoolean(NOW_BAR_NOTIFICATION_USE_APP_ICON, false);
        mNowBarNotificationBgColor = Xprefs.getInt(NOW_BAR_NOTIFICATION_BG_COLOR, Color.BLACK);
        mNowBarNotification1LineColor = Xprefs.getInt(NOW_BAR_NOTIFICATION_1LINE_COLOR, Color.WHITE);
        mNowBarNotification2LineColor = Xprefs.getInt(NOW_BAR_NOTIFICATION_2LINE_COLOR, Color.WHITE);
        mNowBarNotificationIconColor = Xprefs.getInt(NOW_BAR_NOTIFICATION_ICON_COLOR, Color.WHITE);


        if (Key.length > 0) {
            if (Key[0].equals(NOW_BAR_ENABLED) ||
                    Key[0].equals(LOCKSCREEN_REMOVE_LEFT_AFFORDANCE) ||
                    Key[0].equals(LOCKSCREEN_REMOVE_RIGHT_AFFORDANCE) ||
                    Key[0].equals(NOW_BAR_BOTTOM_MARGIN) ||
                    Key[0].equals(NOW_BAR_SIDE_MARGIN) ||
                    Key[0].equals(NOW_BAR_WEATHER) ||
                    Key[0].equals(NOW_BAR_NOTIFICATIONS)) {
                updateNowBar();
            }
            if (Key[0].equals(NOW_BAR_GLASS) || Key[0].equals(NOW_BAR_GLASS_TINT) || Key[0].equals(NOW_BAR_GLASS_RIM)) {
                updateGlass();
            }
            for (String k : NOW_BAR_MUSIC_PREFS) {
                if (Key[0].equals(k)) {
                    updateMusic();
                    break;
                }
            }
            for (String k : NOW_BAR_BATTERY_PREFS) {
                if (Key[0].equals(k)) {
                    updateBattery();
                    break;
                }
            }
            if (Key[0].equals(NOW_BAR_WEATHER_BACKGROUND_COLOR) ||
                    Key[0].equals(NOW_BAR_WEATHER_TEXT_COLOR) ||
                    Key[0].equals(NOW_BAR_WEATHER_CUSTOM_COLORS)) {
                updateWeather();
            }
            for (String k : NOW_BAR_NOTIFICATIONS_PREFS) {
                if (Key[0].equals(k)) {
                    updateNotification();
                    break;
                }
            }
        }
    }

    @Override
    public void onPackageLoaded(XposedModuleInterface.PackageReadyParam PRParam) throws Throwable {

        Class<?> NotificationPanelViewController = findClassInArray(PRParam,
                "com.android.systemui.shade.NotificationPanelViewController", /* OOS15-14 */
                "com.android.systemui.statusbar.phone.NotificationPanelViewController" /* OOS13 */);
        ReflectedClass.of(NotificationPanelViewController)
                .after("onFinishInflate")
                .run(param -> {
                    Logger.log("LockscreenNowBar NotificationPanelViewController onFinishInflate");
                    mNotificationPanelView = (ViewGroup) getObjectField(param.thisObject, "mView");
                    if (mNowBarEnabled) placeNowBar();
                });

        ReflectedClass KeyguardStatusViewController = ReflectedClass.ofIfPossible("com.android.keyguard.KeyguardStatusViewController");
        KeyguardStatusViewController
                .after("setAlpha")
                .run(param -> {
                    mNowBarLayout.setAlpha((float) param.args[0]);
                });

        ReflectedClass QSImpl = ReflectedClass.of(
                "com.android.systemui.qs.QSImpl", //OOS15
                "com.android.systemui.qs.QSFragment" //OOS14
        );
        QSImpl
                .after("setQsExpansion")
                .run(param -> {
                    boolean isFullyCollapsed = (boolean) callMethod(param.thisObject, "isFullyCollapsed");
                    if (NowBarController.hasInstance()) {
                        NowBarController.getInstance().setFullyCollapsed(isFullyCollapsed);
                    }
                });

        // Or handlePrimaryBouncerChanged(int, int)
        ControllersProvider.registerKeyguardShowingCallback(mKeyguardShowing -> {
            if (NowBarController.hasInstance()) {
                NowBarController.getInstance().setKeyguardShowing(mKeyguardShowing);
            }
        });

        ReflectedClass KeyguardGlideTipView = ReflectedClass.ofIfPossible("com.oplusos.systemui.keyguard.view.KeyguardGlideTipView", PRParam.getClassLoader());
        if (KeyguardGlideTipView.getClazz() != null) {
            KeyguardGlideTipView
                    .after("onFinishInflate")
                    .run(param -> mKeyguardTipView = (View) param.thisObject);
            KeyguardGlideTipView
                    .before("getIfNeedHide")
                    .run(param -> {
                        if (mNowBarEnabled && mExpanded) {
                            param.setResult(true);
                        }
                    });
            KeyguardGlideTipView
                    .before("getBlendAlpha")
                    .run(param -> {
                        if (mNowBarEnabled) {
                            param.setResult(0f);
                        }
                    });
        }

        ReflectedClass NsslSlideHotArea = ReflectedClass.ofIfPossible("com.oplus.systemui.util.LockscreenNotificationNsslSlideHotArea", PRParam.getClassLoader());
        if (NsslSlideHotArea.getClazz() != null) {
            NsslSlideHotArea
                    .before("isInSlideDownHotArea")
                    .run(param -> {
                        if (mNowBarEnabled) param.setResult(false);
                    });
        }

        ControllersProvider.registerDozingCallback(mDozingChanged);

    }

    private final NowBarMusic.MusicExpansionListener musicExpansionListener = expanded -> {
        mExpanded = expanded;
        updateTipView();
        Intent intent = new Intent(ACTIONS_NOW_BAR_EXPANDED_CHANGED);
        intent.addFlags(Intent.FLAG_RECEIVER_FOREGROUND);
        intent.putExtra("isExpanded", expanded);
        mContext.sendBroadcast(intent);
    };

    private void updateTipView() {
        try {
            if (mExpanded) mKeyguardTipView.setVisibility(View.GONE);
        } catch (Throwable ignored) {
        }
    }

    private void placeNowBar() {
        if (mNotificationPanelView == null) return;
        mNowBarPlaced = true;
        NowBarHolder mNowBarHolder = NowBarHolder.getInstance(mContext, musicExpansionListener);
        try {
            ((ViewGroup) mNowBarHolder.getParent()).removeView(mNowBarHolder);
        } catch (Throwable ignored) {
        }
        mNowBarLayout.setLayoutParams(new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT));
        mNowBarLayout.addView(mNowBarHolder);
        mNotificationPanelView.addView(mNowBarLayout, mNotificationPanelView.getChildCount() - 1);
        updateNowBar();
        updateMusic();
        updateBattery();
        updateWeather();
        updateNotification();
        updateGlass();
    }

    private void updateGlass() {
        NowBarController mNowBarController = NowBarController.getInstance();
        if (mNowBarController == null) return;
        mNowBarController.updateGlass(mNowBarGlass, mNowBarGlassTint, mNowBarGlassRim);
    }

    private void updateNowBar() {
        if (BuildConfig.DEBUG) {
            Logger.log("LockscreenNowBar, updateNowBar" + "\n" +
                    "mNowBarEnabled: " + mNowBarEnabled + "\n" +
                    "mHideLeftAfforfance: " + mHideLeftAfforfance + "\n" +
                    "mHideRightAffordance: " + mHideRightAffordance + "\n" +
                    "mNowBarBottomMargin: " + mNowBarBottomMargin + "\n" +
                    "mNowBarWeather: " + mNowBarWeather);
        }
        if (mNowBarEnabled && !mNowBarPlaced) {
            placeNowBar();
            return;
        }
        NowBarController mNowBarController = NowBarController.getInstance();
        if (mNowBarController == null) return;
        mNowBarController.setNowBarEnabled(mNowBarEnabled);
        if (NowBarMusic.hasInstance()) NowBarMusic.getInstance().setMediaListening(mNowBarEnabled);
        mNowBarController.setNowBarWeatherEnabled(mNowBarWeather);
        mNowBarController.setNowBarNotificationEnabled(mNowBarNotification);
        updateBarMargins();
    }

    private void updateBarMargins() {
        boolean isLeftHidden = isLeftAffordanceHidden(mContext, mHideLeftAfforfance) || mHideLeftAfforfance;
        int margin = isLeftHidden && mHideRightAffordance ? dp2px(mContext, 12) : mAffordanceWidth;
        margin = Math.max(0, margin + dp2px(mContext, mNowBarSideMargin));
        NowBarController mNowBarController = NowBarController.getInstance();
        mNowBarController.updateMargins(margin, margin, dp2px(mContext, mNowBarBottomMargin));
    }

    private void updateMusic() {
        NowBarController mNowBarController = NowBarController.getInstance();
        if (mNowBarController == null) return;
        mNowBarController.updateMusic(mShowExtendedPlayer, mBackgroundMode, mExtendedPlayerMode, mExtendedPlayerShowClock,
                mExtendedPlayerClockPosition, mExtendedPlayerClockDateFormat, mExtendedPlayerClockTextScaling, mExtendedPlayerClockCustomFont, mExtendedPlayerClockTopMargin);
    }

    private void updateBattery() {
        NowBarController mNowBarController = NowBarController.getInstance();
        if (mNowBarController == null) return;
        mNowBarController.updateBattery(
                mNowBarCustomChargingIcon ? mNowBarBatteryChargingIconStyle : -1,
                mNowBarBatteryCustomColors, mNowBarBatteryColor1, mNowBarBatteryColor2, mNowBarBatteryColor3, mNowBarBatteryColor4,
                mNowBarBatteryIndicateFastCharging, mNowBarBatteryFastChargingColor, mNowBarBatteryIndicatePowerSave, mNowBarBatteryPowerSaveColor,
                mNowBarBatteryTextColor, mNowBarBatteryShowVoltage, mNowBarBatteryShowTimeRemaining
        );
    }

    private void updateWeather() {
        NowBarController mNowBarController = NowBarController.getInstance();
        if (mNowBarController == null) return;
        mNowBarController.updateWeather(
                mNowBarWeatherCustomColors, mNowBarWeatherTextColor, mNowBarWeatherBackgroundColor
        );
    }

    private void updateNotification() {
        NowBarController mNowBarController = NowBarController.getInstance();
        if (mNowBarController == null) return;
        mNowBarController.updateNotification(mNowBarNotificationIgnoreSecurity,
                mNowBarNotificationCustomColors, mNowBarNotificationUseAppIcon,
                mNowBarNotificationBgColor, mNowBarNotification1LineColor, mNowBarNotification2LineColor, mNowBarNotificationIconColor);
    }

    @Override
    public boolean listensTo(String packageName) {
        return packageName.equals(listenPackage);
    }
}
