package t1;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g0 extends h {
    private static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(k1.f.a);
    private final int b;

    public void a(MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // t1.h
    protected Bitmap c(n1.d dVar, Bitmap bitmap, int i, int i2) {
        return i0.n(dVar, bitmap, this.b);
    }

    public boolean equals(Object obj) {
        return (obj instanceof g0) && this.b == ((g0) obj).b;
    }

    public int hashCode() {
        return f2.l.p(-569625254, f2.l.o(this.b));
    }

    public g0(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        f2.k.a(z, "roundingRadius must be greater than 0.");
        this.b = i;
    }
}
