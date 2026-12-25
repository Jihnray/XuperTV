package com.dcs.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class V1Data {
    private String apk;
    private String apk_ver;
    private String approve_code;
    private String auth_version;
    private String code;
    private String entry_type;
    private String open_num;
    private String reserve1;
    private String sn;
    private String spkg_ver;
    private int type;
    private String user_id;
    private String user_identity;

    public final String component1() {
        return this.entry_type;
    }

    public final String component10() {
        return this.reserve1;
    }

    public final int component11() {
        return this.type;
    }

    public final String component12() {
        return this.user_id;
    }

    public final String component13() {
        return this.user_identity;
    }

    public final String component2() {
        return this.sn;
    }

    public final String component3() {
        return this.code;
    }

    public final String component4() {
        return this.auth_version;
    }

    public final String component5() {
        return this.approve_code;
    }

    public final String component6() {
        return this.open_num;
    }

    public final String component7() {
        return this.apk;
    }

    public final String component8() {
        return this.apk_ver;
    }

    public final String component9() {
        return this.spkg_ver;
    }

    public final V1Data copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, String str11, String str12) {
        k.f(str, "entry_type");
        k.f(str2, "sn");
        k.f(str3, "code");
        k.f(str4, "auth_version");
        k.f(str7, "apk");
        k.f(str8, "apk_ver");
        k.f(str9, "spkg_ver");
        k.f(str10, "reserve1");
        return new V1Data(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, i, str11, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V1Data)) {
            return false;
        }
        V1Data v1Data = (V1Data) obj;
        return k.a(this.entry_type, v1Data.entry_type) && k.a(this.sn, v1Data.sn) && k.a(this.code, v1Data.code) && k.a(this.auth_version, v1Data.auth_version) && k.a(this.approve_code, v1Data.approve_code) && k.a(this.open_num, v1Data.open_num) && k.a(this.apk, v1Data.apk) && k.a(this.apk_ver, v1Data.apk_ver) && k.a(this.spkg_ver, v1Data.spkg_ver) && k.a(this.reserve1, v1Data.reserve1) && this.type == v1Data.type && k.a(this.user_id, v1Data.user_id) && k.a(this.user_identity, v1Data.user_identity);
    }

    public int hashCode() {
        int iHashCode = ((((((this.entry_type.hashCode() * 31) + this.sn.hashCode()) * 31) + this.code.hashCode()) * 31) + this.auth_version.hashCode()) * 31;
        String str = this.approve_code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.open_num;
        int iHashCode3 = (((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.apk.hashCode()) * 31) + this.apk_ver.hashCode()) * 31) + this.spkg_ver.hashCode()) * 31) + this.reserve1.hashCode()) * 31) + this.type) * 31;
        String str3 = this.user_id;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.user_identity;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "V1Data(entry_type=" + this.entry_type + ", sn=" + this.sn + ", code=" + this.code + ", auth_version=" + this.auth_version + ", approve_code=" + this.approve_code + ", open_num=" + this.open_num + ", apk=" + this.apk + ", apk_ver=" + this.apk_ver + ", spkg_ver=" + this.spkg_ver + ", reserve1=" + this.reserve1 + ", type=" + this.type + ", user_id=" + this.user_id + ", user_identity=" + this.user_identity + ')';
    }

    public V1Data(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, String str11, String str12) {
        k.f(str, "entry_type");
        k.f(str2, "sn");
        k.f(str3, "code");
        k.f(str4, "auth_version");
        k.f(str7, "apk");
        k.f(str8, "apk_ver");
        k.f(str9, "spkg_ver");
        k.f(str10, "reserve1");
        this.entry_type = str;
        this.sn = str2;
        this.code = str3;
        this.auth_version = str4;
        this.approve_code = str5;
        this.open_num = str6;
        this.apk = str7;
        this.apk_ver = str8;
        this.spkg_ver = str9;
        this.reserve1 = str10;
        this.type = i;
        this.user_id = str11;
        this.user_identity = str12;
    }

    public final String getApk() {
        return this.apk;
    }

    public final String getApk_ver() {
        return this.apk_ver;
    }

    public final String getApprove_code() {
        return this.approve_code;
    }

    public final String getAuth_version() {
        return this.auth_version;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getEntry_type() {
        return this.entry_type;
    }

    public final String getOpen_num() {
        return this.open_num;
    }

    public final String getReserve1() {
        return this.reserve1;
    }

    public final String getSn() {
        return this.sn;
    }

    public final String getSpkg_ver() {
        return this.spkg_ver;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public final String getUser_identity() {
        return this.user_identity;
    }

    public final void setApk(String str) {
        k.f(str, "<set-?>");
        this.apk = str;
    }

    public final void setApk_ver(String str) {
        k.f(str, "<set-?>");
        this.apk_ver = str;
    }

    public final void setApprove_code(String str) {
        this.approve_code = str;
    }

    public final void setAuth_version(String str) {
        k.f(str, "<set-?>");
        this.auth_version = str;
    }

    public final void setCode(String str) {
        k.f(str, "<set-?>");
        this.code = str;
    }

    public final void setEntry_type(String str) {
        k.f(str, "<set-?>");
        this.entry_type = str;
    }

    public final void setOpen_num(String str) {
        this.open_num = str;
    }

    public final void setReserve1(String str) {
        k.f(str, "<set-?>");
        this.reserve1 = str;
    }

    public final void setSn(String str) {
        k.f(str, "<set-?>");
        this.sn = str;
    }

    public final void setSpkg_ver(String str) {
        k.f(str, "<set-?>");
        this.spkg_ver = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUser_id(String str) {
        this.user_id = str;
    }

    public final void setUser_identity(String str) {
        this.user_identity = str;
    }
}
