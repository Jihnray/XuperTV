package t1;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements k1.k<BitmapDrawable> {
    private final n1.d a;
    private final k1.k<Bitmap> b;

    public k1.c b(k1.h hVar) {
        return this.b.b(hVar);
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public boolean a(m1.v<BitmapDrawable> vVar, File file, k1.h hVar) {
        return this.b.a(new g(((BitmapDrawable) vVar.get()).getBitmap(), this.a), file, hVar);
    }

    public b(n1.d dVar, k1.k<Bitmap> kVar) {
        this.a = dVar;
        this.b = kVar;
    }
}
