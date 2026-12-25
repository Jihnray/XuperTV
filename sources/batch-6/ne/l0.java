package ne;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l0<T> extends kotlinx.coroutines.internal.v<T> {
    private static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(l0.class, "_decision");
    private volatile /* synthetic */ int _decision;

    private final boolean A0() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!d.compareAndSet(this, 0, 2));
        return true;
    }

    protected void p(Object obj) {
        w0(obj);
    }

    protected void w0(Object obj) {
        if (A0()) {
            return;
        }
        kotlinx.coroutines.internal.e.c(xd.b.b(((kotlinx.coroutines.internal.v) this).c), v.a(obj, ((kotlinx.coroutines.internal.v) this).c), null, 2, null);
    }
}
