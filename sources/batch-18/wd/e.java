package wd;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface e extends g.b {
    public static final b c0 = b.a;

    public static final class a {
        public static <E extends g.b> E a(e eVar, g.c<E> cVar) {
            k.f(cVar, "key");
            if (!(cVar instanceof wd.b)) {
                if (e.c0 != cVar) {
                    return null;
                }
                k.d(eVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return eVar;
            }
            wd.b bVar = (wd.b) cVar;
            if (!bVar.a(eVar.getKey())) {
                return null;
            }
            E e = (E) bVar.b(eVar);
            if (e instanceof g.b) {
                return e;
            }
            return null;
        }

        public static g b(e eVar, g.c<?> cVar) {
            k.f(cVar, "key");
            if (!(cVar instanceof wd.b)) {
                return e.c0 == cVar ? h.a : eVar;
            }
            wd.b bVar = (wd.b) cVar;
            return (!bVar.a(eVar.getKey()) || bVar.b(eVar) == null) ? eVar : h.a;
        }
    }

    public static final class b implements g.c<e> {
        static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    void d(d<?> dVar);

    <T> d<T> q(d<? super T> dVar);
}
