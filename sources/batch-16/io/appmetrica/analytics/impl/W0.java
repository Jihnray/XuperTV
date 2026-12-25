package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class W0 implements Runnable {
    public final /* synthetic */ C0147u1 a;

    public W0(C0147u1 c0147u1) {
        this.a = c0147u1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0147u1.a(this.a).sendEventsBuffer();
    }
}
