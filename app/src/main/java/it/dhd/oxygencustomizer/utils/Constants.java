package it.dhd.oxygencustomizer.utils;

import static it.dhd.oxygencustomizer.utils.Constants.Weather.WEATHER_CUSTOM_LOCATION;
import static it.dhd.oxygencustomizer.utils.Constants.Weather.WEATHER_ICON_PACK;
import static it.dhd.oxygencustomizer.utils.Constants.Weather.WEATHER_OWM_KEY;
import static it.dhd.oxygencustomizer.utils.Constants.Weather.WEATHER_PROVIDER;
import static it.dhd.oxygencustomizer.utils.Constants.Weather.WEATHER_UNITS;
import static it.dhd.oxygencustomizer.utils.Constants.Weather.WEATHER_UPDATE_INTERVAL;

import android.os.Environment;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import it.dhd.oxygencustomizer.BuildConfig;
import it.dhd.oxygencustomizer.xposed.utils.BootLoopProtector;

public final class Constants {

    public static class Packages {
        public static final String FRAMEWORK = "android";
        public static final String SYSTEM_UI = "com.android.systemui";
        public static final String TELECOM_SERVER_PACKAGE = "com.android.server.telecom";
        public static final String LAUNCHER = "com.android.launcher";
        public static final String SETTINGS = "com.android.settings";
        public static final String PSCANVAS = "com.oplus.pscanvas";
        public static final String WALLPAPERS = "com.oplus.wallpapers";
    }

    public static class Preferences {

        public static class General {
            public static final List<String> PREF_UPDATE_EXCLUSIONS = Arrays.asList(BootLoopProtector.LOAD_TIME_KEY_KEY, BootLoopProtector.PACKAGE_STRIKE_KEY_KEY);
            public static final String PREF_MORE_LOGGING = "moreLogging";
            public static final String APP_LANGUAGE = "appLanguage";
        }

        public static class BatteryPrefs {
            public static final String CUSTOMIZE_BATTERY_ICON = "battery_icon_customize";
            public static final String CUSTOM_BATTERY_LAYOUT_REVERSE = "battery_rotate_layout";
            public static final String CATEGORY_CUSTOM_BATTERY_MARGINS = "category_battery_margins";
            public static final String CUSTOM_BATTERY_PERIMETER_ALPHA = "battery_perimeter_alpha";
            public static final String CUSTOM_BATTERY_FILL_ALPHA = "battery_fill_alpha";
            public static final String CUSTOM_BATTERY_RAINBOW_FILL_COLOR = "battery_rainbow_color";
            public static final String CUSTOM_BATTERY_BLEND_COLOR = "battery_blend_color";
            public static final String CUSTOM_BATTERY_CHARGING_COLOR = "battery_charging_fill_color";
            public static final String CUSTOM_BATTERY_FAST_CHARGING_COLOR = "battery_fast_charging_fill_color";
            public static final String CUSTOM_BATTERY_FILL_COLOR = "battery_fill_color";
            public static final String CUSTOM_BATTERY_FILL_GRAD_COLOR = "battery_fill_gradient_color";
            public static final String CUSTOM_BATTERY_POWERSAVE_INDICATOR_COLOR = "battery_powersave_icon_color";
            public static final String CUSTOM_BATTERY_POWERSAVE_FILL_COLOR = "battery_powersave_fill_color";
            public static final String CUSTOM_BATTERY_SWAP_PERCENTAGE = "battery_reverse_layout";
            public static final String CUSTOM_BATTERY_CHARGING_ICON_SWITCH = "battery_icon_change_charging_icon";
            public static final String CUSTOM_BATTERY_CHARGING_ICON_STYLE = "battery_charging_icon_style";
            public static final String CUSTOM_BATTERY_CHARGING_ICON_MARGIN_LEFT = "battery_charging_icon_margin_left";
            public static final String CUSTOM_BATTERY_CHARGING_ICON_MARGIN_RIGHT = "battery_charging_icon_margin_right";
            public static final String CUSTOM_BATTERY_CHARGING_ICON_WIDTH_HEIGHT = "battery_charging_icon_size";
            public static final String CUSTOM_BATTERY_HIDE_PERCENTAGE = "battery_hide_percentage";
            public static final String CUSTOM_BATTERY_INSIDE_PERCENTAGE = "battery_inside_percentage";
            public static final String CUSTOM_BATTERY_HIDE_BATTERY = "battery_hide_battery";
            public static final String CUSTOM_BATTERY_STYLE = "battery_icon_style";
            public static final String CUSTOM_BATTERY_WIDTH = "battery_width";
            public static final String CUSTOM_BATTERY_HEIGHT = "battery_height";
            public static final String STOCK_CUSTOMIZE_PERCENTAGE_SIZE = "battery_text_size_switch";
            public static final String STOCK_PERCENTAGE_SIZE = "stock_percentage_size";
            public static final String STOCK_REMOVE_PERCENTAGE_SYMBOL = "stock_remove_percentage_symbol";
            public static final String BATTERY_TEXT_INDICATE_CHARGING = "battery_text_indicate_charging";
            public static final String BATTERY_TEXT_CHARGING_COLOR = "battery_text_color_charging";
            public static final String BATTERY_TEXT_INDICATE_FAST = "battery_text_indicate_fastcharging";
            public static final String BATTERY_TEXT_FAST_COLOR = "battery_text_color_fastcharging";
            public static final String BATTERY_TEXT_INDICATE_POWERSAVE = "battery_text_indicate_powersave";
            public static final String BATTERY_TEXT_POWERSAVE_COLOR = "battery_text_color_powersave";
            public static final String BATTERY_TEXT_ATTACH_TO_BB = "battery_text_color_batterybar";
            public static final String CUSTOM_BATTERY_ANIM_ENABLED = "battery_icon_animation_enabled";

            public static final String[] BatteryPrefs = {
                    CUSTOMIZE_BATTERY_ICON,
                    CUSTOM_BATTERY_LAYOUT_REVERSE,
                    CUSTOM_BATTERY_PERIMETER_ALPHA,
                    CUSTOM_BATTERY_FILL_ALPHA,
                    CUSTOM_BATTERY_RAINBOW_FILL_COLOR,
                    CUSTOM_BATTERY_BLEND_COLOR,
                    CUSTOM_BATTERY_CHARGING_COLOR,
                    CUSTOM_BATTERY_FAST_CHARGING_COLOR,
                    CUSTOM_BATTERY_FILL_COLOR,
                    CUSTOM_BATTERY_FILL_GRAD_COLOR,
                    CUSTOM_BATTERY_POWERSAVE_INDICATOR_COLOR,
                    CUSTOM_BATTERY_POWERSAVE_FILL_COLOR,
                    CUSTOM_BATTERY_SWAP_PERCENTAGE,
                    CUSTOM_BATTERY_CHARGING_ICON_SWITCH,
                    CUSTOM_BATTERY_CHARGING_ICON_STYLE,
                    CUSTOM_BATTERY_CHARGING_ICON_MARGIN_LEFT,
                    CUSTOM_BATTERY_CHARGING_ICON_MARGIN_RIGHT,
                    CUSTOM_BATTERY_CHARGING_ICON_WIDTH_HEIGHT,
                    CUSTOM_BATTERY_HIDE_PERCENTAGE,
                    CUSTOM_BATTERY_INSIDE_PERCENTAGE,
                    CUSTOM_BATTERY_HIDE_BATTERY,
                    CUSTOM_BATTERY_STYLE,
                    CUSTOM_BATTERY_WIDTH,
                    CUSTOM_BATTERY_HEIGHT
            };

            // Battery styles
            public static final int BATTERY_STYLE_DEFAULT = 0;
            public static final int BATTERY_STYLE_DEFAULT_RLANDSCAPE = 1;
            public static final int BATTERY_STYLE_DEFAULT_LANDSCAPE = 2;
            public static final int BATTERY_STYLE_CUSTOM_RLANDSCAPE = 3;
            public static final int BATTERY_STYLE_CUSTOM_LANDSCAPE = 4;
            public static final int BATTERY_STYLE_PORTRAIT_CAPSULE = 5;
            public static final int BATTERY_STYLE_PORTRAIT_LORN = 6;
            public static final int BATTERY_STYLE_PORTRAIT_MX = 7;
            public static final int BATTERY_STYLE_PORTRAIT_AIROO = 8;
            public static final int BATTERY_STYLE_RLANDSCAPE_STYLE_A = 9;
            public static final int BATTERY_STYLE_LANDSCAPE_STYLE_A = 10;
            public static final int BATTERY_STYLE_RLANDSCAPE_STYLE_B = 11;
            public static final int BATTERY_STYLE_LANDSCAPE_STYLE_B = 12;
            public static final int BATTERY_STYLE_LANDSCAPE_IOS_15 = 13;
            public static final int BATTERY_STYLE_LANDSCAPE_IOS_16 = 14;
            public static final int BATTERY_STYLE_PORTRAIT_ORIGAMI = 15;
            public static final int BATTERY_STYLE_LANDSCAPE_SMILEY = 16;
            public static final int BATTERY_STYLE_LANDSCAPE_MIUI_PILL = 17;
            public static final int BATTERY_STYLE_LANDSCAPE_COLOROS = 18;
            public static final int BATTERY_STYLE_RLANDSCAPE_COLOROS = 19;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYA = 20;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYB = 21;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYC = 22;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYD = 23;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYE = 24;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYF = 25;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYG = 26;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYH = 27;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYI = 28;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYJ = 29;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYK = 30;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYL = 31;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYM = 32;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYN = 33;
            public static final int BATTERY_STYLE_LANDSCAPE_BATTERYO = 34;
            public static final int BATTERY_STYLE_CIRCLE = 35;
            public static final int BATTERY_STYLE_DOTTED_CIRCLE = 36;
            public static final int BATTERY_STYLE_FILLED_CIRCLE = 37;
            public static final int BATTERY_STYLE_LANDSCAPE_KIM = 38;
            public static final int BATTERY_STYLE_LANDSCAPE_ONE_UI7 = 39;

        }

        public static class QsHeaderImage {
            public static final String QS_HEADER_IMAGE_ENABLED =
                    "qs_header_image_enabled";
            public static final String QS_HEADER_IMAGE_VALUE =
                    "qs_header_image_number";
            public static final String QS_HEADER_IMAGE_TINT =
                    "qs_header_image_tint";
            public static final String QS_HEADER_IMAGE_TINT_CUSTOM =
                    "qs_header_image_tint_custom";
            public static final String QS_HEADER_IMAGE_TINT_INTENSITY =
                    "qs_header_image_tint_intensity";
            public static final String QS_HEADER_IMAGE_ALPHA =
                    "qs_header_image_alpha";
            public static final String QS_HEADER_IMAGE_HEIGHT_PORTRAIT =
                    "qs_header_image_height_portrait";
            public static final String QS_HEADER_IMAGE_LANDSCAPE_ENABLED =
                    "qs_header_image_landscape_enabled";
            public static final String QS_HEADER_IMAGE_PADDING_SIDE =
                    "qs_header_image_padding_side";
            public static final String QS_HEADER_IMAGE_PADDING_TOP =
                    "qs_header_image_padding_top";
            public static final String QS_HEADER_IMAGE_URI =
                    "qs_header_image_uri";
            public static final String QS_HEADER_IMAGE_ZOOM_TO_FIT =
                    "qs_header_image_zoom_to_fit";

