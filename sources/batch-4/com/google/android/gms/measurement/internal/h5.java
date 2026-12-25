package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class h5 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f67d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ i5 f68e;

    h5(i5 i5Var, String str, String str2, String str3, long j) {
        this.f68e = i5Var;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.f67d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.a;
        if (str == null) {
            this.f68e.a.w(this.b, null);
        } else {
            this.f68e.a.w(this.b, new u6(this.c, str, this.f67d));
        }
    }
}
