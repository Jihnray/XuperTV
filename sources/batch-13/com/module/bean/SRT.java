package com.module.bean;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SRT {
    private String content;
    private long endTime;
    private String node;
    private long startTime;

    public SRT() {
        this(null, 0L, 0L, null, 15, null);
    }

    public static /* synthetic */ SRT copy$default(SRT srt, String str, long j, long j2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = srt.node;
        }
        if ((i & 2) != 0) {
            j = srt.startTime;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = srt.endTime;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            str2 = srt.content;
        }
        return srt.copy(str, j3, j4, str2);
    }

    public final String component1() {
        return this.node;
    }

    public final long component2() {
        return this.startTime;
    }

    public final long component3() {
        return this.endTime;
    }

    public final String component4() {
        return this.content;
    }

    public final SRT copy(String str, long j, long j2, String str2) {
        k.f(str, "node");
        k.f(str2, "content");
        return new SRT(str, j, j2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SRT)) {
            return false;
        }
        SRT srt = (SRT) obj;
        return k.a(this.node, srt.node) && this.startTime == srt.startTime && this.endTime == srt.endTime && k.a(this.content, srt.content);
    }

    public int hashCode() {
        return (((((this.node.hashCode() * 31) + a.a(this.startTime)) * 31) + a.a(this.endTime)) * 31) + this.content.hashCode();
    }

    public String toString() {
        return "SRT(node=" + this.node + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", content=" + this.content + ')';
    }

    public SRT(String str, long j, long j2, String str2) {
        k.f(str, "node");
        k.f(str2, "content");
        this.node = str;
        this.startTime = j;
        this.endTime = j2;
        this.content = str2;
    }

    public final String getContent() {
        return this.content;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getNode() {
        return this.node;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final void setContent(String str) {
        k.f(str, "<set-?>");
        this.content = str;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setNode(String str) {
        k.f(str, "<set-?>");
        this.node = str;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public /* synthetic */ SRT(String str, long j, long j2, String str2, int i, g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0L : j, (i & 4) == 0 ? j2 : 0L, (i & 8) != 0 ? "" : str2);
    }
}
