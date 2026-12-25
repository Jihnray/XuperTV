package com.dcs.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class V1Bean {
    private V1Data s;
    private int status;

    public static /* synthetic */ V1Bean copy$default(V1Bean v1Bean, V1Data v1Data, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            v1Data = v1Bean.s;
        }
        if ((i2 & 2) != 0) {
            i = v1Bean.status;
        }
        return v1Bean.copy(v1Data, i);
    }

    public final V1Data component1() {
        return this.s;
    }

    public final int component2() {
        return this.status;
    }

    public final V1Bean copy(V1Data v1Data, int i) {
        k.f(v1Data, "s");
        return new V1Bean(v1Data, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V1Bean)) {
            return false;
        }
        V1Bean v1Bean = (V1Bean) obj;
        return k.a(this.s, v1Bean.s) && this.status == v1Bean.status;
    }

    public int hashCode() {
        return (this.s.hashCode() * 31) + this.status;
    }

    public String toString() {
        return "V1Bean(s=" + this.s + ", status=" + this.status + ')';
    }

    public V1Bean(V1Data v1Data, int i) {
        k.f(v1Data, "s");
        this.s = v1Data;
        this.status = i;
    }

    public final V1Data getS() {
        return this.s;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setS(V1Data v1Data) {
        k.f(v1Data, "<set-?>");
        this.s = v1Data;
    }

    public final void setStatus(int i) {
        this.status = i;
    }
}
