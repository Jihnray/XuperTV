package com.bigbee.bean.request;

import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class PlaySourceDetail {
    private String data;
    private String event;
    private String from;
    private long st;

    public static /* synthetic */ PlaySourceDetail copy$default(PlaySourceDetail playSourceDetail, long j, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = playSourceDetail.st;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = playSourceDetail.event;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = playSourceDetail.data;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = playSourceDetail.from;
        }
        return playSourceDetail.copy(j2, str4, str5, str3);
    }

    public final long component1() {
        return this.st;
    }

    public final String component2() {
        return this.event;
    }

    public final String component3() {
        return this.data;
    }

    public final String component4() {
        return this.from;
    }

    public final PlaySourceDetail copy(long j, String str, String str2, String str3) {
        k.f(str, "event");
        k.f(str2, "data");
        return new PlaySourceDetail(j, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaySourceDetail)) {
            return false;
        }
        PlaySourceDetail playSourceDetail = (PlaySourceDetail) obj;
        return this.st == playSourceDetail.st && k.a(this.event, playSourceDetail.event) && k.a(this.data, playSourceDetail.data) && k.a(this.from, playSourceDetail.from);
    }

    public int hashCode() {
        int iA = ((((a.a(this.st) * 31) + this.event.hashCode()) * 31) + this.data.hashCode()) * 31;
        String str = this.from;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PlaySourceDetail(st=" + this.st + ", event=" + this.event + ", data=" + this.data + ", from=" + this.from + ')';
    }

    public PlaySourceDetail(long j, String str, String str2, String str3) {
        k.f(str, "event");
        k.f(str2, "data");
        this.st = j;
        this.event = str;
        this.data = str2;
        this.from = str3;
    }

    public final String getData() {
        return this.data;
    }

    public final String getEvent() {
        return this.event;
    }

    public final String getFrom() {
        return this.from;
    }

    public final long getSt() {
        return this.st;
    }

    public final void setData(String str) {
        k.f(str, "<set-?>");
        this.data = str;
    }

    public final void setEvent(String str) {
        k.f(str, "<set-?>");
        this.event = str;
    }

    public final void setFrom(String str) {
        this.from = str;
    }

    public final void setSt(long j) {
        this.st = j;
    }
}
