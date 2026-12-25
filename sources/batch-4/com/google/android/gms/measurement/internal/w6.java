package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class w6 implements Runnable {
    final /* synthetic */ u6 a;
    final /* synthetic */ u6 b;
    final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ b7 f204e;

    w6(b7 b7Var, u6 u6Var, u6 u6Var2, long j, boolean z) {
        this.f204e = b7Var;
        this.a = u6Var;
        this.b = u6Var2;
        this.c = j;
        this.f203d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f204e.o(this.a, this.b, this.c, this.f203d, null);
    }
}
