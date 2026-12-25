package ne;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j1 implements d1, p, q1 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(j1.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    private static final class a extends i1 {
        private final j1 e;
        private final b f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final o f258g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Object f259h;

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            s((Throwable) obj);
            return td.t.a;
        }

        public void s(Throwable th) {
            this.e.B(this.f, this.f258g, this.f259h);
        }

        public a(j1 j1Var, b bVar, o oVar, Object obj) {
            this.e = j1Var;
            this.f = bVar;
            this.f258g = oVar;
            this.f259h = obj;
        }
    }

    private static final class b implements y0 {
        private volatile /* synthetic */ Object _exceptionsHolder = null;
        private volatile /* synthetic */ int _isCompleting;
        private volatile /* synthetic */ Object _rootCause;
        private final n1 a;

        private final ArrayList<Throwable> c() {
            return new ArrayList<>(4);
        }

        private final Object e() {
            return this._exceptionsHolder;
        }

        private final void l(Object obj) {
            this._exceptionsHolder = obj;
        }

        public n1 d() {
            return this.a;
        }

        public final Throwable f() {
            return (Throwable) this._rootCause;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean h() {
            return this._isCompleting;
        }

        public final void k(boolean z) {
            this._isCompleting = z ? 1 : 0;
        }

        public final void m(Throwable th) {
            this._rootCause = th;
        }

        public String toString() {
            return "Finishing[cancelling=" + g() + ", completing=" + h() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + d() + ']';
        }

        public b(n1 n1Var, boolean z, Throwable th) {
            this.a = n1Var;
            this._isCompleting = z ? 1 : 0;
            this._rootCause = th;
        }

        public final void a(Throwable th) {
            Throwable thF = f();
            if (thF == null) {
                m(th);
                return;
            }
            if (th == thF) {
                return;
            }
            Object objE = e();
            if (objE == null) {
                l(th);
                return;
            }
            if (objE instanceof Throwable) {
                if (th == objE) {
                    return;
                }
                ArrayList<Throwable> arrayListC = c();
                arrayListC.add(objE);
                arrayListC.add(th);
                l(arrayListC);
                return;
            }
            if (objE instanceof ArrayList) {
                ((ArrayList) objE).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objE).toString());
        }

        public boolean b() {
            if (f() == null) {
                return true;
            }
            return false;
        }

        public final boolean g() {
            if (f() != null) {
                return true;
            }
            return false;
        }

        public final boolean i() {
            if (e() == k1.e()) {
                return true;
            }
            return false;
        }

        public final List<Throwable> j(Throwable th) {
            ArrayList<Throwable> arrayListC;
            Object objE = e();
            if (objE == null) {
                arrayListC = c();
            } else if (objE instanceof Throwable) {
                ArrayList<Throwable> arrayListC2 = c();
                arrayListC2.add(objE);
                arrayListC = arrayListC2;
            } else if (objE instanceof ArrayList) {
                arrayListC = (ArrayList) objE;
            } else {
                throw new IllegalStateException(("State is " + objE).toString());
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListC.add(0, thF);
            }
            if (th != null && !kotlin.jvm.internal.k.a(th, thF)) {
                arrayListC.add(th);
            }
            l(k1.e());
            return arrayListC;
        }
    }

    public static final class c extends kotlinx.coroutines.internal.l.a {
        final /* synthetic */ j1 d;
        final /* synthetic */ Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(kotlinx.coroutines.internal.l lVar, j1 j1Var, Object obj) {
            super(lVar);
            this.d = j1Var;
            this.e = obj;
        }

        @Override // kotlinx.coroutines.internal.c
        /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
        public Object g(kotlinx.coroutines.internal.l lVar) {
            if (this.d.N() == this.e) {
                return null;
            }
            return kotlinx.coroutines.internal.k.a();
        }
    }

    private final Object W(Object obj) throws Throwable {
        Throwable thD = null;
        while (true) {
            Object objN = N();
            if (objN instanceof b) {
                synchronized (objN) {
                    if (((b) objN).i()) {
                        return k1.f();
                    }
                    boolean zG = ((b) objN).g();
                    if (obj != null || !zG) {
                        if (thD == null) {
                            thD = D(obj);
                        }
                        ((b) objN).a(thD);
                    }
                    Throwable thF = zG ^ true ? ((b) objN).f() : null;
                    if (thF != null) {
                        d0(((b) objN).d(), thF);
                    }
                    return k1.a();
                }
            }
            if (!(objN instanceof y0)) {
                return k1.f();
            }
            if (thD == null) {
                thD = D(obj);
            }
            y0 y0Var = (y0) objN;
            if (!y0Var.b()) {
                Object objT0 = t0(objN, new r(thD, false, 2, null));
                if (objT0 == k1.a()) {
                    throw new IllegalStateException(("Cannot happen in " + objN).toString());
                }
                if (objT0 != k1.b()) {
                    return objT0;
                }
            } else if (s0(y0Var, thD)) {
                return k1.a();
            }
        }
    }

    private final i1 Y(ee.l<? super Throwable, td.t> lVar, boolean z) {
        i1 c1Var;
        if (z) {
            c1Var = lVar instanceof f1 ? (f1) lVar : null;
            if (c1Var == null) {
                c1Var = new b1(lVar);
            }
        } else {
            c1Var = lVar instanceof i1 ? (i1) lVar : null;
            if (c1Var == null) {
                c1Var = new c1(lVar);
            }
        }
        c1Var.u(this);
        return c1Var;
    }

    @Override // ne.d1
    public final n E(p pVar) {
        return (n) d1.a.d(this, true, false, new o(pVar), 2, null);
    }

    public boolean J() {
        return true;
    }

    public boolean K() {
        return false;
    }

    protected boolean Q(Throwable th) {
        return false;
    }

    public void R(Throwable th) throws Throwable {
        throw th;
    }

    protected boolean U() {
        return false;
    }

    protected void f0(Throwable th) {
    }

    protected void g0(Object obj) {
    }

    protected void h0() {
    }

    protected void p(Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String y() {
        return "Job was cancelled";
    }

    private final Throwable D(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new e1(y(), null, this) : th;
        }
        if (obj != null) {
            return ((q1) obj).V();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    private final Object F(b bVar, Object obj) throws Throwable {
        boolean zG;
        Throwable thI;
        r rVar = obj instanceof r ? (r) obj : null;
        Throwable th = rVar != null ? rVar.a : null;
        synchronized (bVar) {
            zG = bVar.g();
            List<Throwable> listJ = bVar.j(th);
            thI = I(bVar, listJ);
            if (thI != null) {
                o(thI, listJ);
            }
        }
        if (thI != null && thI != th) {
            obj = new r(thI, false, 2, null);
        }
        if (thI != null) {
            if (v(thI) || Q(thI)) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
                ((r) obj).b();
            }
        }
        if (!zG) {
            f0(thI);
        }
        g0(obj);
        androidx.concurrent.futures.b.a(a, this, bVar, k1.g(obj));
        A(bVar, obj);
        return obj;
    }

    private final o G(y0 y0Var) {
        o oVar = y0Var instanceof o ? (o) y0Var : null;
        if (oVar != null) {
            return oVar;
        }
        n1 n1VarD = y0Var.d();
        if (n1VarD != null) {
            return c0(n1VarD);
        }
        return null;
    }

    private final Throwable H(Object obj) {
        r rVar = obj instanceof r ? (r) obj : null;
        if (rVar != null) {
            return rVar.a;
        }
        return null;
    }

    private final void i0(q0 q0Var) {
        n1 n1Var = new n1();
        Object x0Var = n1Var;
        if (!q0Var.b()) {
            x0Var = new x0(n1Var);
        }
        androidx.concurrent.futures.b.a(a, this, q0Var, x0Var);
    }

    private final void j0(i1 i1Var) {
        i1Var.g(new n1());
        androidx.concurrent.futures.b.a(a, this, i1Var, i1Var.l());
    }

    private final boolean m(Object obj, n1 n1Var, i1 i1Var) {
        int iR;
        c cVar = new c(i1Var, this, obj);
        do {
            iR = n1Var.m().r(i1Var, n1Var, cVar);
            if (iR == 1) {
                return true;
            }
        } while (iR != 2);
        return false;
    }

    private final int m0(Object obj) {
        if (obj instanceof q0) {
            if (((q0) obj).b()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(a, this, obj, k1.c())) {
                return -1;
            }
            h0();
            return 1;
        }
        if (!(obj instanceof x0)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(a, this, obj, ((x0) obj).d())) {
            return -1;
        }
        h0();
        return 1;
    }

    private final String n0(Object obj) {
        if (!(obj instanceof b)) {
            if (obj instanceof y0) {
                return ((y0) obj).b() ? "Active" : "New";
            }
            return obj instanceof r ? "Cancelled" : "Completed";
        }
        b bVar = (b) obj;
        if (bVar.g()) {
            return "Cancelling";
        }
        return bVar.h() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException p0(j1 j1Var, Throwable th, String str, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i8 & 1) != 0) {
            str = null;
        }
        return j1Var.o0(th, str);
    }

    private final boolean r0(y0 y0Var, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.b.a(a, this, y0Var, k1.g(obj))) {
            return false;
        }
        f0(null);
        g0(obj);
        A(y0Var, obj);
        return true;
    }

    private final Object t0(Object obj, Object obj2) {
        if (!(obj instanceof y0)) {
            return k1.a();
        }
        if ((!(obj instanceof q0) && !(obj instanceof i1)) || (obj instanceof o) || (obj2 instanceof r)) {
            return u0((y0) obj, obj2);
        }
        return r0((y0) obj, obj2) ? obj2 : k1.b();
    }

    private final boolean v0(b bVar, o oVar, Object obj) {
        while (d1.a.d(oVar.e, false, false, new a(this, bVar, oVar, obj), 1, null) == o1.a) {
            oVar = c0(oVar);
            if (oVar == null) {
                return false;
            }
        }
        return true;
    }

    public final n M() {
        return (n) this._parentHandle;
    }

    public final Object N() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof kotlinx.coroutines.internal.s)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.s) obj).c(this);
        }
    }

    protected final void S(d1 d1Var) {
        if (d1Var == null) {
            l0(o1.a);
            return;
        }
        d1Var.start();
        n nVarE = d1Var.E(this);
        l0(nVarE);
        if (T()) {
            nVarE.dispose();
            l0(o1.a);
        }
    }

    @Override // ne.d1
    public void Z(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new e1(y(), null, this);
        }
        t(cancellationException);
    }

    public final wd.g.c<?> getKey() {
        return d1.b0;
    }

    public final void l0(n nVar) {
        this._parentHandle = nVar;
    }

    protected final CancellationException o0(Throwable th, String str) {
        CancellationException e1Var = th instanceof CancellationException ? (CancellationException) th : null;
        if (e1Var == null) {
            if (str == null) {
                str = y();
            }
            e1Var = new e1(str, th, this);
        }
        return e1Var;
    }

    public final String q0() {
        return b0() + '{' + n0(N()) + '}';
    }

    public String toString() {
        return q0() + '@' + g0.b(this);
    }

    public boolean z(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return s(th) && J();
    }

    public j1(boolean z) {
        q0 q0VarD;
        if (z) {
            q0VarD = k1.c();
        } else {
            q0VarD = k1.d();
        }
        this._state = q0VarD;
        this._parentHandle = null;
    }

    private final void A(y0 y0Var, Object obj) throws Throwable {
        r rVar;
        n nVarM = M();
        if (nVarM != null) {
            nVarM.dispose();
            l0(o1.a);
        }
        Throwable th = null;
        if (obj instanceof r) {
            rVar = (r) obj;
        } else {
            rVar = null;
        }
        if (rVar != null) {
            th = rVar.a;
        }
        if (y0Var instanceof i1) {
            try {
                ((i1) y0Var).s(th);
                return;
            } catch (Throwable th2) {
                R(new u("Exception in completion handler " + y0Var + " for " + this, th2));
                return;
            }
        }
        n1 n1VarD = y0Var.d();
        if (n1VarD != null) {
            e0(n1VarD, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(b bVar, o oVar, Object obj) {
        o oVarC0 = c0(oVar);
        if (oVarC0 != null && v0(bVar, oVarC0, obj)) {
            return;
        }
        p(F(bVar, obj));
    }

    private final Throwable I(b bVar, List<? extends Throwable> list) {
        Object obj = null;
        if (list.isEmpty()) {
            if (!bVar.g()) {
                return null;
            }
            return new e1(y(), null, this);
        }
        for (Object obj2 : list) {
            if (!(((Throwable) obj2) instanceof CancellationException)) {
                obj = obj2;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        return list.get(0);
    }

    private final n1 L(y0 y0Var) {
        n1 n1VarD = y0Var.d();
        if (n1VarD == null) {
            if (y0Var instanceof q0) {
                return new n1();
            }
            if (y0Var instanceof i1) {
                j0((i1) y0Var);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + y0Var).toString());
        }
        return n1VarD;
    }

    private final o c0(kotlinx.coroutines.internal.l lVar) {
        while (lVar.n()) {
            lVar = lVar.m();
        }
        while (true) {
            lVar = lVar.l();
            if (!lVar.n()) {
                if (lVar instanceof o) {
                    return (o) lVar;
                }
                if (lVar instanceof n1) {
                    return null;
                }
            }
        }
    }

    private final void d0(n1 n1Var, Throwable th) throws Throwable {
        f0(th);
        u uVar = null;
        for (kotlinx.coroutines.internal.l lVarL = (kotlinx.coroutines.internal.l) n1Var.k(); !kotlin.jvm.internal.k.a(lVarL, n1Var); lVarL = lVarL.l()) {
            if (lVarL instanceof f1) {
                i1 i1Var = (i1) lVarL;
                try {
                    i1Var.s(th);
                } catch (Throwable th2) {
                    if (uVar != null) {
                        td.a.a(uVar, th2);
                    } else {
                        uVar = new u("Exception in completion handler " + i1Var + " for " + this, th2);
                        td.t tVar = td.t.a;
                    }
                }
            }
        }
        if (uVar != null) {
            R(uVar);
        }
        v(th);
    }

    private final void e0(n1 n1Var, Throwable th) throws Throwable {
        u uVar = null;
        for (kotlinx.coroutines.internal.l lVarL = (kotlinx.coroutines.internal.l) n1Var.k(); !kotlin.jvm.internal.k.a(lVarL, n1Var); lVarL = lVarL.l()) {
            if (lVarL instanceof i1) {
                i1 i1Var = (i1) lVarL;
                try {
                    i1Var.s(th);
                } catch (Throwable th2) {
                    if (uVar != null) {
                        td.a.a(uVar, th2);
                    } else {
                        uVar = new u("Exception in completion handler " + i1Var + " for " + this, th2);
                        td.t tVar = td.t.a;
                    }
                }
            }
        }
        if (uVar != null) {
            R(uVar);
        }
    }

    private final void o(Throwable th, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        for (Throwable th2 : list) {
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                td.a.a(th, th2);
            }
        }
    }

    private final boolean s0(y0 y0Var, Throwable th) throws Throwable {
        n1 n1VarL = L(y0Var);
        if (n1VarL == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(a, this, y0Var, new b(n1VarL, false, th))) {
            return false;
        }
        d0(n1VarL, th);
        return true;
    }

    private final Object u(Object obj) {
        Object objT0;
        do {
            Object objN = N();
            if ((objN instanceof y0) && (!(objN instanceof b) || !((b) objN).h())) {
                objT0 = t0(objN, new r(D(obj), false, 2, null));
            } else {
                return k1.a();
            }
        } while (objT0 == k1.b());
        return objT0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object u0(y0 y0Var, Object obj) throws Throwable {
        b bVar;
        r rVar;
        n1 n1VarL = L(y0Var);
        if (n1VarL == null) {
            return k1.b();
        }
        ?? r2 = 0;
        if (y0Var instanceof b) {
            bVar = (b) y0Var;
        } else {
            bVar = null;
        }
        boolean z = false;
        if (bVar == null) {
            bVar = new b(n1VarL, false, null);
        }
        kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        synchronized (bVar) {
            if (bVar.h()) {
                return k1.a();
            }
            bVar.k(true);
            if (bVar != y0Var && !androidx.concurrent.futures.b.a(a, this, y0Var, bVar)) {
                return k1.b();
            }
            boolean zG = bVar.g();
            if (obj instanceof r) {
                rVar = (r) obj;
            } else {
                rVar = null;
            }
            if (rVar != null) {
                bVar.a(rVar.a);
            }
            Throwable thF = bVar.f();
            if (!zG) {
                z = true;
            }
            if (Boolean.valueOf(z).booleanValue()) {
                r2 = thF;
            }
            wVar.a = r2;
            td.t tVar = td.t.a;
            if (r2 != 0) {
                d0(n1VarL, r2);
            }
            o oVarG = G(y0Var);
            if (oVarG != null && v0(bVar, oVarG, obj)) {
                return k1.b;
            }
            return F(bVar, obj);
        }
    }

    private final boolean v(Throwable th) {
        if (U()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        n nVarM = M();
        if (nVarM != null && nVarM != o1.a) {
            if (nVarM.e(th) || z) {
                return true;
            }
            return false;
        }
        return z;
    }

    @Override // ne.d1
    public final CancellationException C() {
        Object objN = N();
        if (objN instanceof b) {
            Throwable thF = ((b) objN).f();
            if (thF != null) {
                CancellationException cancellationExceptionO0 = o0(thF, g0.a(this) + " is cancelling");
                if (cancellationExceptionO0 != null) {
                    return cancellationExceptionO0;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(objN instanceof y0)) {
            if (objN instanceof r) {
                return p0(this, ((r) objN).a, null, 1, null);
            }
            return new e1(g0.a(this) + " has completed normally", null, this);
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // ne.d1
    public final p0 O(boolean z, boolean z2, ee.l<? super Throwable, td.t> lVar) {
        r rVar;
        i1 i1VarY = Y(lVar, z);
        while (true) {
            Object objN = N();
            if (objN instanceof q0) {
                q0 q0Var = (q0) objN;
                if (q0Var.b()) {
                    if (androidx.concurrent.futures.b.a(a, this, objN, i1VarY)) {
                        return i1VarY;
                    }
                } else {
                    i0(q0Var);
                }
            } else {
                Throwable thF = null;
                if (objN instanceof y0) {
                    n1 n1VarD = ((y0) objN).d();
                    if (n1VarD == null) {
                        if (objN != null) {
                            j0((i1) objN);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                        }
                    } else {
                        p0 p0Var = o1.a;
                        if (z && (objN instanceof b)) {
                            synchronized (objN) {
                                thF = ((b) objN).f();
                                if (thF == null || ((lVar instanceof o) && !((b) objN).h())) {
                                    if (m(objN, n1VarD, i1VarY)) {
                                        if (thF == null) {
                                            return i1VarY;
                                        }
                                        p0Var = i1VarY;
                                    }
                                }
                                td.t tVar = td.t.a;
                            }
                        }
                        if (thF != null) {
                            if (z2) {
                                lVar.invoke(thF);
                            }
                            return p0Var;
                        }
                        if (m(objN, n1VarD, i1VarY)) {
                            return i1VarY;
                        }
                    }
                } else {
                    if (z2) {
                        if (objN instanceof r) {
                            rVar = (r) objN;
                        } else {
                            rVar = null;
                        }
                        if (rVar != null) {
                            thF = rVar.a;
                        }
                        lVar.invoke(thF);
                    }
                    return o1.a;
                }
            }
        }
    }

    public final boolean T() {
        return !(N() instanceof y0);
    }

    @Override // ne.q1
    public CancellationException V() {
        Throwable thF;
        Object objN = N();
        CancellationException cancellationException = null;
        if (objN instanceof b) {
            thF = ((b) objN).f();
        } else if (objN instanceof r) {
            thF = ((r) objN).a;
        } else if (!(objN instanceof y0)) {
            thF = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + objN).toString());
        }
        if (thF instanceof CancellationException) {
            cancellationException = (CancellationException) thF;
        }
        if (cancellationException == null) {
            return new e1("Parent job is " + n0(objN), thF, this);
        }
        return cancellationException;
    }

    public final Object X(Object obj) {
        Object objT0;
        do {
            objT0 = t0(N(), obj);
            if (objT0 == k1.a()) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, H(obj));
            }
        } while (objT0 == k1.b());
        return objT0;
    }

    public <E extends wd.g.b> E a(wd.g.c<E> cVar) {
        return (E) d1.a.c(this, cVar);
    }

    @Override // ne.d1
    public boolean b() {
        Object objN = N();
        if ((objN instanceof y0) && ((y0) objN).b()) {
            return true;
        }
        return false;
    }

    public String b0() {
        return g0.a(this);
    }

    public <R> R c(R r, ee.p<? super R, ? super wd.g.b, ? extends R> pVar) {
        return (R) d1.a.b(this, r, pVar);
    }

    public final void k0(i1 i1Var) {
        Object objN;
        do {
            objN = N();
            if (objN instanceof i1) {
                if (objN != i1Var) {
                    return;
                }
            } else {
                if ((objN instanceof y0) && ((y0) objN).d() != null) {
                    i1Var.o();
                    return;
                }
                return;
            }
        } while (!androidx.concurrent.futures.b.a(a, this, objN, k1.c()));
    }

    public wd.g n(wd.g.c<?> cVar) {
        return d1.a.e(this, cVar);
    }

    public final boolean s(Object obj) throws Throwable {
        Object objA = k1.a();
        if (K() && (objA = u(obj)) == k1.b) {
            return true;
        }
        if (objA == k1.a()) {
            objA = W(obj);
        }
        if (objA == k1.a() || objA == k1.b) {
            return true;
        }
        if (objA == k1.f()) {
            return false;
        }
        p(objA);
        return true;
    }

    @Override // ne.d1
    public final boolean start() {
        int iM0;
        do {
            iM0 = m0(N());
            if (iM0 == 0) {
                return false;
            }
        } while (iM0 != 1);
        return true;
    }

    public void t(Throwable th) throws Throwable {
        s(th);
    }

    public wd.g w(wd.g gVar) {
        return d1.a.f(this, gVar);
    }

    @Override // ne.p
    public final void x(q1 q1Var) throws Throwable {
        s(q1Var);
    }
}
