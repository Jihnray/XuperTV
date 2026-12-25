package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetShelveResult implements Serializable {
    private GetShelveData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetShelveResult copy$default(GetShelveResult getShelveResult, String str, String str2, GetShelveData getShelveData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getShelveResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getShelveResult.errorMessage;
        }
        if ((i & 4) != 0) {
            getShelveData = getShelveResult.data;
        }
        return getShelveResult.copy(str, str2, getShelveData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final GetShelveData component3() {
        return this.data;
    }

    public final GetShelveResult copy(String str, String str2, GetShelveData getShelveData) {
        k.f(str, "returnCode");
        k.f(getShelveData, "data");
        return new GetShelveResult(str, str2, getShelveData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetShelveResult)) {
            return false;
        }
        GetShelveResult getShelveResult = (GetShelveResult) obj;
        return k.a(this.returnCode, getShelveResult.returnCode) && k.a(this.errorMessage, getShelveResult.errorMessage) && k.a(this.data, getShelveResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "GetShelveResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetShelveResult(String str, String str2, GetShelveData getShelveData) {
        k.f(str, "returnCode");
        k.f(getShelveData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = getShelveData;
    }

    public final GetShelveData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(GetShelveData getShelveData) {
        k.f(getShelveData, "<set-?>");
        this.data = getShelveData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
