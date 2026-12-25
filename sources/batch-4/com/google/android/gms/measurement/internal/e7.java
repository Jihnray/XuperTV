package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e7 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ b8 b;

    e7(b8 b8Var, t9 t9Var) {
        this.b = b8Var;
        this.a = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var = this.b;
        r4.f fVar = b8Var.f31d;
        if (fVar == null) {
            ((j5) b8Var).a.b().r().a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            a4.n.i(this.a);
            fVar.X(this.a);
        } catch (RemoteException e8) {
            ((j5) this.b).a.b().r().b("Failed to reset data on the service: remote exception", e8);
        }
        this.b.E();
    }
}
