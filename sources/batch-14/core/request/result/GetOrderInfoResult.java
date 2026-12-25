package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetOrderInfoResult {
    private List<OrderInfo> data;
    private String errorMessage;
    private String returnCode;
    private int totalSize;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetOrderInfoResult copy$default(GetOrderInfoResult getOrderInfoResult, String str, String str2, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getOrderInfoResult.returnCode;
        }
        if ((i2 & 2) != 0) {
            str2 = getOrderInfoResult.errorMessage;
        }
        if ((i2 & 4) != 0) {
            list = getOrderInfoResult.data;
        }
        if ((i2 & 8) != 0) {
            i = getOrderInfoResult.totalSize;
        }
        return getOrderInfoResult.copy(str, str2, list, i);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final List<OrderInfo> component3() {
        return this.data;
    }

    public final int component4() {
        return this.totalSize;
    }

    public final GetOrderInfoResult copy(String str, String str2, List<OrderInfo> list, int i) {
        k.f(str, "returnCode");
        return new GetOrderInfoResult(str, str2, list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetOrderInfoResult)) {
            return false;
        }
        GetOrderInfoResult getOrderInfoResult = (GetOrderInfoResult) obj;
        return k.a(this.returnCode, getOrderInfoResult.returnCode) && k.a(this.errorMessage, getOrderInfoResult.errorMessage) && k.a(this.data, getOrderInfoResult.data) && this.totalSize == getOrderInfoResult.totalSize;
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<OrderInfo> list = this.data;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.totalSize;
    }

    public String toString() {
        return "GetOrderInfoResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ", totalSize=" + this.totalSize + ')';
    }

    public GetOrderInfoResult(String str, String str2, List<OrderInfo> list, int i) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = list;
        this.totalSize = i;
    }

    public final List<OrderInfo> getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final int getTotalSize() {
        return this.totalSize;
    }

    public final void setData(List<OrderInfo> list) {
        this.data = list;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }

    public final void setTotalSize(int i) {
        this.totalSize = i;
    }
}
