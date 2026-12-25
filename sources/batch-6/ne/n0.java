package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n0 {
    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean c(int i) {
        return i == 2;
    }

    private static final void e(m0<?> m0Var) {
        r0 r0VarA = t1.a.a();
        if (r0VarA.q0()) {
            r0VarA.m0(m0Var);
            return;
        }
        r0VarA.o0(true);
        try {
            d(m0Var, m0Var.b(), true);
            do {
            } while (r0VarA.s0());
        } catch (Throwable th) {
            try {
                m0Var.g(th, null);
            } finally {
                r0VarA.k0(true);
            }
        }
    }

    public static final <T> void a(m0<? super T> m0Var, int i) {
        boolean z;
        wd.d dVarB = m0Var.b();
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (dVarB instanceof kotlinx.coroutines.internal.d) && b(i) == b(m0Var.c)) {
            y yVar = ((kotlinx.coroutines.internal.d) dVarB).d;
            wd.g context = dVarB.getContext();
            if (yVar.i0(context)) {
                yVar.h0(context, m0Var);
                return;
            } else {
                e(m0Var);
                return;
            }
        }
        d(m0Var, dVarB, z);
    }

    public static final <T> void d(m0<? super T> m0Var, wd.d<? super T> dVar, boolean z) {
        Object objD;
        v1<?> v1VarF;
        boolean zA0;
        Object objH = m0Var.h();
        Throwable thC = m0Var.c(objH);
        if (thC != null) {
            td.m.a aVar = td.m.a;
            objD = td.n.a(thC);
        } else {
            td.m.a aVar2 = td.m.a;
            objD = m0Var.d(objH);
        }
        Object objA = td.m.a(objD);
        if (z) {
            kotlinx.coroutines.internal.d dVar2 = (kotlinx.coroutines.internal.d) dVar;
            wd.d dVar3 = dVar2.e;
            Object obj = dVar2.g;
            wd.g context = dVar3.getContext();
            Object objC = kotlinx.coroutines.internal.a0.c(context, obj);
            if (objC != kotlinx.coroutines.internal.a0.a) {
                v1VarF = x.f(dVar3, context, objC);
            } else {
                v1VarF = null;
            }
            try {
                dVar2.e.f(objA);
                td.t tVar = td.t.a;
                if (v1VarF != null) {
                    if (!zA0) {
                        return;
                    }
                }
                return;
            } finally {
                if (v1VarF == null || v1VarF.A0()) {
                    kotlinx.coroutines.internal.a0.a(context, objC);
                }
            }
        }
        dVar.f(objA);
    }
}
