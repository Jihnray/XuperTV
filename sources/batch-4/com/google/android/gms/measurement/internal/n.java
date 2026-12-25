package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n implements Runnable {
    final /* synthetic */ l5 a;
    final /* synthetic */ o b;

    n(o oVar, l5 l5Var) {
        this.b = oVar;
        this.a = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d();
        if (c.a()) {
            this.a.a().z(this);
            return;
        }
        boolean zE = this.b.e();
        this.b.c = 0L;
        if (zE) {
            this.b.c();
        }
    }
}
