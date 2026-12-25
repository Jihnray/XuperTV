package n1;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e implements d {
    @Override // n1.d
    public void a(int i) {
    }

    @Override // n1.d
    public void b() {
    }

    @Override // n1.d
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // n1.d
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // n1.d
    public Bitmap e(int i, int i2, Bitmap.Config config) {
        return d(i, i2, config);
    }
}