            public static final String QS_HEADER_IMAGE_BOTTOM_FADE =
                    "qs_header_image_bottom_fade";
            public static final String[] QS_PREFS = {
                    QS_HEADER_IMAGE_ENABLED,
                    QS_HEADER_IMAGE_VALUE,
                    QS_HEADER_IMAGE_TINT,
                    QS_HEADER_IMAGE_TINT_CUSTOM,
                    QS_HEADER_IMAGE_TINT_INTENSITY,
                    QS_HEADER_IMAGE_ALPHA,
                    QS_HEADER_IMAGE_BOTTOM_FADE,
                    QS_HEADER_IMAGE_HEIGHT_PORTRAIT,
                    QS_HEADER_IMAGE_LANDSCAPE_ENABLED,
                    QS_HEADER_IMAGE_PADDING_SIDE,
                    QS_HEADER_IMAGE_PADDING_TOP,
                    QS_HEADER_IMAGE_URI,
                    QS_HEADER_IMAGE_ZOOM_TO_FIT
            };
        }

        public static class QuickSettings {
            public static final String QS_TRANSPARENCY_SWITCH = "qs_transparency_switch";
            public static final String QS_TRANSPARENCY_VAL = "qs_transparency_value";
            public static final String QSPANEL_BLUR_SWITCH = "qs_transparency_blur_switch";
            public static final String BLUR_RADIUS_VALUE = "qs_transparency_blur_radius";
            public static final String QSPANEL_MAX_BLUR_AMOUNT = "qs_transparency_max_blur_amount";
            public static final String QSPANEL_CUSTOM_BACKGROUND = "qs_custom_background";
            public static final String QSPANEL_CUSTOM_BACKGROUND_COLOR = "qs_custom_background_color";
        }

        public static class QsTiles {
            public static final String QS_CUSTOMIZE_TILES = "quick_settings_tiles_customize";
            public static final String QS_QUICK_TILES = "quick_settings_quick_tiles_seek";
            public static final String QS_ROWS = "quick_settings_tiles_rows_seek";
            public static final String QS_COLUMNS = "quick_settings_tiles_horizontal_columns_seek";
            public static final String QS_COLUMNS_LANDSCAPE = "quick_settings_tiles_vertical_columns_seek";

            public static final String[] QS_TILES_PREFS = {
                    QS_CUSTOMIZE_TILES,
                    QS_QUICK_TILES,
                    QS_ROWS,
                    QS_COLUMNS,
                    QS_COLUMNS_LANDSCAPE
            };
        }

        public static class QsTilesCustomization {
            // Tile Colors
            // Highlight
            public static final String QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH = "qs_custom_highlight_tiles_colors";
            public static final String QS_TILE_ACTIVE_COLOR_HIGHLIGHT_ENABLED = "qs_tile_active_color_enabled_highlight";
            public static final String QS_TILE_ACTIVE_COLOR_HIGHLIGHT = "qs_tile_active_color_highlight";
            public static final String QS_TILE_INACTIVE_COLOR_HIGHLIGHT_ENABLED = "qs_tile_inactive_color_enabled_highlight";
            public static final String QS_TILE_INACTIVE_COLOR_HIGHLIGHT = "qs_tile_inactive_color_highlight";
            public static final String QS_TILE_DISABLED_COLOR_HIGHLIGHT_ENABLED = "qs_tile_disabled_color_enabled_highlight";
            public static final String QS_TILE_DISABLED_COLOR_HIGHLIGHT = "qs_tile_disabled_color_highlight";
            // Icon for separate qs
            public static final String QS_TILE_HIGHLIGHT_CUSTOM_ICON_BG_CAT = "qs_tiles_icon_background_colors";
            public static final String QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH_ICON = "qs_tile_active_color_enabled_highlight_icon";
            public static final String QS_TILE_ACTIVE_COLOR_HIGHLIGHT_ICON = "qs_tile_active_color_highlight_icon";
            public static final String QS_TILE_INACTIVE_COLOR_HIGHLIGHT_ICON = "qs_tile_inactive_color_highlight_icon";
            public static final String QS_TILE_DISABLED_COLOR_HIGHLIGHT_ICON = "qs_tile_disabled_color_highlight_icon";
            // Base
            public static final String QS_TILE_CUSTOM_COLORS_SWITCH = "qs_custom_tiles_colors";
            public static final String QS_TILE_ACTIVE_COLOR_ENABLED = "qs_tile_active_color_enabled";
            public static final String QS_TILE_ACTIVE_COLOR = "qs_tile_active_color";
            public static final String QS_TILE_INACTIVE_COLOR_ENABLED = "qs_tile_inactive_color_enabled";
            public static final String QS_TILE_INACTIVE_COLOR = "qs_tile_inactive_color";
            public static final String QS_TILE_DISABLED_COLOR_ENABLED = "qs_tile_disabled_color_enabled";
            public static final String QS_TILE_DISABLED_COLOR = "qs_tile_disabled_color";

            // Media Tile
            public static final String QS_MEDIA_TILE_CUSTOM_COLOR = "qs_custom_media_tiles_color";
            public static final String QS_MEDIA_TILE_COLOR = "qs_media_tile_color";
            public static final String QS_MEDIA_SHOW_ALBUM_ART = "qs_media_show_album_art";
            public static final String QS_MEDIA_ART_FILTER = "qs_media_art_filter";
            public static final String QS_MEDIA_ART_BLUR_AMOUNT = "qs_media_blur_amount";
            public static final String QS_MEDIA_ART_TINT_COLOR = "qs_media_art_tint_color";
            public static final String QS_MEDIA_ART_TINT_AMOUNT = "qs_media_art_tint_amount";

            // Icons
            public static final String QS_TILE_ICON_CUSTOM_COLOR = "qs_custom_icon_colors";
            public static final String QS_TILE_ICON_CUSTOM_COLOR_ACTIVE_ACCENT = "qs_custom_icon_active_accent_color";
            public static final String QS_TILE_CUSTOM_COLOR_ACTIVE_ACCENT = "qs_tile_oos16_link_primary";
            public static final String QS_TILE_ICON_CUSTOM_COLOR_ACTIVE = "qs_custom_icon_active_color";
            public static final String QS_TILE_ICON_CUSTOM_COLOR_INACTIVE = "qs_custom_icon_inactive_color";
            public static final String QS_TILE_ICON_CUSTOM_COLOR_DISABLED = "qs_custom_icon_disabled_color";

            // Labels
            public static final String QS_TILE_HIDE_LABELS = "qs_hide_labels";
            public static final String QS_TILE_LABELS_CUSTOM_COLOR_ENABLED = "qs_tile_label_enabled";
            public static final String QS_TILE_LABELS_CUSTOM_COLOR = "qs_tile_label";

            // Sliders
            public static final String QS_BRIGHTNESS_SLIDER_CUSTOMIZE = "customize_brightness_slider";
            public static final String QS_BRIGHTNESS_SLIDER_COLOR_MODE = "brightness_slider_progress_color_mode";
            public static final String QS_BRIGHTNESS_SLIDER_COLOR = "brightness_slider_color";
            public static final String QS_BRIGHTNESS_SLIDER_BACKGROUND_ENABLED = "brightness_slider_background_color_enabled";
            public static final String QS_BRIGHTNESS_SLIDER_BACKGROUND_COLOR = "brightness_slider_background_color";
            public static final String QS_SLIDERS_REMOVE_BLUR = "qs_sliders_remove_blur";
            public static final String QS_SLIDERS_BLEND_COLOR = "qs_slider_blend_color";
            public static final String QS_BRIGHTNESS_DARK_ICON = "qs_brightness_dark_icon";
            public static final String QS_SLIDERS_RADIUS_SWITCH = "qs_sliders_radius_switch";
            public static final String QS_SLIDERS_RADIUS = "qs_sliders_radius";

            // Tile Animations
            public static final String QS_TILE_ANIMATION_STYLE = "qs_tile_animation_style";
            public static final String QS_TILE_ANIMATION_INTERPOLATOR = "qs_tile_animation_interpolator";
            public static final String QS_TILE_ANIMATION_DURATION = "qs_tile_animation_duration";
            public static final String QS_TILE_ANIMATION_TRANSFORMATIONS_SWITCH = "qs_transitions_title_switch";
            public static final String QS_TILE_ANIMATION_TRANSFORMATIONS = "qs_tile_transformations";

            // Qs Radius
            // Highlight
            public static final String QS_TILE_HIGHTLIGHT_RADIUS = "qs_tile_highlight_custom_radius_enabled";
            public static final String QS_TILE_HIGHTLIGHT_RADIUS_TOTAL = "qs_tile_highlight_custom_radius_total";
            public static final String QS_TILE_HIGHTLIGHT_RADIUS_TOP_LEFT = "qs_tile_highlight_custom_radius_top_left";
            public static final String QS_TILE_HIGHTLIGHT_RADIUS_TOP_RIGHT = "qs_tile_highlight_custom_radius_top_right";
            public static final String QS_TILE_HIGHTLIGHT_RADIUS_BOTTOM_LEFT = "qs_tile_highlight_custom_radius_bottom_left";
            public static final String QS_TILE_HIGHTLIGHT_RADIUS_BOTTOM_RIGHT = "qs_tile_highlight_custom_radius_bottom_right";
            // Base
            public static final String QS_TILE_RADIUS = "qs_tile_custom_radius_enabled";
            public static final String QS_TILE_RADIUS_TOTAL = "qs_tile_custom_radius_total";
            public static final String QS_TILE_RADIUS_TOP_LEFT = "qs_tile_custom_radius_top_left";
            public static final String QS_TILE_RADIUS_TOP_RIGHT = "qs_tile_custom_radius_top_right";
            public static final String QS_TILE_RADIUS_BOTTOM_LEFT = "qs_tile_custom_radius_bottom_left";
            public static final String QS_TILE_RADIUS_BOTTOM_RIGHT = "qs_tile_custom_radius_bottom_right";
            // Media
            public static final String QS_MEDIA_TILE_RADIUS = "qs_media_tile_custom_radius_enabled";
            public static final String QS_MEDIA_TILE_RADIUS_TOTAL = "qs_media_tile_custom_radius_total";

            public static final String QS_STYLE_PACK = "qs_style_pack";
            public static final String QS_TILE_BORDER_SWITCH = "qs_tile_border_enabled";
            public static final String QS_TILE_BORDER_WIDTH = "qs_tile_border_width";
            public static final String QS_TILE_BORDER_COLOR = "qs_tile_border_color";
            public static final String QS_TILE_BORDER_ACTIVE = "qs_tile_border_active";

