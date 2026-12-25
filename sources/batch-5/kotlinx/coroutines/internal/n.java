package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n<E> {
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0L;
    private final int a;
    private final boolean b;
    private final int c;
    private /* synthetic */ AtomicReferenceArray d;
    public static final a e = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final w f217h = new w("REMOVE_FROZEN");
    private static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f216g = AtomicLongFieldUpdater.newUpdater(n.class, "_state");

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final int a(long j2) {
            return (j2 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long d(long j2, long j8) {
            return j2 & (j8 ^ (-1));
        }

        public final long b(long j2, int i8) {
            return d(j2, 1073741823L) | (((long) i8) << 0);
        }

        public final long c(long j2, int i8) {
            return d(j2, 1152921503533105152L) | (((long) i8) << 30);
        }
    }

    public static final class b {
        public final int a;

        public b(int i8) {
            this.a = i8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final n<E> b(long j2) {
        n<E> nVar = new n<>(this.a * 2, this.b);
        int i8 = (int) ((1073741823 & j2) >> 0);
        int i9 = (int) ((1152921503533105152L & j2) >> 30);
        while (true) {
            int i10 = this.c;
            if ((i8 & i10) == (i9 & i10)) {
                nVar._state = e.d(j2, 1152921504606846976L);
                return nVar;
            }
            Object bVar = this.d.get(i10 & i8);
            if (bVar == null) {
                bVar = new b(i8);
            }
            nVar.d.set(nVar.c & i8, bVar);
            i8++;
        }
    }

    private final n<E> c(long j2) {
        while (true) {
            n<E> nVar = (n) this._next;
            if (nVar != null) {
                return nVar;
            }
            androidx.concurrent.futures.b.a(f, this, null, b(j2));
        }
    }

    private final n<E> e(int i8, E e2) {
        Object obj = this.d.get(this.c & i8);
        if (!(obj instanceof b) || ((b) obj).a != i8) {
            return null;
        }
        this.d.set(i8 & this.c, e2);
        return this;
    }

    private final long h() {
        long j2;
        long j8;
        do {
            j2 = this._state;
            if ((j2 & 1152921504606846976L) != 0) {
                return j2;
            }
            j8 = j2 | 1152921504606846976L;
        } while (!f216g.compareAndSet(this, j2, j8));
        return j8;
    }

    private final n<E> k(int i8, int i9) {
        long j2;
        int i10;
        do {
            j2 = this._state;
            i10 = (int) ((1073741823 & j2) >> 0);
            if ((1152921504606846976L & j2) != 0) {
                return i();
            }
        } while (!f216g.compareAndSet(this, j2, e.b(j2, i9)));
        this.d.set(i10 & this.c, null);
        return null;
    }

    public final int a(E e2) {
        while (true) {
            long j2 = this._state;
            if ((3458764513820540928L & j2) != 0) {
                return e.a(j2);
            }
            int i8 = (int) ((1073741823 & j2) >> 0);
            int i9 = (int) ((1152921503533105152L & j2) >> 30);
            int i10 = this.c;
            if (((i9 + 2) & i10) == (i8 & i10)) {
                return 1;
            }
            if (!this.b && this.d.get(i9 & i10) != null) {
                int i11 = this.a;
                if (i11 < 1024 || ((i9 - i8) & 1073741823) > (i11 >> 1)) {
                    return 1;
                }
            } else if (f216g.compareAndSet(this, j2, e.c(j2, (i9 + 1) & 1073741823))) {
                this.d.set(i9 & i10, e2);
                n<E> nVarE = this;
                while ((nVarE._state & 1152921504606846976L) != 0 && (nVarE = nVarE.i().e(i9, e2)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean d() {
        long j2;
        do {
            j2 = this._state;
            if ((j2 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j2) != 0) {
                return false;
            }
        } while (!f216g.compareAndSet(this, j2, j2 | 2305843009213693952L));
        return true;
    }

    public final int f() {
        long j2 = this._state;
        return 1073741823 & (((int) ((j2 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j2) >> 0)));
    }

    public final boolean g() {
        long j2 = this._state;
        return ((int) ((1073741823 & j2) >> 0)) == ((int) ((j2 & 1152921503533105152L) >> 30));
    }

    public final Object j() {
        while (true) {
            long j2 = this._state;
            if ((1152921504606846976L & j2) != 0) {
                return f217h;
            }
            int i8 = (int) ((1073741823 & j2) >> 0);
            int i9 = (int) ((1152921503533105152L & j2) >> 30);
            int i10 = this.c;
            if ((i9 & i10) == (i8 & i10)) {
                return null;
            }
            Object obj = this.d.get(i10 & i8);
            if (obj == null) {
                if (this.b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i11 = (i8 + 1) & 1073741823;
                if (f216g.compareAndSet(this, j2, e.b(j2, i11))) {
                    this.d.set(this.c & i8, null);
                    return obj;
                }
                if (this.b) {
                    n<E> nVarK = this;
                    do {
                        nVarK = nVarK.k(i8, i11);
                    } while (nVarK != null);
                    return obj;
                }
            }
        }
    }

    public n(int i8, boolean z) {
        boolean z2;
        this.a = i8;
        this.b = z;
        int i9 = i8 - 1;
        this.c = i9;
        this.d = new AtomicReferenceArray(i8);
        if (i9 <= 1073741823) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((i8 & i9) == 0) {
                return;
            } else {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final n<E> i() {
        return c(h());
    }
}
