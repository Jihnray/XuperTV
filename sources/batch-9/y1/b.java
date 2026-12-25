package y1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import f2.k;
import k1.h;
import m1.v;
import t1.c0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements e<Bitmap, BitmapDrawable> {
    private final Resources a;

    @Override // y1.e
    public v<BitmapDrawable> a(v<Bitmap> vVar, h hVar) {
        return c0.e(this.a, vVar);
    }

    public b(Resources resources) {
        this.a = (Resources) k.d(resources);
    }
}
