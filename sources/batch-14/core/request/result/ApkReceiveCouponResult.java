package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ApkReceiveCouponResult {
    private String data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ ApkReceiveCouponResult copy$default(ApkReceiveCouponResult apkReceiveCouponResult, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = apkReceiveCouponResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = apkReceiveCouponResult.errorMessage;
        }
        if ((i & 4) != 0) {
            str3 = apkReceiveCouponResult.data;
        }
        return apkReceiveCouponResult.copy(str, str2, str3);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final String component3() {
        return this.data;
    }

    public final ApkReceiveCouponResult copy(String str, String str2, String str3) {
        k.f(str, "returnCode");
        return new ApkReceiveCouponResult(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApkReceiveCouponResult)) {
            return false;
        }
        ApkReceiveCouponResult apkReceiveCouponResult = (ApkReceiveCouponResult) obj;
        return k.a(this.returnCode, apkReceiveCouponResult.returnCode) && k.a(this.errorMessage, apkReceiveCouponResult.errorMessage) && k.a(this.data, apkReceiveCouponResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.data;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ApkReceiveCouponResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public ApkReceiveCouponResult(String str, String str2, String str3) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = str3;
    }

    public final String getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
