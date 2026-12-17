package it.dhd.oxygencustomizer.utils;

import static it.dhd.oxygencustomizer.OxygenCustomizer.getAppContext;
import static it.dhd.oxygencustomizer.utils.AppUtils.doesClassExist;
import static it.dhd.oxygencustomizer.utils.AppUtils.getAppName;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_BACKGROUND;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_CENTERED;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_CUSTOM_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_CUSTOM_COLOR_CAT;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_CUSTOM_COLOR_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_CUSTOM_MARGINS;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_CUSTOM_MARGIN_LEFT;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_CUSTOM_MARGIN_TOP;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_HUMIDITY;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_IMAGE_SIZE;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_SHOW_CONDITION;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_SHOW_LOCATION;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_TEXT_SIZE;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_UI_PREFS;
import static it.dhd.oxygencustomizer.utils.Constants.LockscreenWeather.LOCKSCREEN_WEATHER_WIND;
import static it.dhd.oxygencustomizer.utils.Constants.Packages.SYSTEM_UI;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodClock.AOD_CLOCK_COLOR_CODE_ACCENT1;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodClock.AOD_CLOCK_COLOR_CODE_ACCENT2;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodClock.AOD_CLOCK_COLOR_CODE_ACCENT3;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodClock.AOD_CLOCK_COLOR_CODE_TEXT1;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodClock.AOD_CLOCK_COLOR_CODE_TEXT2;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodClock.AOD_CLOCK_CUSTOM_COLOR_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodClock.AOD_CLOCK_CUSTOM_DEVICE_VALUE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodClock.AOD_CLOCK_CUSTOM_IMAGE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodClock.AOD_CLOCK_CUSTOM_USER_VALUE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodClock.AOD_CLOCK_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodEdgeLight.EDGE_LIGHT_COLOR_MODE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodEdgeLight.EDGE_LIGHT_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodEdgeLight.EDGE_LIGHT_RETICK;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodEdgeLight.EDGE_LIGHT_RETICK_DURATION;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodEdgeLight.EDGE_LIGHT_WIDTH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_CENTERED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_COLOR_CAT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_CUSTOM_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_CUSTOM_COLOR_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_CUSTOM_MARGINS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_CUSTOM_MARGIN_LEFT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_CUSTOM_MARGIN_TOP;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_HUMIDITY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_IMAGE_SIZE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_SHOW_CONDITION;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_SHOW_LOCATION;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_TEXT_SIZE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_UI_PREFS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.AodWeather.AOD_WEATHER_WIND;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_CIRCLE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_DEFAULT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_DEFAULT_LANDSCAPE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_DEFAULT_RLANDSCAPE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_DOTTED_CIRCLE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_FILLED_CIRCLE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_LANDSCAPE_BATTERYI;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_LANDSCAPE_BATTERYJ;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_LANDSCAPE_BATTERYL;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_LANDSCAPE_BATTERYM;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_LANDSCAPE_IOS_16;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_LANDSCAPE_KIM;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_STYLE_LANDSCAPE_ONE_UI7;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_TEXT_ATTACH_TO_BB;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_TEXT_CHARGING_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_TEXT_FAST_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_TEXT_INDICATE_CHARGING;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_TEXT_INDICATE_FAST;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_TEXT_INDICATE_POWERSAVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.BATTERY_TEXT_POWERSAVE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.CUSTOMIZE_BATTERY_ICON;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.CUSTOM_BATTERY_ANIM_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.CUSTOM_BATTERY_BLEND_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.CUSTOM_BATTERY_CHARGING_ICON_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.CUSTOM_BATTERY_HIDE_PERCENTAGE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.STOCK_CUSTOMIZE_PERCENTAGE_SIZE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.BatteryPrefs.STOCK_PERCENTAGE_SIZE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_CAMERA_DOUBLE_PRESS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_CAMERA_DOUBLE_PRESS_SOFF;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_CAMERA_SINGLE_PRESS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_CAMERA_SINGLE_PRESS_SOFF;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_PLUSKEY_DOUBLE_PRESS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_PLUSKEY_DOUBLE_PRESS_SOFF;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_PLUSKEY_LONG_PRESS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_PLUSKEY_LONG_PRESS_SOFF;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_PLUSKEY_SINGLE_PRESS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_PLUSKEY_SINGLE_PRESS_SOFF;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_PLUSKEY_TIMEOUT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_PLUSKEY_TRIPLE_PRESS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_PLUSKEY_TRIPLE_PRESS_SOFF;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_VOLUME_MUSIC;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_VOLUME_MUSIC_SON;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_VOLUME_TORCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_VOLUME_TORCH_PROXIMITY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_VOLUME_TORCH_TIMEOUT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Buttons.BUTTONS_VOLUME_TORCH_TIMEOUT_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.DepthWallpaper.DEPTH_WALLPAPER_AI_STATUS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.DepthWallpaper.DEPTH_WALLPAPER_AOD;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.DepthWallpaper.DEPTH_WALLPAPER_AOD_OPACITY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.DepthWallpaper.DEPTH_WALLPAPER_BACKGROUND;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.DepthWallpaper.DEPTH_WALLPAPER_CATEGORY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.DepthWallpaper.DEPTH_WALLPAPER_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.DepthWallpaper.DEPTH_WALLPAPER_MODE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.DepthWallpaper.DEPTH_WALLPAPER_OPACITY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.DepthWallpaper.DEPTH_WALLPAPER_SUBJECT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.GesturesPrefs.GESTURE_HOLD_BACK_LEFT_APP;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.GesturesPrefs.GESTURE_HOLD_BACK_RIGHT_APP;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.GesturesPrefs.GESTURE_OVERRIDE_HOLDBACK;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.GesturesPrefs.GESTURE_OVERRIDE_HOLDBACK_LEFT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.GesturesPrefs.GESTURE_OVERRIDE_HOLDBACK_MODE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.GesturesPrefs.GESTURE_OVERRIDE_HOLDBACK_RIGHT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Lockscreen.LOCKSCREEN_FINGERPRINT_SCALING;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Lockscreen.LOCKSCREEN_FINGERPRINT_STYLE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Lockscreen.LOCKSCREEN_KEEP_SHUFFLING;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Lockscreen.LOCKSCREEN_SHUFFLE_PIN;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Lockscreen.LOCKSCREEN_THIRD_PARTY_WIDGETS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenClock.LOCKSCREEN_CLOCK_BOTTOM_MARGIN_AOD;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenClock.LOCKSCREEN_CLOCK_CUSTOM_DEVICE_VALUE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenClock.LOCKSCREEN_CLOCK_CUSTOM_USER_IMAGE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenClock.LOCKSCREEN_CLOCK_CUSTOM_USER_VALUE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenClock.LOCKSCREEN_CLOCK_DATE_FORMAT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenClock.LOCKSCREEN_CLOCK_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenClock.LOCKSCREEN_DESIGNER_MODE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenClock.LOCKSCREEN_KEEP_LARGE_CLOCK;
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
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_GLASS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_GLASS_RIM;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_GLASS_TINT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_EXDENDED_MODE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_EXTENDED_BACKGROUND;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_EXTENDED_CLOCK;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_MUSIC_EXTENDED_PLAYER;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_1LINE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_2LINE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_BG_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_CUSTOM_COLORS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_NOTIFICATION_ICON_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_WEATHER_BACKGROUND_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_WEATHER_CUSTOM_COLORS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenNowBar.NOW_BAR_WEATHER_TEXT_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_CARD_BG_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_CARD_BUTTONS_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_CARD_SUMMARY_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_CARD_TITLE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_CLEAR_ALL_COUNT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_CLEAR_ALL_MODE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_ICON_BG_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_ICON_MARGIN;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_ICON_PADDING;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_ICON_SIZE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_ICON_STYLE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenPeekNotifications.LOCKSCREEN_PEEK_NOTIFICATIONS_STYLE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.EXTRA_WIDGET_1_KEY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.EXTRA_WIDGET_2_KEY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.EXTRA_WIDGET_3_KEY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.EXTRA_WIDGET_4_KEY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_BIG_ACTIVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_BIG_ICON_ACTIVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_BIG_ICON_INACTIVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_BIG_INACTIVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_CUSTOM_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_DEVICE_WIDGET;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_DEVICE_WIDGET_CIRCULAR_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_DEVICE_WIDGET_CUSTOM_COLOR_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_DEVICE_WIDGET_DEVICE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_DEVICE_WIDGET_LINEAR_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_DEVICE_WIDGET_LIQUID_GLASS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_DEVICE_WIDGET_STYLE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_DEVICE_WIDGET_TEXT_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_EXTRAS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_SMALL_ACTIVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_SMALL_ICON_ACTIVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_SMALL_ICON_INACTIVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_SMALL_INACTIVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.LOCKSCREEN_WIDGETS_WEATHER_SETTINGS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.MAIN_WIDGET_1_KEY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.LockscreenWidgets.MAIN_WIDGET_2_KEY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.PanoramaUnlock.PANORAMA_CATEGORY;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.PanoramaUnlock.PANORAMA_FLOATING_WINDOWS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.PanoramaUnlock.PANORAMA_MAX_WINDOWS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.PanoramaUnlock.PANORAMA_THREE_SPLIT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_COLOR_CODE_ACCENT1;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_COLOR_CODE_ACCENT2;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_COLOR_CODE_ACCENT3;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_COLOR_CODE_TEXT1;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_COLOR_CODE_TEXT2;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_CUSTOM_COLOR_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_CUSTOM_FORMAT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_CUSTOM_VALUE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_STOCK_HIDE_DATE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_STOCK_RED_MODE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderClock.QS_HEADER_CLOCK_STOCK_RED_MODE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderImage.QS_HEADER_IMAGE_ALPHA;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderImage.QS_HEADER_IMAGE_BOTTOM_FADE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderImage.QS_HEADER_IMAGE_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderImage.QS_HEADER_IMAGE_HEIGHT_PORTRAIT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderImage.QS_HEADER_IMAGE_LANDSCAPE_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderImage.QS_HEADER_IMAGE_PADDING_SIDE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderImage.QS_HEADER_IMAGE_PADDING_TOP;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderImage.QS_HEADER_IMAGE_TINT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderImage.QS_HEADER_IMAGE_URI;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsHeaderImage.QS_HEADER_IMAGE_ZOOM_TO_FIT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_BRIGHTNESS_DARK_ICON;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_BRIGHTNESS_SLIDER_CUSTOMIZE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_MEDIA_ART_BLUR_AMOUNT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_MEDIA_ART_FILTER;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_MEDIA_ART_TINT_AMOUNT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_MEDIA_ART_TINT_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_MEDIA_SHOW_ALBUM_ART;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_MEDIA_TILE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_MEDIA_TILE_CUSTOM_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_MEDIA_TILE_RADIUS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_MEDIA_TILE_RADIUS_TOTAL;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_SLIDERS_BLEND_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_SLIDERS_RADIUS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_SLIDERS_RADIUS_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_SLIDERS_REMOVE_BLUR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_STYLE_PACK;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ACTIVE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ACTIVE_COLOR_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ACTIVE_COLOR_HIGHLIGHT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ACTIVE_COLOR_HIGHLIGHT_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ACTIVE_COLOR_HIGHLIGHT_ICON;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ANIMATION_DURATION;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ANIMATION_INTERPOLATOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ANIMATION_STYLE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ANIMATION_TRANSFORMATIONS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ANIMATION_TRANSFORMATIONS_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_BORDER_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_CUSTOM_COLORS_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_CUSTOM_COLOR_ACTIVE_ACCENT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_DISABLED_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_DISABLED_COLOR_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_DISABLED_COLOR_HIGHLIGHT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_DISABLED_COLOR_HIGHLIGHT_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_DISABLED_COLOR_HIGHLIGHT_ICON;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_HIDE_LABELS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH_ICON;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_HIGHLIGHT_CUSTOM_ICON_BG_CAT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_HIGHTLIGHT_RADIUS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_HIGHTLIGHT_RADIUS_BOTTOM_LEFT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_HIGHTLIGHT_RADIUS_BOTTOM_RIGHT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_HIGHTLIGHT_RADIUS_TOP_LEFT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_HIGHTLIGHT_RADIUS_TOP_RIGHT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_HIGHTLIGHT_RADIUS_TOTAL;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ICON_CUSTOM_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ICON_CUSTOM_COLOR_ACTIVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ICON_CUSTOM_COLOR_ACTIVE_ACCENT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ICON_CUSTOM_COLOR_DISABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_ICON_CUSTOM_COLOR_INACTIVE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_INACTIVE_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_INACTIVE_COLOR_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_INACTIVE_COLOR_HIGHLIGHT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_INACTIVE_COLOR_HIGHLIGHT_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_INACTIVE_COLOR_HIGHLIGHT_ICON;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_LABELS_CUSTOM_COLOR_ENABLED;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_RADIUS;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_RADIUS_BOTTOM_LEFT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_RADIUS_BOTTOM_RIGHT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_RADIUS_TOP_LEFT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_RADIUS_TOP_RIGHT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QsTilesCustomization.QS_TILE_RADIUS_TOTAL;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QuickSettings.BLUR_RADIUS_VALUE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QuickSettings.QSPANEL_BLUR_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QuickSettings.QSPANEL_MAX_BLUR_AMOUNT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QuickSettings.QS_TRANSPARENCY_SWITCH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.QuickSettings.QS_TRANSPARENCY_VAL;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.SeparateQsPrefs.SEPARATE_HIDE_MENU;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.SeparateQsPrefs.SEPARATE_QS_CUSTOM_WIDTH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.SeparateQsPrefs.SEPARATE_QS_WIDTH;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Statusbar.STATUSBAR_LOGO_APPLY_TINT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.Statusbar.STATUSBAR_LOGO_STYLE;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.StatusbarNotificationPrefs.CLEAR_BUTTON_BG_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.StatusbarNotificationPrefs.CLEAR_BUTTON_BG_LINK_ACCENT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.StatusbarNotificationPrefs.CLEAR_BUTTON_ICON_COLOR;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.StatusbarNotificationPrefs.CLEAR_BUTTON_ICON_LINK_ACCENT;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.StatusbarNotificationPrefs.CUSTOMIZE_CLEAR_BUTTON;
import static it.dhd.oxygencustomizer.utils.Constants.Preferences.StatusbarNotificationPrefs.NOTIFICATIONS_SHOW_BUTTONS;
import static it.dhd.oxygencustomizer.utils.Constants.Weather.WEATHER_OWM_KEY;
import static it.dhd.oxygencustomizer.utils.Constants.Weather.WEATHER_PROVIDER;
import static it.dhd.oxygencustomizer.utils.Constants.Weather.WEATHER_YANDEX_KEY;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;

