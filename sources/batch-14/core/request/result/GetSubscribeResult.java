package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetSubscribeResult {
    private SubscribeListData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetSubscribeResult copy$default(GetSubscribeResult getSubscribeResult, String str, String str2, SubscribeListData subscribeListData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getSubscribeResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getSubscribeResult.errorMessage;
        }
        if ((i & 4) != 0) {
            subscribeListData = getSubscribeResult.data;
        }
        return getSubscribeResult.copy(str, str2, subscribeListData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final SubscribeListData component3() {
        return this.data;
    }

    public final GetSubscribeResult copy(String str, String str2, SubscribeListData subscribeListData) {
        k.f(str, "returnCode");
        return new GetSubscribeResult(str, str2, subscribeListData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetSubscribeResult)) {
            return false;
        }
        GetSubscribeResult getSubscribeResult = (GetSubscribeResult) obj;
        return k.a(this.returnCode, getSubscribeResult.returnCode) && k.a(this.errorMessage, getSubscribeResult.errorMessage) && k.a(this.data, getSubscribeResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SubscribeListData subscribeListData = this.data;
        return iHashCode2 + (subscribeListData != null ? subscribeListData.hashCode() : 0);
    }

    public String toString() {
        return "GetSubscribeResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetSubscribeResult(String str, String str2, SubscribeListData subscribeListData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = subscribeListData;
    }

    public final SubscribeListData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(SubscribeListData subscribeListData) {
        this.data = subscribeListData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
