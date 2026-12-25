package t1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c0 implements m1.v<BitmapDrawable>, m1.r {
    private final Resources a;
    private final m1.v<Bitmap> b;

    public static m1.v<BitmapDrawable> e(Resources resources, m1.v<Bitmap> vVar) {
        if (vVar == null) {
            return null;
        }
        return new c0(resources, vVar);
    }

    public void a() {
        m1.v<Bitmap> vVar = this.b;
        if (vVar instanceof m1.r) {
            ((m1.r) vVar).a();
        }
    }

    public void b() {
        this.b.b();
    }

    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.a, (Bitmap) this.b.get());
    }

    public int getSize() {
        return this.b.getSize();
    }

    private c0(Resources resources, m1.v<Bitmap> vVar) {
        this.a = (Resources) f2.k.d(resources);
        this.b = (m1.v) f2.k.d(vVar);
    }
}
