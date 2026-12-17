package it.dhd.oxygencustomizer.xposed;

import static it.dhd.oxygencustomizer.utils.Constants.Packages.SYSTEM_UI;

import android.os.Build;

import java.util.ArrayList;
import java.util.List;

import it.dhd.oxygencustomizer.utils.Constants;
import it.dhd.oxygencustomizer.xposed.hooks.HookTester;
import it.dhd.oxygencustomizer.xposed.hooks.framework.Buttons;
import it.dhd.oxygencustomizer.xposed.hooks.framework.DarkMode;
import it.dhd.oxygencustomizer.xposed.hooks.framework.MemcEnhancer;
import it.dhd.oxygencustomizer.xposed.hooks.framework.OplusStartingWindowManager;
import it.dhd.oxygencustomizer.xposed.hooks.framework.PackageManager;
import it.dhd.oxygencustomizer.xposed.hooks.framework.PanoramaUnlock;
import it.dhd.oxygencustomizer.xposed.hooks.framework.SleepOnFlat;
import it.dhd.oxygencustomizer.xposed.hooks.launcher.CustomNavGestures;
import it.dhd.oxygencustomizer.xposed.hooks.launcher.DockBackground;
import it.dhd.oxygencustomizer.xposed.hooks.launcher.InfiniteScroll;
import it.dhd.oxygencustomizer.xposed.hooks.launcher.Launcher;
import it.dhd.oxygencustomizer.xposed.hooks.launcher.RecentsMenu;
import it.dhd.oxygencustomizer.xposed.hooks.launcher.ThemedIcons;
import it.dhd.oxygencustomizer.xposed.hooks.pscanvas.BoundlessView;
import it.dhd.oxygencustomizer.xposed.hooks.settings.CustomShortcut;
import it.dhd.oxygencustomizer.xposed.hooks.settings.DarkModeSettings;
import it.dhd.oxygencustomizer.xposed.hooks.settings.MemcEnabler;
import it.dhd.oxygencustomizer.xposed.hooks.settings.OtaCard;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.AdaptivePlayback;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.AudioDataProvider;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.BatteryDataProvider;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.CaffeineTile;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.ControllersProvider;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.FeatureOption;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.FluidMusic;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.IconPacks;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.MediaPlayerObserver;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.MiscMods;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.NotificationStylePacks;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.QsStylePacks;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.OpDrawableUtils;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.OpUtils;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.PanelAnimationListener;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.PulseViewHook;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.QsStyleObserver;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.SettingsLibUtilsProvider;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.SuperPowerSaveObserver;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.SystemNotificationListener;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.ThemeEnabler;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.ThermalProvider;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.VolumePanel;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.advancedreboot.AdvancedReboot;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.aod.AodClock;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.aod.AodDepthSubject;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.aod.AodEdgeLight;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.aod.AodWeather;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.AlbumArtLockscreen;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.DepthWallpaper;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.KeyguardPinScrambler;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.Lockscreen;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.LockscreenClock;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.LockscreenNowBar;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.LockscreenPeekDisplay;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.LockscreenThirdPartyWidgets;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.LockscreenWeather;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.LockscreenWidgets;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.navbar.GestureNavbarManager;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.BatteryBar;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.BatteryStyleManager;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.HeaderClock;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.HeaderImage;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.NotificationTransparency;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.NotificationVanillaIceCream;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.QSTiles;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.QSTransparency;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.QsMenuItems;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.QsTileCustomization;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.QsWidgets;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.SeparateQsCustomization;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.StatusbarClock;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.StatusbarIcons;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.StatusbarLogo;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.StatusbarMods;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.statusbar.StatusbarNotification;

public class ModPacks {

    public static boolean usesRemotePrefs(String packageName) {
        return Constants.Packages.PSCANVAS.equals(packageName);
    }

    public static List<Class<? extends FrameworkMods>> getEarlyFrameworkMods() {
        return List.of(PanoramaUnlock.class);
    }

