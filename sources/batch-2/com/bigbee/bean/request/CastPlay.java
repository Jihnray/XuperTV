package com.bigbee.bean.request;

import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class CastPlay {
    private String buss;
    private String cast_ver;
    private Device1 device;
    private long duration;
    private String encode;
    private String episode;
    private long err;
    private String err_msg;
    private String format;
    private String host;
    private int httping_err;
    private String lang;
    private String media;
    private long prepare_spent;
    private String program;
    private String quality;
    private String session;
    private String title;

    public CastPlay(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, long j, long j2, Device1 device1, long j3, String str12, String str13, int i) {
        k.f(str, "cast_ver");
        k.f(str2, "program");
        k.f(str3, "title");
        k.f(str4, "episode");
        k.f(str5, "buss");
        k.f(str6, "media");
        k.f(str7, "format");
        k.f(str8, "encode");
        k.f(str9, "quality");
        k.f(str10, "lang");
        k.f(str11, "session");
        k.f(device1, "device");
        k.f(str12, "err_msg");
        k.f(str13, "host");
        this.cast_ver = str;
        this.program = str2;
        this.title = str3;
        this.episode = str4;
        this.buss = str5;
        this.media = str6;
        this.format = str7;
        this.encode = str8;
        this.quality = str9;
        this.lang = str10;
        this.session = str11;
        this.duration = j;
        this.prepare_spent = j2;
        this.device = device1;
        this.err = j3;
        this.err_msg = str12;
        this.host = str13;
        this.httping_err = i;
    }

    public final String component1() {
        return this.cast_ver;
    }

    public final String component10() {
        return this.lang;
    }

    public final String component11() {
        return this.session;
    }

    public final long component12() {
        return this.duration;
    }

    public final long component13() {
        return this.prepare_spent;
    }

    public final Device1 component14() {
        return this.device;
    }

    public final long component15() {
        return this.err;
    }

    public final String component16() {
        return this.err_msg;
    }

    public final String component17() {
        return this.host;
    }

    public final int component18() {
        return this.httping_err;
    }

    public final String component2() {
        return this.program;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.episode;
    }

    public final String component5() {
        return this.buss;
    }

    public final String component6() {
        return this.media;
    }

    public final String component7() {
        return this.format;
    }

    public final String component8() {
        return this.encode;
    }

    public final String component9() {
        return this.quality;
    }

    public final CastPlay copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, long j, long j2, Device1 device1, long j3, String str12, String str13, int i) {
        k.f(str, "cast_ver");
        k.f(str2, "program");
        k.f(str3, "title");
        k.f(str4, "episode");
        k.f(str5, "buss");
        k.f(str6, "media");
        k.f(str7, "format");
        k.f(str8, "encode");
        k.f(str9, "quality");
        k.f(str10, "lang");
        k.f(str11, "session");
        k.f(device1, "device");
        k.f(str12, "err_msg");
        k.f(str13, "host");
        return new CastPlay(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, j, j2, device1, j3, str12, str13, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CastPlay)) {
            return false;
        }
        CastPlay castPlay = (CastPlay) obj;
        return k.a(this.cast_ver, castPlay.cast_ver) && k.a(this.program, castPlay.program) && k.a(this.title, castPlay.title) && k.a(this.episode, castPlay.episode) && k.a(this.buss, castPlay.buss) && k.a(this.media, castPlay.media) && k.a(this.format, castPlay.format) && k.a(this.encode, castPlay.encode) && k.a(this.quality, castPlay.quality) && k.a(this.lang, castPlay.lang) && k.a(this.session, castPlay.session) && this.duration == castPlay.duration && this.prepare_spent == castPlay.prepare_spent && k.a(this.device, castPlay.device) && this.err == castPlay.err && k.a(this.err_msg, castPlay.err_msg) && k.a(this.host, castPlay.host) && this.httping_err == castPlay.httping_err;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.cast_ver.hashCode() * 31) + this.program.hashCode()) * 31) + this.title.hashCode()) * 31) + this.episode.hashCode()) * 31) + this.buss.hashCode()) * 31) + this.media.hashCode()) * 31) + this.format.hashCode()) * 31) + this.encode.hashCode()) * 31) + this.quality.hashCode()) * 31) + this.lang.hashCode()) * 31) + this.session.hashCode()) * 31) + a.a(this.duration)) * 31) + a.a(this.prepare_spent)) * 31) + this.device.hashCode()) * 31) + a.a(this.err)) * 31) + this.err_msg.hashCode()) * 31) + this.host.hashCode()) * 31) + this.httping_err;
    }

    public String toString() {
        return "CastPlay(cast_ver=" + this.cast_ver + ", program=" + this.program + ", title=" + this.title + ", episode=" + this.episode + ", buss=" + this.buss + ", media=" + this.media + ", format=" + this.format + ", encode=" + this.encode + ", quality=" + this.quality + ", lang=" + this.lang + ", session=" + this.session + ", duration=" + this.duration + ", prepare_spent=" + this.prepare_spent + ", device=" + this.device + ", err=" + this.err + ", err_msg=" + this.err_msg + ", host=" + this.host + ", httping_err=" + this.httping_err + ')';
    }

    public final String getBuss() {
        return this.buss;
    }

    public final String getCast_ver() {
        return this.cast_ver;
    }

    public final Device1 getDevice() {
        return this.device;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getEncode() {
        return this.encode;
    }

    public final String getEpisode() {
        return this.episode;
    }

    public final long getErr() {
        return this.err;
    }

    public final String getErr_msg() {
        return this.err_msg;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getHttping_err() {
        return this.httping_err;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getMedia() {
        return this.media;
    }

    public final long getPrepare_spent() {
        return this.prepare_spent;
    }

    public final String getProgram() {
        return this.program;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final String getSession() {
        return this.session;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setBuss(String str) {
        k.f(str, "<set-?>");
        this.buss = str;
    }

    public final void setCast_ver(String str) {
        k.f(str, "<set-?>");
        this.cast_ver = str;
    }

    public final void setDevice(Device1 device1) {
        k.f(device1, "<set-?>");
        this.device = device1;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEncode(String str) {
        k.f(str, "<set-?>");
        this.encode = str;
    }

    public final void setEpisode(String str) {
        k.f(str, "<set-?>");
        this.episode = str;
    }

    public final void setErr(long j) {
        this.err = j;
    }

    public final void setErr_msg(String str) {
        k.f(str, "<set-?>");
        this.err_msg = str;
    }

    public final void setFormat(String str) {
        k.f(str, "<set-?>");
        this.format = str;
    }

    public final void setHost(String str) {
        k.f(str, "<set-?>");
        this.host = str;
    }

    public final void setHttping_err(int i) {
        this.httping_err = i;
    }

    public final void setLang(String str) {
        k.f(str, "<set-?>");
        this.lang = str;
    }

    public final void setMedia(String str) {
        k.f(str, "<set-?>");
        this.media = str;
    }

    public final void setPrepare_spent(long j) {
        this.prepare_spent = j;
    }

    public final void setProgram(String str) {
        k.f(str, "<set-?>");
        this.program = str;
    }

    public final void setQuality(String str) {
        k.f(str, "<set-?>");
        this.quality = str;
    }

    public final void setSession(String str) {
        k.f(str, "<set-?>");
        this.session = str;
    }

    public final void setTitle(String str) {
        k.f(str, "<set-?>");
        this.title = str;
    }
}
