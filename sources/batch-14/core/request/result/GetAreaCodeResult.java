package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetAreaCodeResult {
    private AreaCodeData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetAreaCodeResult copy$default(GetAreaCodeResult getAreaCodeResult, String str, String str2, AreaCodeData areaCodeData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getAreaCodeResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getAreaCodeResult.errorMessage;
        }
        if ((i & 4) != 0) {
            areaCodeData = getAreaCodeResult.data;
        }
        return getAreaCodeResult.copy(str, str2, areaCodeData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final AreaCodeData component3() {
        return this.data;
    }

    public final GetAreaCodeResult copy(String str, String str2, AreaCodeData areaCodeData) {
        k.f(str, "returnCode");
        k.f(areaCodeData, "data");
        return new GetAreaCodeResult(str, str2, areaCodeData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetAreaCodeResult)) {
            return false;
        }
        GetAreaCodeResult getAreaCodeResult = (GetAreaCodeResult) obj;
        return k.a(this.returnCode, getAreaCodeResult.returnCode) && k.a(this.errorMessage, getAreaCodeResult.errorMessage) && k.a(this.data, getAreaCodeResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "GetAreaCodeResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetAreaCodeResult(String str, String str2, AreaCodeData areaCodeData) {
        k.f(str, "returnCode");
        k.f(areaCodeData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = areaCodeData;
    }

    public final AreaCodeData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(AreaCodeData areaCodeData) {
        k.f(areaCodeData, "<set-?>");
        this.data = areaCodeData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
