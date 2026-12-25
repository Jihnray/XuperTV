package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class q7 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ boolean b;
    final /* synthetic */ v c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ b8 f157e;

    q7(b8 b8Var, boolean z, t9 t9Var, boolean z2, v vVar, String str) {
        this.f157e = b8Var;
        this.a = t9Var;
        this.b = z2;
        this.c = vVar;
        this.f156d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var = this.f157e;
        r4.f fVar = b8Var.f31d;
        if (fVar == null) {
            ((j5) b8Var).a.b().r().a("Discarding data. Failed to send event to service");
            return;
        }
        a4.n.i(this.a);
        this.f157e.r(fVar, this.b ? null : this.c, this.a);
        this.f157e.E();
    }
}
