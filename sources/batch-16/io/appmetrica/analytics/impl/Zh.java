package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Zh implements Runnable {
    public final /* synthetic */ Rn a;
    public final /* synthetic */ hi b;

    public Zh(hi hiVar, Rn rn) {
        this.b = hiVar;
        this.a = rn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).a(this.a);
    }
}
