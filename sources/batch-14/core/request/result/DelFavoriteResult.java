package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DelFavoriteResult implements Serializable {
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ DelFavoriteResult copy$default(DelFavoriteResult delFavoriteResult, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = delFavoriteResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = delFavoriteResult.errorMessage;
        }
        return delFavoriteResult.copy(str, str2);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final DelFavoriteResult copy(String str, String str2) {
        return new DelFavoriteResult(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DelFavoriteResult)) {
            return false;
        }
        DelFavoriteResult delFavoriteResult = (DelFavoriteResult) obj;
        return k.a(this.returnCode, delFavoriteResult.returnCode) && k.a(this.errorMessage, delFavoriteResult.errorMessage);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DelFavoriteResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ')';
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

    public DelFavoriteResult(String str, String str2) {
        this.returnCode = str;
        this.errorMessage = str2;
    }
}
