package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z9 extends n {
    private final c b;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0057 */
    @Override // com.google.android.gms.internal.measurement.n, com.google.android.gms.internal.measurement.q
    public final q m(String str, w4 w4Var, List list) {
        byte b;
        switch (str) {
            case "getEventName":
                b = 0;
                break;
            case "getTimestamp":
                b = 3;
                break;
            case "getParamValue":
                b = 1;
                break;
            case "getParams":
                b = 2;
                break;
            case "setParamValue":
                b = 5;
                break;
            case "setEventName":
                b = 4;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            x5.h("getEventName", 0, list);
            return new u(this.b.b().d());
        }
        if (b == 1) {
            x5.h("getParamValue", 1, list);
            return z6.b(this.b.b().c(w4Var.b((q) list.get(0)).f()));
        }
        if (b == 2) {
            x5.h("getParams", 0, list);
            Map mapE = this.b.b().e();
            n nVar = new n();
            for (String str2 : mapE.keySet()) {
                nVar.l(str2, z6.b(mapE.get(str2)));
            }
            return nVar;
        }
        if (b == 3) {
            x5.h("getTimestamp", 0, list);
            return new i(Double.valueOf(this.b.b().a()));
        }
        if (b != 4) {
            if (b != 5) {
                return super.m(str, w4Var, list);
            }
            x5.h("setParamValue", 2, list);
            String strF = w4Var.b((q) list.get(0)).f();
            q qVarB = w4Var.b((q) list.get(1));
            this.b.b().g(strF, x5.f(qVarB));
            return qVarB;
        }
        x5.h("setEventName", 1, list);
        q qVarB2 = w4Var.b((q) list.get(0));
        if (q.N.equals(qVarB2) || q.O.equals(qVarB2)) {
            throw new IllegalArgumentException("Illegal event name");
        }
        this.b.b().f(qVarB2.f());
        return new u(qVarB2.f());
    }

    public z9(c cVar) {
        this.b = cVar;
    }
}
