package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class y7 implements Runnable {
    final /* synthetic */ a8 a;

    y7(a8 a8Var) {
        this.a = a8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var = this.a.c;
        Context contextF = ((j5) b8Var).a.f();
        ((j5) this.a.c).a.d();
        b8.M(b8Var, new ComponentName(contextF, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
