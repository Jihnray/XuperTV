package t1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class w implements k1.l<Drawable> {
    private final k1.l<Bitmap> b;
    private final boolean c;

    public k1.l<BitmapDrawable> c() {
        return this;
    }

    public void a(MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    public boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.b.equals(((w) obj).b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public w(k1.l<Bitmap> lVar, boolean z) {
        this.b = lVar;
        this.c = z;
    }

    private m1.v<Drawable> d(Context context, m1.v<Bitmap> vVar) {
        return c0.e(context.getResources(), vVar);
    }

    public m1.v<Drawable> b(Context context, m1.v<Drawable> vVar, int i, int i2) {
        n1.d dVarG = com.bumptech.glide.c.d(context).g();
        Drawable drawable = (Drawable) vVar.get();
        m1.v<Bitmap> vVarA = v.a(dVarG, drawable, i, i2);
        if (vVarA == null) {
            if (!this.c) {
                return vVar;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        m1.v<Bitmap> vVarB = this.b.b(context, vVarA, i, i2);
        if (vVarB.equals(vVarA)) {
            vVarB.b();
            return vVar;
        }
        return d(context, vVarB);
    }
}
