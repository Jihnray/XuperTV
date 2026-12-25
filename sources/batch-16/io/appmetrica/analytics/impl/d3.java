package io.appmetrica.analytics.impl;

import android.util.Base64;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d3 implements uo {
    public final I8 a;

    public d3() {
        this(new I8());
    }

    public final byte[] a(O8 o8, lh lhVar) {
        byte[] bArrDecode = new byte[0];
        String str = o8.b;
        if (str != null) {
            try {
                bArrDecode = Base64.decode(str, 0);
            } catch (Throwable unused) {
            }
        }
        I8 i8 = this.a;
        return ((H8) i8.a.a(o8.o)).a(bArrDecode);
    }

    public d3(I8 i8) {
        this.a = i8;
    }
}