            public static final String[] QS_UPDATE_PREFS = {
                    QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH,
                    QS_TILE_ACTIVE_COLOR_HIGHLIGHT_ENABLED,
                    QS_TILE_ACTIVE_COLOR_HIGHLIGHT,
                    QS_TILE_INACTIVE_COLOR_HIGHLIGHT_ENABLED,
                    QS_TILE_INACTIVE_COLOR_HIGHLIGHT,
                    QS_TILE_DISABLED_COLOR_HIGHLIGHT_ENABLED,
                    QS_TILE_DISABLED_COLOR_HIGHLIGHT,
                    QS_TILE_HIGHLIGHT_CUSTOM_COLORS_SWITCH_ICON,
                    QS_TILE_ACTIVE_COLOR_HIGHLIGHT_ICON,
                    QS_TILE_INACTIVE_COLOR_HIGHLIGHT_ICON,
                    QS_TILE_DISABLED_COLOR_HIGHLIGHT_ICON,
                    QS_TILE_ACTIVE_COLOR_ENABLED,
                    QS_TILE_ACTIVE_COLOR,
                    QS_TILE_INACTIVE_COLOR_ENABLED,
                    QS_TILE_INACTIVE_COLOR,
                    QS_TILE_DISABLED_COLOR_ENABLED,
                    QS_TILE_DISABLED_COLOR,
                    QS_TILE_LABELS_CUSTOM_COLOR,
                    QS_TILE_LABELS_CUSTOM_COLOR_ENABLED,
                    QS_TILE_HIDE_LABELS,
                    QS_BRIGHTNESS_SLIDER_CUSTOMIZE,
                    QS_BRIGHTNESS_SLIDER_COLOR_MODE,
                    QS_BRIGHTNESS_SLIDER_COLOR,
                    QS_BRIGHTNESS_SLIDER_BACKGROUND_ENABLED,
                    QS_BRIGHTNESS_SLIDER_BACKGROUND_COLOR,
                    QS_SLIDERS_REMOVE_BLUR,
                    QS_SLIDERS_BLEND_COLOR,
                    QS_TILE_HIGHTLIGHT_RADIUS,
                    QS_TILE_HIGHTLIGHT_RADIUS_TOTAL,
                    QS_TILE_HIGHTLIGHT_RADIUS_TOP_LEFT,
                    QS_TILE_HIGHTLIGHT_RADIUS_TOP_RIGHT,
                    QS_TILE_HIGHTLIGHT_RADIUS_BOTTOM_LEFT,
                    QS_TILE_HIGHTLIGHT_RADIUS_BOTTOM_RIGHT,
                    QS_TILE_RADIUS,
                    QS_TILE_RADIUS_TOTAL,
                    QS_TILE_RADIUS_TOP_LEFT,
                    QS_TILE_RADIUS_TOP_RIGHT,
                    QS_TILE_RADIUS_BOTTOM_LEFT,
                    QS_TILE_RADIUS_BOTTOM_RIGHT,
                    QS_MEDIA_TILE_COLOR,
                    QS_MEDIA_TILE_CUSTOM_COLOR,
                    QS_MEDIA_TILE_RADIUS,
                    QS_MEDIA_TILE_RADIUS_TOTAL
            };

        }

        public static class QsWidgetsPrefs {
            public static final String QS_WIDGETS_SWITCH = "qs_widgets_switch";
            public static final String QS_WIDGETS_LIST = "qs_widgets_widgets";
            public static final String QS_PHOTO_RADIUS = "qs_widgets_photo_radius";
            public static final String QS_PHOTO_SHOWCASE = "photoMode";
        }

        public static class GesturesPrefs {

            public static final String GESTURE_OVERRIDE_HOLDBACK = "gesture_override_holdback";
            public static final String GESTURE_OVERRIDE_HOLDBACK_MODE = "gesture_override_holdback_mode";
            public static final String GESTURE_OVERRIDE_HOLDBACK_LEFT = "gesture_override_holdback_left";
            public static final String GESTURE_OVERRIDE_HOLDBACK_RIGHT = "gesture_override_holdback_right";
            public static final String GESTURE_HOLD_BACK_LEFT_APP = "gesture_override_holdback_left_app";
            public static final String GESTURE_HOLD_BACK_RIGHT_APP = "gesture_override_holdback_right_app";

        }

        public static class QsHeaderClock {
            // Custom Switch
            public static final String QS_HEADER_CLOCK_CUSTOM_ENABLED = "qs_header_clock_custom_enabled";
            public static final String QS_HEADER_CLOCK_CUSTOM_VALUE = "qs_header_clock_custom_value";

            // Stock Clock Prefs
            public static final String QS_HEADER_CLOCK_STOCK_RED_MODE = "qs_header_stock_clock_red_one_mode";
            public static final String QS_HEADER_CLOCK_STOCK_RED_MODE_COLOR = "qs_header_stock_clock_red_one_color";
            public static final String QS_HEADER_CLOCK_STOCK_TIME_COLOR_SWITCH = "qs_header_stock_clock_custom_color_switch";
            public static final String QS_HEADER_CLOCK_STOCK_TIME_COLOR = "qs_header_stock_clock_custom_color";
            public static final String QS_HEADER_CLOCK_STOCK_HIDE_DATE = "qs_header_stock_clock_date_hide";
            public static final String QS_HEADER_CLOCK_STOCK_DATE_COLOR_SWITCH = "qs_header_stock_clock_date_custom_color_switch";
            public static final String QS_HEADER_CLOCK_STOCK_DATE_COLOR = "qs_header_stock_clock_date_custom_color";

            public static final String QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP_SWITCH = "qs_header_stock_clock_background_chip_switch";
            public static final String QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP = "qs_header_stock_clock_background_chip";
            public static final String QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP_COLOR_MODE = "qs_header_stock_clock_background_chip_color_mode";
            public static final String QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP_COLOR = "qs_header_stock_clock_background_chip_color";
            public static final String QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP_SWITCH = "qs_header_stock_date_background_chip_switch";
            public static final String QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP = "qs_header_stock_date_background_chip";
            public static final String QS_HEADER_CLOCK_STOCK_HIDE_CARRIER = "qs_header_stock_clock_hide_carrier_label";

            // Font Prefs
            public static final String QS_HEADER_CLOCK_CUSTOM_FONT = "qs_header_clock_custom_font";

            // Custom Clock Prefs
            public static final String QS_HEADER_CLOCK_TEXT_SCALING = "qs_header_clock_text_scaling";
            public static final String QS_HEADER_CLOCK_CUSTOM_COLOR_SWITCH = "qs_header_clock_custom_color_switch";
            public static final String QS_HEADER_CLOCK_CUSTOM_USER_IMAGE = "qs_header_clock_custom_user_image";
            public static final String QS_HEADER_CLOCK_TOP_MARGIN = "qs_header_clock_top_margin";
            public static final String QS_HEADER_CLOCK_LEFT_MARGIN = "qs_header_clock_left_margin";
            public static final String QS_HEADER_CLOCK_COLOR_CODE_ACCENT1 = "qs_header_clock_color_code_accent1";
            public static final String QS_HEADER_CLOCK_COLOR_CODE_ACCENT2 = "qs_header_clock_color_code_accent2";
            public static final String QS_HEADER_CLOCK_COLOR_CODE_ACCENT3 = "qs_header_clock_color_code_accent3";
            public static final String QS_HEADER_CLOCK_COLOR_CODE_TEXT1 = "qs_header_clock_color_code_text1";
            public static final String QS_HEADER_CLOCK_COLOR_CODE_TEXT2 = "qs_header_clock_color_code_text2";
            public static final String QS_HEADER_CLOCK_CUSTOM_FORMAT = "qs_clock_custom_format";

            public static final String[] QS_HEADER_PREFS = {
                    QS_HEADER_CLOCK_STOCK_RED_MODE,
                    QS_HEADER_CLOCK_STOCK_RED_MODE_COLOR,
                    QS_HEADER_CLOCK_STOCK_TIME_COLOR_SWITCH,
                    QS_HEADER_CLOCK_STOCK_TIME_COLOR,
                    QS_HEADER_CLOCK_STOCK_HIDE_DATE,
                    QS_HEADER_CLOCK_STOCK_DATE_COLOR_SWITCH,
                    QS_HEADER_CLOCK_STOCK_DATE_COLOR,
                    QS_HEADER_CLOCK_STOCK_HIDE_CARRIER,
                    QS_HEADER_CLOCK_CUSTOM_ENABLED,
                    QS_HEADER_CLOCK_CUSTOM_VALUE,
                    QS_HEADER_CLOCK_TEXT_SCALING,
                    QS_HEADER_CLOCK_CUSTOM_COLOR_SWITCH,
                    QS_HEADER_CLOCK_CUSTOM_USER_IMAGE,
                    QS_HEADER_CLOCK_COLOR_CODE_ACCENT1,
                    QS_HEADER_CLOCK_COLOR_CODE_ACCENT2,
                    QS_HEADER_CLOCK_COLOR_CODE_ACCENT3,
                    QS_HEADER_CLOCK_COLOR_CODE_TEXT1,
                    QS_HEADER_CLOCK_COLOR_CODE_TEXT2,
                    QS_HEADER_CLOCK_TOP_MARGIN,
                    QS_HEADER_CLOCK_LEFT_MARGIN,
                    QS_HEADER_CLOCK_CUSTOM_FONT
            };

