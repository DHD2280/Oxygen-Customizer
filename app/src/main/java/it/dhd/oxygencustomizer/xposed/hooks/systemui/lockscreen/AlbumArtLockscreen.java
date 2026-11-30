package it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen;

import static it.dhd.oxygencustomizer.utils.Constants.Packages.SYSTEM_UI;
import static it.dhd.oxygencustomizer.xposed.XPrefs.Xprefs;
import static it.dhd.oxygencustomizer.xposed.hooks.systemui.AudioDataProvider.getArt;
import static it.dhd.oxygencustomizer.xposed.hooks.systemui.AudioDataProvider.getMediaMetadata;
import static it.dhd.oxygencustomizer.xposed.hooks.systemui.OpUtils.getPrimaryColor;
import static it.dhd.oxygencustomizer.xposed.hooks.systemui.lockscreen.LockscreenClock.CLOCK_UI_STATE_AOD;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.callMethod;
import static it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectionHelpers.getObjectField;

import android.app.WallpaperColors;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.media.session.PlaybackState;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

import io.github.libxposed.api.XposedModuleInterface;
import it.dhd.oxygencustomizer.xposed.XposedMods;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.AudioDataProvider;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.ControllersProvider;
import it.dhd.oxygencustomizer.xposed.utils.DrawableConverter;
import it.dhd.oxygencustomizer.xposed.utils.toolkit.ReflectedClass;

public class AlbumArtLockscreen extends XposedMods {

    private final static String TAG = "AlbumArtLockscreen: ";

    private static final String listenPackage = SYSTEM_UI;
    public static boolean showAlbumArt = true;
    public static boolean canShowArt = false;
    private Bitmap mArt;
    private int albumArtFilter = 0;
    private float albumArtBlurAmount = 7.5f;
    private FrameLayout albumArtContainer;
    private ImageView albumArtView;
    private Object mScrimController;
    private boolean shouldShowArt = false;
    private boolean isAod = false;
    private boolean mLoaded = false;
    private boolean mMediaListening = false;

    public AlbumArtLockscreen(Context context) {
        super(context);
    }

    @Override
    public void onPreferenceUpdated(String... Key) {
        if (Xprefs == null) return;

        showAlbumArt = Xprefs.getBoolean("lockscreen_album_art", false);
        albumArtFilter = Integer.parseInt(Xprefs.getString("lockscreen_album_art_filter", "0"));
        albumArtBlurAmount = (Xprefs.getSliderInt("lockscreen_media_blur", 30) / 100f) * 25f;
        updateMediaListening();
    }

    private void updateMediaListening() {
        if (!mLoaded || mMediaListening == showAlbumArt) return;
        mMediaListening = showAlbumArt;
        if (showAlbumArt) {
            AudioDataProvider.registerMediaMetadataListener(mMediaMetadataListener);
        } else {
            AudioDataProvider.unregisterMediaMetadataListener(mMediaMetadataListener);
            if (albumArtContainer != null) updateAlbumArt();
        }
    }

