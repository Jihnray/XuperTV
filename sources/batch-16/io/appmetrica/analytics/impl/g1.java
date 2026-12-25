package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g1 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C0147u1 c;

    public g1(C0147u1 c0147u1, String str, String str2) {
        this.c = c0147u1;
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0263z0 c0263z0 = this.c.a;
        String str = this.a;
        String str2 = this.b;
        c0263z0.getClass();
        C0241y0.c().putAppEnvironmentValue(str, str2);
    }
}
