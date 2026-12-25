package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f887b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f888c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f889d = false;
    private boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f890f;

    int b(int i) {
        return i;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.f.a(this.f886a);
        if (drawableA != null) {
            if (this.f889d || this.e) {
                Drawable drawableMutate = q.k.p(drawableA).mutate();
                if (this.f889d) {
                    q.k.n(drawableMutate, this.f887b);
                }
                if (this.e) {
                    q.k.o(drawableMutate, this.f888c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f886a.getDrawableState());
                }
                this.f886a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList c() {
        return this.f887b;
    }

    PorterDuff.Mode d() {
        return this.f888c;
    }

    void e(AttributeSet attributeSet, int i) {
        boolean z2;
        int iM;
        int iM2;
        Context context = this.f886a.getContext();
        int[] iArr = R$styleable.f397r;
        s2 s2VarU = s2.u(context, attributeSet, iArr, i, 0);
        CompoundButton compoundButton = this.f886a;
        androidx.core.view.q0.X(compoundButton, compoundButton.getContext(), iArr, attributeSet, s2VarU.q(), i, 0);
        try {
            int i2 = R$styleable.CompoundButton_buttonCompat;
            if (!s2VarU.r(i2) || (iM2 = s2VarU.m(i2, 0)) == 0) {
                z2 = false;
            } else {
                try {
                    CompoundButton compoundButton2 = this.f886a;
                    compoundButton2.setButtonDrawable(e.b.d(compoundButton2.getContext(), iM2));
                    z2 = true;
                } catch (Resources.NotFoundException unused) {
                    z2 = false;
                }
            }
            if (!z2) {
                int i3 = R$styleable.CompoundButton_android_button;
                if (s2VarU.r(i3) && (iM = s2VarU.m(i3, 0)) != 0) {
                    CompoundButton compoundButton3 = this.f886a;
                    compoundButton3.setButtonDrawable(e.b.d(compoundButton3.getContext(), iM));
                }
            }
            int i4 = R$styleable.CompoundButton_buttonTint;
            if (s2VarU.r(i4)) {
                androidx.core.widget.f.b(this.f886a, s2VarU.c(i4));
            }
            int i5 = R$styleable.CompoundButton_buttonTintMode;
            if (s2VarU.r(i5)) {
                androidx.core.widget.f.c(this.f886a, n1.d(s2VarU.j(i5, -1), null));
            }
        } finally {
            s2VarU.v();
        }
    }

    void f() {
        if (this.f890f) {
            this.f890f = false;
        } else {
            this.f890f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f887b = colorStateList;
        this.f889d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.f888c = mode;
        this.e = true;
        a();
    }

    k(CompoundButton compoundButton) {
        this.f886a = compoundButton;
    }
}
