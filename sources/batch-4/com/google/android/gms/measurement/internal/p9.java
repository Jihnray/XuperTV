package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class p9 implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.k1 a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f142d;

    p9(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.k1 k1Var, String str, String str2) {
        this.f142d = appMeasurementDynamiteService;
        this.a = k1Var;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f142d.a.L().T(this.a, this.b, this.c);
    }
}
