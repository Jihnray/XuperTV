package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class y4 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ i5 b;

    y4(i5 i5Var, t9 t9Var) {
        this.b = i5Var;
        this.a = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.e();
        this.b.a.v(this.a);
    }
}
