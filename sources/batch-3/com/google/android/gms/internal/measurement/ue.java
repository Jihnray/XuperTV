package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class ue extends j {
    final boolean c;
    final boolean d;
    final /* synthetic */ ve e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(ve veVar, boolean z, boolean z2) {
        super("log");
        this.e = veVar;
        this.c = z;
        this.d = z2;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q b(w4 w4Var, List list) {
        int i;
        x5.i("log", 1, list);
        if (list.size() == 1) {
            this.e.c.a(3, w4Var.b((q) list.get(0)).f(), Collections.emptyList(), this.c, this.d);
            return q.N;
        }
        int iB = x5.b(w4Var.b((q) list.get(0)).a().doubleValue());
        if (iB == 2) {
            i = 4;
        } else if (iB == 3) {
            i = 1;
        } else if (iB != 5) {
            i = iB != 6 ? 3 : 2;
        } else {
            i = 5;
        }
        String strF = w4Var.b((q) list.get(1)).f();
        if (list.size() == 2) {
            this.e.c.a(i, strF, Collections.emptyList(), this.c, this.d);
            return q.N;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 2; i2 < Math.min(list.size(), 5); i2++) {
            arrayList.add(w4Var.b((q) list.get(i2)).f());
        }
        this.e.c.a(i, strF, arrayList, this.c, this.d);
        return q.N;
    }
}
