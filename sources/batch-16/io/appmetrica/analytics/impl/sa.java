package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class sa extends ra {
    public sa(int i, int i2) {
        this(i, new C0132ta(i2));
    }

    public sa(int i, C0132ta c0132ta) {
        super(i, c0132ta);
    }

    @Override // io.appmetrica.analytics.impl.ra
    public final int b(Object obj) {
        return StringUtils.getUTF8Bytes((String) obj).length;
    }

    public final int a(String str) {
        return StringUtils.getUTF8Bytes(str).length;
    }
}
