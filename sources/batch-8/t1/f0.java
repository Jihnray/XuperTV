package t1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f0 implements k1.j<Uri, Bitmap> {
    private final v1.l a;
    private final n1.d b;

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public m1.v<Bitmap> b(Uri uri, int i, int i2, k1.h hVar) {
        m1.v vVarC = this.a.c(uri, i, i2, hVar);
        if (vVarC == null) {
            return null;
        }
        return v.a(this.b, (Drawable) vVarC.get(), i, i2);
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(Uri uri, k1.h hVar) {
        return "android.resource".equals(uri.getScheme());
    }

    public f0(v1.l lVar, n1.d dVar) {
        this.a = lVar;
        this.b = dVar;
    }
}
