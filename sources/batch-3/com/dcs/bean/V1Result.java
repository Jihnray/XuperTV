package com.dcs.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class V1Result {
    private String log;

    public static /* synthetic */ V1Result copy$default(V1Result v1Result, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v1Result.log;
        }
        return v1Result.copy(str);
    }

    public final String component1() {
        return this.log;
    }

    public final V1Result copy(String str) {
        k.f(str, "log");
        return new V1Result(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof V1Result) && k.a(this.log, ((V1Result) obj).log);
    }

    public int hashCode() {
        return this.log.hashCode();
    }

    public String toString() {
        return "V1Result(log=" + this.log + ')';
    }

    public V1Result(String str) {
        k.f(str, "log");
        this.log = str;
    }

    public final String getLog() {
        return this.log;
    }

    public final void setLog(String str) {
        k.f(str, "<set-?>");
        this.log = str;
    }
}
