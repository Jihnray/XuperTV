package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o {
    private static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "lastScheduledTask");
    private static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(o.class, "producerIndex");
    private static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(o.class, "consumerIndex");
    private static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(o.class, "blockingTasksInBuffer");
    private final AtomicReferenceArray<h> a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public static /* synthetic */ h b(o oVar, h hVar, boolean z, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z = false;
        }
        return oVar.a(hVar, z);
    }

    private final h c(h hVar) {
        if (hVar.b.b() == 1) {
            e.incrementAndGet(this);
        }
        if (e() == 127) {
            return hVar;
        }
        int i8 = this.producerIndex & 127;
        while (this.a.get(i8) != null) {
            Thread.yield();
        }
        this.a.lazySet(i8, hVar);
        c.incrementAndGet(this);
        return null;
    }

    private final void d(h hVar) {
        if (hVar != null) {
            if (hVar.b.b() == 1) {
                e.decrementAndGet(this);
            }
        }
    }

    private final h i() {
        h andSet;
        while (true) {
            int i8 = this.consumerIndex;
            if (i8 - this.producerIndex == 0) {
                return null;
            }
            int i9 = i8 & 127;
            if (d.compareAndSet(this, i8, i8 + 1) && (andSet = this.a.getAndSet(i9, null)) != null) {
                d(andSet);
                return andSet;
            }
        }
    }

    private final long m(o oVar, boolean z) {
        h hVar;
        do {
            hVar = (h) oVar.lastScheduledTask;
            if (hVar == null) {
                return -2L;
            }
            if (z) {
                if (!(hVar.b.b() == 1)) {
                    return -2L;
                }
            }
            long jA = l.e.a() - hVar.a;
            long j2 = l.a;
            if (jA < j2) {
                return j2 - jA;
            }
        } while (!androidx.concurrent.futures.b.a(b, oVar, hVar, null));
        b(this, hVar, false, 2, null);
        return -1L;
    }

    public final h a(h hVar, boolean z) {
        if (z) {
            return c(hVar);
        }
        h hVar2 = (h) b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return c(hVar2);
    }

    public final int e() {
        return this.producerIndex - this.consumerIndex;
    }

    public final int f() {
        return this.lastScheduledTask != null ? e() + 1 : e();
    }

    public final void g(d dVar) {
        h hVar = (h) b.getAndSet(this, null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        while (j(dVar)) {
        }
    }

    public final h h() {
        h hVar = (h) b.getAndSet(this, null);
        return hVar == null ? i() : hVar;
    }

    public final long k(o oVar) {
        int i8 = oVar.consumerIndex;
        int i9 = oVar.producerIndex;
        AtomicReferenceArray<h> atomicReferenceArray = oVar.a;
        while (true) {
            if (i8 == i9) {
                break;
            }
            int i10 = i8 & 127;
            if (oVar.blockingTasksInBuffer == 0) {
                break;
            }
            h hVar = atomicReferenceArray.get(i10);
            if (hVar != null) {
                if ((hVar.b.b() == 1) && n.a(atomicReferenceArray, i10, hVar, null)) {
                    e.decrementAndGet(oVar);
                    b(this, hVar, false, 2, null);
                    return -1L;
                }
            }
            i8++;
        }
        return m(oVar, true);
    }

    private final boolean j(d dVar) {
        h hVarI = i();
        if (hVarI == null) {
            return false;
        }
        dVar.a(hVarI);
        return true;
    }

    public final long l(o oVar) {
        h hVarI = oVar.i();
        if (hVarI != null) {
            b(this, hVarI, false, 2, null);
            return -1L;
        }
        return m(oVar, false);
    }
}
