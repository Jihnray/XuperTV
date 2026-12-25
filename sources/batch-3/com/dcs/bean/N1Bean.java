package com.dcs.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class N1Bean {
    private N1Data s;
    private int status;

    public static /* synthetic */ N1Bean copy$default(N1Bean n1Bean, N1Data n1Data, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            n1Data = n1Bean.s;
        }
        if ((i2 & 2) != 0) {
            i = n1Bean.status;
        }
        return n1Bean.copy(n1Data, i);
    }

    public final N1Data component1() {
        return this.s;
    }

    public final int component2() {
        return this.status;
    }

    public final N1Bean copy(N1Data n1Data, int i) {
        k.f(n1Data, "s");
        return new N1Bean(n1Data, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1Bean)) {
            return false;
        }
        N1Bean n1Bean = (N1Bean) obj;
        return k.a(this.s, n1Bean.s) && this.status == n1Bean.status;
    }

    public int hashCode() {
        return (this.s.hashCode() * 31) + this.status;
    }

    public String toString() {
        return "N1Bean(s=" + this.s + ", status=" + this.status + ')';
    }

    public N1Bean(N1Data n1Data, int i) {
        k.f(n1Data, "s");
        this.s = n1Data;
        this.status = i;
    }

    public final N1Data getS() {
        return this.s;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setS(N1Data n1Data) {
        k.f(n1Data, "<set-?>");
        this.s = n1Data;
    }

    public final void setStatus(int i) {
        this.status = i;
    }
}
