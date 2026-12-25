package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.ce;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j6 implements Runnable {
    final /* synthetic */ r4.b a;
    final /* synthetic */ long b;
    final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f77d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f78e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ r4.b f79f;
    final /* synthetic */ p6 g;

    j6(p6 p6Var, r4.b bVar, long j, int i, long j2, boolean z, r4.b bVar2) {
        this.g = p6Var;
        this.a = bVar;
        this.b = j;
        this.c = i;
        this.f77d = j2;
        this.f78e = z;
        this.f79f = bVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g.J(this.a);
        this.g.z(this.b, false);
        p6.c0(this.g, this.a, this.c, this.f77d, true, this.f78e);
        ce.c();
        if (((j5) this.g).a.z().B(null, c3.u0)) {
            p6.b0(this.g, this.a, this.f79f);
        }
    }
}
