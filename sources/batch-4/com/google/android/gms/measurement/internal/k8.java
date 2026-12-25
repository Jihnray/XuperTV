package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class k8 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ r8 b;

    k8(r8 r8Var, long j) {
        this.b = r8Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r8.q(this.b, this.a);
    }
}
