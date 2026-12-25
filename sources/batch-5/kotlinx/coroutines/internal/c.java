package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class c<T> extends s {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = b.a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.s
    public c<?> a() {
        return this;
    }

    public abstract void d(T t, Object obj);

    public long f() {
        return 0L;
    }

    public abstract Object g(T t);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.s
    public final Object c(Object obj) {
        Object objE = this._consensus;
        if (objE == b.a) {
            objE = e(g(obj));
        }
        d(obj, objE);
        return objE;
    }

    public final Object e(Object obj) {
        Object obj2 = this._consensus;
        Object obj3 = b.a;
        if (obj2 != obj3) {
            return obj2;
        }
        return androidx.concurrent.futures.b.a(a, this, obj3, obj) ? obj : this._consensus;
    }
}
