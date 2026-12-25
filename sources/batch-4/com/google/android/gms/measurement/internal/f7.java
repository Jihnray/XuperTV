package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class f7 implements Runnable {
    final /* synthetic */ AtomicReference a;
    final /* synthetic */ t9 b;
    final /* synthetic */ b8 c;

    f7(b8 b8Var, AtomicReference atomicReference, t9 t9Var) {
        this.c = b8Var;
        this.a = atomicReference;
        this.b = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.a) {
            try {
                try {
                    if (!((j5) this.c).a.F().q().i(r4.a.c)) {
                        ((j5) this.c).a.b().x().a("Analytics storage consent denied; will not get app instance id");
                        ((j5) this.c).a.I().C(null);
                        ((j5) this.c).a.F().g.b(null);
                        this.a.set(null);
                        this.a.notify();
                        return;
                    }
                    b8 b8Var = this.c;
                    r4.f fVar = b8Var.f31d;
                    if (fVar == null) {
                        ((j5) b8Var).a.b().r().a("Failed to get app instance id");
                        this.a.notify();
                        return;
                    }
                    a4.n.i(this.b);
                    this.a.set(fVar.v(this.b));
                    String str = (String) this.a.get();
                    if (str != null) {
                        ((j5) this.c).a.I().C(str);
                        ((j5) this.c).a.F().g.b(str);
                    }
                    this.c.E();
                    atomicReference = this.a;
                    atomicReference.notify();
                } catch (RemoteException e8) {
                    ((j5) this.c).a.b().r().b("Failed to get app instance id", e8);
                    atomicReference = this.a;
                }
            } catch (Throwable th) {
                this.a.notify();
                throw th;
            }
        }
    }
}
