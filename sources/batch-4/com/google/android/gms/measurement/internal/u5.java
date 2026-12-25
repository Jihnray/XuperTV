package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class u5 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ p6 b;

    u5(p6 p6Var, long j) {
        this.b = p6Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((j5) this.b).a.F().k.b(this.a);
        ((j5) this.b).a.b().q().b("Session timeout duration set", Long.valueOf(this.a));
    }
}
