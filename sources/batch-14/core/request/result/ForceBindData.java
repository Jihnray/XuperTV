package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ForceBindData {
    private String bindMethod;
    private Integer freeBindTime;

    public static /* synthetic */ ForceBindData copy$default(ForceBindData forceBindData, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = forceBindData.bindMethod;
        }
        if ((i & 2) != 0) {
            num = forceBindData.freeBindTime;
        }
        return forceBindData.copy(str, num);
    }

    public final String component1() {
        return this.bindMethod;
    }

    public final Integer component2() {
        return this.freeBindTime;
    }

    public final ForceBindData copy(String str, Integer num) {
        return new ForceBindData(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ForceBindData)) {
            return false;
        }
        ForceBindData forceBindData = (ForceBindData) obj;
        return k.a(this.bindMethod, forceBindData.bindMethod) && k.a(this.freeBindTime, forceBindData.freeBindTime);
    }

    public int hashCode() {
        String str = this.bindMethod;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.freeBindTime;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "ForceBindData(bindMethod=" + this.bindMethod + ", freeBindTime=" + this.freeBindTime + ')';
    }

    public final String getBindMethod() {
        return this.bindMethod;
    }

    public final Integer getFreeBindTime() {
        return this.freeBindTime;
    }

    public final void setBindMethod(String str) {
        this.bindMethod = str;
    }

    public final void setFreeBindTime(Integer num) {
        this.freeBindTime = num;
    }

    public ForceBindData(String str, Integer num) {
        this.bindMethod = str;
        this.freeBindTime = num;
    }
}
