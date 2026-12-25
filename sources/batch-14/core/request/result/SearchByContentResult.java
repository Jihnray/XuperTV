package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SearchByContentResult implements Serializable {
    private SearchByContentResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ SearchByContentResult copy$default(SearchByContentResult searchByContentResult, String str, String str2, SearchByContentResultData searchByContentResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchByContentResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = searchByContentResult.errorMessage;
        }
        if ((i & 4) != 0) {
            searchByContentResultData = searchByContentResult.data;
        }
        return searchByContentResult.copy(str, str2, searchByContentResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final SearchByContentResultData component3() {
        return this.data;
    }

    public final SearchByContentResult copy(String str, String str2, SearchByContentResultData searchByContentResultData) {
        k.f(str, "returnCode");
        k.f(searchByContentResultData, "data");
        return new SearchByContentResult(str, str2, searchByContentResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchByContentResult)) {
            return false;
        }
        SearchByContentResult searchByContentResult = (SearchByContentResult) obj;
        return k.a(this.returnCode, searchByContentResult.returnCode) && k.a(this.errorMessage, searchByContentResult.errorMessage) && k.a(this.data, searchByContentResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "SearchByContentResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public SearchByContentResult(String str, String str2, SearchByContentResultData searchByContentResultData) {
        k.f(str, "returnCode");
        k.f(searchByContentResultData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = searchByContentResultData;
    }

    public final SearchByContentResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(SearchByContentResultData searchByContentResultData) {
        k.f(searchByContentResultData, "<set-?>");
        this.data = searchByContentResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
