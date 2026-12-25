package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a0 extends x {
    private static q c(w4 w4Var, List list) {
        x5.i(n0.FN.name(), 2, list);
        q qVarB = w4Var.b((q) list.get(0));
        q qVarB2 = w4Var.b((q) list.get(1));
        if (!(qVarB2 instanceof f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", qVarB2.getClass().getCanonicalName()));
        }
        List listV = ((f) qVarB2).v();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new p(qVarB.f(), listV, arrayList, w4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x012c, code lost:
    
        if (r8.equals("continue") == false) goto L64;
     */
    @Override // com.google.android.gms.internal.measurement.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.q a(java.lang.String r8, com.google.android.gms.internal.measurement.w4 r9, java.util.List r10) {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.a0.a(java.lang.String, com.google.android.gms.internal.measurement.w4, java.util.List):com.google.android.gms.internal.measurement.q");
    }

    protected a0() {
        this.a.add(n0.APPLY);
        this.a.add(n0.BLOCK);
        this.a.add(n0.BREAK);
        this.a.add(n0.CASE);
        this.a.add(n0.DEFAULT);
        this.a.add(n0.CONTINUE);
        this.a.add(n0.DEFINE_FUNCTION);
        this.a.add(n0.FN);
        this.a.add(n0.IF);
        this.a.add(n0.QUOTE);
        this.a.add(n0.RETURN);
        this.a.add(n0.SWITCH);
        this.a.add(n0.TERNARY);
    }
}
