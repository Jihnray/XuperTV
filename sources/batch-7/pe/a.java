package pe;

import ee.l;
import ee.p;
import kotlinx.coroutines.internal.e;
import td.m;
import td.n;
import td.t;
import wd.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static final void a(d<?> dVar, Throwable th) throws Throwable {
        m.a aVar = m.a;
        dVar.f(m.a(n.a(th)));
        throw th;
    }

    public static /* synthetic */ void d(p pVar, Object obj, d dVar, l lVar, int i, Object obj2) throws Throwable {
        if ((i & 4) != 0) {
            lVar = null;
        }
        b(pVar, obj, dVar, lVar);
    }

    public static final <R, T> void b(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r9, d<? super T> dVar, l<? super Throwable, t> lVar) throws Throwable {
        try {
            d dVarB = xd.b.b(xd.b.a(pVar, r9, dVar));
            m.a aVar = m.a;
            e.b(dVarB, m.a(t.a), lVar);
        } catch (Throwable th) {
            a(dVar, th);
        }
    }

    public static final void c(d<? super t> dVar, d<?> dVar2) throws Throwable {
        try {
            d dVarB = xd.b.b(dVar);
            m.a aVar = m.a;
            e.c(dVarB, m.a(t.a), null, 2, null);
        } catch (Throwable th) {
            a(dVar2, th);
        }
    }
}
