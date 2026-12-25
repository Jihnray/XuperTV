package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class i7 implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.k1 a;
    final /* synthetic */ v b;
    final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f69d;

    i7(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.k1 k1Var, v vVar, String str) {
        this.f69d = appMeasurementDynamiteService;
        this.a = k1Var;
        this.b = vVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f69d.a.L().p(this.a, this.b, this.c);
    }
}
