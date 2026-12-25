package t1;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g implements m1.v<Bitmap>, m1.r {
    private final Bitmap a;
    private final n1.d b;

    public static g e(Bitmap bitmap, n1.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new g(bitmap, dVar);
    }

    public void a() {
        this.a.prepareToDraw();
    }

    public void b() {
        this.b.c(this.a);
    }

    public Class<Bitmap> c() {
        return Bitmap.class;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public Bitmap get() {
        return this.a;
    }

    public int getSize() {
        return f2.l.i(this.a);
    }

    public g(Bitmap bitmap, n1.d dVar) {
        this.a = (Bitmap) f2.k.e(bitmap, "Bitmap must not be null");
        this.b = (n1.d) f2.k.e(dVar, "BitmapPool must not be null");
    }
}
