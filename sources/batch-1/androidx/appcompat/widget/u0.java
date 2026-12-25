package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q2 f998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q2 f999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q2 f1000d;
    private q2 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q2 f1001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q2 f1002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q2 f1003h;
    private final h1 i;
    private int j = 0;
    private int k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f1004l;
    private boolean m;

    class a extends o.i.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1007c;

        @Override // o.i.d
        public void d(int i) {
        }

        a(int i, int i2, WeakReference weakReference) {
            this.f1005a = i;
            this.f1006b = i2;
            this.f1007c = weakReference;
        }

        @Override // o.i.d
        public void e(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.f1005a) != -1) {
                typeface = Typeface.create(typeface, i, (this.f1006b & 2) != 0);
            }
            u0.this.n(this.f1007c, typeface);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f1009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f1010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1011c;

        b(TextView textView, Typeface typeface, int i) {
            this.f1009a = textView;
            this.f1010b = typeface;
            this.f1011c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1009a.setTypeface(this.f1010b, this.f1011c);
        }
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f997a.getCompoundDrawablesRelative();
            TextView textView = this.f997a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f997a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            TextView textView2 = this.f997a;
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            Drawable drawable8 = compoundDrawablesRelative2[2];
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f997a.getCompoundDrawables();
        TextView textView3 = this.f997a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void B(int i, float f2) {
        this.i.v(i, f2);
    }

    private void C(Context context, s2 s2Var) {
        String strN;
        this.j = s2Var.j(R$styleable.TextAppearance_android_textStyle, this.j);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int iJ = s2Var.j(R$styleable.TextAppearance_android_textFontWeight, -1);
            this.k = iJ;
            if (iJ != -1) {
                this.j = (this.j & 2) | 0;
            }
        }
        int i2 = R$styleable.TextAppearance_android_fontFamily;
        if (!s2Var.r(i2) && !s2Var.r(R$styleable.TextAppearance_fontFamily)) {
            int i3 = R$styleable.TextAppearance_android_typeface;
            if (s2Var.r(i3)) {
                this.m = false;
                int iJ2 = s2Var.j(i3, 1);
                if (iJ2 == 1) {
                    this.f1004l = Typeface.SANS_SERIF;
                    return;
                } else if (iJ2 == 2) {
                    this.f1004l = Typeface.SERIF;
                    return;
                } else {
                    if (iJ2 != 3) {
                        return;
                    }
                    this.f1004l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f1004l = null;
        int i4 = R$styleable.TextAppearance_fontFamily;
        if (s2Var.r(i4)) {
            i2 = i4;
        }
        int i5 = this.k;
        int i6 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceI = s2Var.i(i2, this.j, new a(i5, i6, new WeakReference(this.f997a)));
                if (typefaceI != null) {
                    if (i < 28 || this.k == -1) {
                        this.f1004l = typefaceI;
                    } else {
                        this.f1004l = Typeface.create(Typeface.create(typefaceI, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.f1004l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1004l != null || (strN = s2Var.n(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.f1004l = Typeface.create(strN, this.j);
        } else {
            this.f1004l = Typeface.create(Typeface.create(strN, 0), this.k, (this.j & 2) != 0);
        }
    }

    private void a(Drawable drawable, q2 q2Var) {
        if (drawable == null || q2Var == null) {
            return;
        }
        l.i(drawable, q2Var, this.f997a.getDrawableState());
    }

    private void z() {
        q2 q2Var = this.f1003h;
        this.f998b = q2Var;
        this.f999c = q2Var;
        this.f1000d = q2Var;
        this.e = q2Var;
        this.f1001f = q2Var;
        this.f1002g = q2Var;
    }

    void A(int i, float f2) {
        if (androidx.core.widget.b.M || l()) {
            return;
        }
        B(i, f2);
    }

    void b() {
        if (this.f998b != null || this.f999c != null || this.f1000d != null || this.e != null) {
            Drawable[] compoundDrawables = this.f997a.getCompoundDrawables();
            a(compoundDrawables[0], this.f998b);
            a(compoundDrawables[1], this.f999c);
            a(compoundDrawables[2], this.f1000d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f1001f == null && this.f1002g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f997a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f1001f);
        a(compoundDrawablesRelative[2], this.f1002g);
    }

    void c() {
        this.i.a();
    }

    int e() {
        return this.i.h();
    }

    int f() {
        return this.i.i();
    }

    int g() {
        return this.i.j();
    }

    int[] h() {
        return this.i.k();
    }

    int i() {
        return this.i.l();
    }

    ColorStateList j() {
        q2 q2Var = this.f1003h;
        if (q2Var != null) {
            return q2Var.f947a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        q2 q2Var = this.f1003h;
        if (q2Var != null) {
            return q2Var.f948b;
        }
        return null;
    }

    boolean l() {
        return this.i.p();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:45:0x0100 */
    /* JADX WARN: Code duplicated, block: B:46:0x0105 */
    /* JADX WARN: Code duplicated, block: B:48:0x0108 */
    /* JADX WARN: Code duplicated, block: B:50:0x0110 */
    /* JADX WARN: Code duplicated, block: B:51:0x0115 */
    /* JADX WARN: Code duplicated, block: B:59:0x013c */
    /* JADX WARN: Code duplicated, block: B:78:0x0183 */
    /* JADX WARN: Code duplicated, block: B:86:0x01a2 */
    @SuppressLint({"NewApi"})
    void m(AttributeSet attributeSet, int i) {
        String strN;
        ColorStateList colorStateListC;
        String strN2;
        boolean zA;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        boolean z2;
        int i2;
        String strN3;
        l lVar;
        int i3;
        int i4;
        int i5;
        Context context = this.f997a.getContext();
        l lVarB = l.b();
        int[] iArr = R$styleable.m;
        s2 s2VarU = s2.u(context, attributeSet, iArr, i, 0);
        TextView textView = this.f997a;
        androidx.core.view.q0.X(textView, textView.getContext(), iArr, attributeSet, s2VarU.q(), i, 0);
        int iM = s2VarU.m(R$styleable.AppCompatTextHelper_android_textAppearance, -1);
        int i6 = R$styleable.AppCompatTextHelper_android_drawableLeft;
        if (s2VarU.r(i6)) {
            this.f998b = d(context, lVarB, s2VarU.m(i6, 0));
        }
        int i7 = R$styleable.AppCompatTextHelper_android_drawableTop;
        if (s2VarU.r(i7)) {
            this.f999c = d(context, lVarB, s2VarU.m(i7, 0));
        }
        int i8 = R$styleable.AppCompatTextHelper_android_drawableRight;
        if (s2VarU.r(i8)) {
            this.f1000d = d(context, lVarB, s2VarU.m(i8, 0));
        }
        int i9 = R$styleable.AppCompatTextHelper_android_drawableBottom;
        if (s2VarU.r(i9)) {
            this.e = d(context, lVarB, s2VarU.m(i9, 0));
        }
        int i10 = Build.VERSION.SDK_INT;
        int i11 = R$styleable.AppCompatTextHelper_android_drawableStart;
        if (s2VarU.r(i11)) {
            this.f1001f = d(context, lVarB, s2VarU.m(i11, 0));
        }
        int i12 = R$styleable.AppCompatTextHelper_android_drawableEnd;
        if (s2VarU.r(i12)) {
            this.f1002g = d(context, lVarB, s2VarU.m(i12, 0));
        }
        s2VarU.v();
        boolean z3 = this.f997a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iM != -1) {
            s2 s2VarS = s2.s(context, iM, R$styleable.N);
            if (z3) {
                zA = false;
                z2 = false;
            } else {
                int i13 = R$styleable.TextAppearance_textAllCaps;
                if (s2VarS.r(i13)) {
                    zA = s2VarS.a(i13, false);
                    z2 = true;
                } else {
                    zA = false;
                    z2 = false;
                }
            }
            C(context, s2VarS);
            if (i10 < 23) {
                int i14 = R$styleable.TextAppearance_android_textColor;
                colorStateListC = s2VarS.r(i14) ? s2VarS.c(i14) : null;
                int i15 = R$styleable.TextAppearance_android_textColorHint;
                colorStateListC2 = s2VarS.r(i15) ? s2VarS.c(i15) : null;
                int i16 = R$styleable.TextAppearance_android_textColorLink;
                colorStateListC3 = s2VarS.r(i16) ? s2VarS.c(i16) : null;
                i4 = R$styleable.TextAppearance_textLocale;
                if (s2VarS.r(i4)) {
                    strN2 = s2VarS.n(i4);
                } else {
                    strN2 = null;
                }
                if (i10 >= 26) {
                    i5 = R$styleable.TextAppearance_fontVariationSettings;
                    if (s2VarS.r(i5)) {
                        strN = s2VarS.n(i5);
                    } else {
                        strN = null;
                    }
                } else {
                    strN = null;
                }
                s2VarS.v();
            } else {
                colorStateListC = null;
                colorStateListC2 = null;
            }
            i4 = R$styleable.TextAppearance_textLocale;
            if (s2VarS.r(i4)) {
                strN2 = s2VarS.n(i4);
            } else {
                strN2 = null;
            }
            if (i10 >= 26) {
                i5 = R$styleable.TextAppearance_fontVariationSettings;
                if (s2VarS.r(i5)) {
                    strN = s2VarS.n(i5);
                } else {
                    strN = null;
                }
            } else {
                strN = null;
            }
            s2VarS.v();
        } else {
            strN = null;
            colorStateListC = null;
            strN2 = null;
            zA = false;
            colorStateListC2 = null;
            colorStateListC3 = null;
            z2 = false;
        }
        s2 s2VarU2 = s2.u(context, attributeSet, R$styleable.N, i, 0);
        if (z3) {
            i2 = 23;
        } else {
            int i17 = R$styleable.TextAppearance_textAllCaps;
            if (s2VarU2.r(i17)) {
                zA = s2VarU2.a(i17, false);
                i2 = 23;
                z2 = true;
            } else {
                i2 = 23;
            }
        }
        if (i10 < i2) {
            int i18 = R$styleable.TextAppearance_android_textColor;
            if (s2VarU2.r(i18)) {
                colorStateListC = s2VarU2.c(i18);
            }
            int i19 = R$styleable.TextAppearance_android_textColorHint;
            if (s2VarU2.r(i19)) {
                colorStateListC2 = s2VarU2.c(i19);
            }
            int i20 = R$styleable.TextAppearance_android_textColorLink;
            if (s2VarU2.r(i20)) {
                colorStateListC3 = s2VarU2.c(i20);
            }
        }
        int i21 = R$styleable.TextAppearance_textLocale;
        if (s2VarU2.r(i21)) {
            strN2 = s2VarU2.n(i21);
        }
        if (i10 >= 26) {
            int i22 = R$styleable.TextAppearance_fontVariationSettings;
            if (s2VarU2.r(i22)) {
                strN3 = s2VarU2.n(i22);
            } else {
                strN3 = strN;
            }
        } else {
            strN3 = strN;
        }
        if (i10 >= 28) {
            int i23 = R$styleable.TextAppearance_android_textSize;
            if (s2VarU2.r(i23)) {
                lVar = lVarB;
                if (s2VarU2.e(i23, -1) == 0) {
                    this.f997a.setTextSize(0, 0.0f);
                }
            } else {
                lVar = lVarB;
            }
        } else {
            lVar = lVarB;
        }
        C(context, s2VarU2);
        s2VarU2.v();
        if (colorStateListC != null) {
            this.f997a.setTextColor(colorStateListC);
        }
        if (colorStateListC2 != null) {
            this.f997a.setHintTextColor(colorStateListC2);
        }
        if (colorStateListC3 != null) {
            this.f997a.setLinkTextColor(colorStateListC3);
        }
        if (!z3 && z2) {
            s(zA);
        }
        Typeface typeface = this.f1004l;
        if (typeface != null) {
            if (this.k == -1) {
                this.f997a.setTypeface(typeface, this.j);
            } else {
                this.f997a.setTypeface(typeface);
            }
        }
        if (strN3 != null) {
            this.f997a.setFontVariationSettings(strN3);
        }
        if (strN2 != null) {
            if (i10 >= 24) {
                this.f997a.setTextLocales(LocaleList.forLanguageTags(strN2));
            } else if (i10 >= 21) {
                this.f997a.setTextLocale(Locale.forLanguageTag(strN2.substring(0, strN2.indexOf(44))));
            }
        }
        this.i.q(attributeSet, i);
        if (androidx.core.widget.b.M && this.i.l() != 0) {
            int[] iArrK = this.i.k();
            if (iArrK.length > 0) {
                if (this.f997a.getAutoSizeStepGranularity() != -1.0f) {
                    this.f997a.setAutoSizeTextTypeUniformWithConfiguration(this.i.i(), this.i.h(), this.i.j(), 0);
                } else {
                    this.f997a.setAutoSizeTextTypeUniformWithPresetSizes(iArrK, 0);
                }
            }
        }
        s2 s2VarT = s2.t(context, attributeSet, R$styleable.n);
        int iM2 = s2VarT.m(R$styleable.AppCompatTextView_drawableLeftCompat, -1);
        l lVar2 = lVar;
        Drawable drawableC = iM2 != -1 ? lVar2.c(context, iM2) : null;
        int iM3 = s2VarT.m(R$styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableC2 = iM3 != -1 ? lVar2.c(context, iM3) : null;
        int iM4 = s2VarT.m(R$styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableC3 = iM4 != -1 ? lVar2.c(context, iM4) : null;
        int iM5 = s2VarT.m(R$styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableC4 = iM5 != -1 ? lVar2.c(context, iM5) : null;
        int iM6 = s2VarT.m(R$styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableC5 = iM6 != -1 ? lVar2.c(context, iM6) : null;
        int iM7 = s2VarT.m(R$styleable.AppCompatTextView_drawableEndCompat, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iM7 != -1 ? lVar2.c(context, iM7) : null);
        int i24 = R$styleable.AppCompatTextView_drawableTint;
        if (s2VarT.r(i24)) {
            androidx.core.widget.b0.f(this.f997a, s2VarT.c(i24));
        }
        int i25 = R$styleable.AppCompatTextView_drawableTintMode;
        if (s2VarT.r(i25)) {
            i3 = -1;
            androidx.core.widget.b0.g(this.f997a, n1.d(s2VarT.j(i25, -1), null));
        } else {
            i3 = -1;
        }
        int iE = s2VarT.e(R$styleable.AppCompatTextView_firstBaselineToTopHeight, i3);
        int iE2 = s2VarT.e(R$styleable.AppCompatTextView_lastBaselineToBottomHeight, i3);
        int iE3 = s2VarT.e(R$styleable.AppCompatTextView_lineHeight, i3);
        s2VarT.v();
        if (iE != i3) {
            androidx.core.widget.b0.h(this.f997a, iE);
        }
        if (iE2 != i3) {
            androidx.core.widget.b0.i(this.f997a, iE2);
        }
        if (iE3 != i3) {
            androidx.core.widget.b0.j(this.f997a, iE3);
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.m) {
            this.f1004l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (androidx.core.view.q0.I(textView)) {
                    textView.post(new b(textView, typeface, this.j));
                } else {
                    textView.setTypeface(typeface, this.j);
                }
            }
        }
    }

    void o(boolean z2, int i, int i2, int i3, int i4) {
        if (androidx.core.widget.b.M) {
            return;
        }
        c();
    }

    void q(Context context, int i) {
        String strN;
        ColorStateList colorStateListC;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        s2 s2VarS = s2.s(context, i, R$styleable.N);
        int i2 = R$styleable.TextAppearance_textAllCaps;
        if (s2VarS.r(i2)) {
            s(s2VarS.a(i2, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23) {
            int i4 = R$styleable.TextAppearance_android_textColor;
            if (s2VarS.r(i4) && (colorStateListC3 = s2VarS.c(i4)) != null) {
                this.f997a.setTextColor(colorStateListC3);
            }
            int i5 = R$styleable.TextAppearance_android_textColorLink;
            if (s2VarS.r(i5) && (colorStateListC2 = s2VarS.c(i5)) != null) {
                this.f997a.setLinkTextColor(colorStateListC2);
            }
            int i6 = R$styleable.TextAppearance_android_textColorHint;
            if (s2VarS.r(i6) && (colorStateListC = s2VarS.c(i6)) != null) {
                this.f997a.setHintTextColor(colorStateListC);
            }
        }
        int i7 = R$styleable.TextAppearance_android_textSize;
        if (s2VarS.r(i7) && s2VarS.e(i7, -1) == 0) {
            this.f997a.setTextSize(0, 0.0f);
        }
        C(context, s2VarS);
        if (i3 >= 26) {
            int i8 = R$styleable.TextAppearance_fontVariationSettings;
            if (s2VarS.r(i8) && (strN = s2VarS.n(i8)) != null) {
                this.f997a.setFontVariationSettings(strN);
            }
        }
        s2VarS.v();
        Typeface typeface = this.f1004l;
        if (typeface != null) {
            this.f997a.setTypeface(typeface, this.j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        y.c.f(editorInfo, textView.getText());
    }

    void s(boolean z2) {
        this.f997a.setAllCaps(z2);
    }

    void t(int i, int i2, int i3, int i4) {
        this.i.r(i, i2, i3, i4);
    }

    void u(int[] iArr, int i) {
        this.i.s(iArr, i);
    }

    void v(int i) {
        this.i.t(i);
    }

    void w(ColorStateList colorStateList) {
        if (this.f1003h == null) {
            this.f1003h = new q2();
        }
        q2 q2Var = this.f1003h;
        q2Var.f947a = colorStateList;
        q2Var.f950d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f1003h == null) {
            this.f1003h = new q2();
        }
        q2 q2Var = this.f1003h;
        q2Var.f948b = mode;
        q2Var.f949c = mode != null;
        z();
    }

    u0(TextView textView) {
        this.f997a = textView;
        this.i = new h1(textView);
    }

    private static q2 d(Context context, l lVar, int i) {
        ColorStateList colorStateListF = lVar.f(context, i);
        if (colorStateListF != null) {
            q2 q2Var = new q2();
            q2Var.f950d = true;
            q2Var.f947a = colorStateListF;
            return q2Var;
        }
        return null;
    }

    void p() {
        b();
    }
}
