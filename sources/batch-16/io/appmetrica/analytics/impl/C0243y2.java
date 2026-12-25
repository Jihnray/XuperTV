package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0243y2 {
    public final EnumC0219x2 a;
    public final Boolean b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0243y2.class != obj.getClass()) {
            return false;
        }
        C0243y2 c0243y2 = (C0243y2) obj;
        if (this.a != c0243y2.a) {
            return false;
        }
        Boolean bool = this.b;
        if (bool != null) {
            return bool.equals(c0243y2.b);
        }
        return c0243y2.b == null;
    }

    public final int hashCode() {
        EnumC0219x2 enumC0219x2 = this.a;
        int iHashCode = (enumC0219x2 != null ? enumC0219x2.hashCode() : 0) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "BackgroundRestrictionsState{mAppStandByBucket=" + this.a + ", mBackgroundRestricted=" + this.b + '}';
    }

    public C0243y2(EnumC0219x2 enumC0219x2, Boolean bool) {
        this.a = enumC0219x2;
        this.b = bool;
    }
}
