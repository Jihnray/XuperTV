package com.dcs.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class N1Random {
    private String random;

    public static /* synthetic */ N1Random copy$default(N1Random n1Random, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = n1Random.random;
        }
        return n1Random.copy(str);
    }

    public final String component1() {
        return this.random;
    }

    public final N1Random copy(String str) {
        k.f(str, "random");
        return new N1Random(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof N1Random) && k.a(this.random, ((N1Random) obj).random);
    }

    public int hashCode() {
        return this.random.hashCode();
    }

    public String toString() {
        return "N1Random(random=" + this.random + ')';
    }

    public N1Random(String str) {
        k.f(str, "random");
        this.random = str;
    }

    public final String getRandom() {
        return this.random;
    }

    public final void setRandom(String str) {
        k.f(str, "<set-?>");
        this.random = str;
    }
}
