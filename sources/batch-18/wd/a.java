package wd;

import ee.p;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a implements g.b {
    private final g.c<?> a;

    public a(g.c<?> cVar) {
        k.f(cVar, "key");
        this.a = cVar;
    }

    @Override // wd.g.b
    public g.c<?> getKey() {
        return this.a;
    }

    @Override // wd.g.b, wd.g
    public <E extends g.b> E a(g.c<E> cVar) {
        return (E) g.b.a.b(this, cVar);
    }

    @Override // wd.g
    public <R> R c(R r, p<? super R, ? super g.b, ? extends R> pVar) {
        return (R) g.b.a.a(this, r, pVar);
    }

    @Override // wd.g
    public g n(g.c<?> cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // wd.g
    public g w(g gVar) {
        return g.b.a.d(this, gVar);
    }
}
