package it.dhd.oxygencustomizer.xposed.views.controls.photo;

import static it.dhd.oxygencustomizer.utils.Constants.ACTIONS_QS_PHOTO_CHANGED;
import static it.dhd.oxygencustomizer.xposed.ResourceManager.modRes;
import static it.dhd.oxygencustomizer.xposed.utils.ViewHelper.dp2px;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.MediaStore;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.core.content.res.ResourcesCompat;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import it.dhd.oxygencustomizer.R;
import it.dhd.oxygencustomizer.xposed.hooks.systemui.ControllersProvider;
import it.dhd.oxygencustomizer.xposed.utils.ActivityLauncherUtils;
import it.dhd.oxygencustomizer.xposed.utils.SystemUtils;

@SuppressLint({"ViewConstructor", "AppCompatCustomView"})
public class QsPhotoShowcaseView extends ImageView {

    private final boolean mSettingsInterface;
    private final Context mContext;
    private final ActivityLauncherUtils mActivityLauncherUtils;
    private static final int MAX_PHOTO_SIZE = 1080;
    private static final int DEFAULT_PHOTO_SIZE = 720;
    private static final ExecutorService PHOTO_LOADER = Executors.newSingleThreadExecutor();
    private Drawable mLoadedDrawable = null;
    private boolean mIsShowcase = false;
    private final List<Bitmap> mPhotos = new ArrayList<>();
    private int mLoadGeneration = 0;
    private int mLoadedWidth = 0;
    private int mLoadedHeight = 0;
    private boolean mReceiversRegistered = false;
    private int mCurrentDrawableIndex = 0;
    private long mLastRunTime = 0L;
    private final long mUpdateInterval = 1000L * 30; // 30 seconds
    private boolean mScreenOn = true;
    private boolean mPowerSaveModeEnabled = false;
    private PowerManager mPowerManager;

    private final Handler mImageHandler = new Handler(Looper.getMainLooper());
    private final Runnable mRetryLoad = this::updateImage;
    private final Runnable mImageUpdateRunnable = new Runnable() {
        @Override
        public void run() {
            mLastRunTime = System.currentTimeMillis();
            switchDrawable();
            mImageHandler.postDelayed(this, mUpdateInterval);
        }
    };

    private float radius;
    private final Path mPath = new Path();
    private final RectF mRect = new RectF();

