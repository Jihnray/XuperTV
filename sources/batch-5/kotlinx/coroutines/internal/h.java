package kotlinx.coroutines.internal;

import ne.i0;
import ne.j0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h extends ne.y implements Runnable, j0 {
    private final ne.y c;
    private final int d;
    private final /* synthetic */ j0 e;
    private final m<Runnable> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f215g;
    private volatile int runningWorkers;

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            int i8 = 0;
            while (true) {
                Runnable runnableD = this.f.d();
                if (runnableD != null) {
                    try {
                        runnableD.run();
                    } catch (Throwable th) {
                        ne.b0.a(wd.h.a, th);
                    }
                    i8++;
                    if (i8 >= 16 && this.c.i0(this)) {
                        this.c.h0(this, this);
                        return;
                    }
                }
            }
            synchronized (this.f215g) {
                this.runningWorkers--;
                if (this.f.c() == 0) {
                    return;
                }
                this.runningWorkers++;
                td.t tVar = td.t.a;
            }
        }
    }

    private final boolean k0(Runnable runnable) {
        this.f.a(runnable);
        return this.runningWorkers >= this.d;
    }

    private final boolean l0() {
        synchronized (this.f215g) {
            if (this.runningWorkers >= this.d) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(ne.y yVar, int i8) {
        j0 j0Var;
        this.c = yVar;
        this.d = i8;
        if (yVar instanceof j0) {
            j0Var = (j0) yVar;
        } else {
            j0Var = null;
        }
        this.e = j0Var == null ? i0.a() : j0Var;
        this.f = new m<>(false);
        this.f215g = new Object();
    }

    @Override // ne.y
    public void h0(wd.g gVar, Runnable runnable) {
        if (!k0(runnable) && l0()) {
            this.c.h0(this, this);
        }
    }
}
