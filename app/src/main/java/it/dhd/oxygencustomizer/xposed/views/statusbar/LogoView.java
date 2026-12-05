package it.dhd.oxygencustomizer.xposed.views.statusbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;

import com.android.systemui.Dependency;
import com.android.systemui.plugins.DarkIconDispatcher;

import java.util.ArrayList;
import java.util.Collection;

@SuppressLint("AppCompatCustomView")
public class LogoView extends ImageView implements DarkIconDispatcher.DarkReceiver {

    boolean mForceTint = true;

    // View whose hidden state and fade the logo copies (the status bar clock), or null
    private View mFollowView = null;
    private final ViewTreeObserver.OnPreDrawListener mFollowListener = () -> {
        syncWithFollowView();
        return true;
    };

    public LogoView(Context context) {
        super(context);
    }

    @Override
    public void onDarkChanged(ArrayList<Rect> arrayList, float f2, int i2) {
        if (!mForceTint) {
            clearColorFilter();
            return;
        }
        int mTint;
        if (Build.VERSION.SDK_INT >= 35) {
            mTint = DarkIconDispatcher.getTint(((Collection<Rect>) arrayList), this, i2);
        } else {
            mTint = DarkIconDispatcher.getTint(arrayList, this, i2);
        }
        clearColorFilter();
        setColorFilter(mTint);
    }

    /**
     * Copy the given view's transparency on every frame, so the logo hides and fades with it.
     * SystemUI hides the clock with INVISIBLE or an alpha animation (recents, lock screen, disable flags,
     * ColorOS's own fades); mods that remove the clock use GONE, which is ignored so the logo stays.
     */
    public void setFollowView(View view) {
        mFollowView = view;
        if (view == null) setAlpha(1f);
        else syncWithFollowView();
    }

    private void syncWithFollowView() {
        View view = mFollowView;
        if (view == null) return;
        float alpha = switch (view.getVisibility()) {
            case View.INVISIBLE -> 0f;
            case View.GONE -> 1f;
            default -> view.getAlpha();
        };
        if (getAlpha() != alpha) setAlpha(alpha);
    }

    public void setForceTint(boolean forceTint) {
        mForceTint = forceTint;
        if (!mForceTint) clearColorFilter();
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(mFollowListener);
        DarkIconDispatcher darkIconDispatcher;
        try {
            darkIconDispatcher = (DarkIconDispatcher) Dependency.get(DarkIconDispatcher.class);
        } catch (Throwable ignored) {
            darkIconDispatcher = (DarkIconDispatcher) Dependency.sDependency.getDependencyInner(DarkIconDispatcher.class);
        }
        darkIconDispatcher.addDarkReceiver(this);
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(mFollowListener);
        DarkIconDispatcher darkIconDispatcher;
        try {
            darkIconDispatcher = (DarkIconDispatcher) Dependency.get(DarkIconDispatcher.class);
        } catch (Throwable ignored) {
            darkIconDispatcher = (DarkIconDispatcher) Dependency.sDependency.getDependencyInner(DarkIconDispatcher.class);
        }
        darkIconDispatcher.removeDarkReceiver(this);
    }

}
