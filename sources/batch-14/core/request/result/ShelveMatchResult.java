package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ShelveMatchResult {
    private ShelveMatchList data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ ShelveMatchResult copy$default(ShelveMatchResult shelveMatchResult, String str, String str2, ShelveMatchList shelveMatchList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shelveMatchResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = shelveMatchResult.errorMessage;
        }
        if ((i & 4) != 0) {
            shelveMatchList = shelveMatchResult.data;
        }
        return shelveMatchResult.copy(str, str2, shelveMatchList);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final ShelveMatchList component3() {
        return this.data;
    }

    public final ShelveMatchResult copy(String str, String str2, ShelveMatchList shelveMatchList) {
        k.f(str, "returnCode");
        k.f(shelveMatchList, "data");
        return new ShelveMatchResult(str, str2, shelveMatchList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShelveMatchResult)) {
            return false;
        }
        ShelveMatchResult shelveMatchResult = (ShelveMatchResult) obj;
        return k.a(this.returnCode, shelveMatchResult.returnCode) && k.a(this.errorMessage, shelveMatchResult.errorMessage) && k.a(this.data, shelveMatchResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "ShelveMatchResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public ShelveMatchResult(String str, String str2, ShelveMatchList shelveMatchList) {
        k.f(str, "returnCode");
        k.f(shelveMatchList, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = shelveMatchList;
    }

    public final ShelveMatchList getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(ShelveMatchList shelveMatchList) {
        k.f(shelveMatchList, "<set-?>");
        this.data = shelveMatchList;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