import com.topjohnwu.superuser.Shell;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import it.dhd.oneplusui.preference.OplusSliderPreference;
import it.dhd.oneplusui.preference.OplusSwitchPreference;
import it.dhd.oxygencustomizer.BuildConfig;
import it.dhd.oxygencustomizer.R;
import it.dhd.oxygencustomizer.xposed.utils.ExtendedSharedPreferences;
import it.dhd.oxygencustomizer.xposed.views.edgelight.EdgeLightView;

public class PreferenceHelper {
    public static boolean showOverlays, showFonts;

    public final ExtendedSharedPreferences mPreferences;
    public final String mOsVersion, mOplusVersion;
    public static PreferenceHelper instance;

    private final List<Integer> LsClockDateFormat = new ArrayList<>() {{
        addAll(Arrays.asList(1, 2, 3, 4, 6, 7, 8, 9, 10, 11, 12, 13, 15, 16, 17, 18, 19, 20, 21, 24, 25, 26, 28));
    }};

    private final List<Integer> QsClockDateFormat = new ArrayList<>() {{
        addAll(Arrays.asList(1, 2, 3, 4, 7));
    }};

    private final List<Integer> LsClockUserImageVisible = new ArrayList<>() {{
        addAll(Arrays.asList(7, 29, 30, 32, 35, 36, 37, 42, 56, 57, 58, 59));
    }};

    private final List<Integer> LsClockCustomImageVisible = new ArrayList<>() {{
        addAll(Arrays.asList(25, 30, 39, 40, 53, 58, 59));
    }};

    private final List<Integer> LsClockUserVisible = new ArrayList<>() {{
        addAll(Arrays.asList(7, 32, 35, 36, 42, 48, 50, 53, 58, 59));
    }};

    private final List<Integer> LsClockDeviceVisible = new ArrayList<>() {{
        addAll(Arrays.asList(19, 32, 47));
    }};

    public static void init(ExtendedSharedPreferences prefs) {
        new PreferenceHelper(prefs);
    }

    private PreferenceHelper(ExtendedSharedPreferences prefs) {
        mPreferences = prefs;
        mOsVersion = Shell.cmd("getprop ro.build.display.id").exec().getOut().get(0);
        mOplusVersion = Shell.cmd("getprop ro.build.version.oplusrom.display").exec().getOut().get(0);
        instance = this;
    }

    public static SharedPreferences getModulePrefs() {
        if (instance != null) return instance.mPreferences;
        return null;
    }

    public static String getOsVersion() {
        if (instance != null) return instance.mOsVersion;
        return "";
    }

    public static String getOplusRom() {
        if (instance != null) return instance.mOplusVersion;
        return "";
    }

