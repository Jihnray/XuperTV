package ne;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k<T> extends m0<T> implements j<T>, yd.d {
    private static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(k.class, "_decision");
    private static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;
    private final wd.d<T> d;
    private final wd.g e;
    private p0 f;

    protected String A() {
        return "CancellableContinuation";
    }

    private final void C() {
        Throwable thO;
        wd.d<T> dVar = this.d;
        kotlinx.coroutines.internal.d dVar2 = dVar instanceof kotlinx.coroutines.internal.d ? (kotlinx.coroutines.internal.d) dVar : null;
        if (dVar2 == null || (thO = dVar2.o(this)) == null) {
            return;
        }
        p();
        n(thO);
    }

    private final void D(Object obj, int i, ee.l<? super Throwable, td.t> lVar) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof p1)) {
                if (obj2 instanceof l) {
                    l lVar2 = (l) obj2;
                    if (lVar2.c()) {
                        if (lVar != null) {
                            m(lVar, lVar2.a);
                            return;
                        }
                        return;
                    }
                }
                j(obj);
                throw new td.d();
            }
        } while (!androidx.concurrent.futures.b.a(h, this, obj2, F((p1) obj2, obj, i, lVar, null)));
        q();
        r(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void E(k kVar, Object obj, int i, ee.l lVar, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            lVar = null;
        }
        kVar.D(obj, i, lVar);
    }

    private final Object F(p1 p1Var, Object obj, int i, ee.l<? super Throwable, td.t> lVar, Object obj2) {
        if (obj instanceof r) {
            return obj;
        }
        if (!n0.b(i) && obj2 == null) {
            return obj;
        }
        if (lVar == null && !(p1Var instanceof h) && obj2 == null) {
            return obj;
        }
        return new q(obj, p1Var instanceof h ? (h) p1Var : null, lVar, obj2, null, 16, null);
    }

    private final boolean G() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!g.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean H() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!g.compareAndSet(this, 0, 1));
        return true;
    }

    private final Void j(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final boolean x() {
        return n0.c(((m0) this).c) && ((kotlinx.coroutines.internal.d) this.d).l();
    }

    private final h y(ee.l<? super Throwable, td.t> lVar) {
        return lVar instanceof h ? (h) lVar : new a1(lVar);
    }

    private final void z(ee.l<? super Throwable, td.t> lVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + lVar + ", already has " + obj).toString());
    }

    public void a(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof p1) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof r) {
                return;
            }
            if (obj2 instanceof q) {
                q qVar = (q) obj2;
                if (!(!qVar.c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (androidx.concurrent.futures.b.a(h, this, obj2, q.b(qVar, null, null, null, null, th, 15, null))) {
                    qVar.d(this, th);
                    return;
                }
            } else if (androidx.concurrent.futures.b.a(h, this, obj2, new q(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    public final wd.d<T> b() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T d(Object obj) {
        return obj instanceof q ? (T) ((q) obj).a : obj;
    }

    public yd.d e() {
        wd.d<T> dVar = this.d;
        if (dVar instanceof yd.d) {
            return (yd.d) dVar;
        }
        return null;
    }

    public wd.g getContext() {
        return this.e;
    }

    public boolean n(Throwable th) {
        Object obj;
        boolean z;
        do {
            obj = this._state;
            if (!(obj instanceof p1)) {
                return false;
            }
            z = obj instanceof h;
        } while (!androidx.concurrent.futures.b.a(h, this, obj, new l(this, th, z)));
        h hVar = z ? (h) obj : null;
        if (hVar != null) {
            l(hVar, th);
        }
        q();
        r(((m0) this).c);
        return true;
    }

    public final void p() {
        p0 p0Var = this.f;
        if (p0Var == null) {
            return;
        }
        p0Var.dispose();
        this.f = o1.a;
    }

    public String toString() {
        return A() + '(' + g0.c(this.d) + "){" + v() + "}@" + g0.b(this);
    }

    public final Object u() {
        return this._state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(wd.d<? super T> dVar, int i) {
        super(i);
        this.d = dVar;
        this.e = dVar.getContext();
        this._decision = 0;
        this._state = d.a;
    }

    private final void k(ee.l<? super Throwable, td.t> lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            b0.a(getContext(), new u("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean o(Throwable th) {
        if (!x()) {
            return false;
        }
        return ((kotlinx.coroutines.internal.d) this.d).m(th);
    }

    private final void q() {
        if (!x()) {
            p();
        }
    }

    private final void r(int i) {
        if (G()) {
            return;
        }
        n0.a(this, i);
    }

    private final String v() {
        Object objU = u();
        if (objU instanceof p1) {
            return "Active";
        }
        if (objU instanceof l) {
            return "Cancelled";
        }
        return "Completed";
    }

    private final p0 w() {
        d1 d1Var = (d1) getContext().a(d1.b0);
        if (d1Var == null) {
            return null;
        }
        p0 p0VarD = d1.a.d(d1Var, true, false, new m(this), 2, null);
        this.f = p0VarD;
        return p0VarD;
    }

    public final void B(Throwable th) {
        if (o(th)) {
            return;
        }
        n(th);
        q();
    }

    public Throwable c(Object obj) {
        Throwable thC = super.c(obj);
        if (thC == null) {
            return null;
        }
        return thC;
    }

    public void f(Object obj) {
        E(this, v.c(obj, this), ((m0) this).c, null, 4, null);
    }

    public Object h() {
        return u();
    }

    @Override // ne.j
    public void i(ee.l<? super Throwable, td.t> lVar) {
        h hVarY = y(lVar);
        while (true) {
            Object obj = this._state;
            if (obj instanceof d) {
                if (androidx.concurrent.futures.b.a(h, this, obj, hVarY)) {
                    return;
                }
            } else if (obj instanceof h) {
                z(lVar, obj);
            } else {
                boolean z = obj instanceof r;
                if (z) {
                    r rVar = (r) obj;
                    if (!rVar.b()) {
                        z(lVar, obj);
                    }
                    if (obj instanceof l) {
                        Throwable th = null;
                        if (!z) {
                            rVar = null;
                        }
                        if (rVar != null) {
                            th = rVar.a;
                        }
                        k(lVar, th);
                        return;
                    }
                    return;
                }
                if (obj instanceof q) {
                    q qVar = (q) obj;
                    if (qVar.b != null) {
                        z(lVar, obj);
                    }
                    if (qVar.c()) {
                        k(lVar, qVar.e);
                        return;
                    } else {
                        if (androidx.concurrent.futures.b.a(h, this, obj, q.b(qVar, null, hVarY, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (androidx.concurrent.futures.b.a(h, this, obj, new q(obj, hVarY, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    public final void l(h hVar, Throwable th) {
        try {
            hVar.b(th);
        } catch (Throwable th2) {
            b0.a(getContext(), new u("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void m(ee.l<? super Throwable, td.t> lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            b0.a(getContext(), new u("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public Throwable s(d1 d1Var) {
        return d1Var.C();
    }

    public final Object t() throws Throwable {
        d1 d1Var;
        boolean zX = x();
        if (H()) {
            if (this.f == null) {
                w();
            }
            if (zX) {
                C();
            }
            return xd.b.c();
        }
        if (zX) {
            C();
        }
        Object objU = u();
        if (!(objU instanceof r)) {
            if (n0.b(((m0) this).c) && (d1Var = (d1) getContext().a(d1.b0)) != null && !d1Var.b()) {
                CancellationException cancellationExceptionC = d1Var.C();
                a(objU, cancellationExceptionC);
                throw cancellationExceptionC;
            }
            return d(objU);
        }
        throw ((r) objU).a;
    }
}
