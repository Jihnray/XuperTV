package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.appcompat.R$attr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i extends CheckBox implements androidx.core.widget.d0, androidx.core.view.n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u0 f860c;

    public i(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.checkboxStyle);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        k kVar = this.f858a;
        if (kVar != null) {
            kVar.f();
        }
    }

    public i(Context context, AttributeSet attributeSet, int i) {
        super(p2.b(context), attributeSet, i);
        n2.a(this, getContext());
        k kVar = new k(this);
        this.f858a = kVar;
        kVar.e(attributeSet, i);
        g gVar = new g(this);
        this.f859b = gVar;
        gVar.e(attributeSet, i);
        u0 u0Var = new u0(this);
        this.f860c = u0Var;
        u0Var.m(attributeSet, i);
    }

    @Override // androidx.core.view.n0
    public ColorStateList getSupportBackgroundTintList() {
        g gVar = this.f859b;
        if (gVar != null) {
            return gVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.n0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        g gVar = this.f859b;
        if (gVar != null) {
            return gVar.d();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        k kVar = this.f858a;
        if (kVar != null) {
            return kVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        k kVar = this.f858a;
        if (kVar != null) {
            return kVar.d();
        }
        return null;
    }

    @Override // androidx.core.view.n0
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        g gVar = this.f859b;
        if (gVar != null) {
            gVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.n0
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        g gVar = this.f859b;
        if (gVar != null) {
            gVar.j(mode);
        }
    }

    @Override // androidx.core.widget.d0
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        k kVar = this.f858a;
        if (kVar != null) {
            kVar.g(colorStateList);
        }
    }

    @Override // androidx.core.widget.d0
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        k kVar = this.f858a;
        if (kVar != null) {
            kVar.h(mode);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        g gVar = this.f859b;
        if (gVar != null) {
            gVar.b();
        }
        u0 u0Var = this.f860c;
        if (u0Var != null) {
            u0Var.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        k kVar = this.f858a;
        if (kVar != null) {
            return kVar.b(compoundPaddingLeft);
        }
        return compoundPaddingLeft;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        g gVar = this.f859b;
        if (gVar != null) {
            gVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        g gVar = this.f859b;
        if (gVar != null) {
            gVar.g(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(e.b.d(getContext(), i));
    }
}
