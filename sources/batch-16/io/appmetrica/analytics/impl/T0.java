package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class T0 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C0147u1 b;

    public T0(C0147u1 c0147u1, boolean z) {
        this.b = c0147u1;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0263z0 c0263z0 = this.b.a;
        boolean z = this.a;
        c0263z0.getClass();
        C0241y0.c().setDataSendingEnabled(z);
    }
}
