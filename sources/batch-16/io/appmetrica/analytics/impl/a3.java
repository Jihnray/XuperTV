package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a3 extends N2 {
    public final byte[] a(byte[] bArr) {
        if (bArr == null) {
            return bArr;
        }
        int length = bArr.length;
        int i = ((N2) this).a;
        if (length <= i) {
            return bArr;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        ((N2) this).c.warning("\"%s\" %s exceeded limit of %d bytes", ((N2) this).b, bArr, Integer.valueOf(((N2) this).a));
        return bArr2;
    }

    public final int b() {
        return ((N2) this).a;
    }

    public a3(int i, String str, PublicLogger publicLogger) {
        super(i, str, publicLogger);
    }

    public final String a() {
        return ((N2) this).b;
    }
}
