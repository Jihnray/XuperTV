package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class K8 implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final byte[] fromModel(Map<String, byte[]> map) {
        M8 m8 = new M8();
        L8[] l8Arr = new L8[map.size()];
        int i = 0;
        for (Object obj : map.entrySet()) {
            int i2 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            Map.Entry entry = (Map.Entry) obj;
            L8 l8 = new L8();
            l8.a = (String) entry.getKey();
            l8.b = (byte[]) entry.getValue();
            l8Arr[i] = l8;
            i = i2;
        }
        m8.a = l8Arr;
        return MessageNano.toByteArray(m8);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Map<String, byte[]> toModel(byte[] bArr) {
        L8[] l8Arr = ((M8) MessageNano.mergeFrom(new M8(), bArr)).a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(je.d.a(ud.z.a(l8Arr.length), 16));
        for (L8 l8 : l8Arr) {
            td.l lVarA = td.q.a(l8.a, l8.b);
            linkedHashMap.put(lVarA.c(), lVarA.d());
        }
        return linkedHashMap;
    }
}
