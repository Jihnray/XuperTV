package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchStatResult {
    private MatchStatData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ MatchStatResult copy$default(MatchStatResult matchStatResult, String str, String str2, MatchStatData matchStatData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = matchStatResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = matchStatResult.errorMessage;
        }
        if ((i & 4) != 0) {
            matchStatData = matchStatResult.data;
        }
        return matchStatResult.copy(str, str2, matchStatData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final MatchStatData component3() {
        return this.data;
    }

    public final MatchStatResult copy(String str, String str2, MatchStatData matchStatData) {
        k.f(str, "returnCode");
        return new MatchStatResult(str, str2, matchStatData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchStatResult)) {
            return false;
        }
        MatchStatResult matchStatResult = (MatchStatResult) obj;
        return k.a(this.returnCode, matchStatResult.returnCode) && k.a(this.errorMessage, matchStatResult.errorMessage) && k.a(this.data, matchStatResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MatchStatData matchStatData = this.data;
        return iHashCode2 + (matchStatData != null ? matchStatData.hashCode() : 0);
    }

    public String toString() {
        return "MatchStatResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public MatchStatResult(String str, String str2, MatchStatData matchStatData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = matchStatData;
    }

    public final MatchStatData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(MatchStatData matchStatData) {
        this.data = matchStatData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
