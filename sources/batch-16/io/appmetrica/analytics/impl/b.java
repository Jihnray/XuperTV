package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements H8 {
    public final AESEncrypter a;

    public b() {
        this(new a(C0026oa.k().g()));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f */
    public final A8 a(Q5 q5) {
        String strEncodeToString;
        String value = q5.getValue();
        if (TextUtils.isEmpty(value)) {
            strEncodeToString = null;
        } else {
            try {
                byte[] bArrEncrypt = this.a.encrypt(value.getBytes("UTF-8"));
                if (bArrEncrypt != null) {
                    strEncodeToString = Base64.encodeToString(bArrEncrypt, 0);
                } else {
                    strEncodeToString = null;
                }
            } catch (Throwable unused) {
            }
        }
        q5.setValue(strEncodeToString);
        return new A8(q5, J8.d);
    }

    public b(a aVar) {
        this(new AESEncrypter("AES/CBC/PKCS5Padding", aVar.b(), aVar.a()));
    }

    public b(AESEncrypter aESEncrypter) {
        this.a = aESEncrypter;
    }

    public final byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (bArr == null || bArr.length <= 0) {
            return bArr2;
        }
        try {
            return this.a.decrypt(Base64.decode(bArr, 0));
        } catch (Throwable unused) {
            return bArr2;
        }
    }

    public final J8 a() {
        return J8.d;
    }
}
