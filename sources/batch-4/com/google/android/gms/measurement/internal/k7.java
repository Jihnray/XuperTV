package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class k7 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ Bundle b;
    final /* synthetic */ b8 c;

    k7(b8 b8Var, t9 t9Var, Bundle bundle) {
        this.c = b8Var;
        this.a = t9Var;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var = this.c;
        r4.f fVar = b8Var.f31d;
        if (fVar == null) {
            ((j5) b8Var).a.b().r().a("Failed to send default event parameters to service");
            return;
        }
        try {
            a4.n.i(this.a);
            fVar.m(this.b, this.a);
        } catch (RemoteException e8) {
            ((j5) this.c).a.b().r().b("Failed to send default event parameters to service", e8);
        }
    }
}
