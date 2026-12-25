package com.bigbee.bean.request;

import java.io.Serializable;
import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AppBean implements Serializable {
    private String appVer;
    private long et;
    private long st;
    private String sysVer;
    private String tag;
    private String uid;
    private String uname;

    public final String component1() {
        return this.appVer;
    }

    public final String component2() {
        return this.sysVer;
    }

    public final String component3() {
        return this.uid;
    }

    public final String component4() {
        return this.uname;
    }

    public final long component5() {
        return this.st;
    }

    public final long component6() {
        return this.et;
    }

    public final String component7() {
        return this.tag;
    }

    public final AppBean copy(String str, String str2, String str3, String str4, long j, long j2, String str5) {
        k.f(str, "appVer");
        k.f(str5, "tag");
        return new AppBean(str, str2, str3, str4, j, j2, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBean)) {
            return false;
        }
        AppBean appBean = (AppBean) obj;
        return k.a(this.appVer, appBean.appVer) && k.a(this.sysVer, appBean.sysVer) && k.a(this.uid, appBean.uid) && k.a(this.uname, appBean.uname) && this.st == appBean.st && this.et == appBean.et && k.a(this.tag, appBean.tag);
    }

    public int hashCode() {
        int iHashCode = this.appVer.hashCode() * 31;
        String str = this.sysVer;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.uid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uname;
        return ((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + a.a(this.st)) * 31) + a.a(this.et)) * 31) + this.tag.hashCode();
    }

    public String toString() {
        return "AppBean(appVer=" + this.appVer + ", sysVer=" + this.sysVer + ", uid=" + this.uid + ", uname=" + this.uname + ", st=" + this.st + ", et=" + this.et + ", tag=" + this.tag + ')';
    }

    public AppBean(String str, String str2, String str3, String str4, long j, long j2, String str5) {
        k.f(str, "appVer");
        k.f(str5, "tag");
        this.appVer = str;
        this.sysVer = str2;
        this.uid = str3;
        this.uname = str4;
        this.st = j;
        this.et = j2;
        this.tag = str5;
    }

    public final String getAppVer() {
        return this.appVer;
    }

    public final long getEt() {
        return this.et;
    }

    public final long getSt() {
        return this.st;
    }

    public final String getSysVer() {
        return this.sysVer;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getUname() {
        return this.uname;
    }

    public final void setAppVer(String str) {
        k.f(str, "<set-?>");
        this.appVer = str;
    }

    public final void setEt(long j) {
        this.et = j;
    }

    public final void setSt(long j) {
        this.st = j;
    }

    public final void setSysVer(String str) {
        this.sysVer = str;
    }

    public final void setTag(String str) {
        k.f(str, "<set-?>");
        this.tag = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setUname(String str) {
        this.uname = str;
    }
}
