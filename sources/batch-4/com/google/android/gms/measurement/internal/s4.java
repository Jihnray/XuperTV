package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class s4 implements Runnable {
    final /* synthetic */ d a;
    final /* synthetic */ t9 b;
    final /* synthetic */ i5 c;

    s4(i5 i5Var, d dVar, t9 t9Var) {
        this.c = i5Var;
        this.a = dVar;
        this.b = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.e();
        if (this.a.c.f() == null) {
            this.c.a.t(this.a, this.b);
        } else {
            this.c.a.z(this.a, this.b);
        }
    }
}
