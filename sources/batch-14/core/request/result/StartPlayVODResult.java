package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class StartPlayVODResult implements Serializable {
    private StartPlayVODResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ StartPlayVODResult copy$default(StartPlayVODResult startPlayVODResult, String str, String str2, StartPlayVODResultData startPlayVODResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = startPlayVODResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = startPlayVODResult.errorMessage;
        }
        if ((i & 4) != 0) {
            startPlayVODResultData = startPlayVODResult.data;
        }
        return startPlayVODResult.copy(str, str2, startPlayVODResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final StartPlayVODResultData component3() {
        return this.data;
    }

    public final StartPlayVODResult copy(String str, String str2, StartPlayVODResultData startPlayVODResultData) {
        k.f(str, "returnCode");
        k.f(startPlayVODResultData, "data");
        return new StartPlayVODResult(str, str2, startPlayVODResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StartPlayVODResult)) {
            return false;
        }
        StartPlayVODResult startPlayVODResult = (StartPlayVODResult) obj;
        return k.a(this.returnCode, startPlayVODResult.returnCode) && k.a(this.errorMessage, startPlayVODResult.errorMessage) && k.a(this.data, startPlayVODResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "StartPlayVODResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public StartPlayVODResult(String str, String str2, StartPlayVODResultData startPlayVODResultData) {
        k.f(str, "returnCode");
        k.f(startPlayVODResultData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = startPlayVODResultData;
    }

    public final StartPlayVODResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(StartPlayVODResultData startPlayVODResultData) {
        k.f(startPlayVODResultData, "<set-?>");
        this.data = startPlayVODResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
