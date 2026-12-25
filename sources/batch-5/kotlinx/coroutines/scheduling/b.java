package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.internal.z;
import ne.w0;
import ne.y;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends w0 implements Executor {
    public static final b d = new b();
    private static final y e = m.c.j0(z.d("kotlinx.coroutines.io.parallelism", je.f.a(64, x.a()), 0, 0, 12, null));

    @Override // ne.y
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        h0(wd.h.a, runnable);
    }

    @Override // ne.y
    public void h0(wd.g gVar, Runnable runnable) {
        e.h0(gVar, runnable);
    }

    private b() {
    }
}
