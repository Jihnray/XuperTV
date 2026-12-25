package x3;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class e0 extends c0 {
    private static final WeakReference c = new WeakReference(null);
    private WeakReference b;

    @Override // x3.c0
    final byte[] g0() {
        byte[] bArrH0;
        synchronized (this) {
            bArrH0 = (byte[]) this.b.get();
            if (bArrH0 == null) {
                bArrH0 = h0();
                this.b = new WeakReference(bArrH0);
            }
        }
        return bArrH0;
    }

    protected abstract byte[] h0();

    e0(byte[] bArr) {
        super(bArr);
        this.b = c;
    }
}
