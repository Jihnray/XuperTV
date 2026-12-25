package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Je implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final U5[] fromModel(Map<String, String> map) {
        int size = map.size();
        U5[] u5Arr = new U5[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            u5Arr[i2] = new U5();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            U5 u5 = u5Arr[i];
            String key = entry.getKey();
            Charset charset = me.d.b;
            u5.a = key.getBytes(charset);
            u5Arr[i].b = entry.getValue().getBytes(charset);
            i++;
        }
        return u5Arr;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Map<String, String> a(U5[] u5Arr) {
        throw new UnsupportedOperationException();
    }
}
