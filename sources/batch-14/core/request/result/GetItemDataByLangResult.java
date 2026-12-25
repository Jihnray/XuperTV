package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetItemDataByLangResult implements Serializable {
    private GetItemDataByLangResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetItemDataByLangResult copy$default(GetItemDataByLangResult getItemDataByLangResult, String str, String str2, GetItemDataByLangResultData getItemDataByLangResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getItemDataByLangResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getItemDataByLangResult.errorMessage;
        }
        if ((i & 4) != 0) {
            getItemDataByLangResultData = getItemDataByLangResult.data;
        }
        return getItemDataByLangResult.copy(str, str2, getItemDataByLangResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final GetItemDataByLangResultData component3() {
        return this.data;
    }

    public final GetItemDataByLangResult copy(String str, String str2, GetItemDataByLangResultData getItemDataByLangResultData) {
        k.f(str, "returnCode");
        k.f(getItemDataByLangResultData, "data");
        return new GetItemDataByLangResult(str, str2, getItemDataByLangResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetItemDataByLangResult)) {
            return false;
        }
        GetItemDataByLangResult getItemDataByLangResult = (GetItemDataByLangResult) obj;
        return k.a(this.returnCode, getItemDataByLangResult.returnCode) && k.a(this.errorMessage, getItemDataByLangResult.errorMessage) && k.a(this.data, getItemDataByLangResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "GetItemDataByLangResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetItemDataByLangResult(String str, String str2, GetItemDataByLangResultData getItemDataByLangResultData) {
        k.f(str, "returnCode");
        k.f(getItemDataByLangResultData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = getItemDataByLangResultData;
    }

    public final GetItemDataByLangResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(GetItemDataByLangResultData getItemDataByLangResultData) {
        k.f(getItemDataByLangResultData, "<set-?>");
        this.data = getItemDataByLangResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
