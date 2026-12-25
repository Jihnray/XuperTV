package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class v6 implements Runnable {
    final /* synthetic */ Bundle a;
    final /* synthetic */ u6 b;
    final /* synthetic */ u6 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ b7 f197e;

    v6(b7 b7Var, Bundle bundle, u6 u6Var, u6 u6Var2, long j) {
        this.f197e = b7Var;
        this.a = bundle;
        this.b = u6Var;
        this.c = u6Var2;
        this.f196d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b7.w(this.f197e, this.a, this.b, this.c, this.f196d);
    }
}
