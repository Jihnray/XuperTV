package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class me implements Converter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Integer fromModel(Boolean bool) {
        int i;
        if (bool == null) {
            i = -1;
        } else if (kotlin.jvm.internal.k.a(bool, Boolean.TRUE)) {
            i = 1;
        } else {
            if (!kotlin.jvm.internal.k.a(bool, Boolean.FALSE)) {
                throw new td.k();
            }
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public final /* bridge */ /* synthetic */ Object toModel(Object obj) {
        return a(((Number) obj).intValue());
    }

    public final Boolean a(int i) {
        if (i != -1) {
            if (i == 0) {
                return Boolean.FALSE;
            }
            if (i == 1) {
                return Boolean.TRUE;
            }
        }
        return null;
    }
}
