package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class a0 extends u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f794d;
    private Drawable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f797h;
    private boolean i;

    private void f() {
        Drawable drawable = this.e;
        if (drawable != null) {
            if (this.f797h || this.i) {
                Drawable drawableP = q.k.p(drawable.mutate());
                this.e = drawableP;
                if (this.f797h) {
                    q.k.n(drawableP, this.f795f);
                }
                if (this.i) {
                    q.k.o(this.e, this.f796g);
                }
                if (this.e.isStateful()) {
                    this.e.setState(this.f794d.getDrawableState());
                }
            }
        }
    }

    void g(Canvas canvas) {
        if (this.e != null) {
            int max = this.f794d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.e.getIntrinsicWidth();
                int intrinsicHeight = this.e.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.e.setBounds(-i, -i2, i, i2);
                float width = ((this.f794d.getWidth() - this.f794d.getPaddingLeft()) - this.f794d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f794d.getPaddingLeft(), this.f794d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f794d.getDrawableState())) {
            this.f794d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f794d);
            q.k.l(drawable, androidx.core.view.q0.v(this.f794d));
            if (drawable.isStateful()) {
                drawable.setState(this.f794d.getDrawableState());
            }
            f();
        }
        this.f794d.invalidate();
    }

    a0(SeekBar seekBar) {
        super(seekBar);
        this.f795f = null;
        this.f796g = null;
        this.f797h = false;
        this.i = false;
        this.f794d = seekBar;
    }

    @Override // androidx.appcompat.widget.u
    void c(AttributeSet attributeSet, int i) {
        super.c(attributeSet, i);
        Context context = this.f794d.getContext();
        int[] iArr = R$styleable.f395l;
        s2 s2VarU = s2.u(context, attributeSet, iArr, i, 0);
        SeekBar seekBar = this.f794d;
        androidx.core.view.q0.X(seekBar, seekBar.getContext(), iArr, attributeSet, s2VarU.q(), i, 0);
        Drawable drawableG = s2VarU.g(R$styleable.AppCompatSeekBar_android_thumb);
        if (drawableG != null) {
            this.f794d.setThumb(drawableG);
        }
        j(s2VarU.f(R$styleable.AppCompatSeekBar_tickMark));
        int i2 = R$styleable.AppCompatSeekBar_tickMarkTintMode;
        if (s2VarU.r(i2)) {
            this.f796g = n1.d(s2VarU.j(i2, -1), this.f796g);
            this.i = true;
        }
        int i3 = R$styleable.AppCompatSeekBar_tickMarkTint;
        if (s2VarU.r(i3)) {
            this.f795f = s2VarU.c(i3);
            this.f797h = true;
        }
        s2VarU.v();
        f();
    }
}
