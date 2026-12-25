package ne;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class s0 extends t0 implements j0 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(s0.class, Object.class, "_queue");
    private static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(s0.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    public static abstract class a implements Runnable, Comparable<a>, p0, kotlinx.coroutines.internal.c0 {
        private volatile Object _heap;
        public long a;
        private int b;

        @Override // ne.p0
        public final synchronized void dispose() {
            Object obj = this._heap;
            if (obj == v0.a) {
                return;
            }
            b bVar = obj instanceof b ? (b) obj : null;
            if (bVar != null) {
                bVar.g(this);
            }
            this._heap = v0.a;
        }

        public final synchronized int j(long j, b bVar, s0 s0Var) {
            if (this._heap == v0.a) {
                return 2;
            }
            synchronized (bVar) {
                a aVar = (a) bVar.b();
                if (s0Var.B0()) {
                    return 1;
                }
                if (aVar == null) {
                    bVar.b = j;
                } else {
                    long j2 = aVar.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    if (j - bVar.b > 0) {
                        bVar.b = j;
                    }
                }
                long j3 = this.a;
                long j4 = bVar.b;
                if (j3 - j4 < 0) {
                    this.a = j4;
                }
                bVar.a(this);
                return 0;
            }
        }

        public void a(kotlinx.coroutines.internal.b0<?> b0Var) {
            if (!(this._heap != v0.a)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = b0Var;
        }

        public kotlinx.coroutines.internal.b0<?> f() {
            Object obj = this._heap;
            if (obj instanceof kotlinx.coroutines.internal.b0) {
                return (kotlinx.coroutines.internal.b0) obj;
            }
            return null;
        }

        public void g(int i) {
            this.b = i;
        }

        public int h() {
            return this.b;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
        public int compareTo(a aVar) {
            long j = this.a - aVar.a;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        public final boolean k(long j) {
            return j - this.a >= 0;
        }

        public String toString() {
            return "Delayed[nanos=" + this.a + ']';
        }
    }

    protected final void F0() {
        this._queue = null;
        this._delayed = null;
    }

    public static final class b extends kotlinx.coroutines.internal.b0<a> {
        public long b;

        public b(long j) {
            this.b = j;
        }
    }

    private final boolean A0(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            if (B0()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.n) {
                kotlinx.coroutines.internal.n nVar = (kotlinx.coroutines.internal.n) obj;
                int iA = nVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.b.a(f, this, obj, nVar.i());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == v0.b) {
                    return false;
                }
                kotlinx.coroutines.internal.n nVar2 = new kotlinx.coroutines.internal.n(8, true);
                nVar2.a((Runnable) obj);
                nVar2.a(runnable);
                if (androidx.concurrent.futures.b.a(f, this, obj, nVar2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean B0() {
        return this._isCompleted;
    }

    private final void I0(boolean z) {
        this._isCompleted = z ? 1 : 0;
    }

    private final boolean J0(a aVar) {
        b bVar = (b) this._delayed;
        return (bVar != null ? (a) bVar.e() : null) == aVar;
    }

    private final void x0() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f, this, null, v0.b)) {
                    return;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.n) {
                ((kotlinx.coroutines.internal.n) obj).d();
                return;
            } else {
                if (obj == v0.b) {
                    return;
                }
                kotlinx.coroutines.internal.n nVar = new kotlinx.coroutines.internal.n(8, true);
                nVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f, this, obj, nVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable y0() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof kotlinx.coroutines.internal.n) {
                kotlinx.coroutines.internal.n nVar = (kotlinx.coroutines.internal.n) obj;
                Object objJ = nVar.j();
                if (objJ != kotlinx.coroutines.internal.n.h) {
                    return (Runnable) objJ;
                }
                androidx.concurrent.futures.b.a(f, this, obj, nVar.i());
            } else {
                if (obj == v0.b) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    @Override // ne.r0
    public void shutdown() {
        t1.a.b();
        I0(true);
        x0();
        while (D0() <= 0) {
        }
        E0();
    }

    private final void E0() {
        a aVar;
        c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            b bVar = (b) this._delayed;
            if (bVar != null && (aVar = (a) bVar.i()) != null) {
                u0(jNanoTime, aVar);
            } else {
                return;
            }
        }
    }

    private final int H0(long j, a aVar) {
        if (B0()) {
            return 1;
        }
        b bVar = (b) this._delayed;
        if (bVar == null) {
            androidx.concurrent.futures.b.a(g, this, null, new b(j));
            Object obj = this._delayed;
            kotlin.jvm.internal.k.c(obj);
            bVar = (b) obj;
        }
        return aVar.j(j, bVar, this);
    }

    protected boolean C0() {
        if (!r0()) {
            return false;
        }
        b bVar = (b) this._delayed;
        if (bVar != null && !bVar.d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.n) {
                return ((kotlinx.coroutines.internal.n) obj).g();
            }
            if (obj != v0.b) {
                return false;
            }
        }
        return true;
    }

    public long D0() {
        kotlinx.coroutines.internal.c0 c0VarH;
        boolean zA0;
        if (s0()) {
            return 0L;
        }
        b bVar = (b) this._delayed;
        if (bVar != null && !bVar.d()) {
            c.a();
            long jNanoTime = System.nanoTime();
            do {
                synchronized (bVar) {
                    kotlinx.coroutines.internal.c0 c0VarB = bVar.b();
                    c0VarH = null;
                    if (c0VarB != null) {
                        a aVar = (a) c0VarB;
                        if (aVar.k(jNanoTime)) {
                            zA0 = A0(aVar);
                        } else {
                            zA0 = false;
                        }
                        if (zA0) {
                            c0VarH = bVar.h(0);
                        }
                    }
                }
            } while (((a) c0VarH) != null);
        }
        Runnable runnableY0 = y0();
        if (runnableY0 != null) {
            runnableY0.run();
            return 0L;
        }
        return n0();
    }

    public final void G0(long j, a aVar) {
        int iH0 = H0(j, aVar);
        if (iH0 != 0) {
            if (iH0 != 1) {
                if (iH0 != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            } else {
                u0(j, aVar);
                return;
            }
        }
        if (J0(aVar)) {
            v0();
        }
    }

    public final void h0(wd.g gVar, Runnable runnable) {
        z0(runnable);
    }

    @Override // ne.r0
    protected long n0() {
        a aVar;
        if (super.n0() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.n) {
                if (!((kotlinx.coroutines.internal.n) obj).g()) {
                    return 0L;
                }
            } else {
                if (obj != v0.b) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            }
        }
        b bVar = (b) this._delayed;
        if (bVar == null || (aVar = (a) bVar.e()) == null) {
            return Long.MAX_VALUE;
        }
        long j = aVar.a;
        c.a();
        return je.d.b(j - System.nanoTime(), 0L);
    }

    public void z0(Runnable runnable) {
        if (A0(runnable)) {
            v0();
        } else {
            h0.h.z0(runnable);
        }
    }
}
