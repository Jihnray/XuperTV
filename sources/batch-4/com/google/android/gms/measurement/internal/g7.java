package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g7 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ com.google.android.gms.internal.measurement.k1 b;
    final /* synthetic */ b8 c;

    g7(b8 b8Var, t9 t9Var, com.google.android.gms.internal.measurement.k1 k1Var) {
        this.c = b8Var;
        this.a = t9Var;
        this.b = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q4 q4Var;
        String strV = null;
        try {
            if (((j5) this.c).a.F().q().i(r4.a.c)) {
                b8 b8Var = this.c;
                r4.f fVar = b8Var.f31d;
                if (fVar == null) {
                    ((j5) b8Var).a.b().r().a("Failed to get app instance id");
                    q4Var = ((j5) this.c).a;
                } else {
                    a4.n.i(this.a);
                    strV = fVar.v(this.a);
                    if (strV != null) {
                        ((j5) this.c).a.I().C(strV);
                        ((j5) this.c).a.F().g.b(strV);
                    }
                    this.c.E();
                    q4Var = ((j5) this.c).a;
                }
            } else {
                ((j5) this.c).a.b().x().a("Analytics storage consent denied; will not get app instance id");
                ((j5) this.c).a.I().C(null);
                ((j5) this.c).a.F().g.b(null);
                q4Var = ((j5) this.c).a;
            }
        } catch (RemoteException e8) {
            ((j5) this.c).a.b().r().b("Failed to get app instance id", e8);
            q4Var = ((j5) this.c).a;
        } finally {
            ((j5) this.c).a.N().J(this.b, null);
        }
        o9 o9VarN = q4Var.N();
    }
}
