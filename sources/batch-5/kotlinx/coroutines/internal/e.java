package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import ne.d1;
import ne.r0;
import ne.t1;
import ne.v1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e {
    private static final w a = new w("UNDEFINED");
    public static final w b = new w("REUSABLE_CLAIMED");

    public static final <T> void b(wd.d<? super T> dVar, Object obj, ee.l<? super Throwable, td.t> lVar) {
        boolean z;
        if (!(dVar instanceof d)) {
            dVar.f(obj);
            return;
        }
        d dVar2 = (d) dVar;
        Object objB = ne.v.b(obj, lVar);
        if (dVar2.d.i0(dVar2.getContext())) {
            dVar2.f = objB;
            dVar2.c = 1;
            dVar2.d.h0(dVar2.getContext(), dVar2);
            return;
        }
        r0 r0VarA = t1.a.a();
        if (r0VarA.q0()) {
            dVar2.f = objB;
            dVar2.c = 1;
            r0VarA.m0(dVar2);
            return;
        }
        r0VarA.o0(true);
        try {
            d1 d1Var = (d1) dVar2.getContext().a(d1.b0);
            if (d1Var == null || d1Var.b()) {
                z = false;
            } else {
                CancellationException cancellationExceptionC = d1Var.C();
                dVar2.a(objB, cancellationExceptionC);
                td.m.a aVar = td.m.a;
                dVar2.f(td.m.a(td.n.a(cancellationExceptionC)));
                z = true;
            }
            if (!z) {
                wd.d<T> dVar3 = dVar2.e;
                Object obj2 = dVar2.f214g;
                wd.g context = dVar3.getContext();
                Object objC = a0.c(context, obj2);
                v1 v1VarF = objC != a0.a ? ne.x.f(dVar3, context, objC) : null;
                try {
                    dVar2.e.f(obj);
                    td.t tVar = td.t.a;
                    if (v1VarF == null || v1VarF.A0()) {
                        a0.a(context, objC);
                    }
                } catch (Throwable th) {
                    if (v1VarF == null || v1VarF.A0()) {
                        a0.a(context, objC);
                    }
                    throw th;
                }
            }
            while (r0VarA.s0()) {
            }
        } catch (Throwable th2) {
            try {
                dVar2.g(th2, null);
            } finally {
                r0VarA.k0(true);
            }
        }
    }

    public static /* synthetic */ void c(wd.d dVar, Object obj, ee.l lVar, int i8, Object obj2) {
        if ((i8 & 2) != 0) {
            lVar = null;
        }
        b(dVar, obj, lVar);
    }
}
