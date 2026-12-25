package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UserFeedBackResult {
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ UserFeedBackResult copy$default(UserFeedBackResult userFeedBackResult, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userFeedBackResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = userFeedBackResult.errorMessage;
        }
        return userFeedBackResult.copy(str, str2);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final UserFeedBackResult copy(String str, String str2) {
        return new UserFeedBackResult(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserFeedBackResult)) {
            return false;
        }
        UserFeedBackResult userFeedBackResult = (UserFeedBackResult) obj;
        return k.a(this.returnCode, userFeedBackResult.returnCode) && k.a(this.errorMessage, userFeedBackResult.errorMessage);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "UserFeedBackResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ')';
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
        this.returnCode = str;
    }

    public UserFeedBackResult(String str, String str2) {
        this.returnCode = str;
        this.errorMessage = str2;
    }
}
