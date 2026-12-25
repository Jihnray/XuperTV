package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class v7 implements Runnable {
    final /* synthetic */ r4.f a;
    final /* synthetic */ a8 b;

    v7(a8 a8Var, r4.f fVar) {
        this.b = a8Var;
        this.a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b) {
            a8.a(this.b, false);
            if (!this.b.c.z()) {
                ((j5) this.b.c).a.b().v().a("Connected to service");
                this.b.c.x(this.a);
            }
        }
    }
}
