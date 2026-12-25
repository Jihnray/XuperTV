package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VerifyEmailCodeResult {
    private VerifyEmailCodeData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ VerifyEmailCodeResult copy$default(VerifyEmailCodeResult verifyEmailCodeResult, String str, String str2, VerifyEmailCodeData verifyEmailCodeData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = verifyEmailCodeResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = verifyEmailCodeResult.errorMessage;
        }
        if ((i & 4) != 0) {
            verifyEmailCodeData = verifyEmailCodeResult.data;
        }
        return verifyEmailCodeResult.copy(str, str2, verifyEmailCodeData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final VerifyEmailCodeData component3() {
        return this.data;
    }

    public final VerifyEmailCodeResult copy(String str, String str2, VerifyEmailCodeData verifyEmailCodeData) {
        return new VerifyEmailCodeResult(str, str2, verifyEmailCodeData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerifyEmailCodeResult)) {
            return false;
        }
        VerifyEmailCodeResult verifyEmailCodeResult = (VerifyEmailCodeResult) obj;
        return k.a(this.returnCode, verifyEmailCodeResult.returnCode) && k.a(this.errorMessage, verifyEmailCodeResult.errorMessage) && k.a(this.data, verifyEmailCodeResult.data);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        VerifyEmailCodeData verifyEmailCodeData = this.data;
        return iHashCode2 + (verifyEmailCodeData != null ? verifyEmailCodeData.hashCode() : 0);
    }

    public String toString() {
        return "VerifyEmailCodeResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public final VerifyEmailCodeData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(VerifyEmailCodeData verifyEmailCodeData) {
        this.data = verifyEmailCodeData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        this.returnCode = str;
    }

    public VerifyEmailCodeResult(String str, String str2, VerifyEmailCodeData verifyEmailCodeData) {
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = verifyEmailCodeData;
    }
}
