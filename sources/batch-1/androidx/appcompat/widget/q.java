package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q2 f934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q2 f935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q2 f936d;

    private boolean a(Drawable drawable) {
        if (this.f936d == null) {
            this.f936d = new q2();
        }
        q2 q2Var = this.f936d;
        q2Var.a();
        ColorStateList colorStateListA = androidx.core.widget.m.a(this.f933a);
        if (colorStateListA != null) {
            q2Var.f950d = true;
            q2Var.f947a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.m.b(this.f933a);
        if (modeB != null) {
            q2Var.f949c = true;
            q2Var.f948b = modeB;
        }
        if (!q2Var.f950d && !q2Var.f949c) {
            return false;
        }
        l.i(drawable, q2Var, this.f933a.getDrawableState());
        return true;
    }

    private boolean j() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            return this.f934b != null;
        }
        return i == 21;
    }

    void b() {
        Drawable drawable = this.f933a.getDrawable();
        if (drawable != null) {
            n1.b(drawable);
        }
        if (drawable != null) {
            if (j() && a(drawable)) {
                return;
            }
            q2 q2Var = this.f935c;
            if (q2Var != null) {
                l.i(drawable, q2Var, this.f933a.getDrawableState());
                return;
            }
            q2 q2Var2 = this.f934b;
            if (q2Var2 != null) {
                l.i(drawable, q2Var2, this.f933a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        q2 q2Var = this.f935c;
        if (q2Var != null) {
            return q2Var.f947a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        q2 q2Var = this.f935c;
        if (q2Var != null) {
            return q2Var.f948b;
        }
        return null;
    }

    boolean e() {
        return Build.VERSION.SDK_INT < 21 || !p.a(this.f933a.getBackground());
    }

    public void f(AttributeSet attributeSet, int i) {
        int iM;
        Context context = this.f933a.getContext();
        int[] iArr = R$styleable.k;
        s2 s2VarU = s2.u(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.f933a;
        androidx.core.view.q0.X(imageView, imageView.getContext(), iArr, attributeSet, s2VarU.q(), i, 0);
        try {
            Drawable drawable = this.f933a.getDrawable();
            if (drawable == null && (iM = s2VarU.m(R$styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = e.b.d(this.f933a.getContext(), iM)) != null) {
                this.f933a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                n1.b(drawable);
            }
            int i2 = R$styleable.AppCompatImageView_tint;
            if (s2VarU.r(i2)) {
                androidx.core.widget.m.c(this.f933a, s2VarU.c(i2));
            }
            int i3 = R$styleable.AppCompatImageView_tintMode;
            if (s2VarU.r(i3)) {
                androidx.core.widget.m.d(this.f933a, n1.d(s2VarU.j(i3, -1), null));
            }
        } finally {
            s2VarU.v();
        }
    }

    public void g(int i) {
        if (i != 0) {
            Drawable drawableD = e.b.d(this.f933a.getContext(), i);
            if (drawableD != null) {
                n1.b(drawableD);
            }
            this.f933a.setImageDrawable(drawableD);
        } else {
            this.f933a.setImageDrawable(null);
        }
        b();
    }

    void h(ColorStateList colorStateList) {
        if (this.f935c == null) {
            this.f935c = new q2();
        }
        q2 q2Var = this.f935c;
        q2Var.f947a = colorStateList;
        q2Var.f950d = true;
        b();
    }

    void i(PorterDuff.Mode mode) {
        if (this.f935c == null) {
            this.f935c = new q2();
        }
        q2 q2Var = this.f935c;
        q2Var.f948b = mode;
        q2Var.f949c = true;
        b();
    }

    public q(ImageView imageView) {
        this.f933a = imageView;
    }
}
