package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetFavoritesResult implements Serializable {
    private GetFavoritesResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetFavoritesResult copy$default(GetFavoritesResult getFavoritesResult, String str, String str2, GetFavoritesResultData getFavoritesResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getFavoritesResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getFavoritesResult.errorMessage;
        }
        if ((i & 4) != 0) {
            getFavoritesResultData = getFavoritesResult.data;
        }
        return getFavoritesResult.copy(str, str2, getFavoritesResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final GetFavoritesResultData component3() {
        return this.data;
    }

    public final GetFavoritesResult copy(String str, String str2, GetFavoritesResultData getFavoritesResultData) {
        return new GetFavoritesResult(str, str2, getFavoritesResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetFavoritesResult)) {
            return false;
        }
        GetFavoritesResult getFavoritesResult = (GetFavoritesResult) obj;
        return k.a(this.returnCode, getFavoritesResult.returnCode) && k.a(this.errorMessage, getFavoritesResult.errorMessage) && k.a(this.data, getFavoritesResult.data);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        GetFavoritesResultData getFavoritesResultData = this.data;
        return iHashCode2 + (getFavoritesResultData != null ? getFavoritesResultData.hashCode() : 0);
    }

    public String toString() {
        return "GetFavoritesResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public final GetFavoritesResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(GetFavoritesResultData getFavoritesResultData) {
        this.data = getFavoritesResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        this.returnCode = str;
    }

    public GetFavoritesResult(String str, String str2, GetFavoritesResultData getFavoritesResultData) {
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = getFavoritesResultData;
    }
}
