package it.dhd.oxygencustomizer.xposed.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import androidx.palette.graphics.Palette;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Supplier;

import it.dhd.oxygencustomizer.xposed.utils.toolkit.Logger;

public class AlbumArtLoader<T> {

    private static final ExecutorService EXECUTOR = Executors.newSingleThreadExecutor();

    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private Request mCurrent;
    private Request mLoaded;
    private T mResult;

    public synchronized void load(Bitmap source, Object params, Supplier<T> work, Consumer<T> onReady) {
        Request request = new Request(source, params);
        if (request.matches(mCurrent)) return;
        mCurrent = request;
        if (request.matches(mLoaded)) {
            onReady.accept(mResult);
            return;
        }
        EXECUTOR.execute(() -> {
            if (!isCurrent(request)) return;
            T result;
            try {
                result = work.get();
            } catch (Throwable t) {
                Logger.log("AlbumArtLoader: " + Log.getStackTraceString(t));
                return;
            }
            mHandler.post(() -> deliver(request, result, onReady));
        });
    }

    public synchronized void cancel() {
        mCurrent = null;
    }

    private synchronized boolean isCurrent(Request request) {
        return mCurrent == request;
    }

    private synchronized void deliver(Request request, T result, Consumer<T> onReady) {
        if (mCurrent != request) return;
        mLoaded = request;
        mResult = result;
        onReady.accept(result);
    }

    public static int getContrastColor(Bitmap art) {
        int dominant = new Palette.Builder(art).generate().getDominantColor(Color.WHITE);
        double darkness = 1 - (0.299 * Color.red(dominant) + 0.587 * Color.green(dominant) + 0.114 * Color.blue(dominant)) / 255;
        return darkness >= 0.5 ?
                DrawableConverter.findContrastColorAgainstDark(Color.WHITE, dominant, true, 2) :
                DrawableConverter.findContrastColor(Color.BLACK, dominant, true, 2);
    }

    public record Filter(int type, float blur, int accent, int tintColor, int tintAmount) {

        public Bitmap apply(Context context, Bitmap art) {
            return switch (type) {
                case 1 -> DrawableConverter.toGrayscale(art);
                case 2 ->
                        DrawableConverter.getColoredBitmap(new BitmapDrawable(context.getResources(), art), accent);
                case 3 -> DrawableConverter.getBlurredImage(context, art, blur);
                case 4 -> DrawableConverter.getGrayscaleBlurredImage(context, art, blur);
                case 5 ->
                        DrawableConverter.getColoredBitmap(new BitmapDrawable(context.getResources(), art), tintColor, tintAmount);
                default -> art;
            };
        }
    }

    public record MediaArt(Bitmap bitmap, int color) {
    }

    private static class Request {
        private final Bitmap mSource;
        private final Object mParams;

        private Request(Bitmap source, Object params) {
            mSource = source;
            mParams = params;
        }

        private boolean matches(Request other) {
            return other != null && mSource == other.mSource && mParams.equals(other.mParams);
        }
    }
}
