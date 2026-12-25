package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class q9 implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.k1 a;
    final /* synthetic */ AppMeasurementDynamiteService b;

    q9(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.k1 k1Var) {
        this.b = appMeasurementDynamiteService;
        this.a = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.N().D(this.a, this.b.a.n());
    }
}
