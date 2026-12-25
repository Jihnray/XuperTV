package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class BaseTimeData {
    private String baseTime;

    public static /* synthetic */ BaseTimeData copy$default(BaseTimeData baseTimeData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = baseTimeData.baseTime;
        }
        return baseTimeData.copy(str);
    }

    public final String component1() {
        return this.baseTime;
    }

    public final BaseTimeData copy(String str) {
        k.f(str, "baseTime");
        return new BaseTimeData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BaseTimeData) && k.a(this.baseTime, ((BaseTimeData) obj).baseTime);
    }

    public int hashCode() {
        return this.baseTime.hashCode();
    }

    public String toString() {
        return "BaseTimeData(baseTime=" + this.baseTime + ')';
    }

    public BaseTimeData(String str) {
        k.f(str, "baseTime");
        this.baseTime = str;
    }

    public final String getBaseTime() {
        return this.baseTime;
    }

    public final void setBaseTime(String str) {
        k.f(str, "<set-?>");
        this.baseTime = str;
    }
}
