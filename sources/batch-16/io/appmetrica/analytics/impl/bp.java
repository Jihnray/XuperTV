package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class bp implements Runnable {
    public final /* synthetic */ Eb a;
    public final /* synthetic */ V b;

    public /* synthetic */ bp(Eb eb, V v) {
        this.a = eb;
        this.b = v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Eb.a(this.a, this.b);
    }
}
