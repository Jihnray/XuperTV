package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y {
    final Map a = new HashMap();
    final l0 b = new l0();

    final void b(x xVar) {
        Iterator it = xVar.a.iterator();
        while (it.hasNext()) {
            this.a.put(((n0) it.next()).e().toString(), xVar);
        }
    }

    public y() {
        b(new w());
        b(new z());
        b(new a0());
        b(new e0());
        b(new j0());
        b(new k0());
        b(new m0());
    }

    public final q a(w4 w4Var, q qVar) {
        x xVar;
        x5.c(w4Var);
        if (qVar instanceof r) {
            r rVar = (r) qVar;
            ArrayList arrayListC = rVar.c();
            String strB = rVar.b();
            if (this.a.containsKey(strB)) {
                xVar = (x) this.a.get(strB);
            } else {
                xVar = this.b;
            }
            return xVar.a(strB, w4Var, arrayListC);
        }
        return qVar;
    }
}
