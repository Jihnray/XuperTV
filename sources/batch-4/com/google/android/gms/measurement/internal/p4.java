package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class p4 implements Runnable {
    final /* synthetic */ o5 a;
    final /* synthetic */ q4 b;

    p4(q4 q4Var, o5 o5Var) {
        this.b = q4Var;
        this.a = o5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q4.e(this.b, this.a);
        this.b.m(this.a.g);
    }
}
