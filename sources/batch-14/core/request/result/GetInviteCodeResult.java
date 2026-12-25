package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetInviteCodeResult {
    private GetInviteCodeData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetInviteCodeResult copy$default(GetInviteCodeResult getInviteCodeResult, String str, String str2, GetInviteCodeData getInviteCodeData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getInviteCodeResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getInviteCodeResult.errorMessage;
        }
        if ((i & 4) != 0) {
            getInviteCodeData = getInviteCodeResult.data;
        }
        return getInviteCodeResult.copy(str, str2, getInviteCodeData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final GetInviteCodeData component3() {
        return this.data;
    }

    public final GetInviteCodeResult copy(String str, String str2, GetInviteCodeData getInviteCodeData) {
        k.f(str, "returnCode");
        return new GetInviteCodeResult(str, str2, getInviteCodeData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetInviteCodeResult)) {
            return false;
        }
        GetInviteCodeResult getInviteCodeResult = (GetInviteCodeResult) obj;
        return k.a(this.returnCode, getInviteCodeResult.returnCode) && k.a(this.errorMessage, getInviteCodeResult.errorMessage) && k.a(this.data, getInviteCodeResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        GetInviteCodeData getInviteCodeData = this.data;
        return iHashCode2 + (getInviteCodeData != null ? getInviteCodeData.hashCode() : 0);
    }

    public String toString() {
        return "GetInviteCodeResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetInviteCodeResult(String str, String str2, GetInviteCodeData getInviteCodeData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = getInviteCodeData;
    }

    public final GetInviteCodeData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(GetInviteCodeData getInviteCodeData) {
        this.data = getInviteCodeData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
