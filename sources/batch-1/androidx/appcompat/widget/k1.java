package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k1 extends ToggleButton implements androidx.core.view.n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u0 f892b;

    public k1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    public k1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        n2.a(this, getContext());
        g gVar = new g(this);
        this.f891a = gVar;
        gVar.e(attributeSet, i);
        u0 u0Var = new u0(this);
        this.f892b = u0Var;
        u0Var.m(attributeSet, i);
    }

    @Override // androidx.core.view.n0
    public ColorStateList getSupportBackgroundTintList() {
        g gVar = this.f891a;
        if (gVar != null) {
            return gVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.n0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        g gVar = this.f891a;
        if (gVar != null) {
            return gVar.d();
        }
        return null;
    }

    @Override // androidx.core.view.n0
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        g gVar = this.f891a;
        if (gVar != null) {
            gVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.n0
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        g gVar = this.f891a;
        if (gVar != null) {
            gVar.j(mode);
        }
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        g gVar = this.f891a;
        if (gVar != null) {
            gVar.b();
        }
        u0 u0Var = this.f892b;
        if (u0Var != null) {
            u0Var.b();
        }
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        g gVar = this.f891a;
        if (gVar != null) {
            gVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        g gVar = this.f891a;
        if (gVar != null) {
            gVar.g(i);
        }
    }
}
