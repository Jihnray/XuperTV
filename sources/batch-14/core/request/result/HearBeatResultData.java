package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HearBeatResultData implements Serializable {
    private int availableTime;
    private String userToken;

    public static /* synthetic */ HearBeatResultData copy$default(HearBeatResultData hearBeatResultData, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hearBeatResultData.userToken;
        }
        if ((i2 & 2) != 0) {
            i = hearBeatResultData.availableTime;
        }
        return hearBeatResultData.copy(str, i);
    }

    public final String component1() {
        return this.userToken;
    }

    public final int component2() {
        return this.availableTime;
    }

    public final HearBeatResultData copy(String str, int i) {
        return new HearBeatResultData(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HearBeatResultData)) {
            return false;
        }
        HearBeatResultData hearBeatResultData = (HearBeatResultData) obj;
        return k.a(this.userToken, hearBeatResultData.userToken) && this.availableTime == hearBeatResultData.availableTime;
    }

    public int hashCode() {
        String str = this.userToken;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.availableTime;
    }

    public String toString() {
        return "HearBeatResultData(userToken=" + this.userToken + ", availableTime=" + this.availableTime + ')';
    }

    public final int getAvailableTime() {
        return this.availableTime;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setAvailableTime(int i) {
        this.availableTime = i;
    }

    public final void setUserToken(String str) {
        this.userToken = str;
    }

    public HearBeatResultData(String str, int i) {
        this.userToken = str;
        this.availableTime = i;
    }
}
