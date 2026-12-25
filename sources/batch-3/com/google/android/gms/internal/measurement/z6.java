package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z6 {
    public static q a(u5 u5Var) {
        if (u5Var == null) {
            return q.N;
        }
        int I = u5Var.I() - 1;
        if (I == 1) {
            return u5Var.H() ? new u(u5Var.B()) : q.U;
        }
        if (I == 2) {
            return u5Var.G() ? new i(Double.valueOf(u5Var.y())) : new i(null);
        }
        if (I == 3) {
            return u5Var.F() ? new g(Boolean.valueOf(u5Var.D())) : new g(null);
        }
        if (I != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listC = u5Var.C();
        ArrayList arrayList = new ArrayList();
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(a((u5) it.next()));
        }
        return new r(u5Var.A(), arrayList);
    }

    public static q b(Object obj) {
        if (obj == null) {
            return q.O;
        }
        if (obj instanceof String) {
            return new u((String) obj);
        }
        if (obj instanceof Double) {
            return new i((Double) obj);
        }
        if (obj instanceof Long) {
            return new i(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new i(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            f fVar = new f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                fVar.z(fVar.r(), b(it.next()));
            }
            return fVar;
        }
        n nVar = new n();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            q qVarB = b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                nVar.l((String) string, qVarB);
            }
        }
        return nVar;
    }
}
