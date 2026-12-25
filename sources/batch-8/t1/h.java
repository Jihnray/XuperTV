package t1;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class h implements k1.l<Bitmap> {
    protected abstract Bitmap c(n1.d dVar, Bitmap bitmap, int i, int i2);

    public final m1.v<Bitmap> b(Context context, m1.v<Bitmap> vVar, int i, int i2) {
        if (f2.l.v(i, i2)) {
            n1.d dVarG = com.bumptech.glide.c.d(context).g();
            Bitmap bitmap = (Bitmap) vVar.get();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap bitmapC = c(dVarG, bitmap, i, i2);
            if (!bitmap.equals(bitmapC)) {
                return g.e(bitmapC, dVarG);
            }
            return vVar;
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
