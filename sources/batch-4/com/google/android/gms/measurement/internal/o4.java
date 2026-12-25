package com.google.android.gms.measurement.internal;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o4 extends k5 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AtomicLong f118l = new AtomicLong(Long.MIN_VALUE);
    private n4 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n4 f119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue f120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue f121f;
    private final Thread.UncaughtExceptionHandler g;
    private final Thread.UncaughtExceptionHandler h;
    private final Object i;
    private final Semaphore j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f122k;

    static /* bridge */ /* synthetic */ boolean B(o4 o4Var) {
        boolean z = o4Var.f122k;
        return false;
    }

    protected final boolean j() {
        return false;
    }

    final Object r(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            ((j5) this).a.a().z(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                ((j5) this).a.b().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            ((j5) this).a.b().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    private final void D(m4 m4Var) {
        synchronized (this.i) {
            this.f120e.add(m4Var);
            n4 n4Var = this.c;
            if (n4Var == null) {
                n4 n4Var2 = new n4(this, "Measurement Worker", this.f120e);
                this.c = n4Var2;
                n4Var2.setUncaughtExceptionHandler(this.g);
                this.c.start();
            } else {
                n4Var.a();
            }
        }
    }

    o4(q4 q4Var) {
        super(q4Var);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.f120e = new PriorityBlockingQueue();
        this.f121f = new LinkedBlockingQueue();
        this.g = new l4(this, "Thread death: Uncaught exception on worker thread");
        this.h = new l4(this, "Thread death: Uncaught exception on network thread");
    }

    public final void A(Runnable runnable) {
        k();
        a4.n.i(runnable);
        D(new m4(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean C() {
        if (Thread.currentThread() == this.c) {
            return true;
        }
        return false;
    }

    public final void g() {
        if (Thread.currentThread() == this.f119d) {
        } else {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final void h() {
        if (Thread.currentThread() == this.c) {
        } else {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public final Future s(Callable callable) {
        k();
        a4.n.i(callable);
        m4 m4Var = new m4(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.c) {
            if (!this.f120e.isEmpty()) {
                ((j5) this).a.b().w().a("Callable skipped the worker queue.");
            }
            m4Var.run();
        } else {
            D(m4Var);
        }
        return m4Var;
    }

    public final Future t(Callable callable) {
        k();
        a4.n.i(callable);
        m4 m4Var = new m4(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.c) {
            m4Var.run();
        } else {
            D(m4Var);
        }
        return m4Var;
    }

    public final void y(Runnable runnable) {
        k();
        a4.n.i(runnable);
        m4 m4Var = new m4(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            this.f121f.add(m4Var);
            n4 n4Var = this.f119d;
            if (n4Var == null) {
                n4 n4Var2 = new n4(this, "Measurement Network", this.f121f);
                this.f119d = n4Var2;
                n4Var2.setUncaughtExceptionHandler(this.h);
                this.f119d.start();
            } else {
                n4Var.a();
            }
        }
    }

    public final void z(Runnable runnable) {
        k();
        a4.n.i(runnable);
        D(new m4(this, runnable, false, "Task exception on worker thread"));
    }
}
