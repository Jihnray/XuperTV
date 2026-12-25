package u1;

import f2.k;
import m1.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements v<byte[]> {
    private final byte[] a;

    public void b() {
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public byte[] get() {
        return this.a;
    }

    public Class<byte[]> c() {
        return byte[].class;
    }

    public int getSize() {
        return this.a.length;
    }

    public b(byte[] bArr) {
        this.a = (byte[]) k.d(bArr);
    }
}
