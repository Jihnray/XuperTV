package v1;

import android.graphics.drawable.Drawable;
import m1.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class k extends j<Drawable> {
    public void b() {
    }

    static v<Drawable> e(Drawable drawable) {
        if (drawable != null) {
            return new k(drawable);
        }
        return null;
    }

    public Class<Drawable> c() {
        return this.a.getClass();
    }

    public int getSize() {
        return Math.max(1, this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * 4);
    }

    private k(Drawable drawable) {
        super(drawable);
    }
}
