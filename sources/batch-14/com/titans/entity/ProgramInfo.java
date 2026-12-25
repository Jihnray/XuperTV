package com.titans.entity;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ProgramInfo implements Serializable {
    private String app_ctx;
    private String buss;
    private long delay;
    private String desc;
    private String lang;
    private String program_code;
    private String quality;
    private List<Sources> sources;
    private long start;
    private long timeout;

    public ProgramInfo(String str, String str2, String str3, String str4, long j, long j2, List<Sources> list, long j3, String str5, String str6) {
        k.f(str, "program_code");
        k.f(str2, "buss");
        k.f(str3, "desc");
        k.f(str4, "quality");
        k.f(list, "sources");
        k.f(str5, "lang");
        k.f(str6, "app_ctx");
        this.program_code = str;
        this.buss = str2;
        this.desc = str3;
        this.quality = str4;
        this.delay = j;
        this.timeout = j2;
        this.sources = list;
        this.start = j3;
        this.lang = str5;
        this.app_ctx = str6;
    }

    public final String component1() {
        return this.program_code;
    }

    public final String component10() {
        return this.app_ctx;
    }

    public final String component2() {
        return this.buss;
    }

    public final String component3() {
        return this.desc;
    }

    public final String component4() {
        return this.quality;
    }

    public final long component5() {
        return this.delay;
    }

    public final long component6() {
        return this.timeout;
    }

    public final List<Sources> component7() {
        return this.sources;
    }

    public final long component8() {
        return this.start;
    }

    public final String component9() {
        return this.lang;
    }

    public final ProgramInfo copy(String str, String str2, String str3, String str4, long j, long j2, List<Sources> list, long j3, String str5, String str6) {
        k.f(str, "program_code");
        k.f(str2, "buss");
        k.f(str3, "desc");
        k.f(str4, "quality");
        k.f(list, "sources");
        k.f(str5, "lang");
        k.f(str6, "app_ctx");
        return new ProgramInfo(str, str2, str3, str4, j, j2, list, j3, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgramInfo)) {
            return false;
        }
        ProgramInfo programInfo = (ProgramInfo) obj;
        return k.a(this.program_code, programInfo.program_code) && k.a(this.buss, programInfo.buss) && k.a(this.desc, programInfo.desc) && k.a(this.quality, programInfo.quality) && this.delay == programInfo.delay && this.timeout == programInfo.timeout && k.a(this.sources, programInfo.sources) && this.start == programInfo.start && k.a(this.lang, programInfo.lang) && k.a(this.app_ctx, programInfo.app_ctx);
    }

    public int hashCode() {
        return (((((((((((((((((this.program_code.hashCode() * 31) + this.buss.hashCode()) * 31) + this.desc.hashCode()) * 31) + this.quality.hashCode()) * 31) + a.a(this.delay)) * 31) + a.a(this.timeout)) * 31) + this.sources.hashCode()) * 31) + a.a(this.start)) * 31) + this.lang.hashCode()) * 31) + this.app_ctx.hashCode();
    }

    public String toString() {
        return "ProgramInfo(program_code=" + this.program_code + ", buss=" + this.buss + ", desc=" + this.desc + ", quality=" + this.quality + ", delay=" + this.delay + ", timeout=" + this.timeout + ", sources=" + this.sources + ", start=" + this.start + ", lang=" + this.lang + ", app_ctx=" + this.app_ctx + ')';
    }

    public final String getApp_ctx() {
        return this.app_ctx;
    }

    public final String getBuss() {
        return this.buss;
    }

    public final long getDelay() {
        return this.delay;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getProgram_code() {
        return this.program_code;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final List<Sources> getSources() {
        return this.sources;
    }

    public final long getStart() {
        return this.start;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final void setApp_ctx(String str) {
        k.f(str, "<set-?>");
        this.app_ctx = str;
    }

    public final void setBuss(String str) {
        k.f(str, "<set-?>");
        this.buss = str;
    }

    public final void setDelay(long j) {
        this.delay = j;
    }

    public final void setDesc(String str) {
        k.f(str, "<set-?>");
        this.desc = str;
    }

    public final void setLang(String str) {
        k.f(str, "<set-?>");
        this.lang = str;
    }

    public final void setProgram_code(String str) {
        k.f(str, "<set-?>");
        this.program_code = str;
    }

    public final void setQuality(String str) {
        k.f(str, "<set-?>");
        this.quality = str;
    }

    public final void setSources(List<Sources> list) {
        k.f(list, "<set-?>");
        this.sources = list;
    }

    public final void setStart(long j) {
        this.start = j;
    }

    public final void setTimeout(long j) {
        this.timeout = j;
    }

    public /* synthetic */ ProgramInfo(String str, String str2, String str3, String str4, long j, long j2, List list, long j3, String str5, String str6, int i, g gVar) {
        this(str, str2, str3, str4, j, j2, list, (i & 128) != 0 ? 0L : j3, (i & 256) != 0 ? "" : str5, str6);
    }
}
