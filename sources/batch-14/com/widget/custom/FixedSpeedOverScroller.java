package com.widget.custom;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class FixedSpeedOverScroller extends OverScroller {
    private int mDuration;

    public FixedSpeedOverScroller(Context context) {
        super(context);
        this.mDuration = 500;
    }

    @Override // android.widget.OverScroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, this.mDuration);
    }

    public int getScrollDuration() {
        return this.mDuration;
    }

    public void setScrollDuration(int i) {
        this.mDuration = i;
    }

    @Override // android.widget.OverScroller
    public void startScroll(int i, int i2, int i3, int i4) {
        super.startScroll(i, i2, i3, i4, this.mDuration);
    }

    public FixedSpeedOverScroller(Context context, Interpolator interpolator) {
        super(context, interpolator);
        this.mDuration = 500;
    }
}
