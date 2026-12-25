package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SearchROrPResult {
    private SearchROrPData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ SearchROrPResult copy$default(SearchROrPResult searchROrPResult, String str, String str2, SearchROrPData searchROrPData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchROrPResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = searchROrPResult.errorMessage;
        }
        if ((i & 4) != 0) {
            searchROrPData = searchROrPResult.data;
        }
        return searchROrPResult.copy(str, str2, searchROrPData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final SearchROrPData component3() {
        return this.data;
    }

    public final SearchROrPResult copy(String str, String str2, SearchROrPData searchROrPData) {
        k.f(str, "returnCode");
        return new SearchROrPResult(str, str2, searchROrPData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchROrPResult)) {
            return false;
        }
        SearchROrPResult searchROrPResult = (SearchROrPResult) obj;
        return k.a(this.returnCode, searchROrPResult.returnCode) && k.a(this.errorMessage, searchROrPResult.errorMessage) && k.a(this.data, searchROrPResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SearchROrPData searchROrPData = this.data;
        return iHashCode2 + (searchROrPData != null ? searchROrPData.hashCode() : 0);
    }

    public String toString() {
        return "SearchROrPResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public SearchROrPResult(String str, String str2, SearchROrPData searchROrPData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = searchROrPData;
    }

    public final SearchROrPData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(SearchROrPData searchROrPData) {
        this.data = searchROrPData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
