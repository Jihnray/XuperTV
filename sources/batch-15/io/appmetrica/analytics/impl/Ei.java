package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ei implements InterfaceC0021c3 {
    public final Object a;
    public final InterfaceC0021c3 b;

    @Override // io.appmetrica.analytics.impl.InterfaceC0021c3
    public final int getBytesTruncated() {
        return this.b.getBytesTruncated();
    }

    public final String toString() {
        return "Result{result=" + this.a + ", metaInfo=" + this.b + '}';
    }

    public Ei(Object obj, InterfaceC0021c3 interfaceC0021c3) {
        this.a = obj;
        this.b = interfaceC0021c3;
    }
}
