package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b5 implements Runnable {
    final /* synthetic */ v a;
    final /* synthetic */ t9 b;
    final /* synthetic */ i5 c;

    b5(i5 i5Var, v vVar, t9 t9Var) {
        this.c = i5Var;
        this.a = vVar;
        this.b = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.h0(this.c.i(this.a, this.b), this.b);
    }
}
