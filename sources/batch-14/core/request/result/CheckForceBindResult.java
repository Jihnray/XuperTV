package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CheckForceBindResult {
    private ForceBindData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ CheckForceBindResult copy$default(CheckForceBindResult checkForceBindResult, String str, String str2, ForceBindData forceBindData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkForceBindResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = checkForceBindResult.errorMessage;
        }
        if ((i & 4) != 0) {
            forceBindData = checkForceBindResult.data;
        }
        return checkForceBindResult.copy(str, str2, forceBindData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final ForceBindData component3() {
        return this.data;
    }

    public final CheckForceBindResult copy(String str, String str2, ForceBindData forceBindData) {
        k.f(str, "returnCode");
        return new CheckForceBindResult(str, str2, forceBindData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckForceBindResult)) {
            return false;
        }
        CheckForceBindResult checkForceBindResult = (CheckForceBindResult) obj;
        return k.a(this.returnCode, checkForceBindResult.returnCode) && k.a(this.errorMessage, checkForceBindResult.errorMessage) && k.a(this.data, checkForceBindResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ForceBindData forceBindData = this.data;
        return iHashCode2 + (forceBindData != null ? forceBindData.hashCode() : 0);
    }

    public String toString() {
        return "CheckForceBindResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public CheckForceBindResult(String str, String str2, ForceBindData forceBindData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = forceBindData;
    }

    public final ForceBindData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(ForceBindData forceBindData) {
        this.data = forceBindData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
