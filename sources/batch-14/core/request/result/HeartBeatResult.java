package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HeartBeatResult implements Serializable {
    private HearBeatResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ HeartBeatResult copy$default(HeartBeatResult heartBeatResult, String str, String str2, HearBeatResultData hearBeatResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = heartBeatResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = heartBeatResult.errorMessage;
        }
        if ((i & 4) != 0) {
            hearBeatResultData = heartBeatResult.data;
        }
        return heartBeatResult.copy(str, str2, hearBeatResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final HearBeatResultData component3() {
        return this.data;
    }

    public final HeartBeatResult copy(String str, String str2, HearBeatResultData hearBeatResultData) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        return new HeartBeatResult(str, str2, hearBeatResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeartBeatResult)) {
            return false;
        }
        HeartBeatResult heartBeatResult = (HeartBeatResult) obj;
        return k.a(this.returnCode, heartBeatResult.returnCode) && k.a(this.errorMessage, heartBeatResult.errorMessage) && k.a(this.data, heartBeatResult.data);
    }

    public int hashCode() {
        int iHashCode = ((this.returnCode.hashCode() * 31) + this.errorMessage.hashCode()) * 31;
        HearBeatResultData hearBeatResultData = this.data;
        return iHashCode + (hearBeatResultData == null ? 0 : hearBeatResultData.hashCode());
    }

    public String toString() {
        return "HeartBeatResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public HeartBeatResult(String str, String str2, HearBeatResultData hearBeatResultData) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = hearBeatResultData;
    }

    public final HearBeatResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(HearBeatResultData hearBeatResultData) {
        this.data = hearBeatResultData;
    }

    public final void setErrorMessage(String str) {
        k.f(str, "<set-?>");
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
