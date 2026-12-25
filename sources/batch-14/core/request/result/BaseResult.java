package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class BaseResult implements Serializable {
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ BaseResult copy$default(BaseResult baseResult, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = baseResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = baseResult.errorMessage;
        }
        return baseResult.copy(str, str2);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final BaseResult copy(String str, String str2) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        return new BaseResult(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseResult)) {
            return false;
        }
        BaseResult baseResult = (BaseResult) obj;
        return k.a(this.returnCode, baseResult.returnCode) && k.a(this.errorMessage, baseResult.errorMessage);
    }

    public int hashCode() {
        return (this.returnCode.hashCode() * 31) + this.errorMessage.hashCode();
    }

    public String toString() {
        return "BaseResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ')';
    }

    public BaseResult(String str, String str2) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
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
        k.f(str, "<set-?>");
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
