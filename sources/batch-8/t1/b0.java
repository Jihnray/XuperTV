package t1;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b0 implements k1.j<InputStream, Bitmap> {
    private final f a = new f();

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(InputStream inputStream, k1.h hVar) {
        return true;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public m1.v<Bitmap> b(InputStream inputStream, int i, int i2, k1.h hVar) {
        return this.a.c(ImageDecoder.createSource(f2.a.b(inputStream)), i, i2, hVar);
    }
}
