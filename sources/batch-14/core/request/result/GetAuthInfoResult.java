package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetAuthInfoResult implements Serializable {
    private GetAuthInfoResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetAuthInfoResult copy$default(GetAuthInfoResult getAuthInfoResult, String str, String str2, GetAuthInfoResultData getAuthInfoResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getAuthInfoResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getAuthInfoResult.errorMessage;
        }
        if ((i & 4) != 0) {
            getAuthInfoResultData = getAuthInfoResult.data;
        }
        return getAuthInfoResult.copy(str, str2, getAuthInfoResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final GetAuthInfoResultData component3() {
        return this.data;
    }

    public final GetAuthInfoResult copy(String str, String str2, GetAuthInfoResultData getAuthInfoResultData) {
        k.f(str, "returnCode");
        return new GetAuthInfoResult(str, str2, getAuthInfoResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetAuthInfoResult)) {
            return false;
        }
        GetAuthInfoResult getAuthInfoResult = (GetAuthInfoResult) obj;
        return k.a(this.returnCode, getAuthInfoResult.returnCode) && k.a(this.errorMessage, getAuthInfoResult.errorMessage) && k.a(this.data, getAuthInfoResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        GetAuthInfoResultData getAuthInfoResultData = this.data;
        return iHashCode2 + (getAuthInfoResultData != null ? getAuthInfoResultData.hashCode() : 0);
    }

    public String toString() {
        return "GetAuthInfoResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetAuthInfoResult(String str, String str2, GetAuthInfoResultData getAuthInfoResultData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = getAuthInfoResultData;
    }

    public final GetAuthInfoResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(GetAuthInfoResultData getAuthInfoResultData) {
        this.data = getAuthInfoResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
