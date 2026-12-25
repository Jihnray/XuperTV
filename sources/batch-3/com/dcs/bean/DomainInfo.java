package com.dcs.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class DomainInfo {
    private final int domainType;
    private final String first;
    private final String second;

    public static /* synthetic */ DomainInfo copy$default(DomainInfo domainInfo, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = domainInfo.first;
        }
        if ((i2 & 2) != 0) {
            str2 = domainInfo.second;
        }
        if ((i2 & 4) != 0) {
            i = domainInfo.domainType;
        }
        return domainInfo.copy(str, str2, i);
    }

    public final String component1() {
        return this.first;
    }

    public final String component2() {
        return this.second;
    }

    public final int component3() {
        return this.domainType;
    }

    public final DomainInfo copy(String str, String str2, int i) {
        k.f(str, "first");
        k.f(str2, "second");
        return new DomainInfo(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DomainInfo)) {
            return false;
        }
        DomainInfo domainInfo = (DomainInfo) obj;
        return k.a(this.first, domainInfo.first) && k.a(this.second, domainInfo.second) && this.domainType == domainInfo.domainType;
    }

    public int hashCode() {
        return (((this.first.hashCode() * 31) + this.second.hashCode()) * 31) + this.domainType;
    }

    public String toString() {
        return "DomainInfo(first=" + this.first + ", second=" + this.second + ", domainType=" + this.domainType + ')';
    }

    public DomainInfo(String str, String str2, int i) {
        k.f(str, "first");
        k.f(str2, "second");
        this.first = str;
        this.second = str2;
        this.domainType = i;
    }

    public final int getDomainType() {
        return this.domainType;
    }

    public final String getFirst() {
        return this.first;
    }

    public final String getSecond() {
        return this.second;
    }
}
