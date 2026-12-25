package ne;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h0 extends s0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final h0 h;
    private static final long i;

    private final synchronized void K0() {
        if (N0()) {
            debugStatus = 3;
            F0();
            notifyAll();
        }
    }

    private final synchronized Thread L0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final synchronized boolean O0() {
        if (N0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    @Override // ne.s0, ne.r0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    static {
        Long l;
        h0 h0Var = new h0();
        h = h0Var;
        r0.p0(h0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        i = timeUnit.toNanos(l.longValue());
    }

    private final boolean M0() {
        return debugStatus == 4;
    }

    private final boolean N0() {
        int i2 = debugStatus;
        return i2 == 2 || i2 == 3;
    }

    private final void P0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zC0;
        t1.a.c(this);
        c.a();
        try {
            if (!O0()) {
                if (zC0) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jD0 = D0();
                if (jD0 == Long.MAX_VALUE) {
                    c.a();
                    long jNanoTime = System.nanoTime();
                    if (j == Long.MAX_VALUE) {
                        j = i + jNanoTime;
                    }
                    long j2 = j - jNanoTime;
                    if (j2 <= 0) {
                        if (zC0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jD0 = je.d.e(jD0, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jD0 > 0) {
                    if (N0()) {
                        if (zC0) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        c.a();
                        LockSupport.parkNanos(this, jD0);
                    }
                }
            }
        } finally {
            _thread = null;
            K0();
            c.a();
            if (!C0()) {
                t0();
            }
        }
    }

    @Override // ne.t0
    protected Thread t0() {
        Thread thread = _thread;
        return thread == null ? L0() : thread;
    }

    private h0() {
    }

    @Override // ne.t0
    protected void u0(long j, s0.a aVar) {
        P0();
    }

    @Override // ne.s0
    public void z0(Runnable runnable) {
        if (M0()) {
            P0();
        }
        super.z0(runnable);
    }
}
