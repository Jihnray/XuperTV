package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f842a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q2 f845d;
    private q2 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q2 f846f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f844c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f843b = l.b();

    void f(Drawable drawable) {
        this.f844c = -1;
        h(null);
        b();
    }

    private boolean a(Drawable drawable) {
        if (this.f846f == null) {
            this.f846f = new q2();
        }
        q2 q2Var = this.f846f;
        q2Var.a();
        ColorStateList colorStateListP = androidx.core.view.q0.p(this.f842a);
        if (colorStateListP != null) {
            q2Var.f950d = true;
            q2Var.f947a = colorStateListP;
        }
        PorterDuff.Mode modeQ = androidx.core.view.q0.q(this.f842a);
        if (modeQ != null) {
            q2Var.f949c = true;
            q2Var.f948b = modeQ;
        }
        if (!q2Var.f950d && !q2Var.f949c) {
            return false;
        }
        l.i(drawable, q2Var, this.f842a.getDrawableState());
        return true;
    }

    private boolean k() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            return this.f845d != null;
        }
        return i == 21;
    }

    void b() {
        Drawable background = this.f842a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            q2 q2Var = this.e;
            if (q2Var != null) {
                l.i(background, q2Var, this.f842a.getDrawableState());
                return;
            }
            q2 q2Var2 = this.f845d;
            if (q2Var2 != null) {
                l.i(background, q2Var2, this.f842a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        q2 q2Var = this.e;
        if (q2Var != null) {
            return q2Var.f947a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        q2 q2Var = this.e;
        if (q2Var != null) {
            return q2Var.f948b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i) {
        Context context = this.f842a.getContext();
        int[] iArr = R$styleable.Q;
        s2 s2VarU = s2.u(context, attributeSet, iArr, i, 0);
        View view = this.f842a;
        androidx.core.view.q0.X(view, view.getContext(), iArr, attributeSet, s2VarU.q(), i, 0);
        try {
            int i2 = R$styleable.ViewBackgroundHelper_android_background;
            if (s2VarU.r(i2)) {
                this.f844c = s2VarU.m(i2, -1);
                ColorStateList colorStateListF = this.f843b.f(this.f842a.getContext(), this.f844c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            int i3 = R$styleable.ViewBackgroundHelper_backgroundTint;
            if (s2VarU.r(i3)) {
                androidx.core.view.q0.b0(this.f842a, s2VarU.c(i3));
            }
            int i4 = R$styleable.ViewBackgroundHelper_backgroundTintMode;
            if (s2VarU.r(i4)) {
                androidx.core.view.q0.c0(this.f842a, n1.d(s2VarU.j(i4, -1), null));
            }
        } finally {
            s2VarU.v();
        }
    }

    void g(int i) {
        this.f844c = i;
        l lVar = this.f843b;
        h(lVar != null ? lVar.f(this.f842a.getContext(), i) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f845d == null) {
                this.f845d = new q2();
            }
            q2 q2Var = this.f845d;
            q2Var.f947a = colorStateList;
            q2Var.f950d = true;
        } else {
            this.f845d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new q2();
        }
        q2 q2Var = this.e;
        q2Var.f947a = colorStateList;
        q2Var.f950d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new q2();
        }
        q2 q2Var = this.e;
        q2Var.f948b = mode;
        q2Var.f949c = true;
        b();
    }

    g(View view) {
        this.f842a = view;
    }
}
