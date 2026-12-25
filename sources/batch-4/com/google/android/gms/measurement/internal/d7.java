package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d7 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ boolean b;
    final /* synthetic */ k9 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ b8 f52d;

    d7(b8 b8Var, t9 t9Var, boolean z, k9 k9Var) {
        this.f52d = b8Var;
        this.a = t9Var;
        this.b = z;
        this.c = k9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var = this.f52d;
        r4.f fVar = b8Var.f31d;
        if (fVar == null) {
            ((j5) b8Var).a.b().r().a("Discarding data. Failed to set user property");
            return;
        }
        a4.n.i(this.a);
        this.f52d.r(fVar, this.b ? null : this.c, this.a);
        this.f52d.E();
    }
}
