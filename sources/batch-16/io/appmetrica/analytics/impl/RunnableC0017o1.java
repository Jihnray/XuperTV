package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RunnableC0017o1 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ C0147u1 b;

    public RunnableC0017o1(C0147u1 c0147u1, String str) {
        this.b = c0147u1;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0147u1.a(this.b).reportEvent(this.a);
    }
}
