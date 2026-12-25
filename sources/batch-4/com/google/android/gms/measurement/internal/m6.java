package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class m6 implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.k1 a;
    final /* synthetic */ AppMeasurementDynamiteService b;

    m6(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.k1 k1Var) {
        this.b = appMeasurementDynamiteService;
        this.a = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.L().R(this.a);
    }
}
