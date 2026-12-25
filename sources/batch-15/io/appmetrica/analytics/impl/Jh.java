package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Jh implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Throwable c;
    public final /* synthetic */ hi d;

    public Jh(hi hiVar, String str, String str2, Throwable th) {
        this.d = hiVar;
        this.a = str;
        this.b = str2;
        this.c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.d;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportError(this.a, this.b, this.c);
    }
}
