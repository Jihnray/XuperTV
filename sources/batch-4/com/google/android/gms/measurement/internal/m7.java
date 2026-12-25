package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class m7 implements Runnable {
    final /* synthetic */ v a;
    final /* synthetic */ String b;
    final /* synthetic */ com.google.android.gms.internal.measurement.k1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ b8 f109d;

    m7(b8 b8Var, v vVar, String str, com.google.android.gms.internal.measurement.k1 k1Var) {
        this.f109d = b8Var;
        this.a = vVar;
        this.b = str;
        this.c = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q4 q4Var;
        byte[] bArrS = null;
        try {
            try {
                b8 b8Var = this.f109d;
                r4.f fVar = b8Var.f31d;
                if (fVar == null) {
                    ((j5) b8Var).a.b().r().a("Discarding data. Failed to send event to service to bundle");
                    q4Var = ((j5) this.f109d).a;
                } else {
                    bArrS = fVar.s(this.a, this.b);
                    this.f109d.E();
                    q4Var = ((j5) this.f109d).a;
                }
            } catch (RemoteException e8) {
                ((j5) this.f109d).a.b().r().b("Failed to send event to the service to bundle", e8);
                q4Var = ((j5) this.f109d).a;
            }
            o9 o9VarN = q4Var.N();
        } finally {
            ((j5) this.f109d).a.N().G(this.c, bArrS);
        }
    }
}
