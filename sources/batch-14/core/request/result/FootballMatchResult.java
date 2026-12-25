package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FootballMatchResult {
    private FootballMatchData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ FootballMatchResult copy$default(FootballMatchResult footballMatchResult, String str, String str2, FootballMatchData footballMatchData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = footballMatchResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = footballMatchResult.errorMessage;
        }
        if ((i & 4) != 0) {
            footballMatchData = footballMatchResult.data;
        }
        return footballMatchResult.copy(str, str2, footballMatchData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final FootballMatchData component3() {
        return this.data;
    }

    public final FootballMatchResult copy(String str, String str2, FootballMatchData footballMatchData) {
        k.f(str, "returnCode");
        k.f(footballMatchData, "data");
        return new FootballMatchResult(str, str2, footballMatchData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FootballMatchResult)) {
            return false;
        }
        FootballMatchResult footballMatchResult = (FootballMatchResult) obj;
        return k.a(this.returnCode, footballMatchResult.returnCode) && k.a(this.errorMessage, footballMatchResult.errorMessage) && k.a(this.data, footballMatchResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "FootballMatchResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public FootballMatchResult(String str, String str2, FootballMatchData footballMatchData) {
        k.f(str, "returnCode");
        k.f(footballMatchData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = footballMatchData;
    }

    public final FootballMatchData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(FootballMatchData footballMatchData) {
        k.f(footballMatchData, "<set-?>");
        this.data = footballMatchData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
