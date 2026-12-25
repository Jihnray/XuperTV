package wd;

import ee.p;
import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h implements g, Serializable {
    public static final h a = new h();

    private h() {
    }

    @Override // wd.g
    public <E extends g.b> E a(g.c<E> cVar) {
        k.f(cVar, "key");
        return null;
    }

    @Override // wd.g
    public <R> R c(R r, p<? super R, ? super g.b, ? extends R> pVar) {
        k.f(pVar, "operation");
        return r;
    }

    public int hashCode() {
        return 0;
    }

    @Override // wd.g
    public g n(g.c<?> cVar) {
        k.f(cVar, "key");
        return this;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // wd.g
    public g w(g gVar) {
        k.f(gVar, "context");
        return gVar;
    }
}