    @Override
    public void onPackageLoaded(XposedModuleInterface.PackageReadyParam PRParam) throws Throwable {
        if (Build.VERSION.SDK_INT <= 33) return;

        // Get mediadata change
        AudioDataProvider.registerInfoCallback(this::onPrimaryMetadataOrStateChanged);
        mLoaded = true;
        updateMediaListening();

        // Get Scrim Controller for checking Scrim Change
        ReflectedClass ScrimControllerClassEx = ReflectedClass.of("com.android.systemui.statusbar.phone.ScrimControllerEx");
        ScrimControllerClassEx
                .afterConstruction()
                .run(param -> mScrimController = param.thisObject);

        // Hook Central Surfaces so we can put the new view
        ReflectedClass TileDrawableWrapper = ReflectedClass.ofIfPossible("com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper");

        ReflectedClass CentralSurfacesImplClass = ReflectedClass.of("com.android.systemui.statusbar.phone.CentralSurfacesImpl");
        CentralSurfacesImplClass
                .after("start")
                .run(param -> {
                    if (mScrimController == null) {
                        log("ScrimController is null!");
                        return;
                    }
                    View scrimBehind = (View) getObjectField(callMethod(mScrimController, "getScrimController"), "mScrimBehind");
                    if (scrimBehind == null) {
                        log("ScrimBehind is null");
                        return;
                    }
                    ViewGroup rootView = (ViewGroup) scrimBehind.getParent();

                    albumArtContainer = new FrameLayout(mContext);
                    albumArtContainer.setLayoutParams(new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
                    albumArtContainer.setVisibility(View.GONE);
                    albumArtView = new ImageView(mContext);
                    albumArtView.setLayoutParams(new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
                    albumArtView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    albumArtView.setVisibility(View.VISIBLE);
                    albumArtContainer.addView(albumArtView);

                    int scrimNotifId = mContext.getResources().getIdentifier(
                            "scrim_notifications", "id", SYSTEM_UI);
                    View scrimNotifications = rootView.findViewById(scrimNotifId);
                    int index = rootView.indexOfChild(scrimNotifications);

                    rootView.addView(albumArtContainer, Build.VERSION.SDK_INT >= 37 ? 6 : TileDrawableWrapper.getClazz() != null ? index : 3);
                });

        ControllersProvider.registerUiStateChangedCallback(this::onUiStateChanged);

        ControllersProvider.registerKeyguardShowingCallback(showing -> {
            shouldShowArt = showing;
            updateAlbumArt();
        });

        ReflectedClass PanoramicAODUIDeBurnInControllerImpl = ReflectedClass.of("com.oplus.systemui.aod.controller.PanoramicAODUIDeBurnInControllerImpl");
        PanoramicAODUIDeBurnInControllerImpl
                .after("onSmoothTransitionUIStateChanged")
                .run(param -> {
                    int state = (int) param.args[0];
                    isAod = (state == 3 || state == 4 || state == 5);
                    updateAlbumArt();
                });

        CentralSurfacesImplClass
                .after("onKeyguardGoingAway")
                .run(param -> updateAlbumArt());

    }

    private void onUiStateChanged(int uiState) {
        isAod = uiState == CLOCK_UI_STATE_AOD;
        updateAlbumArt();
    }

    private void updateAlbumArt() {
        if (albumArtContainer == null) {
            log("AlbumArtContainer is null");
            return;
        }
        if (showAlbumArt && shouldShowArt && canShowArt && !isAod) {
            // Keyguard so we can show album art
            albumArtContainer.post(() -> albumArtContainer.setVisibility(View.VISIBLE));
        } else {
            // Not Keyguard so we must hide album art
            albumArtContainer.post(() -> albumArtContainer.setVisibility(View.GONE));
        }
    }

    private AudioDataProvider.MediaMetadataListener mMediaMetadataListener = new AudioDataProvider.MediaMetadataListener() {
        @Override
        public void onMediaMetadataChanged() {
            onPrimaryMetadataOrStateChanged(AudioDataProvider.getPlaybackState());
        }

        @Override
        public void onPlaybackStateChanged() {
            onPrimaryMetadataOrStateChanged(AudioDataProvider.getPlaybackState());
        }

        @Override
        public void onMediaColorsChanged(int mediaColor, WallpaperColors wallpaperColors, Object colorScheme) {
        }
    };

    private void onPrimaryMetadataOrStateChanged(int state) {
        if (!showAlbumArt) return;
        canShowArt = (getMediaMetadata() != null &&
                (state == PlaybackState.STATE_PLAYING ||
                        state == PlaybackState.STATE_BUFFERING) && getArt() != null);
        if (showAlbumArt && canShowArt) {
            Bitmap oldArt = mArt;
            mArt = getArtFilter(getArt());
            Drawable[] layers = new Drawable[]{
                    new BitmapDrawable(mContext.getResources(), oldArt),
                    new BitmapDrawable(mContext.getResources(), mArt)};
            TransitionDrawable transitionDrawable = new TransitionDrawable(layers);
            albumArtView.setImageDrawable(transitionDrawable);
            transitionDrawable.startTransition(250);
        } else {
            albumArtView.setImageBitmap(null);
        }
        updateAlbumArt();
    }

    private Bitmap getArtFilter(Bitmap art) {
        Bitmap finalArt;
        switch (albumArtFilter) {
            case 1 -> finalArt = DrawableConverter.toGrayscale(art);
            case 2 ->
                    finalArt = DrawableConverter.getColoredBitmap(new BitmapDrawable(mContext.getResources(), art),
                            getPrimaryColor(mContext));
            case 3 ->
                    finalArt = DrawableConverter.getBlurredImage(mContext, art, albumArtBlurAmount);
            case 4 ->
                    finalArt = DrawableConverter.getGrayscaleBlurredImage(mContext, art, albumArtBlurAmount);
            default -> finalArt = art;
        }
        return finalArt;
    }

    @Override
    public boolean listensTo(String packageName) {
        return listenPackage.equals(packageName);
    }
}
