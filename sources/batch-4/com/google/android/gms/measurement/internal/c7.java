package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c7 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ t9 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f44d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.k1 f45e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ b8 f46f;

    c7(b8 b8Var, String str, String str2, t9 t9Var, boolean z, com.google.android.gms.internal.measurement.k1 k1Var) {
        this.f46f = b8Var;
        this.a = str;
        this.b = str2;
        this.c = t9Var;
        this.f44d = z;
        this.f45e = k1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        Bundle bundle;
        RemoteException e8;
        Bundle bundle2 = new Bundle();
        try {
            try {
                b8 b8Var = this.f46f;
                r4.f fVar = b8Var.f31d;
                if (fVar == null) {
                    ((j5) b8Var).a.b().r().c("Failed to get user properties; not connected to service", this.a, this.b);
                    ((j5) this.f46f).a.N().F(this.f45e, bundle2);
                    return;
                }
                a4.n.i(this.c);
                List<k9> listV = fVar.V(this.a, this.b, this.f44d, this.c);
                bundle = new Bundle();
                if (listV != null) {
                    for (k9 k9Var : listV) {
                        String str = k9Var.f90e;
                        if (str != null) {
                            bundle.putString(k9Var.b, str);
                        } else {
                            Long l2 = k9Var.f89d;
                            if (l2 != null) {
                                bundle.putLong(k9Var.b, l2.longValue());
                            } else {
                                Double d8 = k9Var.g;
                                if (d8 != null) {
                                    bundle.putDouble(k9Var.b, d8.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    this.f46f.E();
                    ((j5) this.f46f).a.N().F(this.f45e, bundle);
                } catch (RemoteException e9) {
                    e8 = e9;
                    ((j5) this.f46f).a.b().r().c("Failed to get user properties; remote exception", this.a, e8);
                    ((j5) this.f46f).a.N().F(this.f45e, bundle);
                }
            } catch (Throwable th2) {
                th = th2;
                bundle2 = bundle;
                ((j5) this.f46f).a.N().F(this.f45e, bundle2);
                throw th;
            }
        } catch (RemoteException e10) {
            bundle = bundle2;
            e8 = e10;
        } catch (Throwable th3) {
            th = th3;
            ((j5) this.f46f).a.N().F(this.f45e, bundle2);
            throw th;
        }
    }
}
