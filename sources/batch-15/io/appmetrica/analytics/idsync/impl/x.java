package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.idsync.internal.model.NetworkType;
import io.appmetrica.analytics.idsync.internal.model.Preconditions;
import io.appmetrica.analytics.idsync.internal.model.RequestConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final m fromModel(RequestConfig requestConfig) {
        m mVar = new m();
        String type = requestConfig.getType();
        Charset charset = me.d.b;
        mVar.a = type.getBytes(charset);
        l lVar = new l();
        lVar.a = w.a[requestConfig.getPreconditions().getNetworkType().ordinal()] != 1 ? 0 : 1;
        mVar.b = lVar;
        mVar.c = requestConfig.getUrl().getBytes(charset);
        Map<String, List<String>> headers = requestConfig.getHeaders();
        ArrayList arrayList = new ArrayList(headers.size());
        for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            k kVar = new k();
            kVar.a = key.getBytes(me.d.b);
            int size = value.size();
            byte[][] bArr = new byte[size][];
            for (int i = 0; i < size; i++) {
                bArr[i] = value.get(i).getBytes(me.d.b);
            }
            kVar.b = bArr;
            arrayList.add(kVar);
        }
        Object[] array = arrayList.toArray(new k[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        mVar.d = (k[]) array;
        mVar.e = requestConfig.getResendIntervalForValidResponse();
        mVar.f = requestConfig.getResendIntervalForInvalidResponse();
        mVar.g = ud.j.R(requestConfig.getValidResponseCodes());
        return mVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final RequestConfig toModel(m mVar) {
        NetworkType networkType;
        byte[] bArr = mVar.a;
        Charset charset = me.d.b;
        String str = new String(bArr, charset);
        l lVar = mVar.b;
        if (lVar == null) {
            networkType = NetworkType.ANY;
        } else {
            if (lVar.a == 1) {
                networkType = NetworkType.CELL;
            } else {
                networkType = NetworkType.ANY;
            }
            if (networkType == null) {
                networkType = NetworkType.ANY;
            }
        }
        Preconditions preconditions = new Preconditions(networkType);
        String str2 = new String(mVar.c, charset);
        k[] kVarArr = mVar.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap(je.d.a(ud.z.a(kVarArr.length), 16));
        for (k kVar : kVarArr) {
            String str3 = new String(kVar.a, me.d.b);
            byte[][] bArr2 = kVar.b;
            ArrayList arrayList = new ArrayList(bArr2.length);
            for (byte[] bArr3 : bArr2) {
                arrayList.add(new String(bArr3, me.d.b));
            }
            td.l lVarA = td.q.a(str3, arrayList);
            linkedHashMap.put(lVarA.c(), lVarA.d());
        }
        return new RequestConfig(str, str2, preconditions, linkedHashMap, mVar.e, mVar.f, ud.d.t(mVar.g));
    }
}
