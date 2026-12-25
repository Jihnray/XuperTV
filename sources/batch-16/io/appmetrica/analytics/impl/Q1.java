package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Q1 implements Runnable {
    public final /* synthetic */ be a;
    public final /* synthetic */ C0269z7 b;

    public Q1(S1 s1, C0269z7 c0269z7) {
        this.a = s1;
        this.b = c0269z7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.consume(this.b);
    }
}