    private final BroadcastReceiver mReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            updateImage();
        }
    };

    private final BroadcastReceiver mScreenReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (Intent.ACTION_SCREEN_OFF.equals(action)) {
                mScreenOn = false;
                removeCallback();
            } else if (Intent.ACTION_SCREEN_ON.equals(action)) {
                mScreenOn = true;
            } else if (PowerManager.ACTION_POWER_SAVE_MODE_CHANGED.equals(intent.getAction())) {
                mPowerSaveModeEnabled = mPowerManager.isPowerSaveMode();
                removeCallback();
            }
        }
    };

    private void removeCallback() {
        if (mImageHandler.hasCallbacks(mImageUpdateRunnable)) {
            mImageHandler.removeCallbacks(mImageUpdateRunnable);
        }
    }

    public QsPhotoShowcaseView(Context context) {
        this(context, false);
    }

    public QsPhotoShowcaseView(Context context, boolean settingsInterface) {
        super(context);
        mContext = context;
        mSettingsInterface = settingsInterface;

        setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        setScaleType(ScaleType.CENTER_CROP);

        if (mSettingsInterface) {
            radius = getContext().getResources().getDimension(R.dimen.qs_controls_container_radius);
            mPowerManager = (PowerManager) mContext.getSystemService(Context.POWER_SERVICE);
        } else {
            radius = modRes.getDimension(R.dimen.qs_controls_container_radius);
            mPowerManager = SystemUtils.PowerManager();
        }
        if (mPowerManager != null) {
            mPowerSaveModeEnabled = mPowerManager.isPowerSaveMode();
        }
        mActivityLauncherUtils = mSettingsInterface ? null : new ActivityLauncherUtils(mContext, ControllersProvider.getActivityStarterExternal());
        if (!mSettingsInterface) {
            setOnClickListener(v -> launchGalleryApp());
        }
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!mReceiversRegistered) {
            mReceiversRegistered = true;
            mContext.registerReceiver(mReceiver, new IntentFilter(ACTIONS_QS_PHOTO_CHANGED), Context.RECEIVER_EXPORTED);
            IntentFilter filter = new IntentFilter(Intent.ACTION_SCREEN_OFF);
            filter.addAction(Intent.ACTION_SCREEN_ON);
            filter.addAction(PowerManager.ACTION_POWER_SAVE_MODE_CHANGED);
            mContext.registerReceiver(mScreenReceiver, filter, Context.RECEIVER_EXPORTED);
        }
        updateImage();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        mRect.set(0, 0, w, h);
        mPath.reset();
        mPath.addRoundRect(mRect, radius, radius, Path.Direction.CW);
        if (w > 0 && h > 0 && Math.abs((float) w / h - (float) mLoadedWidth / Math.max(1, mLoadedHeight)) > 0.05f) {
            updateImage();
        }
    }

    private void launchGalleryApp() {
        if (mIsShowcase) {
            switchDrawable();
            return;
        }
        if (mActivityLauncherUtils == null) return;
        Intent galleryIntent = new Intent(Intent.ACTION_VIEW, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        mActivityLauncherUtils.launchAppIfAvailable(galleryIntent, R.string.gallery, true);
    }

    public void switchDrawable() {
        if (mPhotos.isEmpty() || !mIsShowcase) return;

        Bitmap current = mPhotos.get(mCurrentDrawableIndex % mPhotos.size());
        mCurrentDrawableIndex = (mCurrentDrawableIndex + 1) % mPhotos.size();
        Bitmap next = mPhotos.get(mCurrentDrawableIndex);

        if (mPhotos.size() == 1 || current == next) {
            setImageDrawable(new BitmapDrawable(getResources(), next));
            return;
        }

        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{
                new BitmapDrawable(getResources(), current),
                new BitmapDrawable(getResources(), next)
        });
        transitionDrawable.setCrossFadeEnabled(true);
        setImageDrawable(transitionDrawable);
        transitionDrawable.startTransition(275);
    }

    private void updateImage() {
        if (mContext == null) return;
        removeCallback();
        mImageHandler.removeCallbacks(mRetryLoad);
        final int generation = ++mLoadGeneration;
        final int targetW = getWidth() > 0 ? Math.min(getWidth(), MAX_PHOTO_SIZE) : DEFAULT_PHOTO_SIZE;
        final int targetH = getHeight() > 0 ? Math.min(getHeight(), MAX_PHOTO_SIZE) : DEFAULT_PHOTO_SIZE;
        mLoadedWidth = targetW;
        mLoadedHeight = targetH;
        PHOTO_LOADER.execute(() -> {
            if (!new File(Environment.getExternalStorageDirectory() + "/Android").isDirectory()) {
                mImageHandler.postDelayed(mRetryLoad, 5000);
                return;
            }
            List<Bitmap> photos = new ArrayList<>();
            Drawable custom = null;
            try {
                File dir = new File(Environment.getExternalStorageDirectory() + "/.oxygen_customizer");
                File[] files = dir.listFiles((dir1, name) -> name.startsWith("qs_photo_") && name.endsWith(".png"));
                if (files != null) {
                    Arrays.sort(files, Comparator.comparing(File::getName));
                    for (File file : files) {
                        Bitmap bitmap = decodeCropped(file, targetW, targetH);
                        if (bitmap != null) photos.add(bitmap);
                    }
                }
                File customFile = new File(Environment.getExternalStorageDirectory() + "/.oxygen_customizer/qs_photo.png");
                if (customFile.exists()) {
                    custom = ImageDecoder.decodeDrawable(ImageDecoder.createSource(customFile), (decoder, info, source) -> {
                        int size = Math.max(info.getSize().getWidth(), info.getSize().getHeight());
                        if (size > MAX_PHOTO_SIZE) {
                            float scale = (float) MAX_PHOTO_SIZE / size;
                            decoder.setTargetSize(Math.round(info.getSize().getWidth() * scale), Math.round(info.getSize().getHeight() * scale));
                        }
                    });
                    if (custom instanceof AnimatedImageDrawable animated) {
                        animated.setRepeatCount(AnimatedImageDrawable.REPEAT_INFINITE);
                        animated.start();
                    }
                }
            } catch (Throwable ignored) {
            }
            final Drawable customDrawable = custom;
            post(() -> {
                if (generation != mLoadGeneration) return;
                mPhotos.clear();
                mPhotos.addAll(photos);
                mLoadedDrawable = customDrawable;
                mCurrentDrawableIndex = 0;
                if (mIsShowcase && !mPhotos.isEmpty()) {
                    setImageDrawable(new BitmapDrawable(getResources(), mPhotos.get(0)));
                } else if (mLoadedDrawable != null) {
                    setImageDrawable(mLoadedDrawable);
                } else {
                    setImageDrawable(ResourcesCompat.getDrawable(
                            mSettingsInterface ? mContext.getResources() : modRes,
                            R.mipmap.ic_launcher,
                            mContext.getTheme()));
                }
            });
        });
    }

    private static Bitmap decodeCropped(File file, int targetW, int targetH) {
        try {
            Bitmap decoded = ImageDecoder.decodeBitmap(ImageDecoder.createSource(file), (decoder, info, source) -> {
                int w = info.getSize().getWidth();
                int h = info.getSize().getHeight();
                float scale = Math.max((float) targetW / w, (float) targetH / h);
                if (scale < 1f) {
                    decoder.setTargetSize(Math.max(1, Math.round(w * scale)), Math.max(1, Math.round(h * scale)));
                }
                decoder.setAllocator(ImageDecoder.ALLOCATOR_SOFTWARE);
            });
            int w = decoded.getWidth();
            int h = decoded.getHeight();
            float ratio = (float) targetW / targetH;
            int cropW = w;
            int cropH = Math.round(w / ratio);
            if (cropH > h) {
                cropH = h;
                cropW = Math.round(h * ratio);
            }
            Bitmap cropped = Bitmap.createBitmap(decoded, (w - cropW) / 2, (h - cropH) / 2, cropW, cropH);
            Bitmap result = cropped.copy(Bitmap.Config.HARDWARE, false);
            return result != null ? result : cropped;
        } catch (Throwable t) {
            return null;
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        canvas.clipPath(mPath);
        super.onDraw(canvas);
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallback();
        mImageHandler.removeCallbacks(mRetryLoad);
        if (mReceiversRegistered) {
            mReceiversRegistered = false;
            try {
                mContext.unregisterReceiver(mReceiver);
                mContext.unregisterReceiver(mScreenReceiver);
            } catch (Throwable ignored) {
            }
        }
    }

    public void setRadius(int mRadius) {
        radius = dp2px(mContext, mRadius);
        mPath.reset();
        mPath.addRoundRect(mRect, radius, radius, Path.Direction.CW);
        post(this::invalidate);
    }

    public interface OnShowcaseClick {
        void onClick();
    }

    public void setPhotoMode(boolean isShowcase) {
        mIsShowcase = isShowcase;
        updateImage();
    }

    @Override
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == View.VISIBLE && isShown() && mScreenOn && !mPowerSaveModeEnabled) {
            if (!mImageHandler.hasCallbacks(mImageUpdateRunnable)) {
                long now = System.currentTimeMillis();
                long timeSinceLastRun = now - mLastRunTime;
                long delay = Math.max(0, mUpdateInterval - timeSinceLastRun);
                mImageHandler.postDelayed(mImageUpdateRunnable, delay);
            }
        } else {
            removeCallback();
        }
    }

}
