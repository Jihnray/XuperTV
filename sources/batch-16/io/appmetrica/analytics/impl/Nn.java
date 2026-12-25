package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Nn implements c3 {
    public final Object a;
    public final c3 b;

    public final int getBytesTruncated() {
        return this.b.getBytesTruncated();
    }

    public final String toString() {
        return "TrimmingResult{value=" + this.a + ", metaInfo=" + this.b + '}';
    }

    public Nn(Object obj, c3 c3Var) {
        this.a = obj;
        this.b = c3Var;
    }
}
