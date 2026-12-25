package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetHomeResult {
    private GetHomeData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetHomeResult copy$default(GetHomeResult getHomeResult, String str, String str2, GetHomeData getHomeData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getHomeResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getHomeResult.errorMessage;
        }
        if ((i & 4) != 0) {
            getHomeData = getHomeResult.data;
        }
        return getHomeResult.copy(str, str2, getHomeData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final GetHomeData component3() {
        return this.data;
    }

    public final GetHomeResult copy(String str, String str2, GetHomeData getHomeData) {
        k.f(str, "returnCode");
        return new GetHomeResult(str, str2, getHomeData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetHomeResult)) {
            return false;
        }
        GetHomeResult getHomeResult = (GetHomeResult) obj;
        return k.a(this.returnCode, getHomeResult.returnCode) && k.a(this.errorMessage, getHomeResult.errorMessage) && k.a(this.data, getHomeResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        GetHomeData getHomeData = this.data;
        return iHashCode2 + (getHomeData != null ? getHomeData.hashCode() : 0);
    }

    public String toString() {
        return "GetHomeResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetHomeResult(String str, String str2, GetHomeData getHomeData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = getHomeData;
    }

    public final GetHomeData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(GetHomeData getHomeData) {
        this.data = getHomeData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
