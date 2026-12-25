package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RegisterResult {
    private String data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ RegisterResult copy$default(RegisterResult registerResult, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = registerResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = registerResult.errorMessage;
        }
        if ((i & 4) != 0) {
            str3 = registerResult.data;
        }
        return registerResult.copy(str, str2, str3);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final String component3() {
        return this.data;
    }

    public final RegisterResult copy(String str, String str2, String str3) {
        return new RegisterResult(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterResult)) {
            return false;
        }
        RegisterResult registerResult = (RegisterResult) obj;
        return k.a(this.returnCode, registerResult.returnCode) && k.a(this.errorMessage, registerResult.errorMessage) && k.a(this.data, registerResult.data);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.data;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "RegisterResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public final String getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        this.returnCode = str;
    }

    public RegisterResult(String str, String str2, String str3) {
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = str3;
    }
}
