package ne;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class r {
    private static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(r.class, "_handled");
    private volatile /* synthetic */ int _handled;
    public final Throwable a;

    public r(Throwable th, boolean z) {
        this.a = th;
        this._handled = z ? 1 : 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean a() {
        return this._handled;
    }

    public final boolean b() {
        return b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return g0.a(this) + '[' + this.a + ']';
    }

    public /* synthetic */ r(Throwable th, boolean z, int i, kotlin.jvm.internal.g gVar) {
        this(th, (i & 2) != 0 ? false : z);
    }
}
