package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class k {
    public static q a(m mVar, q qVar, w4 w4Var, List list) {
        if (mVar.k(qVar.f())) {
            q qVarO = mVar.o(qVar.f());
            if (qVarO instanceof j) {
                return ((j) qVarO).b(w4Var, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", qVar.f()));
        }
        if ("hasOwnProperty".equals(qVar.f())) {
            x5.h("hasOwnProperty", 1, list);
            if (mVar.k(w4Var.b((q) list.get(0)).f())) {
                return q.S;
            }
            return q.T;
        }
        throw new IllegalArgumentException(String.format("Object has no function %s", qVar.f()));
    }

    public static Iterator b(Map map) {
        return new l(map.keySet().iterator());
    }
}
