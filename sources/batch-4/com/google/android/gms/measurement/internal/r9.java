package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class r9 implements r4.t {
    public final com.google.android.gms.internal.measurement.n1 a;
    final /* synthetic */ AppMeasurementDynamiteService b;

    r9(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.n1 n1Var) {
        this.b = appMeasurementDynamiteService;
        this.a = n1Var;
    }

    @Override // r4.t
    public final void a(String str, String str2, Bundle bundle, long j) {
        try {
            this.a.j(str, str2, bundle, j);
        } catch (RemoteException e8) {
            q4 q4Var = this.b.a;
            if (q4Var != null) {
                q4Var.b().w().b("Event interceptor threw exception", e8);
            }
        }
    }
}
