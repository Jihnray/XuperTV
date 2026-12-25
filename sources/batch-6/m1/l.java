package m1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class l<R> implements h.b<R>, g2.a.f {
    private static final c z = new c();
    final e a;
    private final g2.c b;
    private final p.a c;
    private final w.d<l<?>> d;
    private final c e;
    private final m f;
    private final p1.a g;
    private final p1.a h;
    private final p1.a i;
    private final p1.a j;
    private final AtomicInteger k;
    private k1.f l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f23m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f25o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f26p;
    private v<?> q;
    k1.a r;
    private boolean s;
    q t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f27u;
    p<?> v;
    private h<R> w;
    private volatile boolean x;
    private boolean y;

    private class a implements Runnable {
        private final b2.j a;

        a(b2.j jVar) {
            this.a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.f()) {
                synchronized (l.this) {
                    if (l.this.a.f(this.a)) {
                        l.this.e(this.a);
                    }
                    l.this.i();
                }
            }
        }
    }

    private class b implements Runnable {
        private final b2.j a;

        b(b2.j jVar) {
            this.a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.f()) {
                synchronized (l.this) {
                    if (l.this.a.f(this.a)) {
                        l.this.v.a();
                        l.this.f(this.a);
                        l.this.r(this.a);
                    }
                    l.this.i();
                }
            }
        }
    }

    static class c {
        c() {
        }

        public <R> p<R> a(v<R> vVar, boolean z, k1.f fVar, p.a aVar) {
            return new p<>(vVar, z, true, fVar, aVar);
        }
    }

    static final class d {
        final b2.j a;
        final Executor b;

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        d(b2.j jVar, Executor executor) {
            this.a = jVar;
            this.b = executor;
        }
    }

    static final class e implements Iterable<d> {
        private final List<d> a;

        e() {
            this(new ArrayList(2));
        }

        e(List<d> list) {
            this.a = list;
        }

        private static d i(b2.j jVar) {
            return new d(jVar, f2.e.a());
        }

        void clear() {
            this.a.clear();
        }

        void e(b2.j jVar, Executor executor) {
            this.a.add(new d(jVar, executor));
        }

        boolean f(b2.j jVar) {
            return this.a.contains(i(jVar));
        }

        e h() {
            return new e(new ArrayList(this.a));
        }

        boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.a.iterator();
        }

        void k(b2.j jVar) {
            this.a.remove(i(jVar));
        }

        int size() {
            return this.a.size();
        }
    }

    l(p1.a aVar, p1.a aVar2, p1.a aVar3, p1.a aVar4, m mVar, p.a aVar5, w.d<l<?>> dVar) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, dVar, z);
    }

    private synchronized void q() {
        if (this.l == null) {
            throw new IllegalArgumentException();
        }
        this.a.clear();
        this.l = null;
        this.v = null;
        this.q = null;
        this.f27u = false;
        this.x = false;
        this.s = false;
        this.y = false;
        this.w.z(false);
        this.w = null;
        this.t = null;
        this.r = null;
        this.d.a(this);
    }

    @Override // m1.h.b
    public void b(q qVar) {
        synchronized (this) {
            this.t = qVar;
        }
        n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m1.h.b
    public void c(v<R> vVar, k1.a aVar, boolean z2) {
        synchronized (this) {
            this.q = vVar;
            this.r = aVar;
            this.y = z2;
        }
        o();
    }

    synchronized void d(b2.j jVar, Executor executor) {
        this.b.c();
        this.a.e(jVar, executor);
        boolean z2 = true;
        if (this.s) {
            k(1);
            executor.execute(new b(jVar));
        } else if (this.f27u) {
            k(1);
            executor.execute(new a(jVar));
        } else {
            if (this.x) {
                z2 = false;
            }
            f2.k.a(z2, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    void i() {
        p<?> pVar;
        synchronized (this) {
            this.b.c();
            f2.k.a(m(), "Not yet complete!");
            int iDecrementAndGet = this.k.decrementAndGet();
            f2.k.a(iDecrementAndGet >= 0, "Can't decrement below 0");
            if (iDecrementAndGet == 0) {
                pVar = this.v;
                q();
            } else {
                pVar = null;
            }
        }
        if (pVar != null) {
            pVar.f();
        }
    }

    synchronized void k(int i) {
        p<?> pVar;
        f2.k.a(m(), "Not yet complete!");
        if (this.k.getAndAdd(i) == 0 && (pVar = this.v) != null) {
            pVar.a();
        }
    }

    synchronized l<R> l(k1.f fVar, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.l = fVar;
        this.f23m = z2;
        this.f24n = z3;
        this.f25o = z4;
        this.f26p = z5;
        return this;
    }

    void n() {
        synchronized (this) {
            this.b.c();
            if (this.x) {
                q();
                return;
            }
            if (this.a.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
            if (this.f27u) {
                throw new IllegalStateException("Already failed once");
            }
            this.f27u = true;
            k1.f fVar = this.l;
            e eVarH = this.a.h();
            k(eVarH.size() + 1);
            this.f.a(this, fVar, null);
            for (d dVar : eVarH) {
                dVar.b.execute(new a(dVar.a));
            }
            i();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class tmw3g7.w888ba$znv64g
    	at tmw3g7.w888ba.v3uzmn(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:17)
    	at k46qp3.vk34n7.mye8t4(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:3)
    	at jp2pm4.mye8t4.ur5k65(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:1)
    	at bnppd2.aq9rv5.apply(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:32)
     */
    void o() {
        synchronized (this) {
            this.b.c();
            if (this.x) {
                this.q.b();
                q();
                return;
            }
            if (this.a.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            }
            if (this.s) {
                throw new IllegalStateException("Already have resource");
            }
            this.v = this.e.a(this.q, this.f23m, this.l, this.c);
            this.s = true;
            e eVarH = this.a.h();
            k(eVarH.size() + 1);
            this.f.a(this, this.l, this.v);
            for (d dVar : eVarH) {
                dVar.b.execute(new b(dVar.a));
            }
            i();
        }
    }

    synchronized void r(b2.j jVar) {
        this.b.c();
        this.a.k(jVar);
        if (this.a.isEmpty()) {
            h();
            if ((this.s || this.f27u) && this.k.get() == 0) {
                q();
            }
        }
    }

    public synchronized void s(h<R> hVar) {
        this.w = hVar;
        (hVar.G() ? this.g : j()).execute(hVar);
    }

    l(p1.a aVar, p1.a aVar2, p1.a aVar3, p1.a aVar4, m mVar, p.a aVar5, w.d<l<?>> dVar, c cVar) {
        this.a = new e();
        this.b = g2.c.a();
        this.k = new AtomicInteger();
        this.g = aVar;
        this.h = aVar2;
        this.i = aVar3;
        this.j = aVar4;
        this.f = mVar;
        this.c = aVar5;
        this.d = dVar;
        this.e = cVar;
    }

    private p1.a j() {
        if (this.f24n) {
            return this.i;
        }
        return this.f25o ? this.j : this.h;
    }

    private boolean m() {
        return this.f27u || this.s || this.x;
    }

    void e(b2.j jVar) {
        try {
            jVar.b(this.t);
        } catch (Throwable th) {
            throw new m1.b(th);
        }
    }

    void f(b2.j jVar) {
        try {
            jVar.c(this.v, this.r, this.y);
        } catch (Throwable th) {
            throw new m1.b(th);
        }
    }

    public g2.c g() {
        return this.b;
    }

    boolean p() {
        return this.f26p;
    }

    @Override // m1.h.b
    public void a(h<?> hVar) {
        j().execute(hVar);
    }

    void h() {
        if (m()) {
            return;
        }
        this.x = true;
        this.w.a();
        this.f.b(this, this.l);
    }
}
