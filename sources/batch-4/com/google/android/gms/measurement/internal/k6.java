package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.ce;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class k6 implements Runnable {
    final /* synthetic */ r4.b a;
    final /* synthetic */ int b;
    final /* synthetic */ long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f86d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ r4.b f87e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ p6 f88f;

    k6(p6 p6Var, r4.b bVar, int i, long j, boolean z, r4.b bVar2) {
        this.f88f = p6Var;
        this.a = bVar;
        this.b = i;
        this.c = j;
        this.f86d = z;
        this.f87e = bVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f88f.J(this.a);
        p6.c0(this.f88f, this.a, this.b, this.c, false, this.f86d);
        ce.c();
        if (((j5) this.f88f).a.z().B(null, c3.u0)) {
            p6.b0(this.f88f, this.a, this.f87e);
        }
    }
}
