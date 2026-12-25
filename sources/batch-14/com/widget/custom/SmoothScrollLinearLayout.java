package com.widget.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import androidx.core.widget.r;
import com.zhy.autolayout.AutoLinearLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class SmoothScrollLinearLayout extends AutoLinearLayout {
    private int duration;
    public int mScrollAbsFinalY;
    public int mScrollDy;
    public int mScrollMarginLeft;
    private r mScroller;
    private final Interpolator sQuinticInterpolator;

    public SmoothScrollLinearLayout(Context context) {
        super(context);
        this.duration = 500;
        this.sQuinticInterpolator = new Interpolator() { // from class: com.widget.custom.SmoothScrollLinearLayout.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        init();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.mScroller.a()) {
            this.mScrollDy = 0;
            return;
        }
        this.mScrollDy = this.mScrollAbsFinalY - this.mScroller.d();
        scrollTo(this.mScroller.c(), this.mScroller.d());
        postInvalidate();
    }

    public int getScrollDy() {
        return this.mScrollDy;
    }

    public int getScrollMarginLeft() {
        return this.mScrollMarginLeft;
    }

    public void setScrollMarginLeft(int i) {
        this.mScrollMarginLeft = i;
    }

    public void smoothScrollBy(int i, int i2, int i3) {
        if (i == 0 && i2 == 0) {
            return;
        }
        r rVar = this.mScroller;
        rVar.e(rVar.c(), this.mScroller.d(), i, i2, i3);
        invalidate();
    }

    public void smoothScrollByVertical(int i, int i2) {
        if (i != 0) {
            r rVar = this.mScroller;
            rVar.e(rVar.c(), this.mScroller.d(), 0, i, i2);
            invalidate();
        }
    }

    public void smoothScrollTo(int i, int i2) {
        this.mScrollAbsFinalY = i2;
        int iC = i - this.mScroller.c();
        int iD = i2 - this.mScroller.d();
        this.mScrollDy = iD;
        smoothScrollBy(iC, iD, this.duration);
    }

    public void smoothScrollToVertical(int i) {
        this.mScrollAbsFinalY = i;
        int iD = i - this.mScroller.d();
        this.mScrollDy = iD;
        smoothScrollByVertical(iD, this.duration);
    }

    public void init() {
        this.mScroller = r.b(getContext(), this.sQuinticInterpolator);
    }

    public SmoothScrollLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.duration = 500;
        this.sQuinticInterpolator = new Interpolator() { // from class: com.widget.custom.SmoothScrollLinearLayout.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        init();
    }

    public SmoothScrollLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.duration = 500;
        this.sQuinticInterpolator = new Interpolator() { // from class: com.widget.custom.SmoothScrollLinearLayout.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        init();
    }
}
