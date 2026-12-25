package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j0 extends x {
    private static q c(h0 h0Var, Iterator it, q qVar) {
        if (it != null) {
            while (it.hasNext()) {
                q qVarC = h0Var.a((q) it.next()).c((f) qVar);
                if (qVarC instanceof h) {
                    h hVar = (h) qVarC;
                    if ("break".equals(hVar.c())) {
                        return q.N;
                    }
                    if ("return".equals(hVar.c())) {
                        return hVar;
                    }
                }
            }
        }
        return q.N;
    }

    private static q e(h0 h0Var, q qVar, q qVar2) {
        if (qVar instanceof Iterable) {
            return c(h0Var, ((Iterable) qVar).iterator(), qVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, w4 w4Var, List list) {
        n0 n0Var = n0.ADD;
        int iOrdinal = x5.e(str).ordinal();
        if (iOrdinal == 65) {
            x5.h(n0.WHILE.name(), 4, list);
            q qVar = (q) list.get(0);
            q qVar2 = (q) list.get(1);
            q qVar3 = (q) list.get(2);
            q qVarB = w4Var.b((q) list.get(3));
            if (w4Var.b(qVar3).h().booleanValue()) {
                q qVarC = w4Var.c((f) qVarB);
                if (qVarC instanceof h) {
                    h hVar = (h) qVarC;
                    if ("break".equals(hVar.c())) {
                        return q.N;
                    }
                    if ("return".equals(hVar.c())) {
                        return hVar;
                    }
                }
            }
            while (w4Var.b(qVar).h().booleanValue()) {
                q qVarC2 = w4Var.c((f) qVarB);
                if (qVarC2 instanceof h) {
                    h hVar2 = (h) qVarC2;
                    if ("break".equals(hVar2.c())) {
                        return q.N;
                    }
                    if ("return".equals(hVar2.c())) {
                        return hVar2;
                    }
                }
                w4Var.b(qVar2);
            }
            return q.N;
        }
        switch (iOrdinal) {
            case 26:
                x5.h(n0.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                String strF = ((q) list.get(0)).f();
                return d(new i0(w4Var, strF), w4Var.b((q) list.get(1)), w4Var.b((q) list.get(2)));
            case 27:
                x5.h(n0.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                String strF2 = ((q) list.get(0)).f();
                return d(new f0(w4Var, strF2), w4Var.b((q) list.get(1)), w4Var.b((q) list.get(2)));
            case 28:
                x5.h(n0.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                String strF3 = ((q) list.get(0)).f();
                return d(new g0(w4Var, strF3), w4Var.b((q) list.get(1)), w4Var.b((q) list.get(2)));
            case 29:
                x5.h(n0.FOR_LET.name(), 4, list);
                q qVarB2 = w4Var.b((q) list.get(0));
                if (!(qVarB2 instanceof f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                f fVar = (f) qVarB2;
                q qVar4 = (q) list.get(1);
                q qVar5 = (q) list.get(2);
                q qVarB3 = w4Var.b((q) list.get(3));
                w4 w4VarA = w4Var.a();
                for (int i = 0; i < fVar.r(); i++) {
                    String strF4 = fVar.s(i).f();
                    w4VarA.g(strF4, w4Var.d(strF4));
                }
                while (w4Var.b(qVar4).h().booleanValue()) {
                    q qVarC3 = w4Var.c((f) qVarB3);
                    if (qVarC3 instanceof h) {
                        h hVar3 = (h) qVarC3;
                        if ("break".equals(hVar3.c())) {
                            return q.N;
                        }
                        if ("return".equals(hVar3.c())) {
                            return hVar3;
                        }
                    }
                    w4 w4VarA2 = w4Var.a();
                    for (int i2 = 0; i2 < fVar.r(); i2++) {
                        String strF5 = fVar.s(i2).f();
                        w4VarA2.g(strF5, w4VarA.d(strF5));
                    }
                    w4VarA2.b(qVar5);
                    w4VarA = w4VarA2;
                }
                return q.N;
            case 30:
                x5.h(n0.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                String strF6 = ((q) list.get(0)).f();
                return e(new i0(w4Var, strF6), w4Var.b((q) list.get(1)), w4Var.b((q) list.get(2)));
            case 31:
                x5.h(n0.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                String strF7 = ((q) list.get(0)).f();
                return e(new f0(w4Var, strF7), w4Var.b((q) list.get(1)), w4Var.b((q) list.get(2)));
            case 32:
                x5.h(n0.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                String strF8 = ((q) list.get(0)).f();
                return e(new g0(w4Var, strF8), w4Var.b((q) list.get(1)), w4Var.b((q) list.get(2)));
            default:
                return super.b(str);
        }
    }

    protected j0() {
        this.a.add(n0.FOR_IN);
        this.a.add(n0.FOR_IN_CONST);
        this.a.add(n0.FOR_IN_LET);
        this.a.add(n0.FOR_LET);
        this.a.add(n0.FOR_OF);
        this.a.add(n0.FOR_OF_CONST);
        this.a.add(n0.FOR_OF_LET);
        this.a.add(n0.WHILE);
    }

    private static q d(h0 h0Var, q qVar, q qVar2) {
        return c(h0Var, qVar.i(), qVar2);
    }
}
