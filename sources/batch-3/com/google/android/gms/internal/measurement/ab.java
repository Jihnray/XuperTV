package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class ab extends j {
    final /* synthetic */ cd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ab(bc bcVar, String str, cd cdVar) {
        super("getValue");
        this.c = cdVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q b(w4 w4Var, List list) {
        x5.h("getValue", 2, list);
        q qVarB = w4Var.b((q) list.get(0));
        q qVarB2 = w4Var.b((q) list.get(1));
        String strB = this.c.b(qVarB.f());
        return strB != null ? new u(strB) : qVarB2;
    }
}
