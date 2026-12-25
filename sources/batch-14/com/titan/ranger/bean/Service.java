package com.titan.ranger.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Service {
    private String main_addr;
    private String service_name;
    private String spare_addr;
    private String tag;

    public static /* synthetic */ Service copy$default(Service service, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = service.service_name;
        }
        if ((i & 2) != 0) {
            str2 = service.main_addr;
        }
        if ((i & 4) != 0) {
            str3 = service.spare_addr;
        }
        if ((i & 8) != 0) {
            str4 = service.tag;
        }
        return service.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.service_name;
    }

    public final String component2() {
        return this.main_addr;
    }

    public final String component3() {
        return this.spare_addr;
    }

    public final String component4() {
        return this.tag;
    }

    public final Service copy(String str, String str2, String str3, String str4) {
        k.f(str, "service_name");
        k.f(str2, "main_addr");
        k.f(str3, "spare_addr");
        k.f(str4, "tag");
        return new Service(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Service)) {
            return false;
        }
        Service service = (Service) obj;
        return k.a(this.service_name, service.service_name) && k.a(this.main_addr, service.main_addr) && k.a(this.spare_addr, service.spare_addr) && k.a(this.tag, service.tag);
    }

    public int hashCode() {
        return (((((this.service_name.hashCode() * 31) + this.main_addr.hashCode()) * 31) + this.spare_addr.hashCode()) * 31) + this.tag.hashCode();
    }

    public String toString() {
        return "Service(service_name=" + this.service_name + ", main_addr=" + this.main_addr + ", spare_addr=" + this.spare_addr + ", tag=" + this.tag + ')';
    }

    public Service(String str, String str2, String str3, String str4) {
        k.f(str, "service_name");
        k.f(str2, "main_addr");
        k.f(str3, "spare_addr");
        k.f(str4, "tag");
        this.service_name = str;
        this.main_addr = str2;
        this.spare_addr = str3;
        this.tag = str4;
    }

    public final String getMain_addr() {
        return this.main_addr;
    }

    public final String getService_name() {
        return this.service_name;
    }

    public final String getSpare_addr() {
        return this.spare_addr;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setMain_addr(String str) {
        k.f(str, "<set-?>");
        this.main_addr = str;
    }

    public final void setService_name(String str) {
        k.f(str, "<set-?>");
        this.service_name = str;
    }

    public final void setSpare_addr(String str) {
        k.f(str, "<set-?>");
        this.spare_addr = str;
    }

    public final void setTag(String str) {
        k.f(str, "<set-?>");
        this.tag = str;
    }
}
