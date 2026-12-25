package com.titan.ranger.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Media {
    private String format;
    private String lang;
    private String license;
    private String name;
    private String quality;
    private String vcodec;
    private String volume;

    public static /* synthetic */ Media copy$default(Media media, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = media.name;
        }
        if ((i & 2) != 0) {
            str2 = media.license;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = media.lang;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = media.quality;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = media.vcodec;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = media.format;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = media.volume;
        }
        return media.copy(str, str8, str9, str10, str11, str12, str7);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.license;
    }

    public final String component3() {
        return this.lang;
    }

    public final String component4() {
        return this.quality;
    }

    public final String component5() {
        return this.vcodec;
    }

    public final String component6() {
        return this.format;
    }

    public final String component7() {
        return this.volume;
    }

    public final Media copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        k.f(str, "name");
        k.f(str2, "license");
        k.f(str3, "lang");
        k.f(str4, "quality");
        k.f(str5, "vcodec");
        k.f(str6, "format");
        k.f(str7, "volume");
        return new Media(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Media)) {
            return false;
        }
        Media media = (Media) obj;
        return k.a(this.name, media.name) && k.a(this.license, media.license) && k.a(this.lang, media.lang) && k.a(this.quality, media.quality) && k.a(this.vcodec, media.vcodec) && k.a(this.format, media.format) && k.a(this.volume, media.volume);
    }

    public int hashCode() {
        return (((((((((((this.name.hashCode() * 31) + this.license.hashCode()) * 31) + this.lang.hashCode()) * 31) + this.quality.hashCode()) * 31) + this.vcodec.hashCode()) * 31) + this.format.hashCode()) * 31) + this.volume.hashCode();
    }

    public String toString() {
        return "Media(name=" + this.name + ", license=" + this.license + ", lang=" + this.lang + ", quality=" + this.quality + ", vcodec=" + this.vcodec + ", format=" + this.format + ", volume=" + this.volume + ')';
    }

    public Media(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        k.f(str, "name");
        k.f(str2, "license");
        k.f(str3, "lang");
        k.f(str4, "quality");
        k.f(str5, "vcodec");
        k.f(str6, "format");
        k.f(str7, "volume");
        this.name = str;
        this.license = str2;
        this.lang = str3;
        this.quality = str4;
        this.vcodec = str5;
        this.format = str6;
        this.volume = str7;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getLicense() {
        return this.license;
    }

    public final String getName() {
        return this.name;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final String getVcodec() {
        return this.vcodec;
    }

    public final String getVolume() {
        return this.volume;
    }

    public final void setFormat(String str) {
        k.f(str, "<set-?>");
        this.format = str;
    }

    public final void setLang(String str) {
        k.f(str, "<set-?>");
        this.lang = str;
    }

    public final void setLicense(String str) {
        k.f(str, "<set-?>");
        this.license = str;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setQuality(String str) {
        k.f(str, "<set-?>");
        this.quality = str;
    }

    public final void setVcodec(String str) {
        k.f(str, "<set-?>");
        this.vcodec = str;
    }

    public final void setVolume(String str) {
        k.f(str, "<set-?>");
        this.volume = str;
    }
}
