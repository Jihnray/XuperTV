package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0223x6 implements Converter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0081qm[] fromModel(Map<String, ? extends List<String>> map) {
        C0081qm[] c0081qmArr = new C0081qm[map.size()];
        int i = 0;
        for (Object obj : map.entrySet()) {
            int i2 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            Map.Entry entry = (Map.Entry) obj;
            C0081qm c0081qm = new C0081qm();
            c0081qm.a = (String) entry.getKey();
            Object[] array = ((Collection) entry.getValue()).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            c0081qm.b = (String[]) array;
            c0081qmArr[i] = c0081qm;
            i = i2;
        }
        return c0081qmArr;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Map<String, List<String>> toModel(C0081qm[] c0081qmArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(je.d.a(ud.z.a(c0081qmArr.length), 16));
        for (C0081qm c0081qm : c0081qmArr) {
            td.l lVarA = td.q.a(c0081qm.a, ud.d.u(c0081qm.b));
            linkedHashMap.put(lVarA.c(), lVarA.d());
        }
        return linkedHashMap;
    }
}
