package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Th implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ hi b;

    public Th(hi hiVar, boolean z) {
        this.b = hiVar;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).setDataSendingEnabled(this.a);
    }
}
