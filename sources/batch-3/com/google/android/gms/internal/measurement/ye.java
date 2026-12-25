package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ye extends j {
    private final a8 c;
    final Map d;

    public ye(a8 a8Var) {
        super("require");
        this.d = new HashMap();
        this.c = a8Var;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q b(w4 w4Var, List list) {
        q qVar;
        x5.h("require", 1, list);
        String strF = w4Var.b((q) list.get(0)).f();
        if (this.d.containsKey(strF)) {
            return (q) this.d.get(strF);
        }
        a8 a8Var = this.c;
        if (a8Var.a.containsKey(strF)) {
            try {
                qVar = (q) ((Callable) a8Var.a.get(strF)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strF)));
            }
        } else {
            qVar = q.N;
        }
        if (qVar instanceof j) {
            this.d.put(strF, (j) qVar);
        }
        return qVar;
    }
}
