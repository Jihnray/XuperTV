package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class EpgResult {
    private EpgData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ EpgResult copy$default(EpgResult epgResult, String str, String str2, EpgData epgData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = epgResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = epgResult.errorMessage;
        }
        if ((i & 4) != 0) {
            epgData = epgResult.data;
        }
        return epgResult.copy(str, str2, epgData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final EpgData component3() {
        return this.data;
    }

    public final EpgResult copy(String str, String str2, EpgData epgData) {
        k.f(str, "returnCode");
        return new EpgResult(str, str2, epgData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EpgResult)) {
            return false;
        }
        EpgResult epgResult = (EpgResult) obj;
        return k.a(this.returnCode, epgResult.returnCode) && k.a(this.errorMessage, epgResult.errorMessage) && k.a(this.data, epgResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EpgData epgData = this.data;
        return iHashCode2 + (epgData != null ? epgData.hashCode() : 0);
    }

    public String toString() {
        return "EpgResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public EpgResult(String str, String str2, EpgData epgData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = epgData;
    }

    public final EpgData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(EpgData epgData) {
        this.data = epgData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
