package v4;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class r implements Runnable {
    final /* synthetic */ Task a;
    final /* synthetic */ s b;

    r(s sVar, Task task) {
        this.b = sVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task task = (Task) this.b.b.a(this.a);
            if (task == null) {
                this.b.r0(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = j.b;
            task.e(executor, this.b);
            task.d(executor, this.b);
            task.a(executor, this.b);
        } catch (g e) {
            if (e.getCause() instanceof Exception) {
                this.b.c.r((Exception) e.getCause());
            } else {
                this.b.c.r(e);
            }
        } catch (Exception e2) {
            this.b.c.r(e2);
        }
    }
}
