package ne;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class t0 extends r0 {
    protected abstract Thread t0();

    protected void u0(long j, s0.a aVar) {
        h0.h.G0(j, aVar);
    }

    protected final void v0() {
        Thread threadT0 = t0();
        if (Thread.currentThread() != threadT0) {
            c.a();
            LockSupport.unpark(threadT0);
        }
    }
}
