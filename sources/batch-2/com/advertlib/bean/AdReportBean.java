package com.advertlib.bean;

import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AdReportBean {
    private String ad_id;
    private String ad_name;
    private String ad_type;
    private int apk_version;
    private String app_id;
    private int click_times;
    private int display_times;
    private long game_stay_time;
    private long last_update_timestamp;
    private String media_type;
    private String sn;
    private String user_id;
    private String user_name;

    public AdReportBean(String str, String str2, int i, int i2, String str3, String str4, String str5, int i3, String str6, String str7, String str8, long j, long j2) {
        k.f(str, "ad_id");
        k.f(str2, "ad_name");
        k.f(str3, "sn");
        k.f(str4, "user_id");
        k.f(str5, "user_name");
        k.f(str6, "app_id");
        k.f(str7, "media_type");
        k.f(str8, "ad_type");
        this.ad_id = str;
        this.ad_name = str2;
        this.display_times = i;
        this.click_times = i2;
        this.sn = str3;
        this.user_id = str4;
        this.user_name = str5;
        this.apk_version = i3;
        this.app_id = str6;
        this.media_type = str7;
        this.ad_type = str8;
        this.last_update_timestamp = j;
        this.game_stay_time = j2;
    }

    public final String component1() {
        return this.ad_id;
    }

    public final String component10() {
        return this.media_type;
    }

    public final String component11() {
        return this.ad_type;
    }

    public final long component12() {
        return this.last_update_timestamp;
    }

    public final long component13() {
        return this.game_stay_time;
    }

    public final String component2() {
        return this.ad_name;
    }

    public final int component3() {
        return this.display_times;
    }

    public final int component4() {
        return this.click_times;
    }

    public final String component5() {
        return this.sn;
    }

    public final String component6() {
        return this.user_id;
    }

    public final String component7() {
        return this.user_name;
    }

    public final int component8() {
        return this.apk_version;
    }

    public final String component9() {
        return this.app_id;
    }

    public final AdReportBean copy(String str, String str2, int i, int i2, String str3, String str4, String str5, int i3, String str6, String str7, String str8, long j, long j2) {
        k.f(str, "ad_id");
        k.f(str2, "ad_name");
        k.f(str3, "sn");
        k.f(str4, "user_id");
        k.f(str5, "user_name");
        k.f(str6, "app_id");
        k.f(str7, "media_type");
        k.f(str8, "ad_type");
        return new AdReportBean(str, str2, i, i2, str3, str4, str5, i3, str6, str7, str8, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdReportBean)) {
            return false;
        }
        AdReportBean adReportBean = (AdReportBean) obj;
        return k.a(this.ad_id, adReportBean.ad_id) && k.a(this.ad_name, adReportBean.ad_name) && this.display_times == adReportBean.display_times && this.click_times == adReportBean.click_times && k.a(this.sn, adReportBean.sn) && k.a(this.user_id, adReportBean.user_id) && k.a(this.user_name, adReportBean.user_name) && this.apk_version == adReportBean.apk_version && k.a(this.app_id, adReportBean.app_id) && k.a(this.media_type, adReportBean.media_type) && k.a(this.ad_type, adReportBean.ad_type) && this.last_update_timestamp == adReportBean.last_update_timestamp && this.game_stay_time == adReportBean.game_stay_time;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.ad_id.hashCode() * 31) + this.ad_name.hashCode()) * 31) + this.display_times) * 31) + this.click_times) * 31) + this.sn.hashCode()) * 31) + this.user_id.hashCode()) * 31) + this.user_name.hashCode()) * 31) + this.apk_version) * 31) + this.app_id.hashCode()) * 31) + this.media_type.hashCode()) * 31) + this.ad_type.hashCode()) * 31) + a.a(this.last_update_timestamp)) * 31) + a.a(this.game_stay_time);
    }

    public String toString() {
        return "AdReportBean(ad_id=" + this.ad_id + ", ad_name=" + this.ad_name + ", display_times=" + this.display_times + ", click_times=" + this.click_times + ", sn=" + this.sn + ", user_id=" + this.user_id + ", user_name=" + this.user_name + ", apk_version=" + this.apk_version + ", app_id=" + this.app_id + ", media_type=" + this.media_type + ", ad_type=" + this.ad_type + ", last_update_timestamp=" + this.last_update_timestamp + ", game_stay_time=" + this.game_stay_time + ')';
    }

    public final String getAd_id() {
        return this.ad_id;
    }

    public final String getAd_name() {
        return this.ad_name;
    }

    public final String getAd_type() {
        return this.ad_type;
    }

    public final int getApk_version() {
        return this.apk_version;
    }

    public final String getApp_id() {
        return this.app_id;
    }

    public final int getClick_times() {
        return this.click_times;
    }

    public final int getDisplay_times() {
        return this.display_times;
    }

    public final long getGame_stay_time() {
        return this.game_stay_time;
    }

    public final long getLast_update_timestamp() {
        return this.last_update_timestamp;
    }

    public final String getMedia_type() {
        return this.media_type;
    }

    public final String getSn() {
        return this.sn;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public final String getUser_name() {
        return this.user_name;
    }

    public final void setAd_id(String str) {
        k.f(str, "<set-?>");
        this.ad_id = str;
    }

    public final void setAd_name(String str) {
        k.f(str, "<set-?>");
        this.ad_name = str;
    }

    public final void setAd_type(String str) {
        k.f(str, "<set-?>");
        this.ad_type = str;
    }

    public final void setApk_version(int i) {
        this.apk_version = i;
    }

    public final void setApp_id(String str) {
        k.f(str, "<set-?>");
        this.app_id = str;
    }

    public final void setClick_times(int i) {
        this.click_times = i;
    }

    public final void setDisplay_times(int i) {
        this.display_times = i;
    }

    public final void setGame_stay_time(long j) {
        this.game_stay_time = j;
    }

    public final void setLast_update_timestamp(long j) {
        this.last_update_timestamp = j;
    }

    public final void setMedia_type(String str) {
        k.f(str, "<set-?>");
        this.media_type = str;
    }

    public final void setSn(String str) {
        k.f(str, "<set-?>");
        this.sn = str;
    }

    public final void setUser_id(String str) {
        k.f(str, "<set-?>");
        this.user_id = str;
    }

    public final void setUser_name(String str) {
        k.f(str, "<set-?>");
        this.user_name = str;
    }
}
