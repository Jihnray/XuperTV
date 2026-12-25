package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class s3 implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ t3 b;

    s3(t3 t3Var, boolean z) {
        this.b = t3Var;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.o(this.a);
    }
}
