package q;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class c0 extends a0 {
    private static Method h;

    c0(Drawable drawable) {
        super(drawable);
        g();
    }

    private void g() {
        if (h == null) {
            try {
                h = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception e) {
                Log.w("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", e);
            }
        }
    }

    @Override // q.a0
    protected boolean c() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.f;
        return (drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || androidx.appcompat.widget.p.a(drawable);
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        return this.f.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        androidx.appcompat.widget.b.a(this.f, outline);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Method method;
        Drawable drawable = this.f;
        if (drawable != null && (method = h) != null) {
            try {
                return ((Boolean) method.invoke(drawable, new Object[0])).booleanValue();
            } catch (Exception e) {
                Log.w("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", e);
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        this.f.setHotspot(f, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        this.f.setHotspotBounds(i, i2, i3, i4);
    }

    c0(d0 d0Var, Resources resources) {
        super(d0Var, resources);
        g();
    }

    @Override // q.a0, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        if (super.setState(iArr)) {
            invalidateSelf();
            return true;
        }
        return false;
    }

    @Override // q.a0, android.graphics.drawable.Drawable
    public void setTint(int i) {
        if (!c()) {
            this.f.setTint(i);
        } else {
            super.setTint(i);
        }
    }

    @Override // q.a0, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (!c()) {
            this.f.setTintList(colorStateList);
        } else {
            super.setTintList(colorStateList);
        }
    }

    @Override // q.a0, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (!c()) {
            this.f.setTintMode(mode);
        } else {
            super.setTintMode(mode);
        }
    }
}
