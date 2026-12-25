package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class y8 implements Runnable {
    final /* synthetic */ i9 a;
    final /* synthetic */ g9 b;

    y8(g9 g9Var, i9 i9Var) {
        this.b = g9Var;
        this.a = i9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g9.k0(this.b, this.a);
        this.b.x();
    }
}
