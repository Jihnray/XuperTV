package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m4 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final Boolean f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m4.class != obj.getClass()) {
            return false;
        }
        m4 m4Var = (m4) obj;
        if (this.a != m4Var.a || this.b != m4Var.b || this.c != m4Var.c || this.d != m4Var.d || this.e != m4Var.e) {
            return false;
        }
        Boolean bool = this.f;
        Boolean bool2 = m4Var.f;
        if (bool != null) {
            return bool.equals(bool2);
        }
        return bool2 == null;
    }

    public final int hashCode() {
        int i = (((((((((this.a ? 1 : 0) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        Boolean bool = this.f;
        return i + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "CollectingFlags{permissionsCollectingEnabled=" + this.a + ", featuresCollectingEnabled=" + this.b + ", googleAid=" + this.c + ", simInfo=" + this.d + ", huaweiOaid=" + this.e + ", sslPinning=" + this.f + '}';
    }

    public m4(k4 k4Var) {
        this.a = k4Var.a;
        this.b = k4Var.b;
        this.c = k4Var.c;
        this.d = k4Var.d;
        this.e = k4Var.e;
        this.f = k4Var.f;
    }
}
