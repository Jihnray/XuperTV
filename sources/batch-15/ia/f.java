package ia;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f extends Drawable {
    private final Drawable a;
    private final Drawable b;
    private final Drawable c;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        kotlin.jvm.internal.k.f(canvas, "canvas");
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public f(Drawable drawable, Drawable drawable2, Drawable drawable3) {
        kotlin.jvm.internal.k.f(drawable, "normalDrawable");
        kotlin.jvm.internal.k.f(drawable2, "selectDrawable");
        kotlin.jvm.internal.k.f(drawable3, "focusDrawable");
        this.a = drawable;
        this.b = drawable2;
        this.c = drawable3;
    }

    public final Drawable a() {
        return this.c;
    }

    public final Drawable b() {
        return this.a;
    }

    public final Drawable c() {
        return this.b;
    }
}
