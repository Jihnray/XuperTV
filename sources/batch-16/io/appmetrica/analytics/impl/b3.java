package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b3 implements c3 {
    public final int a;

    public static int b(c3... c3VarArr) {
        int bytesTruncated = 0;
        for (c3 c3Var : c3VarArr) {
            if (c3Var != null) {
                bytesTruncated = c3Var.getBytesTruncated() + bytesTruncated;
            }
        }
        return bytesTruncated;
    }

    public static c3 a(c3... c3VarArr) {
        return new b3(b(c3VarArr));
    }

    public final int getBytesTruncated() {
        return this.a;
    }

    public String toString() {
        return "BytesTruncatedInfo{bytesTruncated=" + this.a + '}';
    }

    public b3(int i) {
        this.a = i;
    }
}
