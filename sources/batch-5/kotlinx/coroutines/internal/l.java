package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ne.g0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class l {
    static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next");
    static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_prev");
    private static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    public static abstract class a extends c<l> {
        public final l b;
        public l c;

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
        public void d(l lVar, Object obj) {
            boolean z = obj == null;
            l lVar2 = z ? this.b : this.c;
            if (lVar2 != null && androidx.concurrent.futures.b.a(l.a, lVar, this, lVar2) && z) {
                l lVar3 = this.b;
                l lVar4 = this.c;
                kotlin.jvm.internal.k.c(lVar4);
                lVar3.j(lVar4);
            }
        }

        public a(l lVar) {
            this.b = lVar;
        }
    }

    public final l m() {
        l lVarH = h(null);
        return lVarH == null ? i((l) this._prev) : lVarH;
    }

    private final l h(s sVar) {
        Object obj;
        while (true) {
            l lVar = (l) this._prev;
            l lVar2 = lVar;
            while (true) {
                l lVar3 = null;
                while (true) {
                    obj = lVar2._next;
                    if (obj == this) {
                        if (lVar == lVar2) {
                            return lVar2;
                        }
                        if (!androidx.concurrent.futures.b.a(b, this, lVar, lVar2)) {
                            break;
                        }
                        return lVar2;
                    }
                    if (n()) {
                        return null;
                    }
                    if (obj == sVar) {
                        return lVar2;
                    }
                    if (obj instanceof s) {
                        if (sVar != null && sVar.b((s) obj)) {
                            return null;
                        }
                        ((s) obj).c(lVar2);
                        break;
                    }
                    if (!(obj instanceof t)) {
                        lVar3 = lVar2;
                        lVar2 = (l) obj;
                    } else {
                        if (lVar3 != null) {
                            break;
                        }
                        lVar2 = (l) lVar2._prev;
                    }
                }
                if (!androidx.concurrent.futures.b.a(a, lVar3, lVar2, ((t) obj).a)) {
                    break;
                }
                lVar2 = lVar3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(l lVar) {
        l lVar2;
        do {
            lVar2 = (l) lVar._prev;
            if (k() != lVar) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(b, lVar, lVar2, this));
        if (n()) {
            lVar.h(null);
        }
    }

    private final t q() {
        t tVar = (t) this._removedRef;
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(this);
        c.lazySet(this, tVar2);
        return tVar2;
    }

    public final boolean g(l lVar) {
        b.lazySet(lVar, this);
        a.lazySet(lVar, this);
        while (k() == this) {
            if (androidx.concurrent.futures.b.a(a, this, this, lVar)) {
                lVar.j(this);
                return true;
            }
        }
        return false;
    }

    public final Object k() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof s)) {
                return obj;
            }
            ((s) obj).c(this);
        }
    }

    public final int r(l lVar, l lVar2, a aVar) {
        b.lazySet(lVar, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        atomicReferenceFieldUpdater.lazySet(lVar, lVar2);
        aVar.c = lVar2;
        if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, lVar2, aVar)) {
            return aVar.c(this) == null ? 1 : 2;
        }
        return 0;
    }

    public String toString() {
        return new kotlin.jvm.internal.o(this) { // from class: kotlinx.coroutines.internal.l.b
            @Override // ke.f
            public Object get() {
                return g0.a(this.receiver);
            }
        } + '@' + g0.b(this);
    }

    private final l i(l lVar) {
        while (lVar.n()) {
            lVar = (l) lVar._prev;
        }
        return lVar;
    }

    public final l l() {
        return k.b(k());
    }

    public boolean n() {
        return k() instanceof t;
    }

    public boolean o() {
        if (p() == null) {
            return true;
        }
        return false;
    }

    public final l p() {
        Object objK;
        l lVar;
        do {
            objK = k();
            if (objK instanceof t) {
                return ((t) objK).a;
            }
            if (objK == this) {
                return (l) objK;
            }
            lVar = (l) objK;
        } while (!androidx.concurrent.futures.b.a(a, this, objK, lVar.q()));
        lVar.h(null);
        return null;
    }
}
