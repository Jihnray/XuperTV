package io.appmetrica.analytics.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class I4 implements Y6 {
    public final String a;
    public final String b;

    @Override // io.appmetrica.analytics.impl.Y6
    public final String a() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.impl.Y6
    public final String b() {
        return this.a;
    }

    public I4(R4 r4) {
        String strB;
        Object[] objArr = new Object[1];
        if (r4.d()) {
            strB = "main";
        } else {
            strB = r4.b();
        }
        objArr[0] = strB;
        this.a = String.format("component_%s.db", Arrays.copyOf(objArr, 1));
        this.b = "db_metrica_" + r4;
    }
}
