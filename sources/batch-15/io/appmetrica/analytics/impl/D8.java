package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class D8 implements uo {
    public final I8 a;

    public D8() {
        this(new I8());
    }

    public D8(I8 i10) {
        this.a = i10;
    }

    @Override // io.appmetrica.analytics.impl.uo
    public final byte[] a(O8 o8, lh lhVar) {
        String str = o8.b;
        return ((H8) this.a.a.a(o8.o)).a(str != null ? StringUtils.getUTF8Bytes(str) : new byte[0]);
    }
}
