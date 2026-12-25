package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class StartPlayLiveResult implements Serializable {
    private StartPlayLiveResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ StartPlayLiveResult copy$default(StartPlayLiveResult startPlayLiveResult, String str, String str2, StartPlayLiveResultData startPlayLiveResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = startPlayLiveResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = startPlayLiveResult.errorMessage;
        }
        if ((i & 4) != 0) {
            startPlayLiveResultData = startPlayLiveResult.data;
        }
        return startPlayLiveResult.copy(str, str2, startPlayLiveResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final StartPlayLiveResultData component3() {
        return this.data;
    }

    public final StartPlayLiveResult copy(String str, String str2, StartPlayLiveResultData startPlayLiveResultData) {
        return new StartPlayLiveResult(str, str2, startPlayLiveResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StartPlayLiveResult)) {
            return false;
        }
        StartPlayLiveResult startPlayLiveResult = (StartPlayLiveResult) obj;
        return k.a(this.returnCode, startPlayLiveResult.returnCode) && k.a(this.errorMessage, startPlayLiveResult.errorMessage) && k.a(this.data, startPlayLiveResult.data);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        StartPlayLiveResultData startPlayLiveResultData = this.data;
        return iHashCode2 + (startPlayLiveResultData != null ? startPlayLiveResultData.hashCode() : 0);
    }

    public String toString() {
        return "StartPlayLiveResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public final StartPlayLiveResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(StartPlayLiveResultData startPlayLiveResultData) {
        this.data = startPlayLiveResultData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        this.returnCode = str;
    }

    public StartPlayLiveResult(String str, String str2, StartPlayLiveResultData startPlayLiveResultData) {
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = startPlayLiveResultData;
    }
}
