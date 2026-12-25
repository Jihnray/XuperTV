package com.vod.view;

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.r;
import androidx.lifecycle.d;
import androidx.lifecycle.h;
import androidx.lifecycle.p;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LevelImageView extends r implements h {
    private ObjectAnimator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f451f;

    public final int getMImageLevel() {
        return this.f450e;
    }

    public final boolean getShouldShow() {
        return this.f451f;
    }

    public final void setMImageLevel(int i) {
        if (this.f450e == i) {
            return;
        }
        super.setImageLevel(i);
        this.f450e = i;
    }

    public final void setShouldShow(boolean z) {
        int i;
        if (this.f451f == z) {
            return;
        }
        this.f451f = z;
        if (z) {
            startAnimation();
            i = 0;
        } else {
            stopAnimation();
            i = 8;
        }
        setVisibility(i);
    }

    @p(d.a.ON_RESUME)
    public final void startAnimation() {
        ObjectAnimator objectAnimator;
        if (this.f451f) {
            if (this.f449d) {
                Drawable background = getBackground();
                k.d(background, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                if (((AnimationDrawable) background).isRunning()) {
                    return;
                }
                Drawable background2 = getBackground();
                k.d(background2, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                ((AnimationDrawable) background2).start();
                return;
            }
            ObjectAnimator objectAnimator2 = this.c;
            boolean z = false;
            if (objectAnimator2 != null && !objectAnimator2.isRunning()) {
                z = true;
            }
            if (!z || (objectAnimator = this.c) == null) {
                return;
            }
            objectAnimator.start();
        }
    }

    @p(d.a.ON_PAUSE)
    public final void stopAnimation() {
        ObjectAnimator objectAnimator;
        if (this.f451f) {
            if (this.f449d) {
                Drawable background = getBackground();
                k.d(background, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                if (((AnimationDrawable) background).isRunning()) {
                    Drawable background2 = getBackground();
                    k.d(background2, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                    ((AnimationDrawable) background2).start();
                    return;
                }
                return;
            }
            ObjectAnimator objectAnimator2 = this.c;
            boolean z = false;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                z = true;
            }
            if (!z || (objectAnimator = this.c) == null) {
                return;
            }
            objectAnimator.cancel();
        }
    }
}
