package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UnBindEmailResult {
    private UnBindEmailData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ UnBindEmailResult copy$default(UnBindEmailResult unBindEmailResult, String str, String str2, UnBindEmailData unBindEmailData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = unBindEmailResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = unBindEmailResult.errorMessage;
        }
        if ((i & 4) != 0) {
            unBindEmailData = unBindEmailResult.data;
        }
        return unBindEmailResult.copy(str, str2, unBindEmailData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final UnBindEmailData component3() {
        return this.data;
    }

    public final UnBindEmailResult copy(String str, String str2, UnBindEmailData unBindEmailData) {
        return new UnBindEmailResult(str, str2, unBindEmailData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnBindEmailResult)) {
            return false;
        }
        UnBindEmailResult unBindEmailResult = (UnBindEmailResult) obj;
        return k.a(this.returnCode, unBindEmailResult.returnCode) && k.a(this.errorMessage, unBindEmailResult.errorMessage) && k.a(this.data, unBindEmailResult.data);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UnBindEmailData unBindEmailData = this.data;
        return iHashCode2 + (unBindEmailData != null ? unBindEmailData.hashCode() : 0);
    }

    public String toString() {
        return "UnBindEmailResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public final UnBindEmailData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(UnBindEmailData unBindEmailData) {
        this.data = unBindEmailData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        this.returnCode = str;
    }

    public UnBindEmailResult(String str, String str2, UnBindEmailData unBindEmailData) {
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = unBindEmailData;
    }
}
