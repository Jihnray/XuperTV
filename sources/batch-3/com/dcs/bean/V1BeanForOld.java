package com.dcs.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class V1BeanForOld {
    private String s;
    private int status;

    public static /* synthetic */ V1BeanForOld copy$default(V1BeanForOld v1BeanForOld, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = v1BeanForOld.s;
        }
        if ((i2 & 2) != 0) {
            i = v1BeanForOld.status;
        }
        return v1BeanForOld.copy(str, i);
    }

    public final String component1() {
        return this.s;
    }

    public final int component2() {
        return this.status;
    }

    public final V1BeanForOld copy(String str, int i) {
        k.f(str, "s");
        return new V1BeanForOld(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V1BeanForOld)) {
            return false;
        }
        V1BeanForOld v1BeanForOld = (V1BeanForOld) obj;
        return k.a(this.s, v1BeanForOld.s) && this.status == v1BeanForOld.status;
    }

    public int hashCode() {
        return (this.s.hashCode() * 31) + this.status;
    }

    public String toString() {
        return "V1BeanForOld(s=" + this.s + ", status=" + this.status + ')';
    }

    public V1BeanForOld(String str, int i) {
        k.f(str, "s");
        this.s = str;
        this.status = i;
    }

    public final String getS() {
        return this.s;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setS(String str) {
        k.f(str, "<set-?>");
        this.s = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }
}
