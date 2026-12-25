package t1;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f implements k1.j<ImageDecoder.Source, Bitmap> {
    private final n1.d a = new n1.e();

    public boolean d(ImageDecoder.Source source, k1.h hVar) {
        return true;
    }

    public m1.v<Bitmap> c(ImageDecoder.Source source, int i, int i2, k1.h hVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new s1.n(i, i2, hVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new g(bitmapDecodeBitmap, this.a);
    }

    public /* bridge */ /* synthetic */ boolean a(Object obj, k1.h hVar) {
        return d(d.a(obj), hVar);
    }

    public /* bridge */ /* synthetic */ m1.v b(Object obj, int i, int i2, k1.h hVar) {
        return c(d.a(obj), i, i2, hVar);
    }
}
