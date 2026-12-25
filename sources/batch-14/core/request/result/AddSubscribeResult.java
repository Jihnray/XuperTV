package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AddSubscribeResult {
    private AddSubscribeData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ AddSubscribeResult copy$default(AddSubscribeResult addSubscribeResult, String str, String str2, AddSubscribeData addSubscribeData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = addSubscribeResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = addSubscribeResult.errorMessage;
        }
        if ((i & 4) != 0) {
            addSubscribeData = addSubscribeResult.data;
        }
        return addSubscribeResult.copy(str, str2, addSubscribeData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final AddSubscribeData component3() {
        return this.data;
    }

    public final AddSubscribeResult copy(String str, String str2, AddSubscribeData addSubscribeData) {
        k.f(str, "returnCode");
        return new AddSubscribeResult(str, str2, addSubscribeData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddSubscribeResult)) {
            return false;
        }
        AddSubscribeResult addSubscribeResult = (AddSubscribeResult) obj;
        return k.a(this.returnCode, addSubscribeResult.returnCode) && k.a(this.errorMessage, addSubscribeResult.errorMessage) && k.a(this.data, addSubscribeResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AddSubscribeData addSubscribeData = this.data;
        return iHashCode2 + (addSubscribeData != null ? addSubscribeData.hashCode() : 0);
    }

    public String toString() {
        return "AddSubscribeResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public AddSubscribeResult(String str, String str2, AddSubscribeData addSubscribeData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = addSubscribeData;
    }

    public final AddSubscribeData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(AddSubscribeData addSubscribeData) {
        this.data = addSubscribeData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
