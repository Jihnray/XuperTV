package io.appmetrica.analytics.impl;

import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0125t3 implements R7 {
    public final C0106s3 a;
    public final List b;

    public final C0125t3 a(C0106s3 c0106s3, List<C0106s3> list) {
        return new C0125t3(c0106s3, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0125t3)) {
            return false;
        }
        C0125t3 c0125t3 = (C0125t3) obj;
        return kotlin.jvm.internal.k.a(this.a, c0125t3.a) && kotlin.jvm.internal.k.a(this.b, c0125t3.b);
    }

    public static C0125t3 a(C0125t3 c0125t3, C0106s3 c0106s3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            c0106s3 = c0125t3.a;
        }
        if ((i & 2) != 0) {
            list = c0125t3.b;
        }
        c0125t3.getClass();
        return new C0125t3(c0106s3, list);
    }

    @Override // io.appmetrica.analytics.impl.R7
    public final Object b() {
        return this.a;
    }

    public final C0106s3 c() {
        return this.a;
    }

    public final List<C0106s3> d() {
        return this.b;
    }

    public final C0106s3 e() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ClidsInfo(chosen=" + this.a + ", candidates=" + this.b + ')';
    }

    public C0125t3(C0106s3 c0106s3, List<C0106s3> list) {
        this.a = c0106s3;
        this.b = list;
    }

    @Override // io.appmetrica.analytics.impl.R7
    public final List<C0106s3> a() {
        return this.b;
    }
}
