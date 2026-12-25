package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ih implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ hi c;

    public Ih(hi hiVar, String str, Throwable th) {
        this.c = hiVar;
        this.a = str;
        this.b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.c;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportError(this.a, this.b);
    }
}
