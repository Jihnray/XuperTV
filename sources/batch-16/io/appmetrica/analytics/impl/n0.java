package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n0 implements Runnable {
    public final /* synthetic */ C0040p0 a;

    public n0(C0040p0 c0040p0) {
        this.a = c0040p0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0040p0 c0040p0 = this.a;
        synchronized (c0040p0) {
            if (c0040p0.a != null && c0040p0.a()) {
                try {
                    c0040p0.d = null;
                    c0040p0.a.unbindService(c0040p0.j);
                } catch (Throwable unused) {
                }
            }
            c0040p0.d = null;
        }
    }
}
