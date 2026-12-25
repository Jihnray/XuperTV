package wd;

import ee.p;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface g {

    public static final class a {

        /* JADX INFO: renamed from: wd.g$a$a, reason: collision with other inner class name */
        static final class C0034a extends l implements p<g, b, g> {
            public static final C0034a e = new C0034a();

            C0034a() {
                super(2);
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final g invoke(g gVar, b bVar) {
                wd.c cVar;
                k.f(gVar, "acc");
                k.f(bVar, "element");
                g gVarN = gVar.n(bVar.getKey());
                h hVar = h.a;
                if (gVarN == hVar) {
                    return bVar;
                }
                e.b bVar2 = e.c0;
                e eVar = (e) gVarN.a(bVar2);
                if (eVar == null) {
                    cVar = new wd.c(gVarN, bVar);
                } else {
                    g gVarN2 = gVarN.n(bVar2);
                    if (gVarN2 == hVar) {
                        return new wd.c(bVar, eVar);
                    }
                    cVar = new wd.c(new wd.c(gVarN2, bVar), eVar);
                }
                return cVar;
            }
        }

        public static g a(g gVar, g gVar2) {
            k.f(gVar2, "context");
            return gVar2 == h.a ? gVar : (g) gVar2.c(gVar, C0034a.e);
        }
    }

    public interface b extends g {

        public static final class a {
            public static <R> R a(b bVar, R r, p<? super R, ? super b, ? extends R> pVar) {
                k.f(pVar, "operation");
                return (R) pVar.invoke(r, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends b> E b(b bVar, c<E> cVar) {
                k.f(cVar, "key");
                if (!k.a(bVar.getKey(), cVar)) {
                    return null;
                }
                k.d(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static g c(b bVar, c<?> cVar) {
                k.f(cVar, "key");
                return k.a(bVar.getKey(), cVar) ? h.a : bVar;
            }

            public static g d(b bVar, g gVar) {
                k.f(gVar, "context");
                return a.a(bVar, gVar);
            }
        }

        @Override // wd.g
        <E extends b> E a(c<E> cVar);

        c<?> getKey();
    }

    public interface c<E extends b> {
    }

    <E extends b> E a(c<E> cVar);

    <R> R c(R r, p<? super R, ? super b, ? extends R> pVar);

    g n(c<?> cVar);

    g w(g gVar);
}
