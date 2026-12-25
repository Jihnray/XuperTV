package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class yh implements Callable {
    public static final xh d = new xh();
    public final p0 a;
    public final al b;
    public boolean c;

    public abstract void a(IAppMetricaService iAppMetricaService);

    public void a(Throwable th) {
    }

    public final void a(boolean z) {
        this.c = z;
    }

    public final p0 b() {
        return this.a;
    }

    public boolean c() {
        p0 p0Var = this.a;
        synchronized (p0Var) {
            if (p0Var.d == null) {
                p0Var.e = new CountDownLatch(1);
                Intent intentA = p0Var.h.a(p0Var.a);
                try {
                    p0Var.g.b(p0Var.a);
                    p0Var.a.bindService(intentA, p0Var.j, 1);
                } catch (Throwable unused) {
                }
            }
        }
        this.a.a(5000L);
        return true;
    }

    public final boolean d() {
        return this.c;
    }

    public yh(p0 p0Var, al alVar) {
        this.a = p0Var;
        this.b = alVar;
    }

    public void a() {
        IAppMetricaService iAppMetricaService;
        try {
            if (this.c) {
                return;
            }
            this.c = true;
            int i = 0;
            do {
                p0 p0Var = this.a;
                synchronized (p0Var) {
                    iAppMetricaService = p0Var.d;
                }
                if (iAppMetricaService != null) {
                    try {
                        a(iAppMetricaService);
                        al alVar = this.b;
                        if (alVar == null || ((ji) alVar).a()) {
                            this.a.c();
                            return;
                        }
                        return;
                    } catch (RemoteException unused) {
                    }
                }
                i++;
                if (!c() || P1.e.get()) {
                    return;
                }
            } while (i < 3);
        } catch (Throwable th) {
            a(th);
        }
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        a();
        return td.t.a;
    }
}