            public static final String[] QS_HEADER_CHIP_PREFS = {
                    QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP_SWITCH,
                    QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP,
                    getStyle(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    getUseGradient(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    getGradientNum(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP, 1),
                    getGradientNum(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP, 2),
                    getGradientOrientation(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    getStrokeColor(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    getUseAccentColorStroke(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    getStrokeWidth(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    getRoundedCorners(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    getTopSxR(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    getTopDxR(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    getBottomSxR(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    getBottomDxR(QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP),
                    QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP_COLOR_MODE,
                    QS_HEADER_CLOCK_STOCK_CLOCK_BACKGROUND_CHIP_COLOR,
                    QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP_SWITCH,
                    QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP,
                    getStyle(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP),
                    getUseGradient(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP),
                    getGradientNum(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP, 1),
                    getGradientNum(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP, 2),
                    getGradientOrientation(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP),
                    getStrokeWidth(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP),
                    getStrokeColor(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP),
                    getUseAccentColorStroke(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP),
                    getRoundedCorners(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP),
                    getTopSxR(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP),
                    getTopDxR(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP),
                    getBottomSxR(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP),
                    getBottomDxR(QS_HEADER_CLOCK_STOCK_DATE_BACKGROUND_CHIP)
            };
        }

        public static class SeparateQsPrefs {
            public static final String SEPARATE_HIDE_MENU = "separate_qs_hide_menu";
            public static final String SEPARATE_HIDE_EDIT = "separate_qs_hide_edit";
            public static final String SEPARATE_QS_LAYOUT_SWITCH = "qs_custom_layout";
            public static final String SEPARATE_QS_ROWS = "separate_qs_rows";
            public static final String SEPARATE_QS_LAYOUT = "layout_cells";
            public static final String SEPARATE_QS_WIDGETS = "separate_widgets";
            public static final String SEPARATE_QS_CUSTOM_WIDTH = "separate_qs_custom_pulldown";
            public static final String SEPARATE_QS_WIDTH = "separate_qs_pulldown_area";
        }

        public static class PanoramaUnlock {
            public static final String PANORAMA_CATEGORY = "panorama_cat";
            public static final String PANORAMA_THREE_SPLIT = "panorama_three_split";
            public static final String PANORAMA_FLOATING_WINDOWS = "panorama_floating_windows";
            public static final String PANORAMA_MAX_WINDOWS = "panorama_max_windows";
        }

        public static class Buttons {
            public static final String BUTTONS_VOLUME_MUSIC = "volbtn_music_controls";
            public static final String BUTTONS_VOLUME_MUSIC_SON = "volbtn_music_controls_son";
            public static final String BUTTONS_VOLUME_TORCH = "volbtn_torch";
            public static final String BUTTONS_VOLUME_TORCH_TIMEOUT_ENABLED = "volbtn_torch_enable_timeout";
            public static final String BUTTONS_VOLUME_TORCH_TIMEOUT = "volbtn_torch_timeout";
            public static final String BUTTONS_VOLUME_TORCH_PROXIMITY = "volbtn_torch_use_proximity";
            public static final String BUTTONS_PLUSKEY_SINGLE_PRESS = "plusKey_single_press_button_action_value";
            public static final String BUTTONS_PLUSKEY_DOUBLE_PRESS = "plusKey_double_press_button_action_value";
            public static final String BUTTONS_PLUSKEY_TRIPLE_PRESS = "plusKey_triple_press_button_action_value";
            public static final String BUTTONS_PLUSKEY_LONG_PRESS = "plusKey_long_press_button_action_value";
            public static final String BUTTONS_PLUSKEY_SINGLE_PRESS_SOFF = "plusKey_single_press_button_action_value_screenoff";
            public static final String BUTTONS_PLUSKEY_DOUBLE_PRESS_SOFF = "plusKey_double_press_button_action_value_screenoff";
            public static final String BUTTONS_PLUSKEY_TRIPLE_PRESS_SOFF = "plusKey_triple_press_button_action_value_screenoff";
            public static final String BUTTONS_PLUSKEY_LONG_PRESS_SOFF = "plusKey_long_press_button_action_value_screenoff";
            public static final String BUTTONS_PLUSKEY_TIMEOUT = "plusKey_press_button_action_timeout";
            public static final String BUTTONS_CAMERA_SINGLE_PRESS = "cameraKey_single_press_button_action_value";
            public static final String BUTTONS_CAMERA_DOUBLE_PRESS = "cameraKey_double_press_button_action_value";
            public static final String BUTTONS_CAMERA_SINGLE_PRESS_SOFF = "cameraKey_single_press_button_action_value_screenoff";
            public static final String BUTTONS_CAMERA_DOUBLE_PRESS_SOFF = "cameraKey_double_press_button_action_value_screenoff";

        }

        public static class Lockscreen {
            public static final String DISABLE_POWER = "disable_power_on_lockscreen";
            public static final String LOCKSCREEN_REMOVE_SOS = "hide_sos_lockscreen";
            public static final String LOCKSCREEN_HIDE_FINGERPRINT = "lockscreen_fp_remove_icon";
            public static final String LOCKSCREEN_CUSTOM_FINGERPRINT = "lockscreen_fp_custom_icon";
            public static final String LOCKSCREEN_FINGERPRINT_STYLE = "lockscreen_fp_icon_custom";
            public static final String LOCKSCREEN_FINGERPRINT_SCALING = "lockscreen_fp_icon_scaling";
            public static final String LOCKSCREEN_REMOVE_LOCK = "lockscreen_hide_lock_icon";
            public static final String LOCKSCREEN_REMOVE_LEFT_AFFORDANCE = "lockscreen_affordance_remove_left";
            public static final String LOCKSCREEN_REMOVE_RIGHT_AFFORDANCE = "lockscreen_affordance_remove_right";
            public static final String LOCKSCREEN_HIDE_CARRIER = "lockscreen_hide_carrier";
            public static final String LOCKSCREEN_HIDE_STATUSBAR = "lockscreen_hide_statusbar";
            public static final String LOCKSCREEN_HIDE_CAPSULE = "lockscreen_hide_capsule";
            public static final String LOCKSCREEN_CARRIER_REPLACEMENT = "lockscreen_carrier_replacement";
            public static final String LOCKSCREEN_SHUFFLE_PIN = "shufflePinEnabled";
            public static final String LOCKSCREEN_KEEP_SHUFFLING = "keepShuffling";
            public static final String LOCKSCREEN_KEEP_SEEN_NOTIFICATIONS = "lockscreen_keep_seen_notifications";
            public static final String LOCKSCREEN_THIRD_PARTY_WIDGETS = "lockscreen_third_party_widgets";
        }

        public static class LockscreenClock {
            public static final String LOCKSCREEN_DESIGNER_MODE = "lockscreen_designer_mode";
            public static final String LOCKSCREEN_KEEP_LARGE_CLOCK = "lockscreen_keep_large_clock";
            public static final String LOCKSCREEN_CLOCK_SWITCH = "lockscreen_custom_clock_switch";
            public static final String LOCKSCREEN_CLOCK_STYLE = "lockscreen_custom_clock_style";
            public static final String LOCKSCREEN_CLOCK_CUSTOM_COLOR_SWITCH = "lockscreen_custom_color_switch";
            public static final String LOCKSCREEN_CLOCK_CUSTOM_COLOR = "lockscreen_custom_color";
            public static final String LOCKSCREEN_CLOCK_LINE_HEIGHT = "lockscreen_clock_line_height";
            public static final String LOCKSCREEN_CLOCK_TOP_MARGIN = "lockscreen_top_margin";
            public static final String LOCKSCREEN_CLOCK_BOTTOM_MARGIN = "lockscreen_bottom_margin";
            public static final String LOCKSCREEN_CLOCK_BOTTOM_MARGIN_AOD = "lockscreen_bottom_margin_aod";
            public static final String LOCKSCREEN_CLOCK_CUSTOM_FONT = "lockscreen_custom_font";
            public static final String LOCKSCREEN_CLOCK_TEXT_SCALING = "lockscreen_text_scaling";
            public static final String LOCKSCREEN_STOCK_CLOCK_RED_ONE = "lockscreen_stock_clock_red_one_mode";
            public static final String LOCKSCREEN_STOCK_CLOCK_RED_ONE_COLOR = "lockscreen_stock_clock_red_one_color";
            public static final String LOCKSCREEN_CLOCK_COLOR_CODE_ACCENT1 = "lockscreen_clock_color_code_accent1";
            public static final String LOCKSCREEN_CLOCK_COLOR_CODE_ACCENT2 = "lockscreen_clock_color_code_accent2";
            public static final String LOCKSCREEN_CLOCK_COLOR_CODE_ACCENT3 = "lockscreen_clock_color_code_accent3";
            public static final String LOCKSCREEN_CLOCK_COLOR_CODE_TEXT1 = "lockscreen_clock_color_code_text1";
            public static final String LOCKSCREEN_CLOCK_COLOR_CODE_TEXT2 = "lockscreen_clock_color_code_text2";
            public static final String LOCKSCREEN_CLOCK_CUSTOM_USER_VALUE = "lockscreen_clock_custom_user";
            public static final String LOCKSCREEN_CLOCK_CUSTOM_DEVICE_VALUE = "lockscreen_clock_custom_device";
            public static final String LOCKSCREEN_CLOCK_CUSTOM_USER_IMAGE = "lockscreen_clock_custom_user_image";
            public static final String LOCKSCREEN_CLOCK_CUSTOM_IMAGE = "lockscreen_clock_custom_image_switch";
            public static final String LOCKSCREEN_CLOCK_DATE_FORMAT = "lockscreen_clock_custom_format";

            public static final String[] LOCKSCREEN_CLOCK_PREFS = {
                    LOCKSCREEN_CLOCK_SWITCH,
                    LOCKSCREEN_DESIGNER_MODE,
                    LOCKSCREEN_CLOCK_STYLE,
                    LOCKSCREEN_CLOCK_CUSTOM_COLOR_SWITCH,
                    LOCKSCREEN_CLOCK_CUSTOM_COLOR,
                    LOCKSCREEN_CLOCK_TOP_MARGIN,
                    LOCKSCREEN_CLOCK_BOTTOM_MARGIN,
                    LOCKSCREEN_CLOCK_CUSTOM_FONT,
                    LOCKSCREEN_CLOCK_TEXT_SCALING,
                    LOCKSCREEN_CLOCK_LINE_HEIGHT,
                    LOCKSCREEN_STOCK_CLOCK_RED_ONE,
                    LOCKSCREEN_STOCK_CLOCK_RED_ONE_COLOR,
                    LOCKSCREEN_CLOCK_COLOR_CODE_ACCENT1,
                    LOCKSCREEN_CLOCK_COLOR_CODE_ACCENT2,
                    LOCKSCREEN_CLOCK_COLOR_CODE_ACCENT3,
                    LOCKSCREEN_CLOCK_COLOR_CODE_TEXT1,
                    LOCKSCREEN_CLOCK_COLOR_CODE_TEXT2,
                    LOCKSCREEN_CLOCK_CUSTOM_IMAGE,
                    LOCKSCREEN_CLOCK_CUSTOM_USER_IMAGE,
                    LOCKSCREEN_CLOCK_DATE_FORMAT
            };
        }

        public static class LockscreenWidgets {
            // UI
            public static final String MAIN_WIDGET_1_KEY = "main_custom_widgets1";
            public static final String MAIN_WIDGET_2_KEY = "main_custom_widgets2";
            public static final String EXTRA_WIDGET_1_KEY = "custom_widgets1";
            public static final String EXTRA_WIDGET_2_KEY = "custom_widgets2";
            public static final String EXTRA_WIDGET_3_KEY = "custom_widgets3";
            public static final String EXTRA_WIDGET_4_KEY = "custom_widgets4";

            public static final String LOCKSCREEN_WIDGETS_ENABLED = "lockscreen_widgets_enabled";
            public static final String LOCKSCREEN_WIDGETS_DEVICE_WIDGET = "lockscreen_device_widget";
            public static final String LOCKSCREEN_WIDGETS_DEVICE_WIDGET_STYLE = "lockscreen_device_widget_style";
            public static final String LOCKSCREEN_WIDGETS_DEVICE_WIDGET_LIQUID_GLASS = "lockscreen_device_widget_liquid_glass";
            public static final String LOCKSCREEN_WIDGETS = "lockscreen_widgets";
            public static final String LOCKSCREEN_WIDGETS_EXTRAS = "lockscreen_widgets_extras";

            // Customizations
            // Device Widget
            public static final String LOCKSCREEN_WIDGETS_DEVICE_WIDGET_CUSTOM_COLOR_SWITCH = "lockscreen_device_widget_custom_color";
            public static final String LOCKSCREEN_WIDGETS_DEVICE_WIDGET_LINEAR_COLOR = "lockscreen_device_widget_linear_progress_color";
            public static final String LOCKSCREEN_WIDGETS_DEVICE_WIDGET_CIRCULAR_COLOR = "lockscreen_device_widget_circular_progress_color";
            public static final String LOCKSCREEN_WIDGETS_DEVICE_WIDGET_TEXT_COLOR = "lockscreen_device_widget_text_color";
            public static final String LOCKSCREEN_WIDGETS_DEVICE_WIDGET_DEVICE = "lockscreen_device_widget_device_name";
            public static final String LOCKSCREEN_WIDGETS_CUSTOM_DEVICE = "lockscreen_device_widgets_list";

            // Custom Widgets Colors
            public static final String LOCKSCREEN_WIDGETS_CUSTOM_COLOR = "lockscreen_widgets_custom_color";
            public static final String LOCKSCREEN_WIDGETS_BIG_ACTIVE = "lockscreen_widgets_big_active";
            public static final String LOCKSCREEN_WIDGETS_BIG_INACTIVE = "lockscreen_widgets_big_inactive";
            public static final String LOCKSCREEN_WIDGETS_SMALL_ACTIVE = "lockscreen_widgets_small_active";
            public static final String LOCKSCREEN_WIDGETS_SMALL_INACTIVE = "lockscreen_widgets_small_inactive";
            public static final String LOCKSCREEN_WIDGETS_BIG_ICON_ACTIVE = "lockscreen_widgets_big_icon_active";
            public static final String LOCKSCREEN_WIDGETS_BIG_ICON_INACTIVE = "lockscreen_widgets_big_icon_inactive";
            public static final String LOCKSCREEN_WIDGETS_SMALL_ICON_ACTIVE = "lockscreen_widgets_small_icon_active";
            public static final String LOCKSCREEN_WIDGETS_SMALL_ICON_INACTIVE = "lockscreen_widgets_small_icon_inactive";
            public static final String LOCKSCREEN_WIDGETS_SCALE = "widget_scale";
            public static final String LOCKSCREEN_WIDGETS_STYLE = "lockscreen_widgets_style";
            public static final String LOCKSCREEN_WIDGETS_TOP_MARGIN = "lockscreen_widgets_top_margin";

            // Weather Settings
            public static final String LOCKSCREEN_WIDGETS_WEATHER_SETTINGS = "weather_settings";

        }

        public static class LockscreenNowBar {
            public static final String NOW_BAR_ENABLED = "lockscreen_now_bar_enabled";
            public static final String NOW_BAR_BOTTOM_MARGIN = "lockscreen_now_bar_bottom_margin";
            public static final String NOW_BAR_SIDE_MARGIN = "lockscreen_now_bar_side_margin";
            public static final String NOW_BAR_WEATHER = "lockscreen_now_bar_weather";
            public static final String NOW_BAR_NOTIFICATIONS = "lockscreen_now_bar_notifications";
            public static final String NOW_BAR_GLASS = "lockscreen_now_bar_liquid_glass";
            public static final String NOW_BAR_GLASS_TINT = "lockscreen_now_bar_glass_tint";
            public static final String NOW_BAR_GLASS_RIM = "lockscreen_now_bar_glass_rim_tint";

            // Music
            public static final String NOW_BAR_MUSIC_EXTENDED_PLAYER = "lockscreen_now_bar_music_extended_player";
            public static final String NOW_BAR_MUSIC_EXTENDED_BACKGROUND = "lockscreen_now_bar_music_extended_background_mode";
            public static final String NOW_BAR_MUSIC_EXDENDED_MODE = "lockscreen_now_bar_music_extended_mode";
            public static final String NOW_BAR_MUSIC_EXTENDED_CLOCK = "lockscreen_now_bar_music_extended_player_show_clock";

            public static final String NOW_BAR_MUSIC_CLOCK_POSITION = "now_bar_music_clock_date_position";
            public static final String NOW_BAR_MUSIC_CLOCK_FORMAT = "now_bar_music_clock_date_format";
            public static final String NOW_BAR_MUSIC_CLOCK_TEXT_SCALING = "now_bar_music_clock_text_scaling";
            public static final String NOW_BAR_CLOCK_CUSTOM_FONT = "now_bar_music_clock_font_custom_enabled";
            public static final String NOW_BAR_CLOCK_TOP_MARGIN = "now_bar_music_clock_top_margin";

            // Battery
            public static final String NOW_BAR_BATTERY_CHARGING_ICON_SWITCH = "lockscreen_now_bar_battery_custom_icon_switch";
            public static final String NOW_BAR_BATTERY_CHARGING_ICON_STYLE = "lockscreen_now_bar_battery_custom_style";
            public static final String NOW_BAR_BATTERY_CUSTOM_COLORS = "lockscreen_now_bar_battery_custom_colors";
            public static final String NOW_BAR_BATTERY_COLOR_1 = "lockscreen_now_bar_battery_0_20";
            public static final String NOW_BAR_BATTERY_COLOR_2 = "lockscreen_now_bar_battery_21_30";
            public static final String NOW_BAR_BATTERY_COLOR_3 = "lockscreen_now_bar_battery_31_60";
            public static final String NOW_BAR_BATTERY_COLOR_4 = "lockscreen_now_bar_battery_61_100";
            public static final String NOW_BAR_BATTERY_INDICATE_FAST = "lockscreen_now_bar_battery_indicate_fastcharge";
            public static final String NOW_BAR_BATTERY_INDICATE_POWERSAVE = "lockscreen_now_bar_battery_indicate_powersave";
            public static final String NOW_BAR_BATTERY_FAST_COLOR = "lockscreen_now_bar_battery_fastcharge_color";
            public static final String NOW_BAR_BATTERY_POWERSAVE_COLOR = "lockscreen_now_bar_battery_powersave_color";
            public static final String NOW_BAR_BATTERY_TEXT_COLOR = "lockscreen_now_bar_battery_text_color";
            public static final String NOW_BAR_BATTERY_SHOW_VOLTAGE = "lockscreen_now_bar_battery_show_voltage";
            public static final String NOW_BAR_BATTERY_SHOW_TIME_REMAINING = "lockscreen_now_bar_battery_show_time_remaining";

            // Weather
            public static final String NOW_BAR_WEATHER_CUSTOM_COLORS = "lockscreen_now_bar_weather_custom_colors";
            public static final String NOW_BAR_WEATHER_BACKGROUND_COLOR = "lockscreen_now_bar_weather_background_color";
            public static final String NOW_BAR_WEATHER_TEXT_COLOR = "lockscreen_now_bar_weather_text_color";

            public static final String NOW_BAR_NOTIFICATION_IGNORE_SECURITY = "lockscreen_now_bar_notification_ignore_security";
            public static final String NOW_BAR_NOTIFICATION_CUSTOM_COLORS = "lockscreen_now_bar_notifications_custom_color";
            public static final String NOW_BAR_NOTIFICATION_USE_APP_ICON = "lockscreen_now_bar_notifications_use_app_icon";
            public static final String NOW_BAR_NOTIFICATION_BG_COLOR = "lockscreen_now_bar_notifications_bg_color";
            public static final String NOW_BAR_NOTIFICATION_1LINE_COLOR = "lockscreen_now_bar_notifications_1line_color";
            public static final String NOW_BAR_NOTIFICATION_2LINE_COLOR = "lockscreen_now_bar_notifications_2line_color";
            public static final String NOW_BAR_NOTIFICATION_ICON_COLOR = "lockscreen_now_bar_notification_icon_color";

            public static final String[] NOW_BAR_MUSIC_PREFS = {
                    NOW_BAR_MUSIC_EXTENDED_PLAYER,
                    NOW_BAR_MUSIC_EXTENDED_BACKGROUND,
                    NOW_BAR_MUSIC_EXDENDED_MODE,
                    NOW_BAR_MUSIC_EXTENDED_CLOCK,
                    NOW_BAR_MUSIC_CLOCK_POSITION,
                    NOW_BAR_MUSIC_CLOCK_TEXT_SCALING,
                    NOW_BAR_MUSIC_CLOCK_FORMAT,
                    NOW_BAR_CLOCK_CUSTOM_FONT,
                    NOW_BAR_CLOCK_TOP_MARGIN
            };

            public static final String[] NOW_BAR_BATTERY_PREFS =  {
                    NOW_BAR_BATTERY_CHARGING_ICON_SWITCH,
                    NOW_BAR_BATTERY_CHARGING_ICON_STYLE,
                    NOW_BAR_BATTERY_CUSTOM_COLORS,
                    NOW_BAR_BATTERY_COLOR_1,
                    NOW_BAR_BATTERY_COLOR_2,
                    NOW_BAR_BATTERY_COLOR_3,
                    NOW_BAR_BATTERY_COLOR_4,
                    NOW_BAR_BATTERY_INDICATE_FAST,
                    NOW_BAR_BATTERY_INDICATE_POWERSAVE,
                    NOW_BAR_BATTERY_FAST_COLOR,
                    NOW_BAR_BATTERY_POWERSAVE_COLOR,
                    NOW_BAR_BATTERY_TEXT_COLOR,
                    NOW_BAR_BATTERY_SHOW_VOLTAGE,
                    NOW_BAR_BATTERY_SHOW_TIME_REMAINING
            };

            public static final String[] NOW_BAR_NOTIFICATIONS_PREFS = {
                NOW_BAR_NOTIFICATION_IGNORE_SECURITY,
                NOW_BAR_NOTIFICATION_CUSTOM_COLORS,
                NOW_BAR_NOTIFICATION_USE_APP_ICON,
                NOW_BAR_NOTIFICATION_BG_COLOR,
                NOW_BAR_NOTIFICATION_1LINE_COLOR,
                NOW_BAR_NOTIFICATION_2LINE_COLOR,
                NOW_BAR_NOTIFICATION_ICON_COLOR
            };

        }

        public static class LockscreenPeekNotifications {

            public static final String LOCKSCREEN_PEEK_NOTIFICATIONS_ENABLED = "lockscreen_peek_notifications";
            public static final String LOCKSCREEN_PEEK_NOTIFICATIONS_LOCATION = "peek_display_location";
            public static final String LOCKSCREEN_PEEK_NOTIFICATIONS_STYLE = "peek_display_style";
            public static final String LOCKSCREEN_PEEK_ICON_STYLE = "peek_display_icon_style";
            public static final String LOCKSCREEN_PEEK_ICON_BG_COLOR = "peek_image_background_color";
            public static final String LOCKSCREEN_PEEK_ICON_SIZE = "peek_display_icon_size";
            public static final String LOCKSCREEN_PEEK_ICON_MARGIN = "peek_display_icon_margin";
            public static final String LOCKSCREEN_PEEK_ICON_PADDING = "peek_display_icon_padding";
            public static final String LOCKSCREEN_PEEK_CARD_BG_COLOR = "peek_card_background_color";
            public static final String LOCKSCREEN_PEEK_CARD_TITLE_COLOR = "peek_title_color";
            public static final String LOCKSCREEN_PEEK_CARD_SUMMARY_COLOR = "peek_summary_color";
            public static final String LOCKSCREEN_PEEK_CARD_BUTTONS_COLOR = "peek_buttons_color";
            public static final String LOCKSCREEN_PEEK_CARD_TSX = "peek_top_sx_radius";
            public static final String LOCKSCREEN_PEEK_CARD_TDX = "peek_top_dx_radius";
            public static final String LOCKSCREEN_PEEK_CARD_BSX = "peek_bottom_sx_radius";
            public static final String LOCKSCREEN_PEEK_CARD_BDX = "peek_bottom_dx_radius";
            public static final String LOCKSCREEN_PEEK_TOP_MARGIN = "peek_top_margin";
            public static final String LOCKSCREEN_PEEK_USE_APP_ICON = "peek_use_app_icons";
            public static final String LOCKSCREEN_PEEK_IGNORE_SECURITY = "peek_ignore_security";
            public static final String LOCKSCREEN_PEEK_CLEAR_ALL_MODE = "peek_clear_all_mode";
            public static final String LOCKSCREEN_PEEK_CLEAR_ALL_COUNT = "peek_clear_all_count";

            public static final String[] LOCKSCREEN_PEEK_PREFS = {
                    LOCKSCREEN_PEEK_NOTIFICATIONS_ENABLED,
                    LOCKSCREEN_PEEK_NOTIFICATIONS_LOCATION,
                    LOCKSCREEN_PEEK_NOTIFICATIONS_STYLE,
                    LOCKSCREEN_PEEK_TOP_MARGIN,
                    LOCKSCREEN_PEEK_CARD_BG_COLOR,
                    LOCKSCREEN_PEEK_CARD_TITLE_COLOR,
                    LOCKSCREEN_PEEK_CARD_SUMMARY_COLOR,
                    LOCKSCREEN_PEEK_CARD_BUTTONS_COLOR,
                    LOCKSCREEN_PEEK_CARD_TSX,
                    LOCKSCREEN_PEEK_CARD_TDX,
                    LOCKSCREEN_PEEK_CARD_BSX,
                    LOCKSCREEN_PEEK_CARD_BDX,
                    LOCKSCREEN_PEEK_USE_APP_ICON,
                    LOCKSCREEN_PEEK_IGNORE_SECURITY,
                    // Icon Style
                    LOCKSCREEN_PEEK_ICON_BG_COLOR,
                    LOCKSCREEN_PEEK_ICON_STYLE,
                    LOCKSCREEN_PEEK_ICON_SIZE,
                    LOCKSCREEN_PEEK_ICON_MARGIN,
                    LOCKSCREEN_PEEK_ICON_PADDING,
                    // Clear all mode
                    LOCKSCREEN_PEEK_CLEAR_ALL_MODE,
                    LOCKSCREEN_PEEK_CLEAR_ALL_COUNT
            };

        }

        public static class DepthWallpaper {
            public static final String DEPTH_WALLPAPER_CATEGORY = "DWCategory";
            public static final String DEPTH_WALLPAPER_ENABLED = "DWallpaperEnabled";
            public static final String DEPTH_WALLPAPER_MODE = "DWMode";
            public static final String DEPTH_WALLPAPER_AI_STATUS = "DWAIStatus";
            public static final String DEPTH_WALLPAPER_OPACITY = "DWOpacity";
            public static final String DEPTH_WALLPAPER_BACKGROUND = "DWBackground";
            public static final String DEPTH_WALLPAPER_SUBJECT = "DWSubject";
            public static final String DEPTH_WALLPAPER_AOD = "DWShowOnAod";
            public static final String DEPTH_WALLPAPER_AOD_OPACITY = "DWAodOpacity";
        }

        // AOD
        public static class AodClock {
            public static final String AOD_CLOCK_SWITCH = "aod_custom_clock_switch";
            public static final String AOD_CLOCK_STYLE = "aod_custom_clock_style";
            public static final String AOD_CLOCK_CUSTOM_COLOR_SWITCH = "aod_custom_color_switch";
            public static final String AOD_CLOCK_LINE_HEIGHT = "aod_clock_line_height";
            public static final String AOD_CLOCK_CUSTOM_FONT = "aod_custom_font";
            public static final String AOD_CLOCK_TEXT_SCALING = "aod_text_scaling";
            public static final String AOD_CLOCK_COLOR_CODE_ACCENT1 = "aod_clock_color_code_accent1";
            public static final String AOD_CLOCK_COLOR_CODE_ACCENT2 = "aod_clock_color_code_accent2";
            public static final String AOD_CLOCK_COLOR_CODE_ACCENT3 = "aod_clock_color_code_accent3";
            public static final String AOD_CLOCK_COLOR_CODE_TEXT1 = "aod_clock_color_code_text1";
            public static final String AOD_CLOCK_COLOR_CODE_TEXT2 = "aod_clock_color_code_text2";
            public static final String AOD_CLOCK_CUSTOM_USER_VALUE = "aod_clock_custom_user";
            public static final String AOD_CLOCK_CUSTOM_DEVICE_VALUE = "aod_clock_custom_device";
            public static final String AOD_CLOCK_CUSTOM_USER_IMAGE = "aod_clock_custom_user_image";
            public static final String AOD_CLOCK_CUSTOM_IMAGE = "aod_clock_custom_image_switch";
            public static final String AOD_CLOCK_DATE_FORMAT = "aod_clock_custom_format";

        }

        public static class AodWeather {
            public static final String AOD_WEATHER = "AodWeather";

            public static final String AOD_WEATHER_SWITCH = "aod_weather_enabled";
            public static final String AOD_WEATHER_TEXT_SIZE = "aod_weather_text_size";
            public static final String AOD_WEATHER_IMAGE_SIZE = "aod_weather_image_size";
            public static final String AOD_WEATHER_UI_PREFS = "aod_weather_prefs";
            public static final String AOD_WEATHER_SHOW_LOCATION = "aod_weather_show_location";
            public static final String AOD_WEATHER_SHOW_CONDITION = "aod_weather_show_condition";
            public static final String AOD_WEATHER_HUMIDITY = "aod_weather_show_humidity";
            public static final String AOD_WEATHER_WIND = "aod_weather_show_wind";
            public static final String AOD_WEATHER_COLOR_CAT = "aod_weather_colors_prefs";
            public static final String AOD_WEATHER_CUSTOM_COLOR_SWITCH = "aod_weather_custom_color_switch";
            public static final String AOD_WEATHER_CUSTOM_COLOR = "aod_weather_custom_color";
            public static final String AOD_WEATHER_CENTERED = "aod_weather_centered";
            public static final String AOD_WEATHER_CUSTOM_MARGINS = "aod_weather_custom_margins";
            public static final String AOD_WEATHER_CUSTOM_MARGIN_LEFT = "aod_weather_margin_left";
            public static final String AOD_WEATHER_CUSTOM_MARGIN_TOP = "aod_weather_margin_top";
            public static final String AOD_WEATHER_CUSTOM_FONT_SWITH = "aod_weather_custom_font_enabled";

        }

        public static class AodEdgeLight {
            public static final String EDGE_LIGHT_ENABLED = "edge_light_enabled";
            public static final String EDGE_LIGHT_ALWAYS_TRIGGER_ON_PULSE = "edge_light_always_trigger_on_pulse";
            public static final String EDGE_LIGHT_RETICK = "edge_light_retick";
            public static final String EDGE_LIGHT_RETICK_DURATION = "edge_light_retick_duration";
            public static final String EDGE_LIGHT_COLOR_MODE = "edge_light_color_mode";
            public static final String EDGE_LIGHT_STYLE = "edge_light_style";
            public static final String EDGE_LIGHT_DRAW_BLUR = "edge_light_show_blur";
            public static final String EDGE_LIGHT_BLUR_TYPE = "edge_light_blur_type";
            public static final String EDGE_LIGHT_BLUR_MODE = "edge_light_blur_mode";
            public static final String EDGE_LIGHT_WIDTH = "edge_light_width";
            public static final String EDGE_LIGHT_CUSTOM_COLOR = "edge_light_custom_color";
        }

        public static class StatusbarNotificationPrefs {
            public static final String NOTIFICATIONS_SHOW_BUTTONS = "statusbar_notification_buttons";
            public static final String NOTIF_TRANSPARENCY = "statusbar_notification_transparency";
            public static final String NOTIF_TRANSPARENCY_VALUE = "statusbar_notification_transparency_value";
            public static final String NOTIFICATION_STYLE_PACK = "notification_style_pack";
            public static final String CUSTOMIZE_CLEAR_BUTTON = "customizeClearButton";
            public static final String CLEAR_BUTTON_BG_LINK_ACCENT = "linkBackgroundAccent";
            public static final String CLEAR_BUTTON_BG_COLOR = "clearButtonBgColor";
            public static final String CLEAR_BUTTON_ICON_LINK_ACCENT = "linkIconAccent";
            public static final String CLEAR_BUTTON_ICON_COLOR = "clearButtonIconColor";
            public static final String[] CLEAR_ALL_BUTTON_PREFS = {
                    CUSTOMIZE_CLEAR_BUTTON,
                    CLEAR_BUTTON_BG_LINK_ACCENT,
                    CLEAR_BUTTON_BG_COLOR,
                    CLEAR_BUTTON_ICON_LINK_ACCENT,
                    CLEAR_BUTTON_ICON_COLOR
            };
            public static final String CUSTOM_NOTIFICATION_APPS = "custom_notification_expansion";
        }

        public static class Statusbar {

            public static final String STATUSBAR_CLOCK_STYLE = "status_bar_clock";
            public static final String STATUSBAR_CLOCK_SIZE = "status_bar_clock_size";
            public static final String STATUSBAR_CLOCK_EXTRA_PADDING = "status_bar_clock_padding";
            public static final String STATUSBAR_CLOCK_COLOR_SWITCH = "status_bar_custom_clock_color";
            public static final String STATUSBAR_CLOCK_COLOR = "status_bar_clock_color";
            public static final String STATUSBAR_DT_SLEEP = "double_tap_sleep_statusbar";
            public static final String STATUSBAR_BRIGHTNESS = "brightness_control";
            public static final String STATUSBAR_PADDING_ENABLED = "statusbar_padding_enabled";
            public static final String STATUSBAR_PADDING_TOP = "statusbar_top_padding";
            public static final String STATUSBAR_PADDING_SIDE = "statusbarPaddings";
            public static final String STATUSBAR_LOGO_SWITCH = "statusbar_logo";
            public static final String STATUSBAR_LOGO_STYLE = "statusbar_logo_style";
            public static final String STATUSBAR_LOGO_POSITION = "statusbar_logo_position";
            public static final String STATUSBAR_LOGO_SIZE = "statusbar_logo_size";
            public static final String STATUSBAR_LOGO_APPLY_TINT = "statusbar_logo_tint";

        }

        public static final String ADAPTIVE_PLAYBACK_ENABLED = "sound_adaptive_playback_main_switch";
        public static final String ADAPTIVE_PLAYBACK_TIMEOUT = "adaptive_playback_timeout";

        public static final String SELECTED_TOAST_FRAME = "selectedToastFrame";
        public static final String NOTIFICATION_CORNER_RADIUS = "notification_corner_radius";

    }

    public static class Weather {
        public static final String WEATHER_ICON_PACK = "weather_icon_pack";
        public static final String WEATHER_UPDATE_INTERVAL = "weather_update_interval";
        public static final String WEATHER_PROVIDER = "weather_provider";
        public static final String WEATHER_OWM_KEY = "owm_key";
        public static final String WEATHER_YANDEX_KEY = "yandex_key";
        public static final String WEATHER_UNITS = "weather_units";
        public static final String WEATHER_CUSTOM_LOCATION = "weather_custom_location_switch";
    }

    public static class LockscreenWeather {
        public static final String LOCKSCREEN_WEATHER = "LockscreenWeather";

        public static final String LOCKSCREEN_WEATHER_SWITCH = "lockscreen_weather_enabled";
        public static final String LOCKSCREEN_WEATHER_TEXT_SIZE = "weather_text_size";
        public static final String LOCKSCREEN_WEATHER_IMAGE_SIZE = "weather_image_size";
        public static final String LOCKSCREEN_WEATHER_UI_PREFS = "lockscreen_weather_prefs";
        public static final String LOCKSCREEN_WEATHER_SHOW_LOCATION = "weather_show_location";
        public static final String LOCKSCREEN_WEATHER_SHOW_CONDITION = "weather_show_condition";
        public static final String LOCKSCREEN_WEATHER_HUMIDITY = "weather_show_humidity";
        public static final String LOCKSCREEN_WEATHER_WIND = "weather_show_wind";
        public static final String LOCKSCREEN_WEATHER_CUSTOM_COLOR_SWITCH = "weather_custom_color_switch";
        public static final String LOCKSCREEN_WEATHER_CUSTOM_COLOR_CAT = "lockscreen_weather_colors_prefs";
        public static final String LOCKSCREEN_WEATHER_CUSTOM_COLOR = "weather_custom_color";
        public static final String LOCKSCREEN_WEATHER_CENTERED = "weather_centered";
        public static final String LOCKSCREEN_WEATHER_CUSTOM_MARGINS = "weather_custom_margins";
        public static final String LOCKSCREEN_WEATHER_CUSTOM_MARGIN_LEFT = "weather_margin_left";
        public static final String LOCKSCREEN_WEATHER_CUSTOM_MARGIN_TOP = "weather_margin_top";
        public static final String LOCKSCREEN_WEATHER_BACKGROUND = "weather_background";
        public static final String LOCKSCREEN_WEATHER_CUSTOM_FONT_SWITCH = "ls_weather_custom_font_enabled";

        public static final String[] LOCKSCREEN_WEATHER_PREFS = {
                LOCKSCREEN_WEATHER_SWITCH,
                WEATHER_UPDATE_INTERVAL,
                WEATHER_PROVIDER,
                WEATHER_OWM_KEY,
                WEATHER_UNITS,
                WEATHER_CUSTOM_LOCATION,
                WEATHER_ICON_PACK,
                LOCKSCREEN_WEATHER_TEXT_SIZE,
                LOCKSCREEN_WEATHER_IMAGE_SIZE,
                LOCKSCREEN_WEATHER_HUMIDITY,
                LOCKSCREEN_WEATHER_WIND,
                LOCKSCREEN_WEATHER_SHOW_LOCATION,
                LOCKSCREEN_WEATHER_SHOW_CONDITION,
                LOCKSCREEN_WEATHER_CUSTOM_COLOR_SWITCH,
                LOCKSCREEN_WEATHER_CUSTOM_COLOR,
                LOCKSCREEN_WEATHER_BACKGROUND,
                LOCKSCREEN_WEATHER_CUSTOM_FONT_SWITCH
        };

        public static final String[] LOCKSCREEN_WEATHER_MARGINS = {
                LOCKSCREEN_WEATHER_CUSTOM_MARGINS,
                LOCKSCREEN_WEATHER_CUSTOM_MARGIN_LEFT,
                LOCKSCREEN_WEATHER_CUSTOM_MARGIN_TOP
        };

    }

    public static final class SoundPrefs {

        // Volume Panel
        public static final String VOLUME_PANEL_TIMEOUT = "volume_dialog_timeout";
        public static final String VOLUME_PANEL_DISABLE_WARNING = "volume_disable_volume_warning";
        public static final String VOLUME_PANEL_CUSTOMIZE_PROGRESS = "volume_panel_seekbar_color_enabled";
        public static final String VOLUME_PANEL_CUSTOMIZE_BG = "volume_panel_seekbar_bg_color_enabled";
        public static final String VOLUME_PANEL_PROGRESS_LINK_PRIMARY = "volume_panel_seekbar_link_primary";
        public static final String VOLUME_PANEL_PROGRESS_COLOR = "volume_panel_seekbar_color";
        public static final String VOLUME_PANEL_BG_COLOR = "volume_panel_seekbar_bg_color";
        public static final String VOLUME_PANEL_CUSTOM_RADIUS_ENABLED = "volume_panel_seekbar_custom_radius";
        public static final String VOLUME_PANEL_CUSTOM_RADIUS = "volume_panel_seekbar_radius";

        public static final String PULSE_NAVBAR = "navbar_pulse_enabled";
        public static final String PULSE_LOCKSCREEN = "lockscreen_pulse_enabled";
        public static final String PULSE_AMBIENT = "ambient_pulse_enabled";
        public static final String PULSE_RENDER_STYLE = "pulse_render_style";
        public static final String PULSE_SMOOTHING = "pulse_smoothing_enabled";
        public static final String PULSE_COLOR_MODE = "pulse_color_mode";
        public static final String PULSE_COLOR_USER = "pulse_color_user";
        public static final String PULSE_LAVA_SPEED = "pulse_lavalamp_speed";

        // Fading Blocks
        public static final String PULSE_EMPTY_BLOCK_SIZE = "pulse_empty_block_size";
        public static final String PULSE_CUSTOM_DIMEN = "pulse_custom_dimen";
        public static final String PULSE_CUSTOM_DIV = "pulse_custom_div";
        public static final String PULSE_FILLED_BLOCK_SIZE = "pulse_filled_block_size";
        public static final String PULSE_FUDGE_FACTOR = "pulse_custom_fudge_factor";

        // Solid Blocks
        public static final String PULSE_SOLID_UNITS_ROUNDED = "pulse_solid_units_rounded";
        public static final String PULSE_SOLID_UNITS_OPACITY = "pulse_solid_units_opacity";
        public static final String PULSE_SOLID_UNITS_COUNT = "pulse_solid_units_count";
        public static final String PULSE_SOLID_FUDGE_FACTOR = "pulse_solid_fudge_factor";
        public static final String PULSE_CENTER_MIRRORED = "pulse_center_mirrored";
        public static final String PULSE_VERTICAL_MIRROR = "pulse_vertical_mirror";
        public static final String PULSE_GRAVITY = "pulse_gravity";
        public static final String PULSE_LINE_SHOW_FLASH = "pulse_line_show_flash";
        public static final String PULSE_LINE_WAVE_STROKE = "pulse_line_wave_stroke";
        public static final String PULSE_LINE_WAVE_OPACITY = "pulse_line_wave_opacity";

        public static final String[] PULSE_PREFS = {
                PULSE_NAVBAR,
                PULSE_LOCKSCREEN,
                PULSE_AMBIENT,
                PULSE_RENDER_STYLE,
                PULSE_SMOOTHING,
                PULSE_COLOR_MODE,
                PULSE_COLOR_USER,
                PULSE_LAVA_SPEED,
                PULSE_EMPTY_BLOCK_SIZE,
                PULSE_CUSTOM_DIMEN,
                PULSE_CUSTOM_DIV,
                PULSE_FILLED_BLOCK_SIZE,
                PULSE_FUDGE_FACTOR,
                PULSE_SOLID_UNITS_ROUNDED,
                PULSE_SOLID_UNITS_OPACITY,
                PULSE_SOLID_UNITS_COUNT,
                PULSE_SOLID_FUDGE_FACTOR,
                PULSE_CENTER_MIRRORED,
                PULSE_VERTICAL_MIRROR,
                PULSE_GRAVITY,
                PULSE_LINE_SHOW_FLASH,
                PULSE_LINE_WAVE_STROKE,
                PULSE_LINE_WAVE_OPACITY
        };
    }

    // Actions
    public static final String ACTION_XPOSED_CONFIRMED = BuildConfig.APPLICATION_ID + ".ACTION_XPOSED_CONFIRMED_OC";
    public static final String ACTION_XPOSED_NOT_FOUND = BuildConfig.APPLICATION_ID + ".ACTION_XPOSED_NOT_FOUND_OC";
    public static final String ACTION_CHECK_XPOSED_ENABLED = BuildConfig.APPLICATION_ID + ".ACTION_CHECK_XPOSED_ENABLED_OC";
    public static final String ACTION_AUTH_SUCCESS_SHOW_ADVANCED_REBOOT = BuildConfig.APPLICATION_ID + ".ACTION_AUTH_SUCCESS_SHOW_ADVANCED_REBOOT_OC";
    public static final String ACTION_SETTINGS_CHANGED = BuildConfig.APPLICATION_ID + ".ACTION_SETTINGS_CHANGED_OC";
    public static final String REMOTE_PREFS_GROUP = "oc_remote";
    public static final String ACTIONS_QS_CLOCK_FONT_CHANGEG = BuildConfig.APPLICATION_ID + ".ACTIONS_QS_CLOCK_FONT_CHANGEG_OC";
    public static final String ACTIONS_QS_CLOCK_USER_IMAGE_CHANGED = BuildConfig.APPLICATION_ID + ".ACTIONS_QS_CLOCK_USER_IMAGE_CHANGED_OC";
    public static final String ACTIONS_BOOT_COMPLETED = BuildConfig.APPLICATION_ID + ".ACTIONS_BOOT_COMPLETED";
    public static final String ACTIONS_USER_UNLOCKED = BuildConfig.APPLICATION_ID + ".ACTIONS_USER_UNLOCKED";
    public static final String ACTION_TILE_REMOVED = BuildConfig.APPLICATION_ID + ".ACTION_TILE_REMOVED_OC";
    public static final String ACTION_WEATHER_INFLATED = BuildConfig.APPLICATION_ID + ".ACTION_WEATHER_INFLATED_OC";
    public static final String ACTIONS_QS_PHOTO_CHANGED = BuildConfig.APPLICATION_ID + ".ACTIONS_QS_PHOTO_CHANGED_OC";
    public static final String ACTIONS_QS_PHOTO_RADIUS_CHANGED = BuildConfig.APPLICATION_ID + ".ACTIONS_QS_PHOTO_RADIUS_CHANGED";
    public static final String ACTION_INTENT_SCREENSHOT = BuildConfig.APPLICATION_ID + ".ACTIONS_SCREENSHOT_OC";
    public static final String ACTION_INTENT_SCREENSHOT_PARTIAL = BuildConfig.APPLICATION_ID + ".ACTIONS_SCREENSHOT_PARTIAL_OC";
    public static final String ACTION_INTENT_SCREENSHOT_SCROLL = BuildConfig.APPLICATION_ID + ".ACTIONS_SCREENSHOT_SCROLL_OC";
    public static final String ACTION_INTENT_KILL_APP = BuildConfig.APPLICATION_ID + ".ACTIONS_KILL_APP_OC";
    public static final String ACTION_INTENT_RINGER_TIP = BuildConfig.APPLICATION_ID + ".ACTIONS_RINGER_TIP";
    public static final String ACTION_INTENT_FLASHLIGHT_TIP = BuildConfig.APPLICATION_ID + "ACTION_FLASHLIGHT_TIP";
    public static final String ACTION_DEPTH_BACKGROUND_CHANGED = BuildConfig.APPLICATION_ID + ".ACTIONS_DEPTH_BACKGROUND_CHANGED_OC";
    public static final String ACTION_DEPTH_SUBJECT_CHANGED = BuildConfig.APPLICATION_ID + ".ACTIONS_DEPTH_SUBJECT_CHANGED_OC";
    public static final String ACTIONS_MEMC_FEATURE_GET = BuildConfig.APPLICATION_ID + ".ACTIONS_MEMC_FEATURE_GET_OC";
    public static final String ACTIONS_MEMC_FEATURE_RECEIVED = BuildConfig.APPLICATION_ID + ".ACTIONS_MEMC_FEATURE_RECEIVED_OC";
    public static final String ACTIONS_AOD_INVALIDATE_DEPTH = BuildConfig.APPLICATION_ID + ".ACTIONS_AOD_INVALIDATE_DEPTH";
    public static final String ACTIONS_TOGGLE_PANEL = BuildConfig.APPLICATION_ID + ".ACTIONS_TOGGLE_PANEL";
    public static final String ACTIONS_TOGGLE_ONE_HANDED = BuildConfig.APPLICATION_ID + ".ACTIONS_TOGGLE_ONE_HANDED";
    public static final String ACTIONS_OPEN_QUICK_SETTINGS = BuildConfig.APPLICATION_ID + ".ACTIONS_OPEN_QUICK_SETTINGS";
    public static final String ACTIONS_SWITCH_APP = BuildConfig.APPLICATION_ID + ".ACTIONS_SWITCH_APP";
    public static final String ACTIONS_OVERRIDE_BACK = BuildConfig.APPLICATION_ID + ".ACTIONS_OVERRIDE_BACK";
    public static final String ACTIONS_NOW_BAR_EXPANDED_CHANGED = BuildConfig.APPLICATION_ID + ".ACTIONS_NOW_BAR_EXPANDED_CHANGED";

    // AI Plugin
    public static final String ACTION_EXTRACT_SUBJECT = "it.dhd.oxygencustomizer.aiplugin.ACTION_EXTRACT_SUBJECT";
    public static final String ACTION_EXTRACT_SUCCESS = "it.dhd.oxygencustomizer.aiplugin.ACTION_EXTRACT_SUCCESS";
    public static final String ACTION_EXTRACT_FAILURE = "it.dhd.oxygencustomizer.aiplugin.ACTION_EXTRACT_FAILURE";

    // AI Plugin Extras
    public static final String PLUGIN_URL = "https://github.com/DHD2280/Oxygen-Customizer-AI-Plugin/releases/latest/";

    public static final String XPOSED_RESOURCE_TEMP_DIR = Environment.getExternalStorageDirectory() + "/.oxygen_customizer";
    public static final String HEADER_IMAGE_DIR = XPOSED_RESOURCE_TEMP_DIR + "/header_image.png";
    public static final String HEADER_CLOCK_USER_IMAGE = XPOSED_RESOURCE_TEMP_DIR + "/header_clock_user_image.png";
    public static final String HEADER_CLOCK_FONT_DIR = XPOSED_RESOURCE_TEMP_DIR + "/header_clock_font.ttf";
    public static final String LOCKSCREEN_CLOCK_IMAGES = XPOSED_RESOURCE_TEMP_DIR + "/lockscreen_clock/images";
    public static final String LOCKSCREEN_CLOCK_FONTS = XPOSED_RESOURCE_TEMP_DIR + "/lockscreen_clock/fonts";
    public static final String[] XPOSED_RESOURCE_DIRS = new String[]{
            XPOSED_RESOURCE_TEMP_DIR,
            LOCKSCREEN_CLOCK_IMAGES,
            LOCKSCREEN_CLOCK_FONTS
    };
    public static final String LOCKSCREEN_CLOCK_FONT_DIR = XPOSED_RESOURCE_TEMP_DIR + "/lockscreen_clock_font.ttf";
    public static final String LOCKSCREEN_USER_IMAGE = XPOSED_RESOURCE_TEMP_DIR + "/lockscreen_user_image.png";
    public static final String LOCKSCREEN_CUSTOM_IMAGE = XPOSED_RESOURCE_TEMP_DIR + "/lockscreen_custom_image.png";
    public static final String LOCKSCREEN_WEATHER_CUSTOM_FONT = XPOSED_RESOURCE_TEMP_DIR + "/lockscreen_weather_custom_font.ttf";
    public static final String AOD_WEATHER_CUSTOM_FONT = XPOSED_RESOURCE_TEMP_DIR + "/aod_weather_custom_font.ttf";
    public static final String AOD_USER_IMAGE = XPOSED_RESOURCE_TEMP_DIR + "/aod_user_image.png";
    public static final String AOD_CUSTOM_IMAGE = XPOSED_RESOURCE_TEMP_DIR + "/aod_custom_image.png";
    public static final String AOD_CLOCK_FONT_DIR = XPOSED_RESOURCE_TEMP_DIR + "/aod_clock_font.ttf";
    public static final String LOCKSCREEN_FINGERPRINT_FILE = XPOSED_RESOURCE_TEMP_DIR + "/lockscreen_fp_icon.png";
    public static final String QS_PHOTO_DIR = XPOSED_RESOURCE_TEMP_DIR + "/qs_photo.png";
    public static final String QS_PHOTO_SHOWCASE_FILES = XPOSED_RESOURCE_TEMP_DIR + "/qs_photo_%s.png";
    public static final String SETTINGS_OTA_CARD_DIR = XPOSED_RESOURCE_TEMP_DIR + "/settings_ota_card.png";
    public static final String NOW_BAR_CLOCK_FONT_FILE = XPOSED_RESOURCE_TEMP_DIR + "/now_bar_music_clock_font.ttf";
    public static final String STATUSBAR_LOGO_FILE = XPOSED_RESOURCE_TEMP_DIR + "/statusbar_logo_file.png";

    public static final String OPLUS_FEATURE_XML = "\t<oplus-feature name=\"%s\" />";

    // Oplus Features
    public static final String OPLUS_POCKET_STUDIO_FEATURE = "oplus.software.pocketstudio.support";

    // MEMC
    public static final String SETTINGS_SECURE_IRIS5_SWITCH = "osie_iris5_switch";
    public static final String SETTINGS_SECURE_OSIE_MOTION_FLUENCY_SWITCH = "osie_motion_fluency_switch";
    public static final String SETTINGS_SECURE_OSIE_MOTION_VALUE = "osie_motion_value";
    public static final String SETTINGS_SECURE_OSIE_VIDEO_SWITCH = "osie_video_display_switch";
    public static final Set<String> OPLUS_MEMC_FEATURES = new HashSet<>(Arrays.asList(
            "oplus.software.display.pixelworks_enable",
            "oplus.software.display.iris_enable",
            "oplus.software.display.memc_enable",
            "oplus.software.display.game.memc_enable"
    ));

    // Resource names
    public static final String LOCKSCREEN_CLOCK_LAYOUT = "preview_lockscreen_clock_";
    public static final String AOD_CLOCK_LAYOUT = "preview_aod_clock_";
    public static final String HEADER_CLOCK_LAYOUT = "preview_header_clock_";

    public static final String CLOCK_TAG = "clock";
    public static final String DATE_TAG = "date";
    public static final String DEPTH_BG_TAG = "depth_bg";
    public static final String DEPTH_SUBJECT_TAG = "depth_subject";
    public static final String ALBUM_ART_TAG = "album_art";

    // Chip Style
    public static String getStyle(String key) {
        return key + "_STYLE";
    }
    public static String getUseAccentColor(String key) {
        return key + "_USE_ACCENT_COLOR";
    }
    public static String getUseAccentColorStroke(String key) {
        return key + "_USE_ACCENT_COLOR_STROKE";
    }
    public static String getUseGradient(String key) {
        return key + "_USE_GRADIENT";
    }
    public static String getGradientNum(String key, int num) {
        return key + "_GRADIENT_" + num;
    }
    public static String getGradientOrientation(String key) {
        return key + "_GRADIENT_ORIENTATION";
    }
    public static String getStrokeWidth(String key) {
        return key + "_STROKE_WIDTH";
    }
    public static String getStrokeColor(String key) {
        return key + "_STROKE_COLOR";
    }
    public static String getRoundedCorners(String key) {
        return key + "_ROUNDED_CORNERS";
    }
    public static String getTopSxR(String key) {
        return key + "_TOP_LEFT_RADIUS";
    }
    public static String getTopDxR(String key) {
        return key + "_TOP_RIGHT_RADIUS";
    }
    public static String getBottomSxR(String key) {
        return key + "_BOTTOM_LEFT_RADIUS";
    }
    public static String getBottomDxR(String key) {
        return key + "_BOTTOM_RIGHT_RADIUS";
    }
    public static String getMarginSx(String key) {
        return key + "_MARGIN_LEFT";
    }
    public static String getMarginDx(String key) {
        return key + "_MARGIN_RIGHT";
    }
    public static String getMarginTop(String key) {
        return key + "_MARGIN_TOP";
    }
    public static String getMarginBottom(String key) {
        return key + "_MARGIN_BOTTOM";
    }
    public static String getPaddingSx(String key) {
        return key + "_PADDING_LEFT";
    }
    public static String getPaddingDx(String key) {
        return key + "_PADDING_RIGHT";
    }
    public static String getPaddingTop(String key) {
        return key + "_PADDING_TOP";
    }
    public static String getPaddingBottom(String key) {
        return key + "_PADDING_BOTTOM";
    }

    public static String getLockScreenSubjectCachePath() {
        return Environment.getExternalStorageDirectory() + "/.oxygen_customizer/lswt.png";
    }

    public static String getLockScreenBitmapCachePath() {
        return Environment.getExternalStorageDirectory() + "/.oxygen_customizer/lsw.jpg";
    }

    // Settings Icons Prefs
    public static String SELECTED_SETTINGS_ICONS_SET = "selectedSettingsIconsSet";
    public static String SELECTED_SETTINGS_ICONS_COLOR = "selectedSettignsIconsColor";
    public static String SELECTED_SETTINGS_ICONS_BG_COLOR = "selectedSettignsIconsBgColor";
    public static String SELECTED_SETTINGS_ICONS_BG_SHAPE = "selectedSettignsIconsBgShape";
    public static String SELECTED_SETTINGS_ICONS_BG_SOLID = "selectedSettignsIconsBgSolid";

}
