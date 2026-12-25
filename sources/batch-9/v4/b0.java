package v4;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b0 implements Runnable {
    final /* synthetic */ Task a;
    final /* synthetic */ c0 b;

    b0(c0 c0Var, Task task) {
        this.b = c0Var;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task taskA = this.b.b.a(this.a.k());
            if (taskA == null) {
                this.b.r0(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = j.b;
            taskA.e(executor, this.b);
            taskA.d(executor, this.b);
            taskA.a(executor, this.b);
        } catch (CancellationException unused) {
            this.b.a();
        } catch (g e) {
            if (e.getCause() instanceof Exception) {
                this.b.r0((Exception) e.getCause());
            } else {
                this.b.r0(e);
            }
        } catch (Exception e2) {
            this.b.r0(e2);
        }
    }
}
