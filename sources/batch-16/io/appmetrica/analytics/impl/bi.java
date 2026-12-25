package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bi implements Runnable {
    public final /* synthetic */ V a;
    public final /* synthetic */ hi b;

    public bi(hi hiVar, V v) {
        this.b = hiVar;
        this.a = v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).a(this.a);
    }
}
