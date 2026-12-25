package pe;

import ee.p;
import kotlin.jvm.internal.a0;
import kotlinx.coroutines.internal.v;
import ne.k1;
import ne.r;
import td.m;
import td.n;
import wd.d;
import yd.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    public static final <T, R> Object b(v<? super T> vVar, R r9, p<? super R, ? super d<? super T>, ? extends Object> pVar) throws Throwable {
        Object rVar;
        try {
            rVar = ((p) a0.d(pVar, 2)).invoke(r9, vVar);
        } catch (Throwable th) {
            rVar = new r(th, false, 2, null);
        }
        if (rVar == xd.b.c()) {
            return xd.b.c();
        }
        Object objX = vVar.X(rVar);
        if (objX == k1.b) {
            return xd.b.c();
        }
        if (objX instanceof r) {
            throw ((r) objX).a;
        }
        return k1.h(objX);
    }

    public static final <R, T> void a(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r9, d<? super T> dVar) {
        d dVarA = g.a(dVar);
        try {
            wd.g context = dVar.getContext();
            Object objC = kotlinx.coroutines.internal.a0.c(context, null);
            try {
                Object objInvoke = ((p) a0.d(pVar, 2)).invoke(r9, dVarA);
                kotlinx.coroutines.internal.a0.a(context, objC);
                if (objInvoke != xd.b.c()) {
                    dVarA.f(m.a(objInvoke));
                }
            } catch (Throwable th) {
                kotlinx.coroutines.internal.a0.a(context, objC);
                throw th;
            }
        } catch (Throwable th2) {
            m.a aVar = m.a;
            dVarA.f(m.a(n.a(th2)));
        }
    }
}
