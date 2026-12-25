package t1;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j0 implements k1.j<Bitmap, Bitmap> {

    private static final class a implements m1.v<Bitmap> {
        private final Bitmap a;

        public void b() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Bitmap get() {
            return this.a;
        }

        public Class<Bitmap> c() {
            return Bitmap.class;
        }

        public int getSize() {
            return f2.l.i(this.a);
        }

        a(Bitmap bitmap) {
            this.a = bitmap;
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(Bitmap bitmap, k1.h hVar) {
        return true;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public m1.v<Bitmap> b(Bitmap bitmap, int i, int i2, k1.h hVar) {
        return new a(bitmap);
    }
}
