package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class N0 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ u1 b;

    public N0(u1 u1Var, String str) {
        this.b = u1Var;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.d().b.a(this.a, false);
    }
}
