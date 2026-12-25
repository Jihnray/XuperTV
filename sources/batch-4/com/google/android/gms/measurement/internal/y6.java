package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class y6 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ b7 b;

    y6(b7 b7Var, long j) {
        this.b = b7Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((j5) this.b).a.y().n(this.a);
        this.b.f27e = null;
    }
}
