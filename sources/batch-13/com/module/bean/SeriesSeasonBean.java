package com.module.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SeriesSeasonBean {
    private String name;
    private String season;

    public static /* synthetic */ SeriesSeasonBean copy$default(SeriesSeasonBean seriesSeasonBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = seriesSeasonBean.name;
        }
        if ((i & 2) != 0) {
            str2 = seriesSeasonBean.season;
        }
        return seriesSeasonBean.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.season;
    }

    public final SeriesSeasonBean copy(String str, String str2) {
        k.f(str, "name");
        k.f(str2, "season");
        return new SeriesSeasonBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeriesSeasonBean)) {
            return false;
        }
        SeriesSeasonBean seriesSeasonBean = (SeriesSeasonBean) obj;
        return k.a(this.name, seriesSeasonBean.name) && k.a(this.season, seriesSeasonBean.season);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.season.hashCode();
    }

    public String toString() {
        return "SeriesSeasonBean(name=" + this.name + ", season=" + this.season + ')';
    }

    public SeriesSeasonBean(String str, String str2) {
        k.f(str, "name");
        k.f(str2, "season");
        this.name = str;
        this.season = str2;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSeason() {
        return this.season;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setSeason(String str) {
        k.f(str, "<set-?>");
        this.season = str;
    }
}
