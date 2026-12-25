package m1;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k implements m, o1.i.a, p.a {
    private static final boolean i = Log.isLoggable("Engine", 2);
    private final s a;
    private final o b;
    private final o1.i c;
    private final b d;
    private final y e;
    private final c f;
    private final a g;
    private final m1.a h;

    static class b {
        final p1.a a;
        final p1.a b;
        final p1.a c;
        final p1.a d;
        final m e;
        final p.a f;
        final w.d<l<?>> g = g2.a.d(150, new a());

        class a implements g2.a.d<l<?>> {
            a() {
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public l<?> a() {
                b bVar = b.this;
                return new l<>(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        <R> l<R> a(k1.f fVar, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((l) f2.k.d((l) this.g.b())).l(fVar, z, z2, z3, z4);
        }

        b(p1.a aVar, p1.a aVar2, p1.a aVar3, p1.a aVar4, m mVar, p.a aVar5) {
            this.a = aVar;
            this.b = aVar2;
            this.c = aVar3;
            this.d = aVar4;
            this.e = mVar;
            this.f = aVar5;
        }
    }

    private static class c implements h.e {
        private final o1.a.InterfaceC0007a a;
        private volatile o1.a b;

        @Override // m1.h.e
        public o1.a a() {
            if (this.b == null) {
                synchronized (this) {
                    if (this.b == null) {
                        this.b = this.a.a();
                    }
                    if (this.b == null) {
                        this.b = new o1.b();
                    }
                }
            }
            return this.b;
        }

        c(o1.a.InterfaceC0007a interfaceC0007a) {
            this.a = interfaceC0007a;
        }
    }

    public class d {
        private final l<?> a;
        private final b2.j b;

        d(b2.j jVar, l<?> lVar) {
            this.b = jVar;
            this.a = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.a.r(this.b);
            }
        }
    }

    public k(o1.i iVar, o1.a.InterfaceC0007a interfaceC0007a, p1.a aVar, p1.a aVar2, p1.a aVar3, p1.a aVar4, boolean z) {
        this(iVar, interfaceC0007a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z);
    }

    private p<?> j(n nVar, boolean z, long j) {
        if (!z) {
            return null;
        }
        p<?> pVarH = h(nVar);
        if (pVarH != null) {
            if (i) {
                k("Loaded resource from active resources", j, nVar);
            }
            return pVarH;
        }
        p<?> pVarI = i(nVar);
        if (pVarI == null) {
            return null;
        }
        if (i) {
            k("Loaded resource from cache", j, nVar);
        }
        return pVarI;
    }

    private <R> d m(com.bumptech.glide.e eVar, Object obj, k1.f fVar, int i2, int i3, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, k1.l<?>> map, boolean z, boolean z2, k1.h hVar2, boolean z3, boolean z4, boolean z5, boolean z6, b2.j jVar2, Executor executor, n nVar, long j) {
        l<?> lVarA = this.a.a(nVar, z6);
        if (lVarA != null) {
            lVarA.d(jVar2, executor);
            if (i) {
                k("Added to existing load", j, nVar);
            }
            return new d(jVar2, lVarA);
        }
        l<R> lVarA2 = this.d.a(nVar, z3, z4, z5, z6);
        h<R> hVarA = this.g.a(eVar, obj, nVar, fVar, i2, i3, cls, cls2, hVar, jVar, map, z, z2, z6, hVar2, lVarA2);
        this.a.c(nVar, lVarA2);
        lVarA2.d(jVar2, executor);
        lVarA2.s(hVarA);
        if (i) {
            k("Started new load", j, nVar);
        }
        return new d(jVar2, lVarA2);
    }

    @Override // m1.m
    public synchronized void a(l<?> lVar, k1.f fVar, p<?> pVar) {
        if (pVar != null && pVar.e()) {
            this.h.a(fVar, pVar);
        }
        this.a.d(fVar, lVar);
    }

    @Override // m1.m
    public synchronized void b(l<?> lVar, k1.f fVar) {
        this.a.d(fVar, lVar);
    }

    public <R> d g(com.bumptech.glide.e eVar, Object obj, k1.f fVar, int i2, int i3, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, k1.l<?>> map, boolean z, boolean z2, k1.h hVar2, boolean z3, boolean z4, boolean z5, boolean z6, b2.j jVar2, Executor executor) {
        long jB = i ? f2.g.b() : 0L;
        n nVarA = this.b.a(obj, fVar, i2, i3, map, cls, cls2, hVar2);
        synchronized (this) {
            p<?> pVarJ = j(nVarA, z3, jB);
            if (pVarJ == null) {
                return m(eVar, obj, fVar, i2, i3, cls, cls2, hVar, jVar, map, z, z2, hVar2, z3, z4, z5, z6, jVar2, executor, nVarA, jB);
            }
            jVar2.c(pVarJ, k1.a.e, false);
            return null;
        }
    }

    static class a {
        final h.e a;
        final w.d<h<?>> b = g2.a.d(150, new C0004a());
        private int c;

        /* JADX INFO: renamed from: m1.k$a$a, reason: collision with other inner class name */
        class C0004a implements g2.a.d<h<?>> {
            C0004a() {
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public h<?> a() {
                a aVar = a.this;
                return new h<>(aVar.a, aVar.b);
            }
        }

        <R> h<R> a(com.bumptech.glide.e eVar, Object obj, n nVar, k1.f fVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, k1.l<?>> map, boolean z, boolean z2, boolean z3, k1.h hVar2, h.b<R> bVar) {
            h hVar3 = (h) f2.k.d((h) this.b.b());
            int i3 = this.c;
            this.c = i3 + 1;
            return hVar3.q(eVar, obj, nVar, fVar, i, i2, cls, cls2, hVar, jVar, map, z, z2, z3, hVar2, bVar, i3);
        }

        a(h.e eVar) {
            this.a = eVar;
        }
    }

    k(o1.i iVar, o1.a.InterfaceC0007a interfaceC0007a, p1.a aVar, p1.a aVar2, p1.a aVar3, p1.a aVar4, s sVar, o oVar, m1.a aVar5, b bVar, a aVar6, y yVar, boolean z) {
        this.c = iVar;
        c cVar = new c(interfaceC0007a);
        this.f = cVar;
        m1.a aVar7 = aVar5 == null ? new m1.a(z) : aVar5;
        this.h = aVar7;
        aVar7.f(this);
        this.b = oVar == null ? new o() : oVar;
        this.a = sVar == null ? new s() : sVar;
        this.d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.g = aVar6 == null ? new a(cVar) : aVar6;
        this.e = yVar == null ? new y() : yVar;
        iVar.c(this);
    }

    private p<?> f(k1.f fVar) {
        v<?> vVarE = this.c.e(fVar);
        if (vVarE == null) {
            return null;
        }
        return vVarE instanceof p ? (p) vVarE : new p<>(vVarE, true, true, fVar, this);
    }

    private p<?> h(k1.f fVar) {
        p<?> pVarE = this.h.e(fVar);
        if (pVarE != null) {
            pVarE.a();
        }
        return pVarE;
    }

    private static void k(String str, long j, k1.f fVar) {
        Log.v("Engine", str + " in " + f2.g.a(j) + "ms, key: " + fVar);
    }

    @Override // m1.p.a
    public void c(k1.f fVar, p<?> pVar) {
        this.h.d(fVar);
        if (pVar.e()) {
            this.c.d(fVar, pVar);
        } else {
            this.e.a(pVar, false);
        }
    }

    @Override // o1.i.a
    public void d(v<?> vVar) {
        this.e.a(vVar, true);
    }

    public void e() {
        this.f.a().clear();
    }

    public void l(v<?> vVar) {
        if (!(vVar instanceof p)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((p) vVar).f();
    }

    private p<?> i(k1.f fVar) {
        p<?> pVarF = f(fVar);
        if (pVarF != null) {
            pVarF.a();
            this.h.a(fVar, pVarF);
        }
        return pVarF;
    }
}
