package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LoginResult implements Serializable {
    private LoginResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ LoginResult copy$default(LoginResult loginResult, String str, String str2, LoginResultData loginResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = loginResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = loginResult.errorMessage;
        }
        if ((i & 4) != 0) {
            loginResultData = loginResult.data;
        }
        return loginResult.copy(str, str2, loginResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final LoginResultData component3() {
        return this.data;
    }

    public final LoginResult copy(String str, String str2, LoginResultData loginResultData) {
        k.f(str, "returnCode");
        k.f(loginResultData, "data");
        return new LoginResult(str, str2, loginResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginResult)) {
            return false;
        }
        LoginResult loginResult = (LoginResult) obj;
        return k.a(this.returnCode, loginResult.returnCode) && k.a(this.errorMessage, loginResult.errorMessage) && k.a(this.data, loginResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "LoginResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public LoginResult(String str, String str2, LoginResultData loginResultData) {
        k.f(str, "returnCode");
        k.f(loginResultData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = loginResultData;
    }

    public final LoginResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(LoginResultData loginResultData) {
        k.f(loginResultData, "<set-?>");
        this.data = loginResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
