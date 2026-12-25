package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class r7 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ boolean b;
    final /* synthetic */ d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ d f163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ b8 f164e;

    r7(b8 b8Var, boolean z, t9 t9Var, boolean z2, d dVar, d dVar2) {
        this.f164e = b8Var;
        this.a = t9Var;
        this.b = z2;
        this.c = dVar;
        this.f163d = dVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var = this.f164e;
        r4.f fVar = b8Var.f31d;
        if (fVar == null) {
            ((j5) b8Var).a.b().r().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        a4.n.i(this.a);
        this.f164e.r(fVar, this.b ? null : this.c, this.a);
        this.f164e.E();
    }
}
