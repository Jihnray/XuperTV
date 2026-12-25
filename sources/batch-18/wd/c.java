package wd;

import ee.p;
import java.io.Serializable;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements g, Serializable {
    private final g a;
    private final g.b b;

    static final class a extends l implements p<String, g.b, String> {
        public static final a e = new a();

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke(String str, g.b bVar) {
            k.f(str, "acc");
            k.f(bVar, "element");
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }
    }

    private final int h() {
        int i = 2;
        c cVar = this;
        while (true) {
            g gVar = cVar.a;
            cVar = gVar instanceof c ? (c) gVar : null;
            if (cVar == null) {
                return i;
            }
            i++;
        }
    }

    public c(g gVar, g.b bVar) {
        k.f(gVar, "left");
        k.f(bVar, "element");
        this.a = gVar;
        this.b = bVar;
    }

    private final boolean f(c cVar) {
        while (e(cVar.b)) {
            g gVar = cVar.a;
            if (!(gVar instanceof c)) {
                k.d(gVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return e((g.b) gVar);
            }
            cVar = (c) gVar;
        }
        return false;
    }

    @Override // wd.g
    public <E extends g.b> E a(g.c<E> cVar) {
        k.f(cVar, "key");
        c cVar2 = this;
        while (true) {
            E e = (E) cVar2.b.a(cVar);
            if (e != null) {
                return e;
            }
            g gVar = cVar2.a;
            if (!(gVar instanceof c)) {
                return (E) gVar.a(cVar);
            }
            cVar2 = (c) gVar;
        }
    }

    @Override // wd.g
    public <R> R c(R r, p<? super R, ? super g.b, ? extends R> pVar) {
        k.f(pVar, "operation");
        return (R) pVar.invoke(this.a.c(r, pVar), this.b);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.h() != h() || !cVar.f(this)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.hashCode();
    }

    @Override // wd.g
    public g n(g.c<?> cVar) {
        k.f(cVar, "key");
        if (this.b.a(cVar) != null) {
            return this.a;
        }
        g gVarN = this.a.n(cVar);
        if (gVarN == this.a) {
            return this;
        }
        return gVarN == h.a ? this.b : new c(gVarN, this.b);
    }

    public String toString() {
        return '[' + ((String) c("", a.e)) + ']';
    }

    private final boolean e(g.b bVar) {
        return k.a(a(bVar.getKey()), bVar);
    }

    @Override // wd.g
    public g w(g gVar) {
        return g.a.a(this, gVar);
    }
}
