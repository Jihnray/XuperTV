package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ApkQueryCouponResult {
    private QueryCouponData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ ApkQueryCouponResult copy$default(ApkQueryCouponResult apkQueryCouponResult, String str, String str2, QueryCouponData queryCouponData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = apkQueryCouponResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = apkQueryCouponResult.errorMessage;
        }
        if ((i & 4) != 0) {
            queryCouponData = apkQueryCouponResult.data;
        }
        return apkQueryCouponResult.copy(str, str2, queryCouponData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final QueryCouponData component3() {
        return this.data;
    }

    public final ApkQueryCouponResult copy(String str, String str2, QueryCouponData queryCouponData) {
        k.f(str, "returnCode");
        return new ApkQueryCouponResult(str, str2, queryCouponData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApkQueryCouponResult)) {
            return false;
        }
        ApkQueryCouponResult apkQueryCouponResult = (ApkQueryCouponResult) obj;
        return k.a(this.returnCode, apkQueryCouponResult.returnCode) && k.a(this.errorMessage, apkQueryCouponResult.errorMessage) && k.a(this.data, apkQueryCouponResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        QueryCouponData queryCouponData = this.data;
        return iHashCode2 + (queryCouponData != null ? queryCouponData.hashCode() : 0);
    }

    public String toString() {
        return "ApkQueryCouponResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public ApkQueryCouponResult(String str, String str2, QueryCouponData queryCouponData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = queryCouponData;
    }

    public final QueryCouponData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(QueryCouponData queryCouponData) {
        this.data = queryCouponData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
