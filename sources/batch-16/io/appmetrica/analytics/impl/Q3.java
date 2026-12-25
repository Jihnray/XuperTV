package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Q3 {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final CounterConfigurationReporterType e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Q3.class != obj.getClass()) {
            return false;
        }
        Q3 q3 = (Q3) obj;
        String str = this.a;
        if (str == null ? q3.a != null : !str.equals(q3.a)) {
            return false;
        }
        if (!this.b.equals(q3.b)) {
            return false;
        }
        Integer num = this.c;
        if (num == null ? q3.c != null : !num.equals(q3.c)) {
            return false;
        }
        String str2 = this.d;
        if (str2 == null ? q3.d == null : str2.equals(q3.d)) {
            return this.e == q3.e;
        }
        return false;
    }

    public static Q3 a(I3 i3) {
        return new Q3(i3.b.getApiKey(), i3.a.a.getAsString("PROCESS_CFG_PACKAGE_NAME"), i3.a.a.getAsInteger("PROCESS_CFG_PROCESS_ID"), i3.a.a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID"), i3.b.getReporterType());
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.b.hashCode() + ((str != null ? str.hashCode() : 0) * 31)) * 31;
        Integer num = this.c;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.d;
        return this.e.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ClientDescription{mApiKey='" + this.a + "', mPackageName='" + this.b + "', mProcessID=" + this.c + ", mProcessSessionID='" + this.d + "', mReporterType=" + this.e + '}';
    }

    public Q3(String str, String str2, Integer num, String str3, CounterConfigurationReporterType counterConfigurationReporterType) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = counterConfigurationReporterType;
    }
}
