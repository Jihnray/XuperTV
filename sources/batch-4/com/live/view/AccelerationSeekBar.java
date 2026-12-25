package com.live.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AccelerationSeekBar extends SeekBar {
    private final String a;
    private int b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f379f;
    private boolean g;
    public Map<Integer, View> h;

    public AccelerationSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        super.setProgress(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccelerationSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = new LinkedHashMap();
        this.a = AccelerationSeekBar.class.getSimpleName();
        this.b = 1;
        this.c = 10;
        this.f377d = 3;
        this.f378e = 2;
        this.f379f = 1;
    }

    private final void a() {
        int i;
        int i2 = this.f377d - 1;
        this.f377d = i2;
        if (i2 <= 0) {
            int i3 = this.f378e;
            if (i3 <= this.c && (i = this.b) != 0) {
                setKeyProgressIncrement(i3 * i);
                this.f378e++;
            }
            this.f377d = 3;
        }
    }

    protected final int getC() {
        return this.f377d;
    }

    protected final int getD() {
        return this.f378e;
    }

    protected final int getIncrement() {
        return this.b;
    }

    protected final int getMDuration() {
        return this.f379f;
    }

    protected final int getMaxMultiple() {
        return this.c;
    }

    public final String getTAG() {
        return this.a;
    }

    @Override // android.widget.AbsSeekBar, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i == 21 || i == 22) {
            if (this.g) {
                return false;
            }
            a();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i == 21 || i == 22) {
            this.f377d = 3;
            this.f378e = 2;
            setKeyProgressIncrement(this.b);
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(motionEvent, "event");
        return super.onTouchEvent(motionEvent);
    }

    protected final void setC(int i) {
        this.f377d = i;
    }

    protected final void setD(int i) {
        this.f378e = i;
    }

    public final void setDuration(int i) {
        if (i > 0) {
            this.f379f = i;
        } else {
            this.f379f = 1;
        }
        int i2 = this.f379f;
        if (i2 >= 3600000) {
            this.c = 30;
            this.b = getMax() / 500;
        } else if (i2 >= 1800000) {
            this.c = 20;
            this.b = getMax() / 500;
        } else if (i2 >= 600000) {
            this.c = 10;
            this.b = getMax() / 600;
        } else {
            this.c = 8;
            this.b = getMax() / 600;
        }
    }

    protected final void setIncrement(int i) {
        this.b = i;
    }

    protected final void setMDuration(int i) {
        this.f379f = i;
    }

    protected final void setMaxMultiple(int i) {
        this.c = i;
    }

    public final void setPause(boolean z) {
        this.g = z;
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i) {
        super.setMax(i);
        int i2 = i / 500;
        this.b = i2;
        setKeyProgressIncrement(i2);
    }

    public /* synthetic */ AccelerationSeekBar(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
