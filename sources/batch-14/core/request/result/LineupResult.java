package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LineupResult {
    private LineupData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ LineupResult copy$default(LineupResult lineupResult, String str, String str2, LineupData lineupData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lineupResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = lineupResult.errorMessage;
        }
        if ((i & 4) != 0) {
            lineupData = lineupResult.data;
        }
        return lineupResult.copy(str, str2, lineupData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final LineupData component3() {
        return this.data;
    }

    public final LineupResult copy(String str, String str2, LineupData lineupData) {
        k.f(str, "returnCode");
        k.f(lineupData, "data");
        return new LineupResult(str, str2, lineupData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LineupResult)) {
            return false;
        }
        LineupResult lineupResult = (LineupResult) obj;
        return k.a(this.returnCode, lineupResult.returnCode) && k.a(this.errorMessage, lineupResult.errorMessage) && k.a(this.data, lineupResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "LineupResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public LineupResult(String str, String str2, LineupData lineupData) {
        k.f(str, "returnCode");
        k.f(lineupData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = lineupData;
    }

    public final LineupData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(LineupData lineupData) {
        k.f(lineupData, "<set-?>");
        this.data = lineupData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
