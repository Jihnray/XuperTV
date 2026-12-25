package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j7 implements Runnable {
    final /* synthetic */ u6 a;
    final /* synthetic */ b8 b;

    j7(b8 b8Var, u6 u6Var) {
        this.b = b8Var;
        this.a = u6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var = this.b;
        r4.f fVar = b8Var.f31d;
        if (fVar == null) {
            ((j5) b8Var).a.b().r().a("Failed to send current screen to service");
            return;
        }
        try {
            u6 u6Var = this.a;
            if (u6Var == null) {
                fVar.N(0L, null, null, ((j5) b8Var).a.f().getPackageName());
            } else {
                fVar.N(u6Var.c, u6Var.a, u6Var.b, ((j5) b8Var).a.f().getPackageName());
            }
            this.b.E();
        } catch (RemoteException e8) {
            ((j5) this.b).a.b().r().b("Failed to send current screen to the service", e8);
        }
    }
}
