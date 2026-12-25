package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetQrResult {
    private QrResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetQrResult copy$default(GetQrResult getQrResult, String str, String str2, QrResultData qrResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getQrResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getQrResult.errorMessage;
        }
        if ((i & 4) != 0) {
            qrResultData = getQrResult.data;
        }
        return getQrResult.copy(str, str2, qrResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final QrResultData component3() {
        return this.data;
    }

    public final GetQrResult copy(String str, String str2, QrResultData qrResultData) {
        k.f(str, "returnCode");
        k.f(qrResultData, "data");
        return new GetQrResult(str, str2, qrResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetQrResult)) {
            return false;
        }
        GetQrResult getQrResult = (GetQrResult) obj;
        return k.a(this.returnCode, getQrResult.returnCode) && k.a(this.errorMessage, getQrResult.errorMessage) && k.a(this.data, getQrResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "GetQrResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetQrResult(String str, String str2, QrResultData qrResultData) {
        k.f(str, "returnCode");
        k.f(qrResultData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = qrResultData;
    }

    public final QrResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(QrResultData qrResultData) {
        k.f(qrResultData, "<set-?>");
        this.data = qrResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
