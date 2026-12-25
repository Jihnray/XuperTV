package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class o7 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ b8 b;

    o7(b8 b8Var, t9 t9Var) {
        this.b = b8Var;
        this.a = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var = this.b;
        r4.f fVar = b8Var.f31d;
        if (fVar == null) {
            ((j5) b8Var).a.b().r().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            a4.n.i(this.a);
            fVar.l(this.a);
            this.b.E();
        } catch (RemoteException e8) {
            ((j5) this.b).a.b().r().b("Failed to send measurementEnabled to the service", e8);
        }
    }
}
