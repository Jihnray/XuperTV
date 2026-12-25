package com.widget.bridge;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class BaseEffectHelper {
    protected boolean isCalibration = true;
    protected boolean isHideFirstBridge = true;
    protected int mFinalHeight;
    protected int mFinalWidth;
    protected int mFinalX;
    protected int mFinalY;

    public abstract void calibrationBorder();

    public void setCalibration() {
        this.isCalibration = true;
    }

    public void setHideFirstBridge() {
        this.isHideFirstBridge = true;
    }

    public void setFocusViewLocation(int i, int i2) {
        this.mFinalX = i;
        this.mFinalY = i2;
    }

    public void setFocusViewSize(int i, int i2) {
        this.mFinalWidth = i;
        this.mFinalHeight = i2;
    }
}
