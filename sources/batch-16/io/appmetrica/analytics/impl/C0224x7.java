package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.x7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0224x7 {
    public final long a;
    public final int b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0224x7)) {
            return false;
        }
        C0224x7 c0224x7 = (C0224x7) obj;
        return this.a == c0224x7.a && this.b == c0224x7.b;
    }

    public final int hashCode() {
        return this.b + (p0.a.a(this.a) * 31);
    }

    public final String toString() {
        return "DecimalProtoModel(mantissa=" + this.a + ", exponent=" + this.b + ')';
    }

    public C0224x7(long j, int i) {
        this.a = j;
        this.b = i;
    }
}
