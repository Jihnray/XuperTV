package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Qn implements uo {
    public final I8 a;

    public Qn() {
        this(new I8());
    }

    public final byte[] a(O8 o8, lh lhVar) {
        byte[] bArrDecompressBase64GzipAsBytes = new byte[0];
        try {
            bArrDecompressBase64GzipAsBytes = Base64Utils.decompressBase64GzipAsBytes(o8.b);
        } catch (Throwable unused) {
        }
        byte[] bArrA = ((H8) this.a.a.a(o8.o)).a(bArrDecompressBase64GzipAsBytes);
        return bArrA == null ? new byte[0] : bArrA;
    }

    public Qn(I8 i8) {
        this.a = i8;
    }

    public final I8 a() {
        return this.a;
    }
}
