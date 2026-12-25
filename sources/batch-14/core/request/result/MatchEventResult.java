package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchEventResult {
    private MatchEventData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ MatchEventResult copy$default(MatchEventResult matchEventResult, String str, String str2, MatchEventData matchEventData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = matchEventResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = matchEventResult.errorMessage;
        }
        if ((i & 4) != 0) {
            matchEventData = matchEventResult.data;
        }
        return matchEventResult.copy(str, str2, matchEventData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final MatchEventData component3() {
        return this.data;
    }

    public final MatchEventResult copy(String str, String str2, MatchEventData matchEventData) {
        k.f(str, "returnCode");
        return new MatchEventResult(str, str2, matchEventData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchEventResult)) {
            return false;
        }
        MatchEventResult matchEventResult = (MatchEventResult) obj;
        return k.a(this.returnCode, matchEventResult.returnCode) && k.a(this.errorMessage, matchEventResult.errorMessage) && k.a(this.data, matchEventResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MatchEventData matchEventData = this.data;
        return iHashCode2 + (matchEventData != null ? matchEventData.hashCode() : 0);
    }

    public String toString() {
        return "MatchEventResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public MatchEventResult(String str, String str2, MatchEventData matchEventData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = matchEventData;
    }

    public final MatchEventData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(MatchEventData matchEventData) {
        this.data = matchEventData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
