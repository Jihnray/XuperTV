package com.titans.entity;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Sources {
    private String auth;
    private String format;
    private String id;
    private String id_code;
    private String lang;
    private String license;
    private String main_addr;
    private String main_addr_code;
    private String media_code;
    private int priority;
    private String quality;
    private String rule_id_code;
    private String spared_addr;
    private String spared_addr_code;
    private String tag;
    private int weight;

    public Sources(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i2, String str14) {
        k.f(str, "media_code");
        k.f(str2, "main_addr");
        k.f(str3, "spared_addr");
        k.f(str4, "auth");
        k.f(str5, "license");
        k.f(str6, "tag");
        k.f(str7, "quality");
        k.f(str8, "main_addr_code");
        k.f(str9, "spared_addr_code");
        k.f(str10, "lang");
        k.f(str11, "id");
        this.priority = i;
        this.media_code = str;
        this.main_addr = str2;
        this.spared_addr = str3;
        this.auth = str4;
        this.license = str5;
        this.tag = str6;
        this.quality = str7;
        this.main_addr_code = str8;
        this.spared_addr_code = str9;
        this.lang = str10;
        this.id = str11;
        this.id_code = str12;
        this.rule_id_code = str13;
        this.weight = i2;
        this.format = str14;
    }

    public final int component1() {
        return this.priority;
    }

    public final String component10() {
        return this.spared_addr_code;
    }

    public final String component11() {
        return this.lang;
    }

    public final String component12() {
        return this.id;
    }

    public final String component13() {
        return this.id_code;
    }

    public final String component14() {
        return this.rule_id_code;
    }

    public final int component15() {
        return this.weight;
    }

    public final String component16() {
        return this.format;
    }

    public final String component2() {
        return this.media_code;
    }

    public final String component3() {
        return this.main_addr;
    }

    public final String component4() {
        return this.spared_addr;
    }

    public final String component5() {
        return this.auth;
    }

    public final String component6() {
        return this.license;
    }

    public final String component7() {
        return this.tag;
    }

    public final String component8() {
        return this.quality;
    }

    public final String component9() {
        return this.main_addr_code;
    }

    public final Sources copy(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i2, String str14) {
        k.f(str, "media_code");
        k.f(str2, "main_addr");
        k.f(str3, "spared_addr");
        k.f(str4, "auth");
        k.f(str5, "license");
        k.f(str6, "tag");
        k.f(str7, "quality");
        k.f(str8, "main_addr_code");
        k.f(str9, "spared_addr_code");
        k.f(str10, "lang");
        k.f(str11, "id");
        return new Sources(i, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, i2, str14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Sources)) {
            return false;
        }
        Sources sources = (Sources) obj;
        return this.priority == sources.priority && k.a(this.media_code, sources.media_code) && k.a(this.main_addr, sources.main_addr) && k.a(this.spared_addr, sources.spared_addr) && k.a(this.auth, sources.auth) && k.a(this.license, sources.license) && k.a(this.tag, sources.tag) && k.a(this.quality, sources.quality) && k.a(this.main_addr_code, sources.main_addr_code) && k.a(this.spared_addr_code, sources.spared_addr_code) && k.a(this.lang, sources.lang) && k.a(this.id, sources.id) && k.a(this.id_code, sources.id_code) && k.a(this.rule_id_code, sources.rule_id_code) && this.weight == sources.weight && k.a(this.format, sources.format);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.priority * 31) + this.media_code.hashCode()) * 31) + this.main_addr.hashCode()) * 31) + this.spared_addr.hashCode()) * 31) + this.auth.hashCode()) * 31) + this.license.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.quality.hashCode()) * 31) + this.main_addr_code.hashCode()) * 31) + this.spared_addr_code.hashCode()) * 31) + this.lang.hashCode()) * 31) + this.id.hashCode()) * 31;
        String str = this.id_code;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rule_id_code;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.weight) * 31;
        String str3 = this.format;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "Sources(priority=" + this.priority + ", media_code=" + this.media_code + ", main_addr=" + this.main_addr + ", spared_addr=" + this.spared_addr + ", auth=" + this.auth + ", license=" + this.license + ", tag=" + this.tag + ", quality=" + this.quality + ", main_addr_code=" + this.main_addr_code + ", spared_addr_code=" + this.spared_addr_code + ", lang=" + this.lang + ", id=" + this.id + ", id_code=" + this.id_code + ", rule_id_code=" + this.rule_id_code + ", weight=" + this.weight + ", format=" + this.format + ')';
    }

    public final String getAuth() {
        return this.auth;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getId() {
        return this.id;
    }

    public final String getId_code() {
        return this.id_code;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getLicense() {
        return this.license;
    }

    public final String getMain_addr() {
        return this.main_addr;
    }

    public final String getMain_addr_code() {
        return this.main_addr_code;
    }

    public final String getMedia_code() {
        return this.media_code;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final String getRule_id_code() {
        return this.rule_id_code;
    }

    public final String getSpared_addr() {
        return this.spared_addr;
    }

    public final String getSpared_addr_code() {
        return this.spared_addr_code;
    }

    public final String getTag() {
        return this.tag;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final void setAuth(String str) {
        k.f(str, "<set-?>");
        this.auth = str;
    }

    public final void setFormat(String str) {
        this.format = str;
    }

    public final void setId(String str) {
        k.f(str, "<set-?>");
        this.id = str;
    }

    public final void setId_code(String str) {
        this.id_code = str;
    }

    public final void setLang(String str) {
        k.f(str, "<set-?>");
        this.lang = str;
    }

    public final void setLicense(String str) {
        k.f(str, "<set-?>");
        this.license = str;
    }

    public final void setMain_addr(String str) {
        k.f(str, "<set-?>");
        this.main_addr = str;
    }

    public final void setMain_addr_code(String str) {
        k.f(str, "<set-?>");
        this.main_addr_code = str;
    }

    public final void setMedia_code(String str) {
        k.f(str, "<set-?>");
        this.media_code = str;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setQuality(String str) {
        k.f(str, "<set-?>");
        this.quality = str;
    }

    public final void setRule_id_code(String str) {
        this.rule_id_code = str;
    }

    public final void setSpared_addr(String str) {
        k.f(str, "<set-?>");
        this.spared_addr = str;
    }

    public final void setSpared_addr_code(String str) {
        k.f(str, "<set-?>");
        this.spared_addr_code = str;
    }

    public final void setTag(String str) {
        k.f(str, "<set-?>");
        this.tag = str;
    }

    public final void setWeight(int i) {
        this.weight = i;
    }

    public /* synthetic */ Sources(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i2, String str14, int i3, g gVar) {
        this(i, str, str2, str3, str4, str5, str6, str7, str8, str9, (i3 & 1024) != 0 ? "" : str10, (i3 & 2048) != 0 ? "" : str11, str12, str13, i2, (i3 & 32768) != 0 ? "" : str14);
    }
}
