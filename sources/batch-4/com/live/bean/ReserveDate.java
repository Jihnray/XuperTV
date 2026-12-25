package com.live.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ReserveDate {
    private String monthInfo;
    private String yearInfo;

    public ReserveDate(String str, String str2) {
        k.f(str, "monthInfo");
        k.f(str2, "yearInfo");
        this.monthInfo = str;
        this.yearInfo = str2;
    }

    public final String getMonthInfo() {
        return this.monthInfo;
    }

    public final String getYearInfo() {
        return this.yearInfo;
    }

    public final void setMonthInfo(String str) {
        k.f(str, "<set-?>");
        this.monthInfo = str;
    }

    public final void setYearInfo(String str) {
        k.f(str, "<set-?>");
        this.yearInfo = str;
    }
}
