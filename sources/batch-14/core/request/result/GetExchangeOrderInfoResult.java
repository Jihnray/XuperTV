package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetExchangeOrderInfoResult {
    private List<ExchangeOrderInfo> data;
    private String errorMessage;
    private String returnCode;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetExchangeOrderInfoResult copy$default(GetExchangeOrderInfoResult getExchangeOrderInfoResult, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getExchangeOrderInfoResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getExchangeOrderInfoResult.errorMessage;
        }
        if ((i & 4) != 0) {
            list = getExchangeOrderInfoResult.data;
        }
        return getExchangeOrderInfoResult.copy(str, str2, list);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final List<ExchangeOrderInfo> component3() {
        return this.data;
    }

    public final GetExchangeOrderInfoResult copy(String str, String str2, List<ExchangeOrderInfo> list) {
        k.f(str, "returnCode");
        k.f(list, "data");
        return new GetExchangeOrderInfoResult(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetExchangeOrderInfoResult)) {
            return false;
        }
        GetExchangeOrderInfoResult getExchangeOrderInfoResult = (GetExchangeOrderInfoResult) obj;
        return k.a(this.returnCode, getExchangeOrderInfoResult.returnCode) && k.a(this.errorMessage, getExchangeOrderInfoResult.errorMessage) && k.a(this.data, getExchangeOrderInfoResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "GetExchangeOrderInfoResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetExchangeOrderInfoResult(String str, String str2, List<ExchangeOrderInfo> list) {
        k.f(str, "returnCode");
        k.f(list, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = list;
    }

    public final List<ExchangeOrderInfo> getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(List<ExchangeOrderInfo> list) {
        k.f(list, "<set-?>");
        this.data = list;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
