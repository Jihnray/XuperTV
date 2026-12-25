package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ne.g0;
import ne.m0;
import ne.r0;
import ne.t1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d<T> extends m0<T> implements yd.d, wd.d<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f213h = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_reusableCancellableContinuation");
    private volatile /* synthetic */ Object _reusableCancellableContinuation;
    public final ne.y d;
    public final wd.d<T> e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f214g;

    /* JADX WARN: Multi-variable type inference failed */
    public d(ne.y yVar, wd.d<? super T> dVar) {
        super(-1);
        this.d = yVar;
        this.e = dVar;
        this.f = e.a;
        this.f214g = a0.b(getContext());
        this._reusableCancellableContinuation = null;
    }

    @Override // ne.m0
    public wd.d<T> b() {
        return this;
    }

    public wd.g getContext() {
        return this.e.getContext();
    }

    private final ne.k<?> k() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof ne.k) {
            return (ne.k) obj;
        }
        return null;
    }

    @Override // ne.m0
    public void a(Object obj, Throwable th) {
        if (obj instanceof ne.s) {
            ((ne.s) obj).b.invoke(th);
        }
    }

    public yd.d e() {
        wd.d<T> dVar = this.e;
        if (dVar instanceof yd.d) {
            return (yd.d) dVar;
        }
        return null;
    }

    public void f(Object obj) {
        wd.g context = this.e.getContext();
        Object objD = ne.v.d(obj, null, 1, null);
        if (this.d.i0(context)) {
            this.f = objD;
            this.c = 0;
            this.d.h0(context, this);
            return;
        }
        r0 r0VarA = t1.a.a();
        if (r0VarA.q0()) {
            this.f = objD;
            this.c = 0;
            r0VarA.m0(this);
            return;
        }
        r0VarA.o0(true);
        try {
            wd.g context2 = getContext();
            Object objC = a0.c(context2, this.f214g);
            try {
                this.e.f(obj);
                td.t tVar = td.t.a;
                a0.a(context2, objC);
                while (r0VarA.s0()) {
                }
            } catch (Throwable th) {
                a0.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                g(th2, null);
            } finally {
                r0VarA.k0(true);
            }
        }
    }

    @Override // ne.m0
    public Object h() {
        Object obj = this.f;
        this.f = e.a;
        return obj;
    }

    public final void j() {
        while (this._reusableCancellableContinuation == e.b) {
        }
    }

    public final boolean l() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean m(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            w wVar = e.b;
            if (kotlin.jvm.internal.k.a(obj, wVar)) {
                if (androidx.concurrent.futures.b.a(f213h, this, wVar, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.b.a(f213h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final Throwable o(ne.j<?> jVar) {
        w wVar;
        do {
            Object obj = this._reusableCancellableContinuation;
            wVar = e.b;
            if (obj != wVar) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f213h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f213h, this, wVar, jVar));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.d + ", " + g0.c(this.e) + ']';
    }

    public final void n() {
        j();
        ne.k<?> kVarK = k();
        if (kVarK != null) {
            kVarK.p();
        }
    }
}
