package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetSlbInfoBeanResult implements Serializable {
    private GetSlbInfoBeanResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetSlbInfoBeanResult copy$default(GetSlbInfoBeanResult getSlbInfoBeanResult, String str, String str2, GetSlbInfoBeanResultData getSlbInfoBeanResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getSlbInfoBeanResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getSlbInfoBeanResult.errorMessage;
        }
        if ((i & 4) != 0) {
            getSlbInfoBeanResultData = getSlbInfoBeanResult.data;
        }
        return getSlbInfoBeanResult.copy(str, str2, getSlbInfoBeanResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final GetSlbInfoBeanResultData component3() {
        return this.data;
    }

    public final GetSlbInfoBeanResult copy(String str, String str2, GetSlbInfoBeanResultData getSlbInfoBeanResultData) {
        k.f(str, "returnCode");
        return new GetSlbInfoBeanResult(str, str2, getSlbInfoBeanResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetSlbInfoBeanResult)) {
            return false;
        }
        GetSlbInfoBeanResult getSlbInfoBeanResult = (GetSlbInfoBeanResult) obj;
        return k.a(this.returnCode, getSlbInfoBeanResult.returnCode) && k.a(this.errorMessage, getSlbInfoBeanResult.errorMessage) && k.a(this.data, getSlbInfoBeanResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        GetSlbInfoBeanResultData getSlbInfoBeanResultData = this.data;
        return iHashCode2 + (getSlbInfoBeanResultData != null ? getSlbInfoBeanResultData.hashCode() : 0);
    }

    public String toString() {
        return "GetSlbInfoBeanResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetSlbInfoBeanResult(String str, String str2, GetSlbInfoBeanResultData getSlbInfoBeanResultData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = getSlbInfoBeanResultData;
    }

    public final GetSlbInfoBeanResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(GetSlbInfoBeanResultData getSlbInfoBeanResultData) {
        this.data = getSlbInfoBeanResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
