package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetColumnContentsResult implements Serializable {
    private GetColumnContentsResultData data;
    private String errorMessage;
    private String returnCode;
    private String totalSize;

    public static /* synthetic */ GetColumnContentsResult copy$default(GetColumnContentsResult getColumnContentsResult, String str, String str2, String str3, GetColumnContentsResultData getColumnContentsResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getColumnContentsResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getColumnContentsResult.errorMessage;
        }
        if ((i & 4) != 0) {
            str3 = getColumnContentsResult.totalSize;
        }
        if ((i & 8) != 0) {
            getColumnContentsResultData = getColumnContentsResult.data;
        }
        return getColumnContentsResult.copy(str, str2, str3, getColumnContentsResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final String component3() {
        return this.totalSize;
    }

    public final GetColumnContentsResultData component4() {
        return this.data;
    }

    public final GetColumnContentsResult copy(String str, String str2, String str3, GetColumnContentsResultData getColumnContentsResultData) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        k.f(str3, "totalSize");
        return new GetColumnContentsResult(str, str2, str3, getColumnContentsResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetColumnContentsResult)) {
            return false;
        }
        GetColumnContentsResult getColumnContentsResult = (GetColumnContentsResult) obj;
        return k.a(this.returnCode, getColumnContentsResult.returnCode) && k.a(this.errorMessage, getColumnContentsResult.errorMessage) && k.a(this.totalSize, getColumnContentsResult.totalSize) && k.a(this.data, getColumnContentsResult.data);
    }

    public int hashCode() {
        int iHashCode = ((((this.returnCode.hashCode() * 31) + this.errorMessage.hashCode()) * 31) + this.totalSize.hashCode()) * 31;
        GetColumnContentsResultData getColumnContentsResultData = this.data;
        return iHashCode + (getColumnContentsResultData == null ? 0 : getColumnContentsResultData.hashCode());
    }

    public String toString() {
        return "GetColumnContentsResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", totalSize=" + this.totalSize + ", data=" + this.data + ')';
    }

    public GetColumnContentsResult(String str, String str2, String str3, GetColumnContentsResultData getColumnContentsResultData) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        k.f(str3, "totalSize");
        this.returnCode = str;
        this.errorMessage = str2;
        this.totalSize = str3;
        this.data = getColumnContentsResultData;
    }

    public final GetColumnContentsResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final String getTotalSize() {
        return this.totalSize;
    }

    public final void setData(GetColumnContentsResultData getColumnContentsResultData) {
        this.data = getColumnContentsResultData;
    }

    public final void setErrorMessage(String str) {
        k.f(str, "<set-?>");
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }

    public final void setTotalSize(String str) {
        k.f(str, "<set-?>");
        this.totalSize = str;
    }
}
