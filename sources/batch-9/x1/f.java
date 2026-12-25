package x1;

import android.content.Context;
import android.graphics.Bitmap;
import f2.k;
import java.security.MessageDigest;
import k1.l;
import m1.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f implements l<c> {
    private final l<Bitmap> b;

    public void a(MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.b.equals(((f) obj).b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public f(l<Bitmap> lVar) {
        this.b = (l) k.d(lVar);
    }

    public v<c> b(Context context, v<c> vVar, int i, int i2) {
        c cVar = (c) vVar.get();
        v gVar = new t1.g(cVar.e(), com.bumptech.glide.c.d(context).g());
        v vVarB = this.b.b(context, gVar, i, i2);
        if (!gVar.equals(vVarB)) {
            gVar.b();
        }
        cVar.m(this.b, (Bitmap) vVarB.get());
        return vVar;
    }
}
