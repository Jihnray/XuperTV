package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g8 implements Runnable {
    final /* synthetic */ g9 a;
    final /* synthetic */ Runnable b;

    g8(h8 h8Var, g9 g9Var, Runnable runnable) {
        this.a = g9Var;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.e();
        this.a.l0(this.b);
        this.a.C();
    }
}
