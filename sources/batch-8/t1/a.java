package t1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a<DataType> implements k1.j<DataType, BitmapDrawable> {
    private final k1.j<DataType, Bitmap> a;
    private final Resources b;

    public boolean a(DataType datatype, k1.h hVar) {
        return this.a.a(datatype, hVar);
    }

    public m1.v<BitmapDrawable> b(DataType datatype, int i, int i2, k1.h hVar) {
        return c0.e(this.b, this.a.b(datatype, i, i2, hVar));
    }

    public a(Resources resources, k1.j<DataType, Bitmap> jVar) {
        this.b = (Resources) f2.k.d(resources);
        this.a = (k1.j) f2.k.d(jVar);
    }
}
