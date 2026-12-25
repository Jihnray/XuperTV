package y1;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import k1.h;
import m1.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements e<Drawable, byte[]> {
    private final n1.d a;
    private final e<Bitmap, byte[]> b;
    private final e<x1.c, byte[]> c;

    /* JADX WARN: Multi-variable type inference failed */
    private static v<x1.c> b(v<Drawable> vVar) {
        return vVar;
    }

    public c(n1.d dVar, e<Bitmap, byte[]> eVar, e<x1.c, byte[]> eVar2) {
        this.a = dVar;
        this.b = eVar;
        this.c = eVar2;
    }

    @Override // y1.e
    public v<byte[]> a(v<Drawable> vVar, h hVar) {
        Drawable drawable = (Drawable) vVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(t1.g.e(((BitmapDrawable) drawable).getBitmap(), this.a), hVar);
        }
        if (drawable instanceof x1.c) {
            return this.c.a(b(vVar), hVar);
        }
        return null;
    }
}
