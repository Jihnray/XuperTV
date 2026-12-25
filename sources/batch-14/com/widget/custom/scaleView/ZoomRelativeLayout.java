package com.widget.custom.scaleView;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.widget.R;
import com.zhy.autolayout.AutoRelativeLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ZoomRelativeLayout extends AutoRelativeLayout {
    private Animation mAnimFocus;
    private Animation mAnimUnFocus;

    public ZoomRelativeLayout(Context context) {
        this(context, null);
    }

    public ZoomRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZoomRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.mAnimFocus = AnimationUtils.loadAnimation(context, R.anim.scale_big);
        this.mAnimUnFocus = AnimationUtils.loadAnimation(context, R.anim.scale_normal);
        this.mAnimFocus.setFillAfter(true);
        this.mAnimUnFocus.setFillAfter(true);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            bringToFront();
            getRootView().requestLayout();
            getRootView().invalidate();
            startAnimation(this.mAnimFocus);
            return;
        }
        startAnimation(this.mAnimUnFocus);
    }
}