    public static ArrayList<Class<? extends XposedMods>> getMods(String packageName) {
        ArrayList<Class<? extends XposedMods>> modPacks = new ArrayList<>();

        //Should be loaded before others
        modPacks.add(HookTester.class);
        modPacks.add(SettingsLibUtilsProvider.class);

        switch (packageName) {
            case Constants.Packages.FRAMEWORK -> {
                modPacks.add(Buttons.class);
                modPacks.add(DarkMode.class);
                modPacks.add(OplusStartingWindowManager.class);
                modPacks.add(MemcEnhancer.class);
                modPacks.add(SleepOnFlat.class);
                modPacks.add(PackageManager.class);
            }
            case SYSTEM_UI -> {
                if (!XPLauncher.isChildProcess) {
                    modPacks.add(IconPacks.class);
                    // Caffeine Tile
                    modPacks.add(CaffeineTile.class);

                    // Super Power Saver Observer
                    modPacks.add(SuperPowerSaveObserver.class);

                    // Theme Enabler
                    modPacks.add(ThemeEnabler.class);

                    // Thermal Provider
                    modPacks.add(ThermalProvider.class);

                    // Controllers Provider
                    modPacks.add(ControllersProvider.class);
                    if (Build.VERSION.SDK_INT >= 36) {
                        modPacks.add(PanelAnimationListener.class);
                    }

                    // Notification Listener
                    modPacks.add(SystemNotificationListener.class);

                    // Battery Data Provider
                    modPacks.add(BatteryDataProvider.class);

                    // Audio Data Provider
                    modPacks.add(AudioDataProvider.class);
                    modPacks.add(MediaPlayerObserver.class);

                    // System Classes We need
                    modPacks.add(OpUtils.class);
                    modPacks.add(OpDrawableUtils.class);

                    // Oplus Feature Enabler
                    modPacks.add(FeatureOption.class);

                    // Qs and Notification style
                    modPacks.add(QsStyleObserver.class);

                    // Advanced Reboot
                    modPacks.add(AdvancedReboot.class);

                    // AOD
                    modPacks.add(AodClock.class);
                    modPacks.add(AodWeather.class);
                    modPacks.add(AodDepthSubject.class);
                    modPacks.add(AodEdgeLight.class);

                    // Statusbar
                    modPacks.add(StatusbarMods.class);
                    modPacks.add(StatusbarNotification.class);
                    modPacks.add(StatusbarClock.class);
                    modPacks.add(StatusbarIcons.class);
                    modPacks.add(BatteryBar.class);
                    modPacks.add(BatteryStyleManager.class);
                    modPacks.add(StatusbarLogo.class);
                    modPacks.add(NotificationTransparency.class);
                    modPacks.add(NotificationVanillaIceCream.class);
                    modPacks.add(NotificationStylePacks.class);
                    // QS
                    modPacks.add(HeaderImage.class); // Load first QS Header Image since we have to check ScrimView Alpha before set by QS Transparency
                    modPacks.add(DepthWallpaper.class); // Load first Depth Wallpaper since we have to check ScrimView Alpha before set by QS Transparency
                    modPacks.add(HeaderClock.class);
                    modPacks.add(QSTransparency.class);
                    modPacks.add(QSTiles.class);
                    modPacks.add(QsTileCustomization.class);
                    modPacks.add(QsStylePacks.class);
                    modPacks.add(SeparateQsCustomization.class);
                    modPacks.add(QsWidgets.class);
                    modPacks.add(QsMenuItems.class);

                    // Pulse View
                    modPacks.add(PulseViewHook.class);

                    // Lockscreen
                    modPacks.add(KeyguardPinScrambler.class);
                    modPacks.add(Lockscreen.class);
                    modPacks.add(LockscreenClock.class);
                    modPacks.add(LockscreenWidgets.class);
                    if (Build.VERSION.SDK_INT >= 36) {
                        modPacks.add(LockscreenThirdPartyWidgets.class);
                    }
                    modPacks.add(LockscreenWeather.class);
                    modPacks.add(AlbumArtLockscreen.class);
                    modPacks.add(LockscreenNowBar.class);
                    modPacks.add(LockscreenPeekDisplay.class);

                    // Volume Panel
                    modPacks.add(VolumePanel.class);

                    modPacks.add(GestureNavbarManager.class);
                    modPacks.add(AdaptivePlayback.class);

                    // Fluid Music Settings
                    modPacks.add(FluidMusic.class);

                    modPacks.add(MiscMods.class);
                }
            }
            case Constants.Packages.SETTINGS -> {
                modPacks.add(IconPacks.class);
                modPacks.add(CustomShortcut.class);
                modPacks.add(DarkModeSettings.class);
                modPacks.add(OtaCard.class);
                modPacks.add(MemcEnabler.class);
            }
            case Constants.Packages.LAUNCHER -> {
                modPacks.add(Launcher.class);
                modPacks.add(ThemedIcons.class);
                modPacks.add(CustomNavGestures.class);
                modPacks.add(DockBackground.class);
                modPacks.add(RecentsMenu.class);
                modPacks.add(InfiniteScroll.class);
            }
            case Constants.Packages.PSCANVAS -> {
                modPacks.add(BoundlessView.class);
            }
            case Constants.Packages.WALLPAPERS -> {
                if (Build.VERSION.SDK_INT >= 36) {
                    modPacks.add(LockscreenThirdPartyWidgets.class);
                }
            }
        }

        return modPacks;
    }
}