    private static int parseVersionPart(String[] parts, int index) {
        if (parts.length <= index || parts[index].isEmpty()) return 0;
        try {
            return Integer.parseInt(parts[index]);
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }

    public static boolean is16010() {
        return getOsVersion().contains("16.0.10") || getOplusRom().contains("16.0.10");
    }

    public static int getOOSVersion() {
        if (instance == null) return -1;
        String[] split = instance.mOsVersion.split("\\.");
        String version = split[split.length - 1].substring(0, split[split.length - 1].indexOf("("));
        try {
            return Integer.parseInt(version);
        } catch (NumberFormatException e) {
            Log.getStackTraceString(e);
            return -1;
        }
    }

    public static boolean isVisible(String key) {
        if (instance == null) return true;

        switch (key) {
            case LOCKSCREEN_DESIGNER_MODE, LOCKSCREEN_KEEP_LARGE_CLOCK, "qs_style_packs",
                 "tile_border_17" -> {
                return Build.VERSION.SDK_INT >= 37;
            }
            case LOCKSCREEN_WEATHER_SWITCH,
                 LOCKSCREEN_WIDGETS_ENABLED,
                 LOCKSCREEN_WIDGETS_DEVICE_WIDGET,
                 "widget_scale",
                 "lockscreen_widgets_top_margin" -> {
                return !designerMode();
            }

            // Status Bar Prefs
            // Battery Bar
            case "batteryFastChargingColor",
                 "batteryChargingColor",
                 "batteryWarningColor",
                 "batteryCriticalColor",
                 "batteryPowerSaveColor" -> {

                boolean critZero = false, warnZero = false;
                List<Float> BBarLevels = instance.mPreferences.getSliderValues("batteryWarningRange", 0);

                if (!BBarLevels.isEmpty()) {
                    critZero = BBarLevels.get(0) == 0;
                    warnZero = BBarLevels.get(1) == 0;
                }
                boolean bBarEnabled = instance.mPreferences.getBoolean("BBarEnabled", false);
                boolean transitColors = instance.mPreferences.getBoolean("BBarTransitColors", false);

                return switch (key) {
                    case "batteryFastChargingColor" ->
                            instance.mPreferences.getBoolean("indicateFastCharging", false) && bBarEnabled;
                    case "batteryChargingColor" ->
                            instance.mPreferences.getBoolean("indicateCharging", false) && bBarEnabled;
                    case "batteryPowerSaveColor" ->
                            instance.mPreferences.getBoolean("indicatePowerSave", false) && bBarEnabled;
                    case "batteryWarningColor" -> !warnZero && bBarEnabled;
                    default ->  //batteryCriticalColor
                            (!critZero || transitColors) && bBarEnabled && !warnZero;
                };
            }
            case "BBarTransitColors",
                 "BBarColorful",
                 "BBOnlyWhileCharging",
                 "BBOnBottom",
                 "BBOpacity",
                 "BBarHeight",
                 "BBSetCentered",
                 "BBAnimateCharging",
                 "indicateCharging",
                 "indicateFastCharging",
                 "indicatePowerSave",
                 "batteryWarningRange" -> {
                return instance.mPreferences.getBoolean("BBarEnabled", false);
            }
            // Launcher Prefs
            case "folder_max_rows", "folder_max_columns", "rearrange_preview" -> {
                return instance.mPreferences.getBoolean("rearrange_folder", false);
            }
            case "drawer_columns_new" -> {
                return instance.mPreferences.getBoolean("rearrange_drawer", false);
            }
            case "launcher_columns", "launcher_rows" -> {
                return instance.mPreferences.getBoolean("rearrange_home", false);
            }
            case "replace_lock", "lockscreen_keep_seen_notifications" -> {
                return Build.VERSION.SDK_INT >= 36;
            }
            case "disable_previous_recents",
                 "dock_background_jump" -> {
                return Build.VERSION.SDK_INT >= 35;
            }

            // Statusbar Prefs
            case "statusbarPaddings", "statusbar_top_padding" -> {
                return instance.mPreferences.getBoolean("statusbar_padding_enabled", false);
            }
            case "status_bar_clock_color" -> {
                return instance.mPreferences.getBoolean("status_bar_custom_clock_color", false);
            }
            // Notification
            case "notification_per_app" -> {
                return instance.mPreferences.getString("notificationDefaultExpansion", "0").equals("3");
            }
            case "statusbar_notification_app_icon_scale" -> {
                return instance.mPreferences.getBoolean("statusbar_notification_app_icon", false);
            }
            case NOTIFICATIONS_SHOW_BUTTONS -> {
                return Build.VERSION.SDK_INT >= 35;
            }
            case "notification_pull_to_expand" -> {
                String rom = getOplusRom();
                if (rom == null || rom.isEmpty()) return false;

                String[] version = rom.replaceAll("[^0-9.]", "").split("\\.");
                int major = parseVersionPart(version, 0);
                int minor = parseVersionPart(version, 1);
                int patch = parseVersionPart(version, 2);
                boolean isVersionValid = (major > 16) ||
                        (major == 16 && minor > 0) ||
                        (major == 16 && minor == 0 && patch >= 7);
                return Build.VERSION.SDK_INT >= 36 && isVersionValid;
            }
            // Statusbar Logo
            case STATUSBAR_LOGO_APPLY_TINT -> {
                return instance.mPreferences.getString(STATUSBAR_LOGO_STYLE, "0").equals("-1");
            }

            // Clock & date
            case "status_bar_clock_auto_hide_hduration", "status_bar_clock_auto_hide_sduration" -> {
                return instance.mPreferences.getBoolean("status_bar_clock_auto_hide", false);
            }
            case "status_bar_clock_date_position", "status_bar_clock_date_style",
                 "status_bar_clock_date_format" -> {
                return !instance.mPreferences.getString("status_bar_clock_date_display", "0").equals("0");
            }
            case "status_bar_clock_background_chip" -> {
                return instance.mPreferences.getBoolean("status_bar_clock_background_chip_switch", false);
            }
            case "status_bar_java_custom" -> {
                return !instance.mPreferences.getString("status_bar_clock_date_display", "0").equals("0") &&
                        instance.mPreferences.getString("status_bar_clock_date_format", "$GEEE").equals("custom");
            }

            // Notification
            case "notif_transparency_cat" -> {
                return Build.VERSION.SDK_INT < 35;
            }
            case "statusbar_notification_transparency_value" -> {
                return instance.mPreferences.getBoolean("statusbar_notification_transparency", false);
            }
            case CLEAR_BUTTON_BG_LINK_ACCENT,
                 CLEAR_BUTTON_ICON_LINK_ACCENT -> {
                return instance.mPreferences.getBoolean(CUSTOMIZE_CLEAR_BUTTON, false);
            }
            case CLEAR_BUTTON_BG_COLOR -> {
                return instance.mPreferences.getBoolean(CUSTOMIZE_CLEAR_BUTTON, false) &&
                        !instance.mPreferences.getBoolean(CLEAR_BUTTON_BG_LINK_ACCENT, false);
            }
            case CLEAR_BUTTON_ICON_COLOR -> {
                return instance.mPreferences.getBoolean(CUSTOMIZE_CLEAR_BUTTON, false) &&
                        !instance.mPreferences.getBoolean(CLEAR_BUTTON_ICON_LINK_ACCENT, false);
            }


            // Battery Icon
            case "battery_icon_style",
                 "category_battery_icon_settings",
                 "battery_hide_percentage",
                 "battery_inside_percentage",
                 "battery_hide_battery",
                 "battery_reverse_layout",
                 "battery_rotate_layout",
                 "category_battery_colors",
                 "battery_perimeter_alpha",
                 "battery_fill_alpha",
                 "battery_rainbow_color",
                 "battery_blend_color",
                 "battery_fill_color",
                 "battery_fill_gradient_color",
                 "battery_charging_fill_color",
                 "battery_fast_charging_fill_color",
                 "battery_powersave_fill_color",
                 "battery_powersave_icon_color",
                 "category_battery_margins",
                 "category_battery_charging_icon",
                 "battery_text",
                 CUSTOM_BATTERY_ANIM_ENABLED -> {
                return isVisibleBattery(key);
            }
            case BATTERY_TEXT_CHARGING_COLOR -> {
                return instance.mPreferences.getBoolean(BATTERY_TEXT_INDICATE_CHARGING, false);
            }
            case BATTERY_TEXT_FAST_COLOR -> {
                return instance.mPreferences.getBoolean(BATTERY_TEXT_INDICATE_FAST, false);
            }
            case BATTERY_TEXT_POWERSAVE_COLOR -> {
                return instance.mPreferences.getBoolean(BATTERY_TEXT_INDICATE_POWERSAVE, false);
            }
            case STOCK_PERCENTAGE_SIZE -> {
                return instance.mPreferences.getBoolean(STOCK_CUSTOMIZE_PERCENTAGE_SIZE, false);
            }

            // QuickSettings Prefs
            case "quick_pulldown_side", "quick_pulldown_length" -> {
                return instance.mPreferences.getBoolean("quick_pulldown", false);
            }
            case QS_TRANSPARENCY_SWITCH,
                 QSPANEL_BLUR_SWITCH -> {
                return Build.VERSION.SDK_INT < 35;
            }
            case QS_TRANSPARENCY_VAL -> {
                return instance.mPreferences.getBoolean(QS_TRANSPARENCY_SWITCH, false) && Build.VERSION.SDK_INT < 35;
            }
            case BLUR_RADIUS_VALUE -> {
                return instance.mPreferences.getBoolean(QSPANEL_BLUR_SWITCH, false) && Build.VERSION.SDK_INT < 35;
            }
            case QSPANEL_MAX_BLUR_AMOUNT -> {
                return Build.VERSION.SDK_INT >= 35;
            }

            // Separate Qs
            case "qs_separate_layout_category" -> {
                return Build.VERSION.SDK_INT == 35;
            }
            case SEPARATE_QS_WIDTH -> {
                return instance.mPreferences.getBoolean(SEPARATE_QS_CUSTOM_WIDTH, false);
            }

            // Qs Tiles
            case "quick_settings_quick_tiles",
                 "qs_tile_potrait",
                 "qs_tile_landscape" -> {
                return instance.mPreferences.getBoolean("quick_settings_tiles_customize", false);
            }

            // Qs Appearance
            // Tile colors
            // Common
            case QS_TILE_DISABLED_COLOR_ENABLED,
                 QS_TILE_ACTIVE_COLOR_HIGHLIGHT_ENABLED,
                 QS_TILE_INACTIVE_COLOR_HIGHLIGHT_ENABLED,
                 QS_TILE_DISABLED_COLOR_HIGHLIGHT_ENABLED -> {
                return Build.VERSION.SDK_INT < 35;
            }
            // Highlight
            case QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH -> {
                return Build.VERSION.SDK_INT >= 35;
            }
            case QS_TILE_ACTIVE_COLOR_HIGHLIGHT -> {
                return instance.mPreferences.getBoolean(QS_TILE_ACTIVE_COLOR_HIGHLIGHT_ENABLED, false) ||
                        instance.mPreferences.getBoolean(QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH, false);
            }
            case QS_TILE_INACTIVE_COLOR_HIGHLIGHT -> {
                return instance.mPreferences.getBoolean(QS_TILE_INACTIVE_COLOR_HIGHLIGHT_ENABLED, false) ||
                        instance.mPreferences.getBoolean(QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH, false);
            }
            case QS_TILE_DISABLED_COLOR_HIGHLIGHT -> {
                return instance.mPreferences.getBoolean(QS_TILE_DISABLED_COLOR_HIGHLIGHT_ENABLED, false) ||
                        instance.mPreferences.getBoolean(QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH, false);
            }
            // Icon BG
            case QS_TILE_HIGHLIGHT_CUSTOM_ICON_BG_CAT -> {
                return Build.VERSION.SDK_INT >= 35;
            }
            case QS_TILE_ACTIVE_COLOR_HIGHLIGHT_ICON,
                 QS_TILE_INACTIVE_COLOR_HIGHLIGHT_ICON,
                 QS_TILE_DISABLED_COLOR_HIGHLIGHT_ICON -> {
                return Build.VERSION.SDK_INT >= 35 &&
                        instance.mPreferences.getBoolean(QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH_ICON, false);
            }
            // Icon color
            case QS_TILE_ICON_CUSTOM_COLOR -> {
                return Build.VERSION.SDK_INT >= 35;
            }
            case QS_TILE_ACTIVE_COLOR_ENABLED,
                 QS_TILE_INACTIVE_COLOR_ENABLED -> {
                return is16010() || Build.VERSION.SDK_INT >= 37 ?
                        instance.mPreferences.getBoolean(QS_TILE_CUSTOM_COLORS_SWITCH, false) :
                        Build.VERSION.SDK_INT < 35;
            }
            case QS_TILE_ICON_CUSTOM_COLOR_ACTIVE_ACCENT -> {
                return is16010() || Build.VERSION.SDK_INT >= 37 ?
                        instance.mPreferences.getBoolean(QS_TILE_ICON_CUSTOM_COLOR, false) :
                        isVisible(QS_TILE_ICON_CUSTOM_COLOR) &&
                                instance.mPreferences.getBoolean(QS_TILE_ICON_CUSTOM_COLOR, false);
            }
            case QS_TILE_ICON_CUSTOM_COLOR_ACTIVE,
                 QS_TILE_ICON_CUSTOM_COLOR_INACTIVE,
                 QS_TILE_ICON_CUSTOM_COLOR_DISABLED -> {
                return isVisible(QS_TILE_ICON_CUSTOM_COLOR) &&
                        instance.mPreferences.getBoolean(QS_TILE_ICON_CUSTOM_COLOR, false);
            }
            case "tile_colors_16" -> {
                return is16010() || Build.VERSION.SDK_INT >= 37;
            }
            // Base
            case QS_TILE_CUSTOM_COLORS_SWITCH -> {
                return Build.VERSION.SDK_INT >= 35;
            }
            case QS_TILE_CUSTOM_COLOR_ACTIVE_ACCENT -> {
                return (is16010() || Build.VERSION.SDK_INT >= 37) &&
                        instance.mPreferences.getBoolean(QS_TILE_CUSTOM_COLORS_SWITCH, false) &&
                        instance.mPreferences.getBoolean(QS_TILE_ACTIVE_COLOR_ENABLED, false);
            }
            case QS_TILE_ACTIVE_COLOR -> {
                return is16010() || Build.VERSION.SDK_INT >= 37 ?
                        instance.mPreferences.getBoolean(QS_TILE_CUSTOM_COLORS_SWITCH, false) &&
                                instance.mPreferences.getBoolean(QS_TILE_ACTIVE_COLOR_ENABLED, false) &&
                                !instance.mPreferences.getBoolean(QS_TILE_CUSTOM_COLOR_ACTIVE_ACCENT, false) :
                        Build.VERSION.SDK_INT >= 35 ?
                                instance.mPreferences.getBoolean(QS_TILE_CUSTOM_COLORS_SWITCH, false) :
                                instance.mPreferences.getBoolean(QS_TILE_ACTIVE_COLOR_ENABLED, false);
            }
            case QS_TILE_INACTIVE_COLOR -> {
                return is16010() || Build.VERSION.SDK_INT >= 37 ?
                        instance.mPreferences.getBoolean(QS_TILE_CUSTOM_COLORS_SWITCH, false) && instance.mPreferences.getBoolean(QS_TILE_INACTIVE_COLOR_ENABLED, false) :
                        Build.VERSION.SDK_INT >= 35 ?
                                instance.mPreferences.getBoolean(QS_TILE_CUSTOM_COLORS_SWITCH, false) :
                                instance.mPreferences.getBoolean(QS_TILE_INACTIVE_COLOR_ENABLED, false);
            }
            case QS_TILE_DISABLED_COLOR -> {
                return Build.VERSION.SDK_INT >= 35 ?
                        instance.mPreferences.getBoolean(QS_TILE_CUSTOM_COLORS_SWITCH, false) :
                        instance.mPreferences.getBoolean(QS_TILE_DISABLED_COLOR_ENABLED, false);
            }
            // Media
            case QS_MEDIA_TILE_COLOR -> {
                return instance.mPreferences.getBoolean(QS_MEDIA_TILE_CUSTOM_COLOR, false);
            }
            // Sliders
            case "brightness_slider_progress_color_mode" -> {
                return instance.mPreferences.getBoolean("customize_brightness_slider", false);
            }
            case "brightness_slider_color" -> {
                return instance.mPreferences.getBoolean("customize_brightness_slider", false) &&
                        instance.mPreferences.getString("brightness_slider_progress_color_mode", "0").equals("2");
            }
            case "brightness_slider_background_color" -> {
                return instance.mPreferences.getBoolean("brightness_slider_background_color_enabled", false);
            }
            case QS_SLIDERS_REMOVE_BLUR,
                 QS_SLIDERS_BLEND_COLOR,
                 QS_BRIGHTNESS_DARK_ICON,
                 QS_SLIDERS_RADIUS_SWITCH -> {
                return Build.VERSION.SDK_INT >= 35;
            }
            case QS_SLIDERS_RADIUS -> {
                return Build.VERSION.SDK_INT >= 35 &&
                        instance.mPreferences.getBoolean(QS_SLIDERS_RADIUS_SWITCH, false);
            }
            case QS_TILE_ANIMATION_INTERPOLATOR,
                 QS_TILE_ANIMATION_DURATION -> {
                return !instance.mPreferences.getString(QS_TILE_ANIMATION_STYLE, "0").equals("0");
            }
            case QS_TILE_ANIMATION_TRANSFORMATIONS -> {
                return instance.mPreferences.getBoolean(QS_TILE_ANIMATION_TRANSFORMATIONS_SWITCH, false);
            }
            case "qs_tile_label" -> {
                return instance.mPreferences.getBoolean("qs_tile_label_enabled", false);
            }
            case QS_MEDIA_ART_FILTER -> {
                return instance.mPreferences.getBoolean(QS_MEDIA_SHOW_ALBUM_ART, false);
            }
            case QS_MEDIA_ART_BLUR_AMOUNT -> {
                return instance.mPreferences.getBoolean(QS_MEDIA_SHOW_ALBUM_ART, false) &&
                        (instance.mPreferences.getString(QS_MEDIA_ART_FILTER, "0").equals("3") ||
                                instance.mPreferences.getString(QS_MEDIA_ART_FILTER, "0").equals("4"));
            }
            case QS_MEDIA_ART_TINT_COLOR,
                 QS_MEDIA_ART_TINT_AMOUNT -> {
                return instance.mPreferences.getBoolean(QS_MEDIA_SHOW_ALBUM_ART, false) &&
                        (instance.mPreferences.getString(QS_MEDIA_ART_FILTER, "0").equals("5"));
            }

            // Tile Radius
            case QS_TILE_HIGHTLIGHT_RADIUS_TOP_LEFT,
                 QS_TILE_HIGHTLIGHT_RADIUS_TOP_RIGHT,
                 QS_TILE_HIGHTLIGHT_RADIUS_BOTTOM_LEFT,
                 QS_TILE_HIGHTLIGHT_RADIUS_BOTTOM_RIGHT -> {
                return instance.mPreferences.getBoolean(QS_TILE_HIGHTLIGHT_RADIUS, false) && Build.VERSION.SDK_INT < 35;
            }
            case QS_TILE_HIGHTLIGHT_RADIUS_TOTAL -> {
                return instance.mPreferences.getBoolean(QS_TILE_HIGHTLIGHT_RADIUS, false) && Build.VERSION.SDK_INT >= 35;
            }
            case QS_TILE_RADIUS_TOP_LEFT,
                 QS_TILE_RADIUS_TOP_RIGHT,
                 QS_TILE_RADIUS_BOTTOM_LEFT,
                 QS_TILE_RADIUS_BOTTOM_RIGHT -> {
                return instance.mPreferences.getBoolean(QS_TILE_RADIUS, false) && Build.VERSION.SDK_INT < 35;
            }
            case QS_TILE_RADIUS_TOTAL -> {
                return instance.mPreferences.getBoolean(QS_TILE_RADIUS, false) && Build.VERSION.SDK_INT >= 35;
            }
            case QS_MEDIA_TILE_RADIUS_TOTAL -> {
                return instance.mPreferences.getBoolean(QS_MEDIA_TILE_RADIUS, false);
            }

            // Separate QS
            case "qs_separate_jump" -> {
                return Build.VERSION.SDK_INT >= 35;
            }
            case SEPARATE_HIDE_MENU -> {
                return Build.VERSION.SDK_INT < 37;
            }

            // Gesture Prefs
            case "gesture_left_height_double" -> {
                return instance.mPreferences.getBoolean("gesture_left", false);
            }
            case "gesture_right_height_double" -> {
                return instance.mPreferences.getBoolean("gesture_right", false);
            }
            case GESTURE_OVERRIDE_HOLDBACK -> {
                return Build.VERSION.SDK_INT < 37;
            }
            case GESTURE_OVERRIDE_HOLDBACK_LEFT, GESTURE_OVERRIDE_HOLDBACK_MODE -> {
                return isVisible(GESTURE_OVERRIDE_HOLDBACK) &&
                        instance.mPreferences.getBoolean(GESTURE_OVERRIDE_HOLDBACK, false);
            }
            case GESTURE_OVERRIDE_HOLDBACK_RIGHT -> {
                String mode = instance.mPreferences.getString(GESTURE_OVERRIDE_HOLDBACK_MODE, "0");
                return isVisible(GESTURE_OVERRIDE_HOLDBACK) && mode.equals("1") && instance.mPreferences.getBoolean(GESTURE_OVERRIDE_HOLDBACK, false);
            }
            case GESTURE_HOLD_BACK_LEFT_APP -> {
                return isVisible(GESTURE_OVERRIDE_HOLDBACK) &&
                        instance.mPreferences.getString(GESTURE_OVERRIDE_HOLDBACK_LEFT, "0").equals("11");
            }

            case GESTURE_HOLD_BACK_RIGHT_APP -> {
                String action = instance.mPreferences.getString(GESTURE_OVERRIDE_HOLDBACK_RIGHT, "0");
                return isVisible(GESTURE_OVERRIDE_HOLDBACK) &&
                        action.equals("11") && isVisible(GESTURE_OVERRIDE_HOLDBACK_RIGHT);
            }

            case "leftSwipeUpPercentage" -> {
                return !instance.mPreferences.getString("leftSwipeUpAction", "-1").equals("-1");
            }
            case "navbar_long_press_launch" -> {
                return instance.mPreferences.getBoolean("navbar_long_press_custom", false);
            }
            case "rightSwipeUpPercentage" -> {
                return !instance.mPreferences.getString("rightSwipeUpAction", "-1").equals("-1");
            }

            case "swipeUpPercentage" -> {
                return !instance.mPreferences.getString("leftSwipeUpAction", "-1").equals("-1") ||
                        !instance.mPreferences.getString("rightSwipeUpAction", "-1").equals("-1") ||
                        !instance.mPreferences.getString("twoFingerSwipeUpAction", "-1").equals("-1");
            }

            // Header Image
            case QS_HEADER_IMAGE_TINT,
                 QS_HEADER_IMAGE_ALPHA,
                 QS_HEADER_IMAGE_BOTTOM_FADE,
                 QS_HEADER_IMAGE_HEIGHT_PORTRAIT,
                 QS_HEADER_IMAGE_LANDSCAPE_ENABLED,
                 QS_HEADER_IMAGE_PADDING_SIDE,
                 QS_HEADER_IMAGE_PADDING_TOP,
                 QS_HEADER_IMAGE_URI,
                 QS_HEADER_IMAGE_ZOOM_TO_FIT -> {
                return instance.mPreferences.getBoolean(QS_HEADER_IMAGE_ENABLED, false);
            }
            case "qs_header_image_tint_custom" -> {
                return isVisible(QS_HEADER_IMAGE_TINT) && instance.mPreferences.getString("qs_header_image_tint", "0").equals("4");
            }
            case "qs_header_image_tint_intensity" -> {
                return isVisible(QS_HEADER_IMAGE_TINT) && !instance.mPreferences.getString("qs_header_image_tint", "0").equals("0");
            }

            // Header Clock
            case "qs_header_stock_clock_prefs",
                 "qs_header_stock_clock_red_one_mode",
                 "qs_header_stock_clock_date_hide",
                 "qs_header_stock_clock_background_chip_switch",
                 "qs_header_stock_clock_hide_carrier_label" -> {
                return !instance.mPreferences.getBoolean("qs_header_clock_custom_enabled", false);
            }
            case "qs_header_clock_notice_oos15" -> {
                return Build.VERSION.SDK_INT >= 35 &
                        instance.mPreferences.getBoolean("qs_header_clock_custom_enabled", false);
            }
            case "qs_header_stock_clock_date_custom_color_switch" -> {
                return !instance.mPreferences.getBoolean("qs_header_stock_clock_date_hide", false) &&
                        !instance.mPreferences.getBoolean("qs_header_clock_custom_enabled", false);
            }
            case "qs_header_clock_custom",
                 "qs_header_clock_prefs", "qs_header_clock_custom_margins" -> {
                return instance.mPreferences.getBoolean("qs_header_clock_custom_enabled", false);
            }
            case QS_HEADER_CLOCK_STOCK_RED_MODE_COLOR -> {
                return instance.mPreferences.getString(QS_HEADER_CLOCK_STOCK_RED_MODE, "0").equals("3") &&
                        !instance.mPreferences.getBoolean("qs_header_clock_custom_enabled", false);
            }
            case "qs_header_stock_clock_custom_color" -> {
                return instance.mPreferences.getBoolean("qs_header_stock_clock_custom_color_switch", false) &&
                        !instance.mPreferences.getBoolean("qs_header_clock_custom_enabled", false);
            }
            case "qs_header_stock_clock_date_custom_color" -> {
                return instance.mPreferences.getBoolean("qs_header_stock_clock_date_custom_color_switch", false) &&
                        !instance.mPreferences.getBoolean("qs_header_stock_clock_date_hide", false) &&
                        !instance.mPreferences.getBoolean("qs_header_clock_custom_enabled", false);
            }
            case "qs_header_clock_font_custom" -> {
                return instance.mPreferences.getBoolean("qs_header_clock_custom_font", false);
            }
            case QS_HEADER_CLOCK_COLOR_CODE_ACCENT1,
                 QS_HEADER_CLOCK_COLOR_CODE_ACCENT2,
                 QS_HEADER_CLOCK_COLOR_CODE_ACCENT3,
                 QS_HEADER_CLOCK_COLOR_CODE_TEXT1,
                 QS_HEADER_CLOCK_COLOR_CODE_TEXT2 -> {
                return instance.mPreferences.getBoolean(QS_HEADER_CLOCK_CUSTOM_COLOR_SWITCH, false);
            }
            case QS_HEADER_CLOCK_CUSTOM_FORMAT -> {
                return instance.QsClockDateFormat.contains(instance.mPreferences.getInt(QS_HEADER_CLOCK_CUSTOM_VALUE, 0));
            }
            case "qs_header_clock_custom_user_image" -> {
                return instance.mPreferences.getInt(QS_HEADER_CLOCK_CUSTOM_VALUE, 0) == 6;
            }
            case "qs_header_clock_custom_user_image_picker" -> {
                return instance.mPreferences.getInt(QS_HEADER_CLOCK_CUSTOM_VALUE, 0) == 6 &&
                        instance.mPreferences.getBoolean("qs_header_clock_custom_user_image", false);
            }
            case "qs_header_stock_clock_background_chip" -> {
                return instance.mPreferences.getBoolean("qs_header_stock_clock_background_chip_switch", false) &&
                        !instance.mPreferences.getBoolean("qs_header_clock_custom_enabled", false);
            }
            case "qs_header_stock_date_background_chip_switch" -> {
                return !instance.mPreferences.getBoolean(QS_HEADER_CLOCK_STOCK_HIDE_DATE, false) &&
                        !instance.mPreferences.getBoolean("qs_header_clock_custom_enabled", false);
            }
            case "qs_header_stock_date_background_chip" -> {
                return !instance.mPreferences.getBoolean(QS_HEADER_CLOCK_STOCK_HIDE_DATE, false) &&
                        instance.mPreferences.getBoolean("qs_header_stock_date_background_chip_switch", false) &&
                        !instance.mPreferences.getBoolean("qs_header_clock_custom_enabled", false);
            }

            // Pulse Prefs
            case "pulse_color_user" -> {
                return instance.mPreferences.getString("pulse_color_mode", "2").equals("1");
            }

            // Lockscreen Prefs
            case "lockscreen_fp_icon_custom",
                 "lockscreen_fp_icon_picker",
                 LOCKSCREEN_FINGERPRINT_SCALING -> {
                return instance.mPreferences.getBoolean("lockscreen_fp_custom_icon", false);
            }

            case DEPTH_WALLPAPER_CATEGORY,
                 DEPTH_WALLPAPER_ENABLED -> {
                return Build.VERSION.SDK_INT >= 34;
            }
            case DEPTH_WALLPAPER_BACKGROUND,
                 DEPTH_WALLPAPER_SUBJECT -> {
                return instance.mPreferences.getString("DWMode", "0").equals("1");
            }
            case DEPTH_WALLPAPER_AOD_OPACITY -> {
                return instance.mPreferences.getBoolean(DEPTH_WALLPAPER_AOD_OPACITY, false);
            }

            case "lockscreen_album_art_category" -> {
                return Build.VERSION.SDK_INT >= 34;
            }
            case "lockscreen_album_art_filter" -> {
                return Build.VERSION.SDK_INT >= 34 && instance.mPreferences.getBoolean("lockscreen_album_art", false);
            }
            case "lockscreen_media_blur" -> {
                return Build.VERSION.SDK_INT >= 34 && instance.mPreferences.getBoolean("lockscreen_album_art", false) &&
                        (instance.mPreferences.getString("lockscreen_album_art_filter", "0").equals("3") ||
                                instance.mPreferences.getString("lockscreen_album_art_filter", "0").equals("4"));
            }
            case LOCKSCREEN_KEEP_SHUFFLING -> {
                return instance.mPreferences.getBoolean(LOCKSCREEN_SHUFFLE_PIN, false);
            }
            case LOCKSCREEN_THIRD_PARTY_WIDGETS -> {
                return Build.VERSION.SDK_INT >= 36;
            }

            // Lockscreen Clock
            case "lockscreen_clock_custom", "lockscreen_clock_prefs",
                 "lockscreen_clock_custom_margins", "lockscreen_clock_font_prefs" -> {
                return instance.mPreferences.getBoolean(LOCKSCREEN_CLOCK_SWITCH, false);
            }
            case LOCKSCREEN_CLOCK_BOTTOM_MARGIN_AOD -> {
                return Build.VERSION.SDK_INT >= 35;
            }
            case "lockscreen_clock_color_code_accent1",
                 "lockscreen_clock_color_code_accent2",
                 "lockscreen_clock_color_code_accent3",
                 "lockscreen_clock_color_code_text1",
                 "lockscreen_clock_color_code_text2" -> {
                return instance.mPreferences.getBoolean("lockscreen_custom_color_switch", false);
            }
            case LOCKSCREEN_CLOCK_CUSTOM_USER_IMAGE -> {
                return instance.LsClockUserImageVisible.contains(instance.mPreferences.getInt("lockscreen_custom_clock_style", 0));
            }
            case LOCKSCREEN_CLOCK_CUSTOM_USER_VALUE -> {
                return instance.LsClockUserVisible.contains(instance.mPreferences.getInt("lockscreen_custom_clock_style", 0));
            }
            case LOCKSCREEN_CLOCK_CUSTOM_DEVICE_VALUE -> {
                return instance.LsClockDeviceVisible.contains(instance.mPreferences.getInt("lockscreen_custom_clock_style", 0));
            }
            case "lockscreen_clock_custom_user_image_picker" -> {
                return isVisible("lockscreen_clock_custom_user_image") && instance.mPreferences.getBoolean("lockscreen_clock_custom_user_image", false);
            }
            case "lockscreen_clock_custom_image_switch" -> {
                return instance.LsClockCustomImageVisible.contains(instance.mPreferences.getInt("lockscreen_custom_clock_style", 0));
            }
            case "lockscreen_clock_custom_image_picker" -> {
                return isVisible("lockscreen_clock_custom_image_switch") &&
                        instance.mPreferences.getBoolean("lockscreen_clock_custom_image_switch", false);
            }
            case "lockscreen_clock_custom_image" -> {
                return instance.mPreferences.getBoolean("lockscreen_clock_custom_image_switch", false);
            }
            case "lockscreen_clock_stock_prefs",
                 "lockscreen_stock_clock_red_one_mode" -> {
                return !instance.mPreferences.getBoolean(LOCKSCREEN_CLOCK_SWITCH, false) && Build.VERSION.SDK_INT < 35;
            }
            case "lockscreen_stock_clock_red_one_color" -> {
                return !instance.mPreferences.getBoolean(LOCKSCREEN_CLOCK_SWITCH, false) &&
                        Integer.parseInt(instance.mPreferences.getString("lockscreen_stock_clock_red_one_mode", "0")) == 3;
            }
            case "lockscreen_clock_font_custom" -> {
                return instance.mPreferences.getBoolean("lockscreen_custom_font", false);
            }
            case LOCKSCREEN_CLOCK_DATE_FORMAT -> {
                return instance.LsClockDateFormat.contains(instance.mPreferences.getInt("lockscreen_custom_clock_style", 0));
            }

            // Lockscreen Weather
            case LOCKSCREEN_WEATHER_HUMIDITY,
                 LOCKSCREEN_WEATHER_WIND,
                 LOCKSCREEN_WEATHER_TEXT_SIZE,
                 LOCKSCREEN_WEATHER_IMAGE_SIZE,
                 LOCKSCREEN_WEATHER_UI_PREFS,
                 LOCKSCREEN_WEATHER_SHOW_LOCATION,
                 LOCKSCREEN_WEATHER_SHOW_CONDITION,
                 LOCKSCREEN_WEATHER_CUSTOM_COLOR_SWITCH,
                 LOCKSCREEN_WEATHER_CENTERED,
                 LOCKSCREEN_WEATHER_BACKGROUND -> {
                return lockscreenWeatherShown();
            }
            case LOCKSCREEN_WEATHER_CUSTOM_MARGINS -> {
                return instance.mPreferences.getBoolean(LOCKSCREEN_WEATHER_SWITCH, false) && !designerMode();
            }
            case LOCKSCREEN_WEATHER_CUSTOM_COLOR,
                 LOCKSCREEN_WEATHER_CUSTOM_COLOR_CAT -> {
                return lockscreenWeatherShown() &&
                        instance.mPreferences.getBoolean(LOCKSCREEN_WEATHER_CUSTOM_COLOR_SWITCH, false);
            }
            case LOCKSCREEN_WEATHER_CUSTOM_MARGIN_TOP,
                 LOCKSCREEN_WEATHER_CUSTOM_MARGIN_LEFT -> {
                return isVisible(LOCKSCREEN_WEATHER_CUSTOM_MARGINS) &&
                        instance.mPreferences.getBoolean(LOCKSCREEN_WEATHER_CUSTOM_MARGINS, false);
            }

            // Lockscreen Widgets
            case LOCKSCREEN_WIDGETS_DEVICE_WIDGET_CUSTOM_COLOR_SWITCH,
                 LOCKSCREEN_WIDGETS_DEVICE_WIDGET_TEXT_COLOR,
                 LOCKSCREEN_WIDGETS_DEVICE_WIDGET_DEVICE -> {
                return deviceWidgetShown();
            }

            case LOCKSCREEN_WIDGETS_DEVICE_WIDGET_LIQUID_GLASS -> {
                return Build.VERSION.SDK_INT >= 37 && deviceWidgetShown();
            }

            case LOCKSCREEN_WIDGETS_DEVICE_WIDGET_CIRCULAR_COLOR -> {
                return deviceWidgetShown() &&
                        instance.mPreferences.getBoolean(LOCKSCREEN_WIDGETS_DEVICE_WIDGET_CUSTOM_COLOR_SWITCH, false);
            }

            case LOCKSCREEN_WIDGETS_DEVICE_WIDGET_LINEAR_COLOR -> {
                return isVisible(LOCKSCREEN_WIDGETS_DEVICE_WIDGET_CIRCULAR_COLOR) &&
                        instance.mPreferences.getString(LOCKSCREEN_WIDGETS_DEVICE_WIDGET_STYLE, "0").equals("0");
            }

            case LOCKSCREEN_WIDGETS_BIG_ACTIVE,
                 LOCKSCREEN_WIDGETS_BIG_INACTIVE,
                 LOCKSCREEN_WIDGETS_SMALL_ACTIVE,
                 LOCKSCREEN_WIDGETS_SMALL_INACTIVE,
                 LOCKSCREEN_WIDGETS_BIG_ICON_ACTIVE,
                 LOCKSCREEN_WIDGETS_BIG_ICON_INACTIVE,
                 LOCKSCREEN_WIDGETS_SMALL_ICON_ACTIVE,
                 LOCKSCREEN_WIDGETS_SMALL_ICON_INACTIVE -> {
                return instance.mPreferences.getBoolean(LOCKSCREEN_WIDGETS_CUSTOM_COLOR, false);
            }

            // Lockscreen Now Bar
            case NOW_BAR_GLASS -> {
                return Build.VERSION.SDK_INT >= 37;
            }
            case NOW_BAR_GLASS_TINT, NOW_BAR_GLASS_RIM -> {
                return Build.VERSION.SDK_INT >= 37 && instance.mPreferences.getBoolean(NOW_BAR_GLASS, false);
            }
            case NOW_BAR_MUSIC_EXDENDED_MODE,
                 NOW_BAR_MUSIC_EXTENDED_BACKGROUND,
                 NOW_BAR_MUSIC_EXTENDED_CLOCK -> {
                return instance.mPreferences.getBoolean(NOW_BAR_MUSIC_EXTENDED_PLAYER, false);
            }
            case NOW_BAR_BATTERY_CHARGING_ICON_STYLE -> {
                return instance.mPreferences.getBoolean(NOW_BAR_BATTERY_CHARGING_ICON_SWITCH, false);
            }
            case NOW_BAR_BATTERY_COLOR_1,
                 NOW_BAR_BATTERY_COLOR_2,
                 NOW_BAR_BATTERY_COLOR_3,
                 NOW_BAR_BATTERY_COLOR_4 -> {
                return instance.mPreferences.getBoolean(NOW_BAR_BATTERY_CUSTOM_COLORS, false);
            }
            case NOW_BAR_BATTERY_FAST_COLOR -> {
                return instance.mPreferences.getBoolean(NOW_BAR_BATTERY_INDICATE_FAST, false);
            }
            case NOW_BAR_BATTERY_POWERSAVE_COLOR -> {
                return instance.mPreferences.getBoolean(NOW_BAR_BATTERY_INDICATE_POWERSAVE, false);
            }
            case NOW_BAR_WEATHER_BACKGROUND_COLOR,
                 NOW_BAR_WEATHER_TEXT_COLOR -> {
                return instance.mPreferences.getBoolean(NOW_BAR_WEATHER_CUSTOM_COLORS, false);
            }
            case NOW_BAR_NOTIFICATION_BG_COLOR,
                 NOW_BAR_NOTIFICATION_1LINE_COLOR,
                 NOW_BAR_NOTIFICATION_2LINE_COLOR,
                 NOW_BAR_NOTIFICATION_ICON_COLOR -> {
                return instance.mPreferences.getBoolean(NOW_BAR_NOTIFICATION_CUSTOM_COLORS, false);
            }

            // Peek notifications
            case "peek_card_radius_cat",
                 LOCKSCREEN_PEEK_CARD_BG_COLOR,
                 LOCKSCREEN_PEEK_CARD_BUTTONS_COLOR,
                 LOCKSCREEN_PEEK_CARD_TITLE_COLOR,
                 LOCKSCREEN_PEEK_CARD_SUMMARY_COLOR,
                 "peek_icon_style_cat" -> {
                return instance.mPreferences.getString(LOCKSCREEN_PEEK_NOTIFICATIONS_STYLE, "0").equals("2");
            }
            // Peek Icon Style
            case LOCKSCREEN_PEEK_ICON_BG_COLOR,
                 LOCKSCREEN_PEEK_ICON_SIZE,
                 LOCKSCREEN_PEEK_ICON_MARGIN,
                 LOCKSCREEN_PEEK_ICON_PADDING -> {
                return instance.mPreferences.getString(LOCKSCREEN_PEEK_ICON_STYLE, "0").equals("2");
            }
            case LOCKSCREEN_PEEK_CLEAR_ALL_COUNT -> {
                return instance.mPreferences.getString(LOCKSCREEN_PEEK_CLEAR_ALL_MODE, "1").equals("1");
            }

            // Aod Clocks
            case "aod_clock_custom",
                 "aod_clock_font_prefs",
                 "aod_clock_prefs" -> {
                return instance.mPreferences.getBoolean(AOD_CLOCK_SWITCH, false);
            }
            case AOD_CLOCK_COLOR_CODE_ACCENT1,
                 AOD_CLOCK_COLOR_CODE_ACCENT2,
                 AOD_CLOCK_COLOR_CODE_ACCENT3,
                 AOD_CLOCK_COLOR_CODE_TEXT1,
                 AOD_CLOCK_COLOR_CODE_TEXT2 -> {
                return instance.mPreferences.getBoolean(AOD_CLOCK_CUSTOM_COLOR_SWITCH, false);
            }
            case "aod_clock_custom_user_image" -> {
                return instance.LsClockUserImageVisible.contains(instance.mPreferences.getInt("aod_custom_clock_style", 0));
            }
            case AOD_CLOCK_CUSTOM_USER_VALUE -> {
                return instance.LsClockUserVisible.contains(instance.mPreferences.getInt("aod_custom_clock_style", 0));
            }
            case AOD_CLOCK_CUSTOM_DEVICE_VALUE -> {
                return instance.LsClockDeviceVisible.contains(instance.mPreferences.getInt("aod_custom_clock_style", 0));
            }
            case "aod_clock_custom_user_image_picker" -> {
                return isVisible("aod_clock_custom_user_image") && instance.mPreferences.getBoolean("aod_clock_custom_user_image", false);
            }
            case "aod_clock_font_custom" -> {
                return instance.mPreferences.getBoolean("aod_custom_font", false);
            }
            case AOD_CLOCK_CUSTOM_IMAGE -> {
                return instance.LsClockCustomImageVisible.contains(instance.mPreferences.getInt("aod_custom_clock_style", 0));
            }
            case "aod_clock_custom_image_picker" -> {
                return isVisible("aod_clock_custom_image_switch") &&
                        instance.mPreferences.getBoolean("aod_clock_custom_image_switch", false);
            }

            // Aod Weather
            case AOD_WEATHER_HUMIDITY,
                 AOD_WEATHER_WIND,
                 AOD_WEATHER_TEXT_SIZE,
                 AOD_WEATHER_IMAGE_SIZE,
                 AOD_WEATHER_UI_PREFS,
                 AOD_WEATHER_SHOW_LOCATION,
                 AOD_WEATHER_SHOW_CONDITION,
                 AOD_WEATHER_COLOR_CAT,
                 AOD_WEATHER_CUSTOM_COLOR_SWITCH,
                 AOD_WEATHER_CUSTOM_MARGINS,
                 AOD_WEATHER_CENTERED -> {
                return instance.mPreferences.getBoolean(AOD_WEATHER_SWITCH, false);
            }
            case AOD_WEATHER_CUSTOM_COLOR -> {
                return instance.mPreferences.getBoolean(AOD_WEATHER_SWITCH, false) &&
                        instance.mPreferences.getBoolean(AOD_WEATHER_CUSTOM_COLOR_SWITCH, false);
            }
            case AOD_WEATHER_CUSTOM_MARGIN_TOP,
                 AOD_WEATHER_CUSTOM_MARGIN_LEFT -> {
                return instance.mPreferences.getBoolean(AOD_WEATHER_SWITCH, false) &&
                        instance.mPreferences.getBoolean(AOD_WEATHER_CUSTOM_MARGINS, false);
            }

            // Edge Light
            case Constants.Preferences.AodEdgeLight.EDGE_LIGHT_CUSTOM_COLOR -> {
                return Integer.parseInt(instance.mPreferences.getString(EDGE_LIGHT_COLOR_MODE, "0")) == EdgeLightView.ColorMode.CUSTOM.ordinal();
            }

            // Volume Panel Customization
            case "volume_panel_seekbar_link_primary" -> {
                return instance.mPreferences.getBoolean("volume_panel_seekbar_color_enabled", false);
            }
            case "volume_panel_seekbar_color" -> {
                return instance.mPreferences.getBoolean("volume_panel_seekbar_color_enabled", false) &&
                        !instance.mPreferences.getBoolean("volume_panel_seekbar_link_primary", false);
            }
            case "volume_panel_seekbar_bg_color" -> {
                return isVisible("volume_panel_seekbar_bg_color_enabled") && instance.mPreferences.getBoolean("volume_panel_seekbar_bg_color_enabled", false);
            }
            case "volume_panel_icon_accent" -> {
                return instance.mPreferences.getBoolean("volume_panel_icon_color_enabled", false);
            }
            case "volume_panel_icon_color" -> {
                return instance.mPreferences.getBoolean("volume_panel_icon_color_enabled", false) &&
                        !instance.mPreferences.getBoolean("volume_panel_icon_accent", false);
            }

            // Advanced Reboot
            case "advanced_reboot_auth" -> {
                return instance.mPreferences.getBoolean("show_advanced_reboot", false);
            }

            // Pulse

            case "pulse_lavalamp_speed" -> {
                return Integer.parseInt(instance.mPreferences.getString("pulse_color_mode", "2")) == 2;
            }

            // Fluid Music
            case "fluid_settings" -> {
                return doesClassExist(SYSTEM_UI,
                        "com.oplus.systemui.media.seedling.rus.OplusMediaRusUpdateManager");
            }


            case BUTTONS_VOLUME_TORCH_TIMEOUT_ENABLED, BUTTONS_VOLUME_TORCH_PROXIMITY -> {
                return instance.mPreferences.getBoolean(BUTTONS_VOLUME_TORCH, false);
            }
            case BUTTONS_VOLUME_MUSIC_SON -> {
                return instance.mPreferences.getBoolean(BUTTONS_VOLUME_MUSIC, false);
            }
            case BUTTONS_VOLUME_TORCH_TIMEOUT -> {
                return instance.mPreferences.getBoolean(BUTTONS_VOLUME_TORCH, false) && instance.mPreferences.getBoolean(BUTTONS_VOLUME_TORCH_TIMEOUT_ENABLED, false);
            }

            // Weather
            case WEATHER_OWM_KEY -> {
                return instance.mPreferences.getString(WEATHER_PROVIDER, "2").equals("0");
            }
            case WEATHER_YANDEX_KEY -> {
                return instance.mPreferences.getString(WEATHER_PROVIDER, "2").equals("3");
            }

            // Lag Fix
            case "lag_fix_cat",
                 "fix_lag_switch",
                 "fix_lag_force_all_apps",
                 "fix_lag_app_chooser" -> {
                return Build.VERSION.SDK_INT >= 34 && Build.VERSION.SDK_INT < 37;
            }

            // Panorama view
            case PANORAMA_CATEGORY,
                 PANORAMA_THREE_SPLIT,
                 PANORAMA_FLOATING_WINDOWS,
                 PANORAMA_MAX_WINDOWS -> {
                return Build.VERSION.SDK_INT >= 37;
            }

            // Ota Card
            case "ota_card_picker" -> {
                return instance.mPreferences.getBoolean("custom_ota_card", false);
            }

            // Pocket Studio
            case "enable_pocket_studio", "pocket_studio_cat", "pocket_studio_footer" -> {
                return ModuleUtil.moduleExists();
            }

            case "custom_memc_values" -> {
                return instance.mPreferences.getBoolean("custom_memc_config", false);
            }

        }
        return true;
    }

    private static boolean designerMode() {
        return Build.VERSION.SDK_INT >= 37 && instance.mPreferences.getBoolean(LOCKSCREEN_DESIGNER_MODE, false);
    }

    private static boolean lockscreenWeatherShown() {
        return instance.mPreferences.getBoolean(LOCKSCREEN_WEATHER_SWITCH, false) || designerMode();
    }

    private static boolean deviceWidgetShown() {
        return instance.mPreferences.getBoolean(LOCKSCREEN_WIDGETS_DEVICE_WIDGET, false) || designerMode();
    }

    public static boolean isVisibleBattery(String key) {
        int batteryStyle = Integer.parseInt(instance.mPreferences.getString("battery_icon_style", String.valueOf(Constants.Preferences.BatteryPrefs.BATTERY_STYLE_CUSTOM_RLANDSCAPE)));
        boolean isKim = batteryStyle == BATTERY_STYLE_LANDSCAPE_KIM;

        boolean showAdvancedCustomizations = batteryStyle >= Constants.Preferences.BatteryPrefs.BATTERY_STYLE_LANDSCAPE_BATTERYA &&
                batteryStyle <= Constants.Preferences.BatteryPrefs.BATTERY_STYLE_LANDSCAPE_BATTERYO;
        boolean showRainbowBattery = batteryStyle == BATTERY_STYLE_LANDSCAPE_BATTERYI ||
                batteryStyle == BATTERY_STYLE_LANDSCAPE_BATTERYJ;
        boolean showCommonCustomizations = instance.mPreferences.getBoolean(CUSTOMIZE_BATTERY_ICON, false);
        boolean showPercentage = batteryStyle != BATTERY_STYLE_DEFAULT &&
                batteryStyle != BATTERY_STYLE_DEFAULT_LANDSCAPE &&
                batteryStyle != BATTERY_STYLE_DEFAULT_RLANDSCAPE &&
                batteryStyle != BATTERY_STYLE_LANDSCAPE_IOS_16 &&
                batteryStyle != BATTERY_STYLE_LANDSCAPE_BATTERYL &&
                batteryStyle != BATTERY_STYLE_LANDSCAPE_BATTERYM &&
                batteryStyle != BATTERY_STYLE_LANDSCAPE_ONE_UI7;
        boolean showInsidePercentage = showPercentage && !isKim && !instance.mPreferences.getBoolean(CUSTOM_BATTERY_HIDE_PERCENTAGE, false);
        boolean showChargingIconCustomization = instance.mPreferences.getBoolean(CUSTOM_BATTERY_CHARGING_ICON_SWITCH, false);
        boolean circleBattery = batteryStyle == BATTERY_STYLE_CIRCLE ||
                batteryStyle == BATTERY_STYLE_DOTTED_CIRCLE ||
                batteryStyle == BATTERY_STYLE_FILLED_CIRCLE;
        boolean showColorPickers = (showAdvancedCustomizations || circleBattery) && instance.mPreferences.getBoolean(CUSTOM_BATTERY_BLEND_COLOR, false);

        return switch (key) {
            case "category_battery_icon_settings",
                 "battery_icon_style" -> showCommonCustomizations;
            case "category_battery_charging_icon" -> showChargingIconCustomization;
            case "battery_perimeter_alpha",
                 "battery_fill_alpha",
                 "battery_rotate_layout" -> showAdvancedCustomizations;
            case "battery_reverse_layout" -> showAdvancedCustomizations || isKim;
            case "battery_inside_percentage" -> showInsidePercentage;
            case "battery_rainbow_color" ->
                    (showAdvancedCustomizations || circleBattery) && showRainbowBattery;
            case "battery_blend_color" -> (showAdvancedCustomizations || circleBattery);
            case "battery_fill_color",
                 "battery_fill_gradient_color",
                 "battery_charging_fill_color",
                 "battery_fast_charging_fill_color",
                 "battery_powersave_fill_color",
                 "battery_powersave_icon_color" ->
                    (showAdvancedCustomizations || circleBattery) && showColorPickers;
            case "battery_hide_percentage" -> showPercentage;
            case "battery_text" -> showCommonCustomizations ? showPercentage : true;
            case "category_battery_colors" ->
                    showCommonCustomizations && (showAdvancedCustomizations || showRainbowBattery || showColorPickers || circleBattery);
            case CUSTOM_BATTERY_ANIM_ENABLED -> showCommonCustomizations && circleBattery;
            default -> false;
        };

    }

    public static boolean isEnabled(String key) {
        return switch (key) {
            case "BBarTransitColors" -> !instance.mPreferences.getBoolean("BBarColorful", false);
            case "circleToSearchEnabled" ->
                    !instance.mPreferences.getBoolean("navbar_long_press_custom", false);
            case "navbar_long_press_custom" ->
                    !instance.mPreferences.getBoolean("circleToSearchEnabled", false);
            case "BBarColorful" -> !instance.mPreferences.getBoolean("BBarTransitColors", false);
            case "BIconColorful" -> !instance.mPreferences.getBoolean("BIconTransitColors", false);
            case "BIconTransitColors" -> !instance.mPreferences.getBoolean("BIconColorful", false);
            case "lockscreen_fp_remove_icon" ->
                    !instance.mPreferences.getBoolean("lockscreen_fp_custom_icon", false);
            case "lockscreen_fp_custom_icon" ->
                    !instance.mPreferences.getBoolean("lockscreen_fp_remove_icon", false);
            case QS_TILE_HIDE_LABELS ->
                    !instance.mPreferences.getBoolean(QS_TILE_LABELS_CUSTOM_COLOR_ENABLED, false);
            case QS_TILE_BORDER_SWITCH ->
                    TextUtils.isEmpty(instance.mPreferences.getString(QS_STYLE_PACK, ""));
            case QS_TILE_LABELS_CUSTOM_COLOR_ENABLED ->
                    !instance.mPreferences.getBoolean(QS_TILE_HIDE_LABELS, false);
            case QS_SLIDERS_BLEND_COLOR ->
                    !instance.mPreferences.getBoolean(QS_SLIDERS_REMOVE_BLUR, false);
            // Lockscreen Widgets
            case LOCKSCREEN_WIDGETS_DEVICE_WIDGET_CUSTOM_COLOR_SWITCH,
                 LOCKSCREEN_WIDGETS_DEVICE_WIDGET_TEXT_COLOR,
                 LOCKSCREEN_WIDGETS_DEVICE_WIDGET_DEVICE,
                 LOCKSCREEN_WIDGETS_DEVICE_WIDGET_STYLE,
                 LOCKSCREEN_WIDGETS_CUSTOM_COLOR,
                 LOCKSCREEN_WIDGETS_BIG_ACTIVE,
                 LOCKSCREEN_WIDGETS_BIG_INACTIVE,
                 LOCKSCREEN_WIDGETS_BIG_ICON_ACTIVE,
                 LOCKSCREEN_WIDGETS_BIG_ICON_INACTIVE,
                 LOCKSCREEN_WIDGETS_SMALL_ACTIVE,
                 LOCKSCREEN_WIDGETS_SMALL_INACTIVE,
                 LOCKSCREEN_WIDGETS_SMALL_ICON_ACTIVE,
                 LOCKSCREEN_WIDGETS_SMALL_ICON_INACTIVE ->
                    instance.mPreferences.getBoolean(LOCKSCREEN_WIDGETS_ENABLED, false);

            case LOCKSCREEN_WIDGETS_WEATHER_SETTINGS ->
                    instance.mPreferences.getBoolean(LOCKSCREEN_WIDGETS_ENABLED, false) &&
                            (instance.mPreferences.getString(LOCKSCREEN_WIDGETS, "").contains("weather") ||
                                    instance.mPreferences.getString(LOCKSCREEN_WIDGETS_EXTRAS, "").contains("weather"));

            // Depth Wallpaper
            case DEPTH_WALLPAPER_MODE,
                 DEPTH_WALLPAPER_AI_STATUS,
                 DEPTH_WALLPAPER_OPACITY,
                 DEPTH_WALLPAPER_AOD,
                 DEPTH_WALLPAPER_BACKGROUND,
                 DEPTH_WALLPAPER_SUBJECT ->
                    instance.mPreferences.getBoolean(DEPTH_WALLPAPER_ENABLED, false);

            case EDGE_LIGHT_RETICK_DURATION ->
                    instance.mPreferences.getBoolean(EDGE_LIGHT_ENABLED, false) &&
                            instance.mPreferences.getBoolean(EDGE_LIGHT_RETICK, false);

            // Sleep on flat
            case "FlatStandbyTime",
                 "SleepOnFlatRespectWakeLock" ->
                    instance.mPreferences.getBoolean("SleepOnFlatScreen", false);

            case "fix_lag_force_all_apps" ->
                    instance.mPreferences.getBoolean("fix_lag_switch", false);
            case "fix_lag_app_chooser" ->
                    instance.mPreferences.getBoolean("fix_lag_switch", false) &&
                            !instance.mPreferences.getBoolean("fix_lag_force_all_apps", false);

            case "moreLogging" -> !BuildConfig.VERSION_NAME.contains("nightly");

            // Battery Text
            case BATTERY_TEXT_ATTACH_TO_BB ->
                    instance.mPreferences.getBoolean("BBarEnabled", false);

            case BATTERY_TEXT_INDICATE_POWERSAVE,
                 BATTERY_TEXT_INDICATE_CHARGING,
                 BATTERY_TEXT_INDICATE_FAST,
                 BATTERY_TEXT_CHARGING_COLOR,
                 BATTERY_TEXT_FAST_COLOR,
                 BATTERY_TEXT_POWERSAVE_COLOR ->
                    instance.mPreferences.getBoolean(BATTERY_TEXT_ATTACH_TO_BB, false);

            case QS_TILE_ICON_CUSTOM_COLOR_ACTIVE ->
                    !instance.mPreferences.getBoolean(QS_TILE_ICON_CUSTOM_COLOR_ACTIVE_ACCENT, false);
            case "dockBackground" ->
                    !instance.mPreferences.getBoolean("dockBackgroundMaterial", false);
            case "dockBackgroundMaterial" ->
                    !instance.mPreferences.getBoolean("dockBackground", false);

            default -> true;
        };
    }

    /**
     *
     */
    @SuppressLint("DefaultLocale")
    @Nullable
    public static String getSummary(Context fragmentCompat, @NonNull String key) {
        if (key.contains("Slider")) {
            return String.format("%.2f", instance.mPreferences.getSliderFloat(key, 0f));
        }
        if (key.contains("Switch")) {
            return fragmentCompat.getString(instance.mPreferences.getBoolean(key, false) ? android.R.string.ok : android.R.string.cancel);
        }
        if (key.contains("List")) {
            return instance.mPreferences.getString(key, "");
        }
        if (key.contains("EditText")) {
            return instance.mPreferences.getString(key, "");
        }
        if (key.contains("MultiSelect")) {
            return instance.mPreferences.getStringSet(key, Collections.emptySet()).toString();
        }

        return switch (key) {
            case "statusbarPaddings" -> {
                List<Float> statusbarPaddings = instance.mPreferences.getSliderValues("statusbarPaddings", 0);
                float start, end;
                if (statusbarPaddings.isEmpty()) {
                    start = -1;
                    end = 101f;
                } else {
                    start = statusbarPaddings.get(0);
                    end = statusbarPaddings.size() > 1 ? statusbarPaddings.get(1) : 101f;
                }
                yield fragmentCompat.getString(R.string.sb_padding_summary) + "\n" +
                        String.format("%s - %s", start, end);
            }


            // Statusbar Clock
            case "status_bar_java_custom" ->
                    instance.mPreferences.getString("status_bar_custom_clock_format", "$GEEE");
            case "sbc_before_clock" ->
                    instance.mPreferences.getString("sbc_before_clock_format", "");
            case "sbc_after_clock" -> instance.mPreferences.getString("sbc_after_clock_format", "");

            // Statusbar
            case "status_bar_clock_auto_hide_hduration" ->
                    fragmentCompat.getString(R.string.status_bar_clock_auto_hide_hdur_summary) + "\n" +
                            String.format(fragmentCompat.getString(R.string.duration_seconds),
                                    instance.mPreferences.getSliderInt("status_bar_clock_auto_hide_hduration", 60));
            case "status_bar_clock_auto_hide_sduration" ->
                    fragmentCompat.getString(R.string.status_bar_clock_auto_hide_sdur_summary) + "\n" +
                            String.format(fragmentCompat.getString(R.string.duration_seconds),
                                    instance.mPreferences.getSliderInt("status_bar_clock_auto_hide_sduration", 5));


            // Gesture Prefs
            case GESTURE_HOLD_BACK_LEFT_APP,
                 GESTURE_HOLD_BACK_RIGHT_APP ->
                    TextUtils.isEmpty(instance.mPreferences.getString(key, "")) ?
                            fragmentCompat.getString(R.string.select_app) :
                            getAppName(fragmentCompat, instance.mPreferences.getString(key, ""));


            case LOCKSCREEN_FINGERPRINT_STYLE ->
                    String.format(fragmentCompat.getString(R.string.lockscreen_fp_style), Integer.parseInt(instance.mPreferences.getString(LOCKSCREEN_FINGERPRINT_STYLE, "0")));

            // Edge Light
            case EDGE_LIGHT_WIDTH ->
                    fragmentCompat.getString(R.string.edge_light_stroke_width_summary) + "\n" +
                            instance.mPreferences.getSliderFloat(EDGE_LIGHT_WIDTH, 20f) + " dp";

            // Buttons
            case BUTTONS_VOLUME_TORCH_TIMEOUT ->
                    String.format(fragmentCompat.getString(R.string.duration_seconds), instance.mPreferences.getSliderInt(BUTTONS_VOLUME_TORCH_TIMEOUT, 5));
            case BUTTONS_PLUSKEY_TIMEOUT ->
                    instance.mPreferences.getSliderInt(BUTTONS_PLUSKEY_TIMEOUT, 250) + " ms";

            // Screen Off On Flat
            case "FlatStandbyTime" ->
                    String.format(fragmentCompat.getString(R.string.duration_seconds), instance.mPreferences.getSliderInt("FlatStandbyTime", 5));
            case QS_TILE_BORDER_SWITCH ->
                    TextUtils.isEmpty(instance.mPreferences.getString(QS_STYLE_PACK, "")) ? null : fragmentCompat.getString(R.string.qs_tile_border_pack_active);

            default -> null;
        };

    }

    /**
     *
     */
    public static void setupPreference(Preference preference) {
        try {
            String key = preference.getKey();

            preference.setVisible(isVisible(key));
            preference.setEnabled(isEnabled(key));

            String summary = getSummary(preference.getContext(), key);
            if (summary != null && !key.equals("sb_illustration")) {
                preference.setSummary(summary);
            }

            if (key.equals(MAIN_WIDGET_1_KEY) ||
                    key.equals(MAIN_WIDGET_2_KEY) ||
                    key.equals(EXTRA_WIDGET_1_KEY) ||
                    key.equals(EXTRA_WIDGET_2_KEY) ||
                    key.equals(EXTRA_WIDGET_3_KEY) ||
                    key.equals(EXTRA_WIDGET_4_KEY)) {
                String prefValue = instance.mPreferences.getString(key, "none");
                if (prefValue.contains("customapp:")) {
                    preference.setSummaryProvider(preference1 -> preference1.getContext().getString(R.string.qs_widget_custom_app) + "\n" +
                            AppUtils.getAppName(preference1.getContext(), prefValue.replace("customapp:", "")));
                } else {
                    preference.setSummaryProvider(ListPreference.SimpleSummaryProvider.getInstance());
                }
            }

            // Buttons pref
            if (key.equals(BUTTONS_PLUSKEY_SINGLE_PRESS) ||
                    key.equals(BUTTONS_PLUSKEY_DOUBLE_PRESS) ||
                    key.equals(BUTTONS_PLUSKEY_TRIPLE_PRESS) ||
                    key.equals(BUTTONS_PLUSKEY_LONG_PRESS) ||
                    key.equals(BUTTONS_PLUSKEY_SINGLE_PRESS_SOFF) ||
                    key.equals(BUTTONS_PLUSKEY_DOUBLE_PRESS_SOFF) ||
                    key.equals(BUTTONS_PLUSKEY_TRIPLE_PRESS_SOFF) ||
                    key.equals(BUTTONS_PLUSKEY_LONG_PRESS_SOFF) ||
                    key.equals(BUTTONS_CAMERA_SINGLE_PRESS) ||
                    key.equals(BUTTONS_CAMERA_DOUBLE_PRESS) ||
                    key.equals(BUTTONS_CAMERA_SINGLE_PRESS_SOFF) ||
                    key.equals(BUTTONS_CAMERA_DOUBLE_PRESS_SOFF)) {
                String prefValue = instance.mPreferences.getString(key, "none");
                if (prefValue.contains(":")) {
                    int titleRes = prefValue.contains("app:") ? R.string.qs_widget_custom_app : R.string.plusKey_activity;
                    String title = preference.getContext().getString(titleRes);
                    String cleanValue = prefValue.replace("app:", "").replace("activity:", "");
                    String[] parts = cleanValue.split("/", 2);
                    String name = AppUtils.getAppName(preference.getContext(), parts[0]);
                    if (parts.length > 1) {
                        name += "\n" + parts[1];
                    }
                    String finalName = name;
                    preference.setSummaryProvider(p -> title + "\n" + finalName);
                } else if (prefValue.equals("none") && key.contains("screenoff")) {
                    preference.setSummaryProvider(p -> preference.getContext().getString(R.string.plusKey_same_as_screen_on));
                } else {
                    preference.setSummaryProvider(ListPreference.SimpleSummaryProvider.getInstance());
                }
            }

            if (preference.getKey().equals("navbar_long_press_launch")
                    && !instance.mPreferences.getString(key, "").contains(":")) {
                preference.setSummaryProvider(null);
            } else if (preference.getKey().equals("launcher_global_search_launch") ||
                    preference.getKey().equals("launcher_page_indicator_tap_launch") ||
                    preference.getKey().equals("navbar_long_press_launch")) {
                String prefValue = instance.mPreferences.getString(key, "none");
                int titleRes = prefValue.contains("app:") ? R.string.qs_widget_custom_app : R.string.plusKey_activity;
                String title = preference.getContext().getString(titleRes);
                String cleanValue = prefValue.replace("app:", "").replace("activity:", "");
                String[] parts = cleanValue.split("/", 2);
                String name = AppUtils.getAppName(preference.getContext(), parts[0]);
                if (parts.length > 1) {
                    name += "\n" + parts[1];
                }
                String finalName = name;
                preference.setSummaryProvider(p -> title + "\n" + finalName);
            }

            if (preference instanceof OplusSliderPreference sliderPreference) {
                if (Objects.equals(sliderPreference.getKey(), "batteryWarningRange")) {
                    sliderPreference.mOplusSlider.setLabelFormatter(value -> (int) value + "%");
                } else {
                    if (sliderPreference.mOplusSlider.getValues().size() == 1) {
                        sliderPreference.mOplusSlider.setLabelFormatter(value -> {
                            if (value == ((OplusSliderPreference) preference).defaultValue.get(0))
                                return getAppContext().getString(R.string.default_value);
                            else return String.valueOf(Math.round(value));
                        });
                    }
                }
            }

            //Other special cases
            switch (key) {
                // Quick Settings
                case "QSLabelScaleFactor", "QSSecondaryLabelScaleFactor" ->
                        ((OplusSliderPreference) preference).mOplusSlider.setLabelFormatter(value -> (value + 100) + "%");
                case "moreLogging" -> {
                    if (BuildConfig.VERSION_NAME.contains("nightly")) {
                        ((OplusSwitchPreference) preference).setChecked(true);
                    }
                }
                case "qs_sliders_cat" -> {
                    if (Build.VERSION.SDK_INT >= 35) {
                        preference.setTitle(preference.getContext().getString(R.string.qs_sliders));
                    }
                }
                case QS_BRIGHTNESS_SLIDER_CUSTOMIZE -> {
                    if (Build.VERSION.SDK_INT >= 35) {
                        preference.setTitle(preference.getContext().getString(R.string.customize_qs_sliders_title));
                    }
                }
                case BATTERY_TEXT_ATTACH_TO_BB -> {
                    if (!instance.mPreferences.getBoolean("BBarEnabled", false)) {
                        preference.setEnabled(false);
                        preference.setSummary(preference.getContext().getString(R.string.battery_text_enable_bb_first));
                    }
                }

            }
        } catch (Throwable ignored) {
        }
    }

    public static void setupAllPreferences(PreferenceGroup group) {
        for (int i = 0; ; i++) {
            try {
                Preference thisPreference = group.getPreference(i);

                PreferenceHelper.setupPreference(thisPreference);

                if (thisPreference instanceof PreferenceGroup) {
                    setupAllPreferences((PreferenceGroup) thisPreference);
                }
            } catch (Throwable ignored) {
                break;
            }
        }
    }

}
