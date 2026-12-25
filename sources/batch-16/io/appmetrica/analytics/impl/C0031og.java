package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0031og {
    public final String a;
    public final long b;
    public final long c;
    public final EnumC0007ng d;

    public C0031og(byte[] bArr) {
        C0053pg c0053pgA = C0053pg.a(bArr);
        this.a = c0053pgA.a;
        this.b = c0053pgA.c;
        this.c = c0053pgA.b;
        this.d = a(c0053pgA.d);
    }

    public final byte[] a() {
        C0053pg c0053pg = new C0053pg();
        c0053pg.a = this.a;
        c0053pg.c = this.b;
        c0053pg.b = this.c;
        int iOrdinal = this.d.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 0;
            }
        }
        c0053pg.d = i;
        return MessageNano.toByteArray(c0053pg);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0031og.class != obj.getClass()) {
            return false;
        }
        C0031og c0031og = (C0031og) obj;
        return this.b == c0031og.b && this.c == c0031og.c && this.a.equals(c0031og.a) && this.d == c0031og.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        return this.d.hashCode() + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    public final String toString() {
        return "ReferrerInfo{installReferrer='" + this.a + "', referrerClickTimestampSeconds=" + this.b + ", installBeginTimestampSeconds=" + this.c + ", source=" + this.d + '}';
    }

    public C0031og(String str, long j, long j2, EnumC0007ng enumC0007ng) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = enumC0007ng;
    }

    public static EnumC0007ng a(int i) {
        if (i == 1) {
            return EnumC0007ng.c;
        }
        if (i != 2) {
            return EnumC0007ng.b;
        }
        return EnumC0007ng.d;
    }
}
