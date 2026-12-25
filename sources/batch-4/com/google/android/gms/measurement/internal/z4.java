package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class z4 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ i5 b;

    z4(i5 i5Var, t9 t9Var) {
        this.b = i5Var;
        this.a = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.e();
        g9 g9Var = this.b.a;
        t9 t9Var = this.a;
        g9Var.a().h();
        g9Var.g();
        a4.n.e(t9Var.a);
        g9Var.S(t9Var);
    }
}
