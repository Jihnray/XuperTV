package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Lg implements RemoteConfigMetaInfo {
    public final long a;
    public final long b;

    public final Lg a(long j, long j2) {
        return new Lg(j, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lg)) {
            return false;
        }
        Lg lg = (Lg) obj;
        return this.a == lg.a && this.b == lg.b;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo
    public final long getFirstSendTime() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo
    public final long getLastUpdateTime() {
        return this.b;
    }

    public final int hashCode() {
        return p0.a.a(this.b) + (p0.a.a(this.a) * 31);
    }

    public final String toString() {
        return "RemoteConfigMetaInfoModel(firstSendTime=" + this.a + ", lastUpdateTime=" + this.b + ')';
    }

    public Lg(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static Lg a(Lg lg, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = lg.a;
        }
        if ((i & 2) != 0) {
            j2 = lg.b;
        }
        lg.getClass();
        return new Lg(j, j2);
    }
}
