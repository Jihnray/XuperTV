package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum J8 {
    NONE(0),
    EXTERNALLY_ENCRYPTED_EVENT_CRYPTER(1),
    AES_VALUE_ENCRYPTION(2);

    public final int a;

    public static J8 a(Integer num) {
        if (num != null) {
            for (J8 j8 : values()) {
                if (j8.a == num.intValue()) {
                    return j8;
                }
            }
        }
        return NONE;
    }

    J8(int i) {
        this.a = i;
    }
}
