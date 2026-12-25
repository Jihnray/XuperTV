package io.appmetrica.analytics.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ac {
    /* JADX WARN: Code duplicated, block: B:28:0x0082 */
    public static final B9 a(Ac ac, K9 k9, Map map) {
        int i;
        Object value;
        ac.getClass();
        B9 b9 = new B9();
        switch (k9.ordinal()) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            default:
                throw new td.k();
        }
        b9.a = i;
        Bc.b.getClass();
        Set<Map.Entry> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(je.d.a(ud.z.a(ud.j.m(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            if (entry.getValue() instanceof Number) {
                Object value2 = entry.getValue();
                if (value2 != null) {
                    double dDoubleValue = ((Number) value2).doubleValue();
                    if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) {
                        value = null;
                    } else {
                        value = entry.getValue();
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Number");
                }
            } else {
                value = entry.getValue();
            }
            td.l lVarA = td.q.a(key, value);
            linkedHashMap.put(lVarA.c(), lVarA.d());
        }
        String string = new JSONObject(linkedHashMap).toString();
        if (string != null) {
            b9.b = string.getBytes(me.d.b);
        }
        return b9;
    }
}
