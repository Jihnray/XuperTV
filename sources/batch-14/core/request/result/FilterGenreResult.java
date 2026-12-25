package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FilterGenreResult implements Serializable {
    private FilterGenreResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ FilterGenreResult copy$default(FilterGenreResult filterGenreResult, String str, String str2, FilterGenreResultData filterGenreResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = filterGenreResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = filterGenreResult.errorMessage;
        }
        if ((i & 4) != 0) {
            filterGenreResultData = filterGenreResult.data;
        }
        return filterGenreResult.copy(str, str2, filterGenreResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final FilterGenreResultData component3() {
        return this.data;
    }

    public final FilterGenreResult copy(String str, String str2, FilterGenreResultData filterGenreResultData) {
        return new FilterGenreResult(str, str2, filterGenreResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterGenreResult)) {
            return false;
        }
        FilterGenreResult filterGenreResult = (FilterGenreResult) obj;
        return k.a(this.returnCode, filterGenreResult.returnCode) && k.a(this.errorMessage, filterGenreResult.errorMessage) && k.a(this.data, filterGenreResult.data);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        FilterGenreResultData filterGenreResultData = this.data;
        return iHashCode2 + (filterGenreResultData != null ? filterGenreResultData.hashCode() : 0);
    }

    public String toString() {
        return "FilterGenreResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public final FilterGenreResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(FilterGenreResultData filterGenreResultData) {
        this.data = filterGenreResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        this.returnCode = str;
    }

    public FilterGenreResult(String str, String str2, FilterGenreResultData filterGenreResultData) {
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = filterGenreResultData;
    }
}
