package com.titan.ranger.bean;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Entry {
    private List<String> auths;
    private String buss;
    private int enable;
    private String gslb_params;
    private String main_addr;
    private String main_addr_code;
    private String name;
    private int priority;
    private String redirect;
    private String sign_type;
    private String spare_addr;
    private String spare_addr_code;
    private String strategy;
    private String tag;

    public final String component1() {
        return this.name;
    }

    public final String component10() {
        return this.sign_type;
    }

    public final int component11() {
        return this.priority;
    }

    public final int component12() {
        return this.enable;
    }

    public final List<String> component13() {
        return this.auths;
    }

    public final String component14() {
        return this.gslb_params;
    }

    public final String component2() {
        return this.buss;
    }

    public final String component3() {
        return this.strategy;
    }

    public final String component4() {
        return this.main_addr;
    }

    public final String component5() {
        return this.main_addr_code;
    }

    public final String component6() {
        return this.spare_addr;
    }

    public final String component7() {
        return this.spare_addr_code;
    }

    public final String component8() {
        return this.redirect;
    }

    public final String component9() {
        return this.tag;
    }

    public final Entry copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, List<String> list, String str11) {
        k.f(str, "name");
        k.f(str2, "buss");
        k.f(str3, "strategy");
        k.f(str4, "main_addr");
        k.f(str5, "main_addr_code");
        k.f(str6, "spare_addr");
        k.f(str7, "spare_addr_code");
        k.f(str8, "redirect");
        k.f(str9, "tag");
        k.f(str10, "sign_type");
        k.f(list, "auths");
        k.f(str11, "gslb_params");
        return new Entry(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, i, i2, list, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Entry)) {
            return false;
        }
        Entry entry = (Entry) obj;
        return k.a(this.name, entry.name) && k.a(this.buss, entry.buss) && k.a(this.strategy, entry.strategy) && k.a(this.main_addr, entry.main_addr) && k.a(this.main_addr_code, entry.main_addr_code) && k.a(this.spare_addr, entry.spare_addr) && k.a(this.spare_addr_code, entry.spare_addr_code) && k.a(this.redirect, entry.redirect) && k.a(this.tag, entry.tag) && k.a(this.sign_type, entry.sign_type) && this.priority == entry.priority && this.enable == entry.enable && k.a(this.auths, entry.auths) && k.a(this.gslb_params, entry.gslb_params);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.name.hashCode() * 31) + this.buss.hashCode()) * 31) + this.strategy.hashCode()) * 31) + this.main_addr.hashCode()) * 31) + this.main_addr_code.hashCode()) * 31) + this.spare_addr.hashCode()) * 31) + this.spare_addr_code.hashCode()) * 31) + this.redirect.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.sign_type.hashCode()) * 31) + this.priority) * 31) + this.enable) * 31) + this.auths.hashCode()) * 31) + this.gslb_params.hashCode();
    }

    public String toString() {
        return "Entry(name=" + this.name + ", buss=" + this.buss + ", strategy=" + this.strategy + ", main_addr=" + this.main_addr + ", main_addr_code=" + this.main_addr_code + ", spare_addr=" + this.spare_addr + ", spare_addr_code=" + this.spare_addr_code + ", redirect=" + this.redirect + ", tag=" + this.tag + ", sign_type=" + this.sign_type + ", priority=" + this.priority + ", enable=" + this.enable + ", auths=" + this.auths + ", gslb_params=" + this.gslb_params + ')';
    }

    public Entry(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, List<String> list, String str11) {
        k.f(str, "name");
        k.f(str2, "buss");
        k.f(str3, "strategy");
        k.f(str4, "main_addr");
        k.f(str5, "main_addr_code");
        k.f(str6, "spare_addr");
        k.f(str7, "spare_addr_code");
        k.f(str8, "redirect");
        k.f(str9, "tag");
        k.f(str10, "sign_type");
        k.f(list, "auths");
        k.f(str11, "gslb_params");
        this.name = str;
        this.buss = str2;
        this.strategy = str3;
        this.main_addr = str4;
        this.main_addr_code = str5;
        this.spare_addr = str6;
        this.spare_addr_code = str7;
        this.redirect = str8;
        this.tag = str9;
        this.sign_type = str10;
        this.priority = i;
        this.enable = i2;
        this.auths = list;
        this.gslb_params = str11;
    }

    public final List<String> getAuths() {
        return this.auths;
    }

    public final String getBuss() {
        return this.buss;
    }

    public final int getEnable() {
        return this.enable;
    }

    public final String getGslb_params() {
        return this.gslb_params;
    }

    public final String getMain_addr() {
        return this.main_addr;
    }

    public final String getMain_addr_code() {
        return this.main_addr_code;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getRedirect() {
        return this.redirect;
    }

    public final String getSign_type() {
        return this.sign_type;
    }

    public final String getSpare_addr() {
        return this.spare_addr;
    }

    public final String getSpare_addr_code() {
        return this.spare_addr_code;
    }

    public final String getStrategy() {
        return this.strategy;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setAuths(List<String> list) {
        k.f(list, "<set-?>");
        this.auths = list;
    }

    public final void setBuss(String str) {
        k.f(str, "<set-?>");
        this.buss = str;
    }

    public final void setEnable(int i) {
        this.enable = i;
    }

    public final void setGslb_params(String str) {
        k.f(str, "<set-?>");
        this.gslb_params = str;
    }

    public final void setMain_addr(String str) {
        k.f(str, "<set-?>");
        this.main_addr = str;
    }

    public final void setMain_addr_code(String str) {
        k.f(str, "<set-?>");
        this.main_addr_code = str;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setRedirect(String str) {
        k.f(str, "<set-?>");
        this.redirect = str;
    }

    public final void setSign_type(String str) {
        k.f(str, "<set-?>");
        this.sign_type = str;
    }

    public final void setSpare_addr(String str) {
        k.f(str, "<set-?>");
        this.spare_addr = str;
    }

    public final void setSpare_addr_code(String str) {
        k.f(str, "<set-?>");
        this.spare_addr_code = str;
    }

    public final void setStrategy(String str) {
        k.f(str, "<set-?>");
        this.strategy = str;
    }

    public final void setTag(String str) {
        k.f(str, "<set-?>");
        this.tag = str;
    }
}
