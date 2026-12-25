package com.youth.banner.transformer;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ABaseTransformer implements ViewPager.k {
    protected static final float min(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    protected boolean hideOffscreenPages() {
        return true;
    }

    protected boolean isPagingEnabled() {
        return false;
    }

    protected void onPostTransform(View view, float f) {
    }

    protected abstract void onTransform(View view, float f);

    protected void onPreTransform(View view, float f) {
        float f2;
        float width = view.getWidth();
        float f3 = 0.0f;
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setRotation(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        view.setTranslationY(0.0f);
        if (isPagingEnabled()) {
            f2 = 0.0f;
        } else {
            f2 = (-width) * f;
        }
        view.setTranslationX(f2);
        if (hideOffscreenPages()) {
            if (f > -1.0f && f < 1.0f) {
                f3 = 1.0f;
            }
            view.setAlpha(f3);
            return;
        }
        view.setAlpha(1.0f);
    }

    public void transformPage(View view, float f) {
        onPreTransform(view, f);
        onTransform(view, f);
        onPostTransform(view, f);
    }
}
