package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e5 implements Runnable {
    final /* synthetic */ k9 a;
    final /* synthetic */ t9 b;
    final /* synthetic */ i5 c;

    e5(i5 i5Var, k9 k9Var, t9 t9Var) {
        this.c = i5Var;
        this.a = k9Var;
        this.b = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.e();
        if (this.a.f() == null) {
            this.c.a.u(this.a, this.b);
        } else {
            this.c.a.B(this.a, this.b);
        }
    }
}
