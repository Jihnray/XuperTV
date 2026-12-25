package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0074qf implements Converter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Integer fromModel(T7 t7) {
        int iOrdinal = t7.ordinal();
        if (iOrdinal == 1) {
            return 1;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? 0 : 2;
        }
        return 3;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final T7 toModel(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return T7.c;
        }
        if (iIntValue == 2) {
            return T7.e;
        }
        if (iIntValue != 3) {
            return T7.b;
        }
        return T7.d;
    }
}
