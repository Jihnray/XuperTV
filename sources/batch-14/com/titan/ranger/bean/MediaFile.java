package com.titan.ranger.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MediaFile {
    private String auth;
    private String buss;
    private String format;
    private String from;
    private String license;
    private String media;
    private String program;
    private String title;
    private String uri;
    private String volume;

    public final String component1() {
        return this.program;
    }

    public final String component10() {
        return this.uri;
    }

    public final String component2() {
        return this.media;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.buss;
    }

    public final String component5() {
        return this.from;
    }

    public final String component6() {
        return this.volume;
    }

    public final String component7() {
        return this.format;
    }

    public final String component8() {
        return this.auth;
    }

    public final String component9() {
        return this.license;
    }

    public final MediaFile copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        k.f(str, "program");
        k.f(str2, "media");
        k.f(str3, "title");
        k.f(str4, "buss");
        k.f(str5, "from");
        k.f(str6, "volume");
        k.f(str7, "format");
        k.f(str8, "auth");
        k.f(str9, "license");
        k.f(str10, "uri");
        return new MediaFile(str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaFile)) {
            return false;
        }
        MediaFile mediaFile = (MediaFile) obj;
        return k.a(this.program, mediaFile.program) && k.a(this.media, mediaFile.media) && k.a(this.title, mediaFile.title) && k.a(this.buss, mediaFile.buss) && k.a(this.from, mediaFile.from) && k.a(this.volume, mediaFile.volume) && k.a(this.format, mediaFile.format) && k.a(this.auth, mediaFile.auth) && k.a(this.license, mediaFile.license) && k.a(this.uri, mediaFile.uri);
    }

    public int hashCode() {
        return (((((((((((((((((this.program.hashCode() * 31) + this.media.hashCode()) * 31) + this.title.hashCode()) * 31) + this.buss.hashCode()) * 31) + this.from.hashCode()) * 31) + this.volume.hashCode()) * 31) + this.format.hashCode()) * 31) + this.auth.hashCode()) * 31) + this.license.hashCode()) * 31) + this.uri.hashCode();
    }

    public String toString() {
        return "MediaFile(program=" + this.program + ", media=" + this.media + ", title=" + this.title + ", buss=" + this.buss + ", from=" + this.from + ", volume=" + this.volume + ", format=" + this.format + ", auth=" + this.auth + ", license=" + this.license + ", uri=" + this.uri + ')';
    }

    public MediaFile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        k.f(str, "program");
        k.f(str2, "media");
        k.f(str3, "title");
        k.f(str4, "buss");
        k.f(str5, "from");
        k.f(str6, "volume");
        k.f(str7, "format");
        k.f(str8, "auth");
        k.f(str9, "license");
        k.f(str10, "uri");
        this.program = str;
        this.media = str2;
        this.title = str3;
        this.buss = str4;
        this.from = str5;
        this.volume = str6;
        this.format = str7;
        this.auth = str8;
        this.license = str9;
        this.uri = str10;
    }

    public final String getAuth() {
        return this.auth;
    }

    public final String getBuss() {
        return this.buss;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getLicense() {
        return this.license;
    }

    public final String getMedia() {
        return this.media;
    }

    public final String getProgram() {
        return this.program;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getVolume() {
        return this.volume;
    }

    public final void setAuth(String str) {
        k.f(str, "<set-?>");
        this.auth = str;
    }

    public final void setBuss(String str) {
        k.f(str, "<set-?>");
        this.buss = str;
    }

    public final void setFormat(String str) {
        k.f(str, "<set-?>");
        this.format = str;
    }

    public final void setFrom(String str) {
        k.f(str, "<set-?>");
        this.from = str;
    }

    public final void setLicense(String str) {
        k.f(str, "<set-?>");
        this.license = str;
    }

    public final void setMedia(String str) {
        k.f(str, "<set-?>");
        this.media = str;
    }

    public final void setProgram(String str) {
        k.f(str, "<set-?>");
        this.program = str;
    }

    public final void setTitle(String str) {
        k.f(str, "<set-?>");
        this.title = str;
    }

    public final void setUri(String str) {
        k.f(str, "<set-?>");
        this.uri = str;
    }

    public final void setVolume(String str) {
        k.f(str, "<set-?>");
        this.volume = str;
    }
}
