package com.bigbee.bean.request;

import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class CustomizeEventBean implements Serializable {
    private String appVer;
    private String eid;
    private long et;
    private ArrayList<EventNameValueBean> parameter;
    private long st;
    private String sysVer;

    public final String component1() {
        return this.eid;
    }

    public final String component2() {
        return this.appVer;
    }

    public final String component3() {
        return this.sysVer;
    }

    public final long component4() {
        return this.st;
    }

    public final long component5() {
        return this.et;
    }

    public final ArrayList<EventNameValueBean> component6() {
        return this.parameter;
    }

    public final CustomizeEventBean copy(String str, String str2, String str3, long j, long j2, ArrayList<EventNameValueBean> arrayList) {
        k.f(str, "eid");
        k.f(str2, "appVer");
        return new CustomizeEventBean(str, str2, str3, j, j2, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomizeEventBean)) {
            return false;
        }
        CustomizeEventBean customizeEventBean = (CustomizeEventBean) obj;
        return k.a(this.eid, customizeEventBean.eid) && k.a(this.appVer, customizeEventBean.appVer) && k.a(this.sysVer, customizeEventBean.sysVer) && this.st == customizeEventBean.st && this.et == customizeEventBean.et && k.a(this.parameter, customizeEventBean.parameter);
    }

    public int hashCode() {
        int iHashCode = ((this.eid.hashCode() * 31) + this.appVer.hashCode()) * 31;
        String str = this.sysVer;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + a.a(this.st)) * 31) + a.a(this.et)) * 31;
        ArrayList<EventNameValueBean> arrayList = this.parameter;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "CustomizeEventBean(eid=" + this.eid + ", appVer=" + this.appVer + ", sysVer=" + this.sysVer + ", st=" + this.st + ", et=" + this.et + ", parameter=" + this.parameter + ')';
    }

    public CustomizeEventBean(String str, String str2, String str3, long j, long j2, ArrayList<EventNameValueBean> arrayList) {
        k.f(str, "eid");
        k.f(str2, "appVer");
        this.eid = str;
        this.appVer = str2;
        this.sysVer = str3;
        this.st = j;
        this.et = j2;
        this.parameter = arrayList;
    }

    public final String getAppVer() {
        return this.appVer;
    }

    public final String getEid() {
        return this.eid;
    }

    public final long getEt() {
        return this.et;
    }

    public final ArrayList<EventNameValueBean> getParameter() {
        return this.parameter;
    }

    public final long getSt() {
        return this.st;
    }

    public final String getSysVer() {
        return this.sysVer;
    }

    public final void setAppVer(String str) {
        k.f(str, "<set-?>");
        this.appVer = str;
    }

    public final void setEid(String str) {
        k.f(str, "<set-?>");
        this.eid = str;
    }

    public final void setEt(long j) {
        this.et = j;
    }

    public final void setParameter(ArrayList<EventNameValueBean> arrayList) {
        this.parameter = arrayList;
    }

    public final void setSt(long j) {
        this.st = j;
    }

    public final void setSysVer(String str) {
        this.sysVer = str;
    }
}
