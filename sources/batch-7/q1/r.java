package q1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class r {
    private final t a;
    private final a b;

    private static class a {
        private final Map<Class<?>, C0004a<?>> a = new HashMap();

        /* JADX INFO: renamed from: q1.r$a$a, reason: collision with other inner class name */
        private static class C0004a<Model> {
            final List<p<Model, ?>> a;

            public C0004a(List<p<Model, ?>> list) {
                this.a = list;
            }
        }

        public void a() {
            this.a.clear();
        }

        public <Model> List<p<Model, ?>> b(Class<Model> cls) {
            C0004a<?> c0004a = this.a.get(cls);
            if (c0004a == null) {
                return null;
            }
            return (List<p<Model, ?>>) c0004a.a;
        }

        public <Model> void c(Class<Model> cls, List<p<Model, ?>> list) {
            if (this.a.put(cls, new C0004a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }

        a() {
        }
    }

    public r(w.d<List<Throwable>> dVar) {
        this(new t(dVar));
    }

    private synchronized <A> List<p<A, ?>> e(Class<A> cls) {
        List<p<A, ?>> listB;
        listB = this.b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.a.c(cls));
            this.b.c(cls, listB);
        }
        return listB;
    }

    public synchronized <Model, Data> void a(Class<Model> cls, Class<Data> cls2, q<? extends Model, ? extends Data> qVar) {
        this.a.b(cls, cls2, qVar);
        this.b.a();
    }

    public synchronized List<Class<?>> c(Class<?> cls) {
        return this.a.g(cls);
    }

    public synchronized <Model, Data> void f(Class<Model> cls, Class<Data> cls2, q<? extends Model, ? extends Data> qVar) {
        g(this.a.j(cls, cls2, qVar));
        this.b.a();
    }

    private r(t tVar) {
        this.b = new a();
        this.a = tVar;
    }

    private static <A> Class<A> b(A a2) {
        return (Class<A>) a2.getClass();
    }

    private <Model, Data> void g(List<q<? extends Model, ? extends Data>> list) {
        Iterator<q<? extends Model, ? extends Data>> it = list.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    public <A> List<p<A, ?>> d(A a2) {
        List<p<A, ?>> listE = e(b(a2));
        if (!listE.isEmpty()) {
            int size = listE.size();
            List<p<A, ?>> listEmptyList = Collections.emptyList();
            boolean z = true;
            for (int i = 0; i < size; i++) {
                p<A, ?> pVar = listE.get(i);
                if (pVar.a(a2)) {
                    if (z) {
                        listEmptyList = new ArrayList<>(size - i);
                        z = false;
                    }
                    listEmptyList.add(pVar);
                }
            }
            if (!listEmptyList.isEmpty()) {
                return listEmptyList;
            }
            throw new com.bumptech.glide.i.c(a2, listE);
        }
        throw new com.bumptech.glide.i.c(a2);
    }
}
