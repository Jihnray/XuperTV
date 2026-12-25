package z4;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d<T> {
    private final String a;
    private final Set<Class<? super T>> b;
    private final Set<r> c;
    private final int d;
    private final int e;
    private final h<T> f;
    private final Set<Class<?>> g;

    public static class b<T> {
        private String a;
        private final Set<Class<? super T>> b;
        private final Set<r> c;
        private int d;
        private int e;
        private h<T> f;
        private Set<Class<?>> g;

        /* JADX INFO: Access modifiers changed from: private */
        public b<T> g() {
            this.e = 1;
            return this;
        }

        public b<T> c() {
            return h(1);
        }

        public b<T> e() {
            return h(2);
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            e0.c(cls, "Null interface");
            hashSet.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                e0.c(cls2, "Null interface");
            }
            Collections.addAll(this.b, clsArr);
        }

        private b<T> h(int i) {
            e0.d(this.d == 0, "Instantiation type has already been set.");
            this.d = i;
            return this;
        }

        private void i(Class<?> cls) {
            e0.a(!this.b.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(r rVar) {
            e0.c(rVar, "Null dependency");
            i(rVar.c());
            this.c.add(rVar);
            return this;
        }

        public d<T> d() {
            e0.d(this.f != null, "Missing required property: factory.");
            return new d<>(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }

        public b<T> f(h<T> hVar) {
            this.f = (h) e0.c(hVar, "Null factory");
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object o(Object obj, e eVar) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object p(Object obj, e eVar) {
        return obj;
    }

    private d(String str, Set<Class<? super T>> set, Set<r> set2, int i, int i2, h<T> hVar, Set<Class<?>> set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = hVar;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static <T> b<T> c(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> d(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public Set<r> e() {
        return this.c;
    }

    public h<T> f() {
        return this.f;
    }

    public String g() {
        return this.a;
    }

    public Set<Class<? super T>> h() {
        return this.b;
    }

    public Set<Class<?>> i() {
        return this.g;
    }

    public boolean l() {
        return this.d == 1;
    }

    public boolean m() {
        return this.d == 2;
    }

    public boolean n() {
        return this.e == 0;
    }

    public d<T> r(h<T> hVar) {
        return new d<>(this.a, this.b, this.c, this.d, this.e, hVar, this.g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }

    public static <T> d<T> j(final T t, Class<T> cls) {
        return k(cls).f(new h() { // from class: z4.b
            public final Object a(e eVar) {
                return d.o(t, eVar);
            }
        }).d();
    }

    public static <T> b<T> k(Class<T> cls) {
        return c(cls).g();
    }

    @SafeVarargs
    public static <T> d<T> q(final T t, Class<T> cls, Class<? super T>... clsArr) {
        return d(cls, clsArr).f(new h() { // from class: z4.c
            public final Object a(e eVar) {
                return d.p(t, eVar);
            }
        }).d();
    }
}
