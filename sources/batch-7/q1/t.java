package q1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class t {
    private static final c e = new c();
    private static final p<Object, Object> f = new a();
    private final List<b<?, ?>> a;
    private final c b;
    private final Set<b<?, ?>> c;
    private final w.d<List<Throwable>> d;

    private static class a implements p<Object, Object> {
        a() {
        }

        public boolean a(Object obj) {
            return false;
        }

        public p.a<Object> b(Object obj, int i, int i2, k1.h hVar) {
            return null;
        }
    }

    private static class b<Model, Data> {
        private final Class<Model> a;
        final Class<Data> b;
        final q<? extends Model, ? extends Data> c;

        public boolean a(Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }

        public b(Class<Model> cls, Class<Data> cls2, q<? extends Model, ? extends Data> qVar) {
            this.a = cls;
            this.b = cls2;
            this.c = qVar;
        }

        public boolean b(Class<?> cls, Class<?> cls2) {
            if (a(cls) && this.b.isAssignableFrom(cls2)) {
                return true;
            }
            return false;
        }
    }

    static class c {
        c() {
        }

        public <Model, Data> s<Model, Data> a(List<p<Model, Data>> list, w.d<List<Throwable>> dVar) {
            return new s<>(list, dVar);
        }
    }

    public t(w.d<List<Throwable>> dVar) {
        this(dVar, e);
    }

    synchronized <Model, Data> void b(Class<Model> cls, Class<Data> cls2, q<? extends Model, ? extends Data> qVar) {
        a(cls, cls2, qVar, true);
    }

    synchronized <Model> List<p<Model, ?>> c(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.a) {
                if (!this.c.contains(bVar) && bVar.a(cls)) {
                    this.c.add(bVar);
                    arrayList.add(e(bVar));
                    this.c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
        return arrayList;
    }

    public synchronized <Model, Data> p<Model, Data> d(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.a) {
                if (this.c.contains(bVar)) {
                    z = true;
                } else if (bVar.b(cls, cls2)) {
                    this.c.add(bVar);
                    arrayList.add(e(bVar));
                    this.c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.b.a(arrayList, this.d);
            }
            if (arrayList.size() == 1) {
                return (p) arrayList.get(0);
            }
            if (!z) {
                throw new com.bumptech.glide.i.c(cls, cls2);
            }
            return f();
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
    }

    synchronized List<Class<?>> g(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.a) {
            if (!arrayList.contains(bVar.b) && bVar.a(cls)) {
                arrayList.add(bVar.b);
            }
        }
        return arrayList;
    }

    synchronized <Model, Data> List<q<? extends Model, ? extends Data>> i(Class<Model> cls, Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.b(cls, cls2)) {
                it.remove();
                arrayList.add(h(next));
            }
        }
        return arrayList;
    }

    synchronized <Model, Data> List<q<? extends Model, ? extends Data>> j(Class<Model> cls, Class<Data> cls2, q<? extends Model, ? extends Data> qVar) {
        List<q<? extends Model, ? extends Data>> listI;
        listI = i(cls, cls2);
        b(cls, cls2, qVar);
        return listI;
    }

    t(w.d<List<Throwable>> dVar, c cVar) {
        this.a = new ArrayList();
        this.c = new HashSet();
        this.d = dVar;
        this.b = cVar;
    }

    private <Model, Data> void a(Class<Model> cls, Class<Data> cls2, q<? extends Model, ? extends Data> qVar, boolean z) {
        b<?, ?> bVar = new b<>(cls, cls2, qVar);
        List<b<?, ?>> list = this.a;
        list.add(z ? list.size() : 0, bVar);
    }

    private <Model, Data> p<Model, Data> e(b<?, ?> bVar) {
        return (p) f2.k.d(bVar.c.c(this));
    }

    private static <Model, Data> p<Model, Data> f() {
        return (p<Model, Data>) f;
    }

    private <Model, Data> q<Model, Data> h(b<?, ?> bVar) {
        return (q<Model, Data>) bVar.c;
    }
}
