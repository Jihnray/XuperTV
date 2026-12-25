package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Kh implements Runnable {
    public final /* synthetic */ Throwable a;
    public final /* synthetic */ hi b;

    public Kh(hi hiVar, Throwable th) {
        this.b = hiVar;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportUnhandledException(this.a);
    }
}
