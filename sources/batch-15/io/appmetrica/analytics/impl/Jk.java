package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Jk implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Lk fromModel(Map<String, byte[]> map) {
        Lk lk = new Lk();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            Mk mk = new Mk();
            mk.a = entry.getKey().getBytes(me.d.b);
            mk.b = entry.getValue();
            arrayList.add(mk);
        }
        Object[] array = arrayList.toArray(new Mk[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        lk.a = (Mk[]) array;
        return lk;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Map<String, byte[]> toModel(Lk lk) {
        Mk[] mkArr = lk.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(je.d.a(ud.z.a(mkArr.length), 16));
        for (Mk mk : mkArr) {
            td.l lVarA = td.q.a(new String(mk.a, me.d.b), mk.b);
            linkedHashMap.put(lVarA.c(), lVarA.d());
        }
        return linkedHashMap;
    }
}
