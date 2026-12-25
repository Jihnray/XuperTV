package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class H9 {
    public static final B9 a(int i, String str) {
        byte[] bytes;
        B9 b9 = new B9();
        b9.a = i;
        if (str == null || (bytes = str.getBytes(me.d.b)) == null) {
            bytes = b9.b;
        }
        b9.b = bytes;
        return b9;
    }
}
