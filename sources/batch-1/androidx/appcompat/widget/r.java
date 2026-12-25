package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class r extends ImageView implements androidx.core.view.n0, androidx.core.widget.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f952b;

    public r(Context context) {
        this(context, null);
    }

    public r(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.core.view.n0
    public ColorStateList getSupportBackgroundTintList() {
        g gVar = this.f951a;
        if (gVar != null) {
            return gVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.n0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        g gVar = this.f951a;
        if (gVar != null) {
            return gVar.d();
        }
        return null;
    }

    @Override // androidx.core.widget.f0
    public ColorStateList getSupportImageTintList() {
        q qVar = this.f952b;
        if (qVar != null) {
            return qVar.c();
        }
        return null;
    }

    @Override // androidx.core.widget.f0
    public PorterDuff.Mode getSupportImageTintMode() {
        q qVar = this.f952b;
        if (qVar != null) {
            return qVar.d();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f952b.e() && super.hasOverlappingRendering();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        q qVar = this.f952b;
        if (qVar != null) {
            qVar.g(i);
        }
    }

    @Override // androidx.core.view.n0
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        g gVar = this.f951a;
        if (gVar != null) {
            gVar.i(colorStateList);
        }
    }

    @Override // androidx.core.view.n0
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        g gVar = this.f951a;
        if (gVar != null) {
            gVar.j(mode);
        }
    }

    @Override // androidx.core.widget.f0
    public void setSupportImageTintList(ColorStateList colorStateList) {
        q qVar = this.f952b;
        if (qVar != null) {
            qVar.h(colorStateList);
        }
    }

    @Override // androidx.core.widget.f0
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        q qVar = this.f952b;
        if (qVar != null) {
            qVar.i(mode);
        }
    }

    public r(Context context, AttributeSet attributeSet, int i) {
        super(p2.b(context), attributeSet, i);
        n2.a(this, getContext());
        g gVar = new g(this);
        this.f951a = gVar;
        gVar.e(attributeSet, i);
        q qVar = new q(this);
        this.f952b = qVar;
        qVar.f(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        g gVar = this.f951a;
        if (gVar != null) {
            gVar.b();
        }
        q qVar = this.f952b;
        if (qVar != null) {
            qVar.b();
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        g gVar = this.f951a;
        if (gVar != null) {
            gVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        g gVar = this.f951a;
        if (gVar != null) {
            gVar.g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        q qVar = this.f952b;
        if (qVar != null) {
            qVar.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        q qVar = this.f952b;
        if (qVar != null) {
            qVar.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        q qVar = this.f952b;
        if (qVar != null) {
            qVar.b();
        }
    }
}
