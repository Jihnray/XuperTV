package t1;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m extends h {
    private static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(k1.f.a);

    public int hashCode() {
        return -670243078;
    }

    public void a(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    public boolean equals(Object obj) {
        return obj instanceof m;
    }

    @Override // t1.h
    protected Bitmap c(n1.d dVar, Bitmap bitmap, int i, int i2) {
        return i0.c(dVar, bitmap, i, i2);
    }
}
