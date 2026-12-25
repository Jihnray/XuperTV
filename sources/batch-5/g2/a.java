package g2;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static final g<Object> a = new C0004a();

    /* JADX INFO: renamed from: g2.a$a, reason: collision with other inner class name */
    class C0004a implements g<Object> {
        C0004a() {
        }

        @Override // g2.a.g
        public void a(Object obj) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> implements d<List<T>> {
        b() {
        }

        @Override // g2.a.d
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public List<T> a() {
            return new ArrayList();
        }
    }

    public interface d<T> {
        T a();
    }

    private static final class e<T> implements w.d<T> {
        private final d<T> a;
        private final g<T> b;
        private final w.d<T> c;

        @Override // w.d
        public boolean a(T t) {
            if (t instanceof f) {
                ((f) t).g().b(true);
            }
            this.b.a(t);
            return this.c.a(t);
        }

        @Override // w.d
        public T b() {
            T tB = this.c.b();
            if (tB == null) {
                tB = this.a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + tB.getClass());
                }
            }
            if (tB instanceof f) {
                ((f) tB).g().b(false);
            }
            return tB;
        }

        e(w.d<T> dVar, d<T> dVar2, g<T> gVar) {
            this.c = dVar;
            this.a = dVar2;
            this.b = gVar;
        }
    }

    public interface f {
        g2.c g();
    }

    public interface g<T> {
        void a(T t);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> implements g<List<T>> {
        c() {
        }

        @Override // g2.a.g
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(List<T> list) {
            list.clear();
        }
    }

    private static <T> w.d<T> b(w.d<T> dVar, d<T> dVar2, g<T> gVar) {
        return new e(dVar, dVar2, gVar);
    }

    private static <T> g<T> c() {
        return (g<T>) a;
    }

    public static <T extends f> w.d<T> d(int i8, d<T> dVar) {
        return a(new w.f(i8), dVar);
    }

    public static <T> w.d<List<T>> e() {
        return f(20);
    }

    public static <T> w.d<List<T>> f(int i8) {
        return b(new w.f(i8), new b(), new c());
    }

    private static <T extends f> w.d<T> a(w.d<T> dVar, d<T> dVar2) {
        return b(dVar, dVar2, c());
    }
}
