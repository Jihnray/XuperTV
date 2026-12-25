package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class t4 implements Runnable {
    final /* synthetic */ d a;
    final /* synthetic */ i5 b;

    t4(i5 i5Var, d dVar) {
        this.b = i5Var;
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.e();
        if (this.a.c.f() == null) {
            this.b.a.s(this.a);
        } else {
            this.b.a.y(this.a);
        }
    }
}
