package v4;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a0 implements d0 {
    private final Executor a;
    private final Object b = new Object();

    @GuardedBy("mLock")
    @Nullable
    private f c;

    public a0(Executor executor, f fVar) {
        this.a = executor;
        this.c = fVar;
    }

    @Override // v4.d0
    public final void b(Task task) {
        if (task.o()) {
            synchronized (this.b) {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new z(this, task));
            }
        }
    }
}
