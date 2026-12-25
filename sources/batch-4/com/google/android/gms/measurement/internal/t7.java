package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class t7 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ t9 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.k1 f170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ b8 f171e;

    t7(b8 b8Var, String str, String str2, t9 t9Var, com.google.android.gms.internal.measurement.k1 k1Var) {
        this.f171e = b8Var;
        this.a = str;
        this.b = str2;
        this.c = t9Var;
        this.f170d = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q4 q4Var;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                b8 b8Var = this.f171e;
                r4.f fVar = b8Var.f31d;
                if (fVar == null) {
                    ((j5) b8Var).a.b().r().c("Failed to get conditional properties; not connected to service", this.a, this.b);
                    q4Var = ((j5) this.f171e).a;
                } else {
                    a4.n.i(this.c);
                    arrayList = o9.v(fVar.J(this.a, this.b, this.c));
                    this.f171e.E();
                    q4Var = ((j5) this.f171e).a;
                }
            } catch (RemoteException e8) {
                ((j5) this.f171e).a.b().r().d("Failed to get conditional properties; remote exception", this.a, this.b, e8);
                q4Var = ((j5) this.f171e).a;
            }
            o9 o9VarN = q4Var.N();
        } finally {
            ((j5) this.f171e).a.N().E(this.f170d, arrayList);
        }
    }
}
