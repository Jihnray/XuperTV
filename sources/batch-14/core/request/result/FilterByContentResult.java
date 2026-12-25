package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FilterByContentResult implements Serializable {
    private FilterByContentResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ FilterByContentResult copy$default(FilterByContentResult filterByContentResult, String str, String str2, FilterByContentResultData filterByContentResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = filterByContentResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = filterByContentResult.errorMessage;
        }
        if ((i & 4) != 0) {
            filterByContentResultData = filterByContentResult.data;
        }
        return filterByContentResult.copy(str, str2, filterByContentResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final FilterByContentResultData component3() {
        return this.data;
    }

    public final FilterByContentResult copy(String str, String str2, FilterByContentResultData filterByContentResultData) {
        k.f(str, "returnCode");
        k.f(filterByContentResultData, "data");
        return new FilterByContentResult(str, str2, filterByContentResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterByContentResult)) {
            return false;
        }
        FilterByContentResult filterByContentResult = (FilterByContentResult) obj;
        return k.a(this.returnCode, filterByContentResult.returnCode) && k.a(this.errorMessage, filterByContentResult.errorMessage) && k.a(this.data, filterByContentResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "FilterByContentResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public FilterByContentResult(String str, String str2, FilterByContentResultData filterByContentResultData) {
        k.f(str, "returnCode");
        k.f(filterByContentResultData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = filterByContentResultData;
    }

    public final FilterByContentResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(FilterByContentResultData filterByContentResultData) {
        k.f(filterByContentResultData, "<set-?>");
        this.data = filterByContentResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
