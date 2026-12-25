package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.internal.w;
import ne.g0;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;
    public final int a;
    public final int b;
    public final long c;
    volatile /* synthetic */ long controlState;
    public final String d;
    public final kotlinx.coroutines.scheduling.d e;
    public final kotlinx.coroutines.scheduling.d f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u<c> f222g;
    private volatile /* synthetic */ long parkedWorkersStack;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0036a f218h = new C0036a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final w f221l = new w("NOT_IN_STACK");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f219i = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final /* synthetic */ AtomicLongFieldUpdater f220j = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");
    private static final /* synthetic */ AtomicIntegerFieldUpdater k = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* JADX INFO: renamed from: kotlinx.coroutines.scheduling.a$a, reason: collision with other inner class name */
    public static final class C0036a {
        private C0036a() {
        }

        public /* synthetic */ C0036a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            iArr[d.PARKING.ordinal()] = 1;
            iArr[d.BLOCKING.ordinal()] = 2;
            iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            iArr[d.DORMANT.ordinal()] = 4;
            iArr[d.TERMINATED.ordinal()] = 5;
            a = iArr;
        }
    }

    public final class c extends Thread {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final /* synthetic */ AtomicIntegerFieldUpdater f223h = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl");
        public final o a;
        public d b;
        private long c;
        private long d;
        private int e;
        public boolean f;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        volatile /* synthetic */ int workerCtl;

        private c() {
            setDaemon(true);
            this.a = new o();
            this.b = d.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = a.f221l;
            this.e = he.c.a.b();
        }

        private final h e(boolean z) {
            h hVarM;
            h hVarM2;
            if (z) {
                boolean z2 = k(a.this.a * 2) == 0;
                if (z2 && (hVarM2 = m()) != null) {
                    return hVarM2;
                }
                h hVarH = this.a.h();
                if (hVarH != null) {
                    return hVarH;
                }
                if (!z2 && (hVarM = m()) != null) {
                    return hVarM;
                }
            } else {
                h hVarM3 = m();
                if (hVarM3 != null) {
                    return hVarM3;
                }
            }
            return t(false);
        }

        private final h m() {
            if (k(2) == 0) {
                h hVarD = a.this.e.d();
                return hVarD != null ? hVarD : a.this.f.d();
            }
            h hVarD2 = a.this.f.d();
            return hVarD2 != null ? hVarD2 : a.this.e.d();
        }

        private final void n() {
            loop0: while (true) {
                boolean z = false;
                while (true) {
                    if (a.this.isTerminated() || this.b == d.TERMINATED) {
                        break loop0;
                    }
                    h hVarF = f(this.f);
                    if (hVarF != null) {
                        this.d = 0L;
                        d(hVarF);
                        break;
                    }
                    this.f = false;
                    if (this.d == 0) {
                        r();
                    } else {
                        if (z) {
                            s(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.d);
                            this.d = 0L;
                            break;
                        }
                        z = true;
                    }
                }
            }
            s(d.TERMINATED);
        }

        private final void b(int i8) {
            if (i8 == 0) {
                return;
            }
            a.f220j.addAndGet(a.this, -2097152L);
            if (this.b != d.TERMINATED) {
                this.b = d.DORMANT;
            }
        }

        private final void c(int i8) {
            if (i8 != 0 && s(d.BLOCKING)) {
                a.this.O();
            }
        }

        private final void d(h hVar) {
            int iB = hVar.b.b();
            i(iB);
            c(iB);
            a.this.x(hVar);
            b(iB);
        }

        private final void i(int i8) {
            this.c = 0L;
            if (this.b == d.PARKING) {
                this.b = d.BLOCKING;
            }
        }

        private final boolean j() {
            return this.nextParkedWorker != a.f221l;
        }

        private final void l() {
            if (this.c == 0) {
                this.c = System.nanoTime() + a.this.c;
            }
            LockSupport.parkNanos(a.this.c);
            if (System.nanoTime() - this.c >= 0) {
                this.c = 0L;
                u();
            }
        }

        private final boolean q() {
            boolean z;
            if (this.b == d.CPU_ACQUIRED) {
                return true;
            }
            a aVar = a.this;
            while (true) {
                long j2 = aVar.controlState;
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    z = false;
                    break;
                }
                if (a.f220j.compareAndSet(aVar, j2, j2 - 4398046511104L)) {
                    z = true;
                    break;
                }
            }
            if (!z) {
                return false;
            }
            this.b = d.CPU_ACQUIRED;
            return true;
        }

        private final h t(boolean z) {
            int i8 = (int) (a.this.controlState & 2097151);
            if (i8 < 2) {
                return null;
            }
            int iK = k(i8);
            a aVar = a.this;
            long jMin = Long.MAX_VALUE;
            for (int i9 = 0; i9 < i8; i9++) {
                iK++;
                if (iK > i8) {
                    iK = 1;
                }
                c cVarB = aVar.f222g.b(iK);
                if (cVarB != null && cVarB != this) {
                    long jK = z ? this.a.k(cVarB.a) : this.a.l(cVarB.a);
                    if (jK == -1) {
                        return this.a.h();
                    }
                    if (jK > 0) {
                        jMin = Math.min(jMin, jK);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.d = jMin;
            return null;
        }

        private final void u() {
            a aVar = a.this;
            synchronized (aVar.f222g) {
                if (aVar.isTerminated()) {
                    return;
                }
                if (((int) (aVar.controlState & 2097151)) <= aVar.a) {
                    return;
                }
                if (f223h.compareAndSet(this, -1, 1)) {
                    int i8 = this.indexInArray;
                    o(0);
                    aVar.w(this, i8, 0);
                    int andDecrement = (int) (2097151 & a.f220j.getAndDecrement(aVar));
                    if (andDecrement != i8) {
                        c cVarB = aVar.f222g.b(andDecrement);
                        kotlin.jvm.internal.k.c(cVarB);
                        c cVar = cVarB;
                        aVar.f222g.c(i8, cVar);
                        cVar.o(i8);
                        aVar.w(cVar, andDecrement, i8);
                    }
                    aVar.f222g.c(andDecrement, null);
                    t tVar = t.a;
                    this.b = d.TERMINATED;
                }
            }
        }

        public final int g() {
            return this.indexInArray;
        }

        public final Object h() {
            return this.nextParkedWorker;
        }

        public final int k(int i8) {
            int i9 = this.e;
            int i10 = i9 ^ (i9 << 13);
            int i11 = i10 ^ (i10 >> 17);
            int i12 = i11 ^ (i11 << 5);
            this.e = i12;
            int i13 = i8 - 1;
            return (i13 & i8) == 0 ? i12 & i13 : (i12 & Integer.MAX_VALUE) % i8;
        }

        public final void o(int i8) {
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.d);
            sb.append("-worker-");
            sb.append(i8 == 0 ? "TERMINATED" : String.valueOf(i8));
            setName(sb.toString());
            this.indexInArray = i8;
        }

        public final void p(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean s(d dVar) {
            d dVar2 = this.b;
            boolean z = dVar2 == d.CPU_ACQUIRED;
            if (z) {
                a.f220j.addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.b = dVar;
            }
            return z;
        }

        private final void r() {
            if (!j()) {
                a.this.r(this);
                return;
            }
            this.workerCtl = -1;
            while (j() && this.workerCtl == -1 && !a.this.isTerminated() && this.b != d.TERMINATED) {
                s(d.PARKING);
                Thread.interrupted();
                l();
            }
        }

        public final h f(boolean z) {
            h hVarD;
            if (q()) {
                return e(z);
            }
            if (!z || (hVarD = this.a.h()) == null) {
                hVarD = a.this.f.d();
            }
            if (hVarD == null) {
                return t(true);
            }
            return hVarD;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            n();
        }

        public c(a aVar, int i8) {
            this();
            o(i8);
        }
    }

    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        j(this, runnable, null, false, 6, null);
    }

    private final void E(boolean z) {
        long jAddAndGet = f220j.addAndGet(this, 2097152L);
        if (z || Z() || V(jAddAndGet)) {
            return;
        }
        Z();
    }

    private final h P(c cVar, h hVar, boolean z) {
        if (cVar == null || cVar.b == d.TERMINATED) {
            return hVar;
        }
        if (hVar.b.b() == 0 && cVar.b == d.BLOCKING) {
            return hVar;
        }
        cVar.f = true;
        return cVar.a.a(hVar, z);
    }

    static /* synthetic */ boolean Y(a aVar, long j2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            j2 = aVar.controlState;
        }
        return aVar.V(j2);
    }

    private final boolean a(h hVar) {
        return hVar.b.b() == 1 ? this.f.a(hVar) : this.e.a(hVar);
    }

    private final int b() {
        synchronized (this.f222g) {
            if (isTerminated()) {
                return -1;
            }
            long j2 = this.controlState;
            int i8 = (int) (j2 & 2097151);
            int iA = je.f.a(i8 - ((int) ((j2 & 4398044413952L) >> 21)), 0);
            if (iA >= this.a) {
                return 0;
            }
            if (i8 >= this.b) {
                return 0;
            }
            int i9 = ((int) (this.controlState & 2097151)) + 1;
            if (!(i9 > 0 && this.f222g.b(i9) == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            c cVar = new c(this, i9);
            this.f222g.c(i9, cVar);
            if (!(i9 == ((int) (2097151 & f220j.incrementAndGet(this))))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            cVar.start();
            return iA + 1;
        }
    }

    public static /* synthetic */ void j(a aVar, Runnable runnable, i iVar, boolean z, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            iVar = l.f;
        }
        if ((i8 & 4) != 0) {
            z = false;
        }
        aVar.g(runnable, iVar, z);
    }

    private final c q() {
        while (true) {
            long j2 = this.parkedWorkersStack;
            c cVarB = this.f222g.b((int) (2097151 & j2));
            if (cVarB == null) {
                return null;
            }
            long j8 = (2097152 + j2) & (-2097152);
            int iN = n(cVarB);
            if (iN >= 0 && f219i.compareAndSet(this, j2, ((long) iN) | j8)) {
                cVarB.p(f221l);
                return cVarB;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055 */
    public final void C(long j2) throws InterruptedException {
        int i8;
        h hVarD;
        if (k.compareAndSet(this, 0, 1)) {
            c cVarD = d();
            synchronized (this.f222g) {
                i8 = (int) (this.controlState & 2097151);
            }
            if (1 <= i8) {
                int i9 = 1;
                while (true) {
                    c cVarB = this.f222g.b(i9);
                    kotlin.jvm.internal.k.c(cVarB);
                    c cVar = cVarB;
                    if (cVar != cVarD) {
                        while (cVar.isAlive()) {
                            LockSupport.unpark(cVar);
                            cVar.join(j2);
                        }
                        cVar.a.g(this.f);
                    }
                    if (i9 == i8) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            this.f.b();
            this.e.b();
            while (true) {
                if (cVarD == null) {
                    hVarD = this.e.d();
                    if (hVarD == null && (hVarD = this.f.d()) == null) {
                        break;
                    }
                } else {
                    hVarD = cVarD.f(true);
                    if (hVarD == null) {
                        hVarD = this.e.d();
                        if (hVarD == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                x(hVarD);
            }
            if (cVarD != null) {
                cVarD.s(d.TERMINATED);
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    public final h c(Runnable runnable, i iVar) {
        long jA = l.e.a();
        if (!(runnable instanceof h)) {
            return new k(runnable, jA, iVar);
        }
        h hVar = (h) runnable;
        hVar.a = jA;
        hVar.b = iVar;
        return hVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        C(10000L);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f222g.a();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 1; i13 < iA; i13++) {
            c cVarB = this.f222g.b(i13);
            if (cVarB != null) {
                int iF = cVarB.a.f();
                int i14 = b.a[cVarB.b.ordinal()];
                if (i14 == 1) {
                    i10++;
                } else if (i14 == 2) {
                    i9++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iF);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i14 == 3) {
                    i8++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iF);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i14 == 4) {
                    i11++;
                    if (iF > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iF);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i14 == 5) {
                    i12++;
                }
            }
        }
        long j2 = this.controlState;
        return this.d + '@' + g0.b(this) + "[Pool Size {core = " + this.a + ", max = " + this.b + "}, Worker States {CPU = " + i8 + ", blocking = " + i9 + ", parked = " + i10 + ", dormant = " + i11 + ", terminated = " + i12 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.e.c() + ", global blocking queue size = " + this.f.c() + ", Control State {created workers= " + ((int) (2097151 & j2)) + ", blocking tasks = " + ((int) ((4398044413952L & j2) >> 21)) + ", CPUs acquired = " + (this.a - ((int) ((9223367638808264704L & j2) >> 42))) + "}]";
    }

    public final void w(c cVar, int i8, int i9) {
        while (true) {
            long j2 = this.parkedWorkersStack;
            int iN = (int) (2097151 & j2);
            long j8 = (2097152 + j2) & (-2097152);
            if (iN == i8) {
                iN = i9 == 0 ? n(cVar) : i9;
            }
            if (iN >= 0 && f219i.compareAndSet(this, j2, j8 | ((long) iN))) {
                return;
            }
        }
    }

    public a(int i8, int i9, long j2, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        this.a = i8;
        this.b = i9;
        this.c = j2;
        this.d = str;
        if (i8 >= 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i9 >= i8) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (i9 <= 2097150) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (j2 > 0) {
                        this.e = new kotlinx.coroutines.scheduling.d();
                        this.f = new kotlinx.coroutines.scheduling.d();
                        this.parkedWorkersStack = 0L;
                        this.f222g = new u<>(i8 + 1);
                        this.controlState = ((long) i8) << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + i9 + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + i9 + " should be greater than or equals to core pool size " + i8).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + i8 + " should be at least 1").toString());
    }

    private final boolean V(long j2) {
        if (je.f.a(((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21)), 0) < this.a) {
            int iB = b();
            if (iB == 1 && this.a > 1) {
                b();
            }
            if (iB > 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean Z() {
        c cVarQ;
        do {
            cVarQ = q();
            if (cVarQ == null) {
                return false;
            }
        } while (!c.f223h.compareAndSet(cVarQ, -1, 0));
        LockSupport.unpark(cVarQ);
        return true;
    }

    private final c d() {
        c cVar;
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread instanceof c) {
            cVar = (c) threadCurrentThread;
        } else {
            cVar = null;
        }
        if (cVar == null || !kotlin.jvm.internal.k.a(a.this, this)) {
            return null;
        }
        return cVar;
    }

    private final int n(c cVar) {
        Object objH = cVar.h();
        while (objH != f221l) {
            if (objH == null) {
                return 0;
            }
            c cVar2 = (c) objH;
            int iG = cVar2.g();
            if (iG != 0) {
                return iG;
            }
            objH = cVar2.h();
        }
        return -1;
    }

    public final void O() {
        if (Z() || Y(this, 0L, 1, null)) {
            return;
        }
        Z();
    }

    public final void g(Runnable runnable, i iVar, boolean z) {
        boolean z2;
        ne.c.a();
        h hVarC = c(runnable, iVar);
        c cVarD = d();
        h hVarP = P(cVarD, hVarC, z);
        if (hVarP != null && !a(hVarP)) {
            throw new RejectedExecutionException(this.d + " was terminated");
        }
        if (z && cVarD != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (hVarC.b.b() == 0) {
            if (z2) {
                return;
            }
            O();
            return;
        }
        E(z2);
    }

    public final boolean r(c cVar) {
        long j2;
        int iG;
        if (cVar.h() != f221l) {
            return false;
        }
        do {
            j2 = this.parkedWorkersStack;
            iG = cVar.g();
            cVar.p(this.f222g.b((int) (2097151 & j2)));
        } while (!f219i.compareAndSet(this, j2, ((2097152 + j2) & (-2097152)) | ((long) iG)));
        return true;
    }

    public final void x(h hVar) {
        try {
            hVar.run();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                ne.c.a();
            }
        }
    }
}
