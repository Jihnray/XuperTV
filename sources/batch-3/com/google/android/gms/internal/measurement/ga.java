package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class ga {
    ga() {
    }

    public static final int a(int i, Object obj, Object obj2) {
        fa faVar = (fa) obj;
        if (faVar.isEmpty()) {
            return 0;
        }
        Iterator it = faVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        fa faVarB = (fa) obj;
        fa faVar = (fa) obj2;
        if (!faVar.isEmpty()) {
            if (!faVarB.e()) {
                faVarB = faVarB.b();
            }
            faVarB.d(faVar);
        }
        return faVarB;
    }
}
