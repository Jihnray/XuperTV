package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FreeResult {
    private FreeDataBean data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ FreeResult copy$default(FreeResult freeResult, String str, String str2, FreeDataBean freeDataBean, int i, Object obj) {
        if ((i & 1) != 0) {
            str = freeResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = freeResult.errorMessage;
        }
        if ((i & 4) != 0) {
            freeDataBean = freeResult.data;
        }
        return freeResult.copy(str, str2, freeDataBean);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final FreeDataBean component3() {
        return this.data;
    }

    public final FreeResult copy(String str, String str2, FreeDataBean freeDataBean) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        return new FreeResult(str, str2, freeDataBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreeResult)) {
            return false;
        }
        FreeResult freeResult = (FreeResult) obj;
        return k.a(this.returnCode, freeResult.returnCode) && k.a(this.errorMessage, freeResult.errorMessage) && k.a(this.data, freeResult.data);
    }

    public int hashCode() {
        int iHashCode = ((this.returnCode.hashCode() * 31) + this.errorMessage.hashCode()) * 31;
        FreeDataBean freeDataBean = this.data;
        return iHashCode + (freeDataBean == null ? 0 : freeDataBean.hashCode());
    }

    public String toString() {
        return "FreeResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public FreeResult(String str, String str2, FreeDataBean freeDataBean) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = freeDataBean;
    }

    public final FreeDataBean getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(FreeDataBean freeDataBean) {
        this.data = freeDataBean;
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
