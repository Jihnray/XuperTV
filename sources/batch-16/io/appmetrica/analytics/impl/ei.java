package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ei implements Runnable {
    public final /* synthetic */ hi a;

    public ei(hi hiVar) {
        this.a = hiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.a;
        hi.a(hiVar.a, hiVar.d, hiVar.e).clearAppEnvironment();
    }
}
