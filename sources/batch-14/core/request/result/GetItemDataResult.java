package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetItemDataResult implements Serializable {
    private GetItemDataResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetItemDataResult copy$default(GetItemDataResult getItemDataResult, String str, String str2, GetItemDataResultData getItemDataResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getItemDataResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getItemDataResult.errorMessage;
        }
        if ((i & 4) != 0) {
            getItemDataResultData = getItemDataResult.data;
        }
        return getItemDataResult.copy(str, str2, getItemDataResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final GetItemDataResultData component3() {
        return this.data;
    }

    public final GetItemDataResult copy(String str, String str2, GetItemDataResultData getItemDataResultData) {
        k.f(str, "returnCode");
        k.f(getItemDataResultData, "data");
        return new GetItemDataResult(str, str2, getItemDataResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetItemDataResult)) {
            return false;
        }
        GetItemDataResult getItemDataResult = (GetItemDataResult) obj;
        return k.a(this.returnCode, getItemDataResult.returnCode) && k.a(this.errorMessage, getItemDataResult.errorMessage) && k.a(this.data, getItemDataResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "GetItemDataResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetItemDataResult(String str, String str2, GetItemDataResultData getItemDataResultData) {
        k.f(str, "returnCode");
        k.f(getItemDataResultData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = getItemDataResultData;
    }

    public final GetItemDataResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(GetItemDataResultData getItemDataResultData) {
        k.f(getItemDataResultData, "<set-?>");
        this.data = getItemDataResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
