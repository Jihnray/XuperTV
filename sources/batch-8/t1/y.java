package t1;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class y extends h {
    private static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(k1.f.a);

    public int hashCode() {
        return 1572326941;
    }

    public void a(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    public boolean equals(Object obj) {
        return obj instanceof y;
    }

    @Override // t1.h
    protected Bitmap c(n1.d dVar, Bitmap bitmap, int i, int i2) {
        return i0.e(dVar, bitmap, i, i2);
    }
}
