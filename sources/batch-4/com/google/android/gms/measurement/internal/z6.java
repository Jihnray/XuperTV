package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class z6 implements Runnable {
    final /* synthetic */ u6 a;
    final /* synthetic */ long b;
    final /* synthetic */ b7 c;

    z6(b7 b7Var, u6 u6Var, long j) {
        this.c = b7Var;
        this.a = u6Var;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.p(this.a, false, this.b);
        b7 b7Var = this.c;
        b7Var.f27e = null;
        ((j5) b7Var).a.L().u(null);
    }
}
