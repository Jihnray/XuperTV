package com.titan.ranger.bean;

import java.util.List;
import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Program {
    private String buss;
    private String cause;
    private String episode;
    private String from;
    private String media;
    private List<Media> medias;
    private String name;
    private long start;
    private String title;

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.buss;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.episode;
    }

    public final String component5() {
        return this.from;
    }

    public final String component6() {
        return this.cause;
    }

    public final List<Media> component7() {
        return this.medias;
    }

    public final String component8() {
        return this.media;
    }

    public final long component9() {
        return this.start;
    }

    public final Program copy(String str, String str2, String str3, String str4, String str5, String str6, List<Media> list, String str7, long j) {
        k.f(str, "name");
        k.f(str2, "buss");
        k.f(str3, "title");
        k.f(str4, "episode");
        k.f(str5, "from");
        k.f(str6, "cause");
        k.f(list, "medias");
        k.f(str7, "media");
        return new Program(str, str2, str3, str4, str5, str6, list, str7, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Program)) {
            return false;
        }
        Program program = (Program) obj;
        return k.a(this.name, program.name) && k.a(this.buss, program.buss) && k.a(this.title, program.title) && k.a(this.episode, program.episode) && k.a(this.from, program.from) && k.a(this.cause, program.cause) && k.a(this.medias, program.medias) && k.a(this.media, program.media) && this.start == program.start;
    }

    public int hashCode() {
        return (((((((((((((((this.name.hashCode() * 31) + this.buss.hashCode()) * 31) + this.title.hashCode()) * 31) + this.episode.hashCode()) * 31) + this.from.hashCode()) * 31) + this.cause.hashCode()) * 31) + this.medias.hashCode()) * 31) + this.media.hashCode()) * 31) + a.a(this.start);
    }

    public String toString() {
        return "Program(name=" + this.name + ", buss=" + this.buss + ", title=" + this.title + ", episode=" + this.episode + ", from=" + this.from + ", cause=" + this.cause + ", medias=" + this.medias + ", media=" + this.media + ", start=" + this.start + ')';
    }

    public Program(String str, String str2, String str3, String str4, String str5, String str6, List<Media> list, String str7, long j) {
        k.f(str, "name");
        k.f(str2, "buss");
        k.f(str3, "title");
        k.f(str4, "episode");
        k.f(str5, "from");
        k.f(str6, "cause");
        k.f(list, "medias");
        k.f(str7, "media");
        this.name = str;
        this.buss = str2;
        this.title = str3;
        this.episode = str4;
        this.from = str5;
        this.cause = str6;
        this.medias = list;
        this.media = str7;
        this.start = j;
    }

    public final String getBuss() {
        return this.buss;
    }

    public final String getCause() {
        return this.cause;
    }

    public final String getEpisode() {
        return this.episode;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getMedia() {
        return this.media;
    }

    public final List<Media> getMedias() {
        return this.medias;
    }

    public final String getName() {
        return this.name;
    }

    public final long getStart() {
        return this.start;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setBuss(String str) {
        k.f(str, "<set-?>");
        this.buss = str;
    }

    public final void setCause(String str) {
        k.f(str, "<set-?>");
        this.cause = str;
    }

    public final void setEpisode(String str) {
        k.f(str, "<set-?>");
        this.episode = str;
    }

    public final void setFrom(String str) {
        k.f(str, "<set-?>");
        this.from = str;
    }

    public final void setMedia(String str) {
        k.f(str, "<set-?>");
        this.media = str;
    }

    public final void setMedias(List<Media> list) {
        k.f(list, "<set-?>");
        this.medias = list;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setStart(long j) {
        this.start = j;
    }

    public final void setTitle(String str) {
        k.f(str, "<set-?>");
        this.title = str;
    }
}
