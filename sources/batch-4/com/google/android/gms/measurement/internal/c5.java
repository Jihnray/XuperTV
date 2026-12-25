package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c5 implements Runnable {
    final /* synthetic */ v a;
    final /* synthetic */ String b;
    final /* synthetic */ i5 c;

    c5(i5 i5Var, v vVar, String str) {
        this.c = i5Var;
        this.a = vVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.e();
        this.c.a.k(this.a, this.b);
    }
}
