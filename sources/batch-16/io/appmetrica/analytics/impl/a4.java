package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a4 {
    public final String a;
    public final Integer b;
    public final String c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a4.class != obj.getClass()) {
            return false;
        }
        a4 a4Var = (a4) obj;
        if (!this.a.equals(a4Var.a)) {
            return false;
        }
        Integer num = this.b;
        if (num == null ? a4Var.b != null : !num.equals(a4Var.b)) {
            return false;
        }
        String str = this.c;
        String str2 = a4Var.c;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public a4(String str, Integer num, String str2) {
        this.a = str;
        this.b = num;
        this.c = str2;
    }
}
