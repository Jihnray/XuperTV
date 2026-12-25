package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class h7 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ b8 b;

    h7(b8 b8Var, t9 t9Var) {
        this.b = b8Var;
        this.a = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var = this.b;
        r4.f fVar = b8Var.f31d;
        if (fVar == null) {
            ((j5) b8Var).a.b().r().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            a4.n.i(this.a);
            fVar.I(this.a);
            ((j5) this.b).a.C().t();
            this.b.r(fVar, null, this.a);
            this.b.E();
        } catch (RemoteException e8) {
            ((j5) this.b).a.b().r().b("Failed to send app launch to the service", e8);
        }
    }
}
