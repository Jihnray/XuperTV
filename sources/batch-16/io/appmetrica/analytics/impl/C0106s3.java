package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0106s3 implements U7 {
    public final Map a;
    public final T7 b;

    public final C0106s3 a(Map<String, String> map, T7 t7) {
        return new C0106s3(map, t7);
    }

    public final Map<String, String> b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0106s3)) {
            return false;
        }
        C0106s3 c0106s3 = (C0106s3) obj;
        return kotlin.jvm.internal.k.a(this.a, c0106s3.a) && this.b == c0106s3.b;
    }

    public static C0106s3 a(C0106s3 c0106s3, Map map, T7 t7, int i, Object obj) {
        if ((i & 1) != 0) {
            map = c0106s3.a;
        }
        if ((i & 2) != 0) {
            t7 = c0106s3.b;
        }
        c0106s3.getClass();
        return new C0106s3(map, t7);
    }

    public final T7 c() {
        return this.b;
    }

    public final Map<String, String> d() {
        return this.a;
    }

    public final int hashCode() {
        Map map = this.a;
        return this.b.hashCode() + ((map == null ? 0 : map.hashCode()) * 31);
    }

    public final String toString() {
        return "Candidate(clids=" + this.a + ", source=" + this.b + ')';
    }

    public C0106s3(Map<String, String> map, T7 t7) {
        this.a = map;
        this.b = t7;
    }

    @Override // io.appmetrica.analytics.impl.U7
    public final T7 a() {
        return this.b;
    }
}
