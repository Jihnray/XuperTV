package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetNextColumnResult implements Serializable {
    private GetNextColumnData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetNextColumnResult copy$default(GetNextColumnResult getNextColumnResult, String str, String str2, GetNextColumnData getNextColumnData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getNextColumnResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getNextColumnResult.errorMessage;
        }
        if ((i & 4) != 0) {
            getNextColumnData = getNextColumnResult.data;
        }
        return getNextColumnResult.copy(str, str2, getNextColumnData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final GetNextColumnData component3() {
        return this.data;
    }

    public final GetNextColumnResult copy(String str, String str2, GetNextColumnData getNextColumnData) {
        return new GetNextColumnResult(str, str2, getNextColumnData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetNextColumnResult)) {
            return false;
        }
        GetNextColumnResult getNextColumnResult = (GetNextColumnResult) obj;
        return k.a(this.returnCode, getNextColumnResult.returnCode) && k.a(this.errorMessage, getNextColumnResult.errorMessage) && k.a(this.data, getNextColumnResult.data);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        GetNextColumnData getNextColumnData = this.data;
        return iHashCode2 + (getNextColumnData != null ? getNextColumnData.hashCode() : 0);
    }

    public String toString() {
        return "GetNextColumnResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public final GetNextColumnData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(GetNextColumnData getNextColumnData) {
        this.data = getNextColumnData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        this.returnCode = str;
    }

    public GetNextColumnResult(String str, String str2, GetNextColumnData getNextColumnData) {
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = getNextColumnData;
    }
}
