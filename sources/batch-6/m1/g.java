package m1;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g<Transcode> {
    private final List<q1.p.a<?>> a = new ArrayList();
    private final List<k1.f> b = new ArrayList();
    private com.bumptech.glide.e c;
    private Object d;
    private int e;
    private int f;
    private Class<?> g;
    private h.e h;
    private k1.h i;
    private Map<Class<?>, k1.l<?>> j;
    private Class<Transcode> k;
    private boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f14m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k1.f f15n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.bumptech.glide.h f16o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j f17p;
    private boolean q;
    private boolean r;

    void a() {
        this.c = null;
        this.d = null;
        this.f15n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.f16o = null;
        this.j = null;
        this.f17p = null;
        this.a.clear();
        this.l = false;
        this.b.clear();
        this.f14m = false;
    }

    n1.b b() {
        return this.c.b();
    }

    List<k1.f> c() {
        if (!this.f14m) {
            this.f14m = true;
            this.b.clear();
            List<q1.p.a<?>> listG = g();
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                q1.p.a<?> aVar = listG.get(i);
                if (!this.b.contains(aVar.a)) {
                    this.b.add(aVar.a);
                }
                for (int i2 = 0; i2 < aVar.b.size(); i2++) {
                    if (!this.b.contains(aVar.b.get(i2))) {
                        this.b.add((k1.f) aVar.b.get(i2));
                    }
                }
            }
        }
        return this.b;
    }

    o1.a d() {
        return this.h.a();
    }

    j e() {
        return this.f17p;
    }

    int f() {
        return this.f;
    }

    List<q1.p.a<?>> g() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List listI = this.c.i().i(this.d);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                q1.p.a<?> aVarB = ((q1.p) listI.get(i)).b(this.d, this.e, this.f, this.i);
                if (aVarB != null) {
                    this.a.add(aVarB);
                }
            }
        }
        return this.a;
    }

    <Data> t<Data, ?, Transcode> h(Class<Data> cls) {
        return this.c.i().h(cls, this.g, this.k);
    }

    Class<?> i() {
        return this.d.getClass();
    }

    List<q1.p<File, ?>> j(File file) {
        return this.c.i().i(file);
    }

    k1.h k() {
        return this.i;
    }

    com.bumptech.glide.h l() {
        return this.f16o;
    }

    List<Class<?>> m() {
        return this.c.i().j(this.d.getClass(), this.g, this.k);
    }

    <Z> k1.k<Z> n(v<Z> vVar) {
        return this.c.i().k(vVar);
    }

    <T> com.bumptech.glide.load.data.e<T> o(T t) {
        return this.c.i().l(t);
    }

    k1.f p() {
        return this.f15n;
    }

    <X> k1.d<X> q(X x) {
        return this.c.i().m(x);
    }

    Class<?> r() {
        return this.k;
    }

    <Z> k1.l<Z> s(Class<Z> cls) {
        k1.l<Z> lVar = (k1.l) this.j.get(cls);
        if (lVar == null) {
            for (Map.Entry<Class<?>, k1.l<?>> entry : this.j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    lVar = (k1.l) entry.getValue();
                    break;
                }
            }
        }
        if (lVar != null) {
            return lVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return s1.p.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int t() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void v(com.bumptech.glide.e eVar, Object obj, k1.f fVar, int i, int i2, j jVar, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, k1.h hVar2, Map<Class<?>, k1.l<?>> map, boolean z, boolean z2, h.e eVar2) {
        this.c = eVar;
        this.d = obj;
        this.f15n = fVar;
        this.e = i;
        this.f = i2;
        this.f17p = jVar;
        this.g = cls;
        this.h = eVar2;
        this.k = cls2;
        this.f16o = hVar;
        this.i = hVar2;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    boolean w(v<?> vVar) {
        return this.c.i().n(vVar);
    }

    boolean x() {
        return this.r;
    }

    g() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean u(Class<?> cls) {
        if (h(cls) != null) {
            return true;
        }
        return false;
    }

    boolean y(k1.f fVar) {
        List<q1.p.a<?>> listG = g();
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            if (listG.get(i).a.equals(fVar)) {
                return true;
            }
        }
        return false;
    }
}
