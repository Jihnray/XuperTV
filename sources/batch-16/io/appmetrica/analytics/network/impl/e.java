package io.appmetrica.analytics.network.impl;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class e {
    public static byte[] a(int i, ee.a aVar) {
        try {
            InputStream inputStream = (InputStream) aVar.invoke();
            if (inputStream != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[8192];
                        int i2 = 0;
                        while (true) {
                            int i3 = inputStream.read(bArr);
                            if (-1 == i3 || i2 > i) {
                                break;
                                break;
                            }
                            if (i3 > 0) {
                                byteArrayOutputStream.write(bArr, 0, i3);
                                i2 += i3;
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        ce.b.a(byteArrayOutputStream, null);
                        ce.b.a(inputStream, null);
                        return byteArray;
                    } catch (Throwable unused) {
                        try {
                            t tVar = t.a;
                            ce.b.a(byteArrayOutputStream, null);
                            ce.b.a(inputStream, null);
                            return new byte[0];
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                ce.b.a(byteArrayOutputStream, th);
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        ce.b.a(inputStream, th3);
                        throw th4;
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return new byte[0];
    }

    public static final Map a(Map map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }
}
