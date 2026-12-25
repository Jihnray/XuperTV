package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import io.appmetrica.analytics.coreutils.internal.io.GZIPCompressor;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class W2 {
    public final V2 a;
    public final GZIPCompressor b;

    public W2() {
        this(new V2(), new GZIPCompressor());
    }

    public W2(V2 v2, GZIPCompressor gZIPCompressor) {
        this.a = v2;
        this.b = gZIPCompressor;
    }

    public final byte[] a(byte[] bArr) {
        try {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
            V2 v2 = this.a;
            byte[] bytes = "hBnBQbZrmjPXEWVJ".getBytes();
            v2.getClass();
            AESEncrypter aESEncrypter = new AESEncrypter("AES/CBC/PKCS5Padding", bytes, bArrCopyOfRange);
            if (bArr != null && bArr.length != 0) {
                return this.b.uncompress(aESEncrypter.decrypt(bArr, 16, bArr.length - 16));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
