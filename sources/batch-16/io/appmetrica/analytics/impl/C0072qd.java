package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0072qd implements Converter {
    public final C0258yk a = C0026oa.k().p();

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0143tm[] fromModel(Map<String, ? extends Object> map) {
        C0143tm c0143tm;
        Map<String, Zc> mapC = this.a.c();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Zc zc = mapC.get(key);
            if (zc == null || value == null) {
                c0143tm = null;
            } else {
                c0143tm = new C0143tm();
                c0143tm.a = key;
                c0143tm.b = (byte[]) zc.c.fromModel(value);
            }
            if (c0143tm != null) {
                arrayList.add(c0143tm);
            }
        }
        Object[] array = arrayList.toArray(new C0143tm[0]);
        if (array != null) {
            return (C0143tm[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Map<String, Object> toModel(C0143tm[] c0143tmArr) {
        Map<String, Zc> mapC = this.a.c();
        ArrayList arrayList = new ArrayList();
        for (C0143tm c0143tm : c0143tmArr) {
            Zc zc = mapC.get(c0143tm.a);
            td.l lVarA = zc != null ? td.q.a(c0143tm.a, zc.c.toModel(c0143tm.b)) : null;
            if (lVarA != null) {
                arrayList.add(lVarA);
            }
        }
        return ud.z.l(arrayList);
    }
}
