package x1;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements i1.a.a {
    private final n1.d a;
    private final n1.b b;

    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return this.a.e(i, i2, config);
    }

    public int[] b(int i) {
        n1.b bVar = this.b;
        return bVar == null ? new int[i] : (int[]) bVar.e(i, int[].class);
    }

    public void c(Bitmap bitmap) {
        this.a.c(bitmap);
    }

    public void d(byte[] bArr) {
        n1.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.d(bArr);
    }

    public byte[] e(int i) {
        n1.b bVar = this.b;
        return bVar == null ? new byte[i] : (byte[]) bVar.e(i, byte[].class);
    }

    public void f(int[] iArr) {
        n1.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.d(iArr);
    }

    public b(n1.d dVar, n1.b bVar) {
        this.a = dVar;
        this.b = bVar;
    }
}
