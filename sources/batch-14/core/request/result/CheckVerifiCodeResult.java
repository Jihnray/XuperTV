package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CheckVerifiCodeResult {
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ CheckVerifiCodeResult copy$default(CheckVerifiCodeResult checkVerifiCodeResult, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkVerifiCodeResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = checkVerifiCodeResult.errorMessage;
        }
        return checkVerifiCodeResult.copy(str, str2);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final CheckVerifiCodeResult copy(String str, String str2) {
        k.f(str, "returnCode");
        return new CheckVerifiCodeResult(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckVerifiCodeResult)) {
            return false;
        }
        CheckVerifiCodeResult checkVerifiCodeResult = (CheckVerifiCodeResult) obj;
        return k.a(this.returnCode, checkVerifiCodeResult.returnCode) && k.a(this.errorMessage, checkVerifiCodeResult.errorMessage);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CheckVerifiCodeResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ')';
    }

    public CheckVerifiCodeResult(String str, String str2) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
