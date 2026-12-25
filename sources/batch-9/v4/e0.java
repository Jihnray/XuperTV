package v4;

import java.util.ArrayDeque;
import java.util.Queue;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e0 {
    private final Object a = new Object();

    @GuardedBy("mLock")
    private Queue b;

    @GuardedBy("mLock")
    private boolean c;

    e0() {
    }

    public final void a(d0 d0Var) {
        synchronized (this.a) {
            if (this.b == null) {
                this.b = new ArrayDeque();
            }
            this.b.add(d0Var);
        }
    }

    public final void b(Task task) {
        d0 d0Var;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        d0Var = (d0) this.b.poll();
                        if (d0Var == null) {
                            this.c = false;
                            return;
                        }
                    }
                    d0Var.b(task);
                }
            }
        }
    }
}
