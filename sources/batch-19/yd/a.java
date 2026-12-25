package yd;

import java.io.Serializable;
import td.m;
import td.n;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a implements wd.d<Object>, d, Serializable {
    private final wd.d<Object> a;

    public final void f(Object obj) {
        wd.d<Object> dVar = this;
        while (true) {
            g.b(dVar);
            a aVar = (a) dVar;
            wd.d<Object> dVar2 = aVar.a;
            kotlin.jvm.internal.k.c(dVar2);
            try {
                Object objH = aVar.h(obj);
                if (objH == xd.d.c()) {
                    return;
                } else {
                    obj = m.a(objH);
                }
            } catch (Throwable th) {
                m.a aVar2 = m.a;
                obj = m.a(n.a(th));
            }
            aVar.j();
            if (!(dVar2 instanceof a)) {
                dVar2.f(obj);
                return;
            }
            dVar = dVar2;
        }
    }

    protected abstract Object h(Object obj);

    protected void j() {
    }

    public wd.d<t> b(Object obj, wd.d<?> dVar) {
        kotlin.jvm.internal.k.f(dVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public final wd.d<Object> d() {
        return this.a;
    }

    @Override // yd.d
    public d e() {
        wd.d<Object> dVar = this.a;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object objG = g();
        if (objG == null) {
            objG = getClass().getName();
        }
        sb.append(objG);
        return sb.toString();
    }

    public a(wd.d<Object> dVar) {
        this.a = dVar;
    }

    public StackTraceElement g() {
        return f.d(this);
    }
}
