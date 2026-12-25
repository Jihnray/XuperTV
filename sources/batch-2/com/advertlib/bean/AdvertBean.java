package com.advertlib.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AdvertBean {
    private String ad_version;
    private String apk_versioncode;
    private String channel;
    private String os_version;
    private String osd_language;
    private String pic_suport;
    private String pkg;
    private String platform;
    private String sn;
    private String user_id;
    private String user_name;
    private String video_suport;

    public final String component1() {
        return this.platform;
    }

    public final String component10() {
        return this.channel;
    }

    public final String component11() {
        return this.user_name;
    }

    public final String component12() {
        return this.user_id;
    }

    public final String component2() {
        return this.os_version;
    }

    public final String component3() {
        return this.ad_version;
    }

    public final String component4() {
        return this.sn;
    }

    public final String component5() {
        return this.osd_language;
    }

    public final String component6() {
        return this.pic_suport;
    }

    public final String component7() {
        return this.video_suport;
    }

    public final String component8() {
        return this.pkg;
    }

    public final String component9() {
        return this.apk_versioncode;
    }

    public final AdvertBean copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        k.f(str, "platform");
        k.f(str2, "os_version");
        k.f(str3, "ad_version");
        k.f(str4, "sn");
        k.f(str5, "osd_language");
        k.f(str6, "pic_suport");
        k.f(str7, "video_suport");
        k.f(str8, "pkg");
        k.f(str9, "apk_versioncode");
        k.f(str10, "channel");
        k.f(str11, "user_name");
        k.f(str12, "user_id");
        return new AdvertBean(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdvertBean)) {
            return false;
        }
        AdvertBean advertBean = (AdvertBean) obj;
        return k.a(this.platform, advertBean.platform) && k.a(this.os_version, advertBean.os_version) && k.a(this.ad_version, advertBean.ad_version) && k.a(this.sn, advertBean.sn) && k.a(this.osd_language, advertBean.osd_language) && k.a(this.pic_suport, advertBean.pic_suport) && k.a(this.video_suport, advertBean.video_suport) && k.a(this.pkg, advertBean.pkg) && k.a(this.apk_versioncode, advertBean.apk_versioncode) && k.a(this.channel, advertBean.channel) && k.a(this.user_name, advertBean.user_name) && k.a(this.user_id, advertBean.user_id);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.platform.hashCode() * 31) + this.os_version.hashCode()) * 31) + this.ad_version.hashCode()) * 31) + this.sn.hashCode()) * 31) + this.osd_language.hashCode()) * 31) + this.pic_suport.hashCode()) * 31) + this.video_suport.hashCode()) * 31) + this.pkg.hashCode()) * 31) + this.apk_versioncode.hashCode()) * 31) + this.channel.hashCode()) * 31) + this.user_name.hashCode()) * 31) + this.user_id.hashCode();
    }

    public String toString() {
        return "AdvertBean(platform=" + this.platform + ", os_version=" + this.os_version + ", ad_version=" + this.ad_version + ", sn=" + this.sn + ", osd_language=" + this.osd_language + ", pic_suport=" + this.pic_suport + ", video_suport=" + this.video_suport + ", pkg=" + this.pkg + ", apk_versioncode=" + this.apk_versioncode + ", channel=" + this.channel + ", user_name=" + this.user_name + ", user_id=" + this.user_id + ')';
    }

    public AdvertBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        k.f(str, "platform");
        k.f(str2, "os_version");
        k.f(str3, "ad_version");
        k.f(str4, "sn");
        k.f(str5, "osd_language");
        k.f(str6, "pic_suport");
        k.f(str7, "video_suport");
        k.f(str8, "pkg");
        k.f(str9, "apk_versioncode");
        k.f(str10, "channel");
        k.f(str11, "user_name");
        k.f(str12, "user_id");
        this.platform = str;
        this.os_version = str2;
        this.ad_version = str3;
        this.sn = str4;
        this.osd_language = str5;
        this.pic_suport = str6;
        this.video_suport = str7;
        this.pkg = str8;
        this.apk_versioncode = str9;
        this.channel = str10;
        this.user_name = str11;
        this.user_id = str12;
    }

    public final String getAd_version() {
        return this.ad_version;
    }

    public final String getApk_versioncode() {
        return this.apk_versioncode;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final String getOs_version() {
        return this.os_version;
    }

    public final String getOsd_language() {
        return this.osd_language;
    }

    public final String getPic_suport() {
        return this.pic_suport;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final String getPlatform() {
        return this.platform;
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

    public final String getVideo_suport() {
        return this.video_suport;
    }

    public final void setAd_version(String str) {
        k.f(str, "<set-?>");
        this.ad_version = str;
    }

    public final void setApk_versioncode(String str) {
        k.f(str, "<set-?>");
        this.apk_versioncode = str;
    }

    public final void setChannel(String str) {
        k.f(str, "<set-?>");
        this.channel = str;
    }

    public final void setOs_version(String str) {
        k.f(str, "<set-?>");
        this.os_version = str;
    }

    public final void setOsd_language(String str) {
        k.f(str, "<set-?>");
        this.osd_language = str;
    }

    public final void setPic_suport(String str) {
        k.f(str, "<set-?>");
        this.pic_suport = str;
    }

    public final void setPkg(String str) {
        k.f(str, "<set-?>");
        this.pkg = str;
    }

    public final void setPlatform(String str) {
        k.f(str, "<set-?>");
        this.platform = str;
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

    public final void setVideo_suport(String str) {
        k.f(str, "<set-?>");
        this.video_suport = str;
    }
}
