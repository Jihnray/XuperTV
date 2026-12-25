package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bf {
    final TreeMap a = new TreeMap();
    final TreeMap b = new TreeMap();

    public final void a(String str, int i, p pVar, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.a;
        }
        if (treeMap.containsKey(Integer.valueOf(i))) {
            i = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i), pVar);
    }

    public final void b(w4 w4Var, c cVar) {
        z9 z9Var = new z9(cVar);
        for (Integer num : this.a.keySet()) {
            b bVarClone = cVar.b().clone();
            int iC = c(w4Var, (p) this.a.get(num), z9Var);
            if (iC == 2 || iC == -1) {
                cVar.f(bVarClone);
            }
        }
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            c(w4Var, (p) this.b.get((Integer) it.next()), z9Var);
        }
    }

    private static final int c(w4 w4Var, p pVar, q qVar) {
        q qVarB = pVar.b(w4Var, Collections.singletonList(qVar));
        if (qVarB instanceof i) {
            return x5.b(qVarB.a().doubleValue());
        }
        return -1;
    }
}
