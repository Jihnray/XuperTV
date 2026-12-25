package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchScoreBoardResult {
    private MatchScoreBoardData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ MatchScoreBoardResult copy$default(MatchScoreBoardResult matchScoreBoardResult, String str, String str2, MatchScoreBoardData matchScoreBoardData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = matchScoreBoardResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = matchScoreBoardResult.errorMessage;
        }
        if ((i & 4) != 0) {
            matchScoreBoardData = matchScoreBoardResult.data;
        }
        return matchScoreBoardResult.copy(str, str2, matchScoreBoardData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final MatchScoreBoardData component3() {
        return this.data;
    }

    public final MatchScoreBoardResult copy(String str, String str2, MatchScoreBoardData matchScoreBoardData) {
        k.f(str, "returnCode");
        return new MatchScoreBoardResult(str, str2, matchScoreBoardData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchScoreBoardResult)) {
            return false;
        }
        MatchScoreBoardResult matchScoreBoardResult = (MatchScoreBoardResult) obj;
        return k.a(this.returnCode, matchScoreBoardResult.returnCode) && k.a(this.errorMessage, matchScoreBoardResult.errorMessage) && k.a(this.data, matchScoreBoardResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MatchScoreBoardData matchScoreBoardData = this.data;
        return iHashCode2 + (matchScoreBoardData != null ? matchScoreBoardData.hashCode() : 0);
    }

    public String toString() {
        return "MatchScoreBoardResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public MatchScoreBoardResult(String str, String str2, MatchScoreBoardData matchScoreBoardData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = matchScoreBoardData;
    }

    public final MatchScoreBoardData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(MatchScoreBoardData matchScoreBoardData) {
        this.data = matchScoreBoardData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
