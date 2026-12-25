package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class z0 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ a2 b;

    z0(a2 a2Var, long j) {
        this.b = a2Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a2.k(this.b, this.a);
    }
}
