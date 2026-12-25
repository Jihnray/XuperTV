package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class i8 implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.k1 a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f70d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f71e;

    i8(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.k1 k1Var, String str, String str2, boolean z) {
        this.f71e = appMeasurementDynamiteService;
        this.a = k1Var;
        this.b = str;
        this.c = str2;
        this.f70d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f71e.a.L().V(this.a, this.b, this.c, this.f70d);
    }
}
