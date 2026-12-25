package com.titan.ranger.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RangerResult {
    private int err;
    private String res;

    public static /* synthetic */ RangerResult copy$default(RangerResult rangerResult, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = rangerResult.err;
        }
        if ((i2 & 2) != 0) {
            str = rangerResult.res;
        }
        return rangerResult.copy(i, str);
    }

    public final int component1() {
        return this.err;
    }

    public final String component2() {
        return this.res;
    }

    public final RangerResult copy(int i, String str) {
        k.f(str, "res");
        return new RangerResult(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RangerResult)) {
            return false;
        }
        RangerResult rangerResult = (RangerResult) obj;
        return this.err == rangerResult.err && k.a(this.res, rangerResult.res);
    }

    public int hashCode() {
        return (this.err * 31) + this.res.hashCode();
    }

    public String toString() {
        return "RangerResult(err=" + this.err + ", res=" + this.res + ')';
    }

    public RangerResult(int i, String str) {
        k.f(str, "res");
        this.err = i;
        this.res = str;
    }

    public final int getErr() {
        return this.err;
    }

    public final String getRes() {
        return this.res;
    }

    public final void setErr(int i) {
        this.err = i;
    }

    public final void setRes(String str) {
        k.f(str, "<set-?>");
        this.res = str;
    }
}
