package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fi implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ hi b;

    public fi(hi hiVar, String str) {
        this.b = hiVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).reportEvent(this.a);
    }
}
