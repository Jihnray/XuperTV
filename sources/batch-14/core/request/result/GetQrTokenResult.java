package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetQrTokenResult {
    private QrTokenData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetQrTokenResult copy$default(GetQrTokenResult getQrTokenResult, String str, String str2, QrTokenData qrTokenData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getQrTokenResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getQrTokenResult.errorMessage;
        }
        if ((i & 4) != 0) {
            qrTokenData = getQrTokenResult.data;
        }
        return getQrTokenResult.copy(str, str2, qrTokenData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final QrTokenData component3() {
        return this.data;
    }

    public final GetQrTokenResult copy(String str, String str2, QrTokenData qrTokenData) {
        k.f(str, "returnCode");
        k.f(qrTokenData, "data");
        return new GetQrTokenResult(str, str2, qrTokenData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetQrTokenResult)) {
            return false;
        }
        GetQrTokenResult getQrTokenResult = (GetQrTokenResult) obj;
        return k.a(this.returnCode, getQrTokenResult.returnCode) && k.a(this.errorMessage, getQrTokenResult.errorMessage) && k.a(this.data, getQrTokenResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "GetQrTokenResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetQrTokenResult(String str, String str2, QrTokenData qrTokenData) {
        k.f(str, "returnCode");
        k.f(qrTokenData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = qrTokenData;
    }

    public final QrTokenData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(QrTokenData qrTokenData) {
        k.f(qrTokenData, "<set-?>");
        this.data = qrTokenData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
