package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class h9 implements Runnable {
    final /* synthetic */ r9 a;
    final /* synthetic */ AppMeasurementDynamiteService b;

    h9(AppMeasurementDynamiteService appMeasurementDynamiteService, r9 r9Var) {
        this.b = appMeasurementDynamiteService;
        this.a = r9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.I().H(this.a);
    }
}
