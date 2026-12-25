package wd;

import ee.l;
import kotlin.jvm.internal.k;
import wd.g.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class b<B extends g.b, E extends B> implements g.c<E> {
    private final l<g.b, E> a;
    private final g.c<?> b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [wd.g$c<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [ee.l<? super wd.g$b, ? extends E extends B>, ee.l<wd.g$b, E extends B>, java.lang.Object] */
    public b(g.c<B> cVar, l<? super g.b, ? extends E> lVar) {
        k.f(cVar, "baseKey");
        k.f(lVar, "safeCast");
        this.a = lVar;
        this.b = cVar instanceof b ? (g.c<B>) ((b) cVar).b : cVar;
    }

    public final boolean a(g.c<?> cVar) {
        k.f(cVar, "key");
        return cVar == this || this.b == cVar;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lwd/g$b;)TE; */
    public final g.b b(g.b bVar) {
        k.f(bVar, "element");
        return (g.b) this.a.invoke(bVar);
    }
}
