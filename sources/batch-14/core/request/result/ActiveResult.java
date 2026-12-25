package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ActiveResult implements Serializable {
    private ActiveData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ ActiveResult copy$default(ActiveResult activeResult, String str, String str2, ActiveData activeData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = activeResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = activeResult.errorMessage;
        }
        if ((i & 4) != 0) {
            activeData = activeResult.data;
        }
        return activeResult.copy(str, str2, activeData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final ActiveData component3() {
        return this.data;
    }

    public final ActiveResult copy(String str, String str2, ActiveData activeData) {
        k.f(str, "returnCode");
        k.f(activeData, "data");
        return new ActiveResult(str, str2, activeData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveResult)) {
            return false;
        }
        ActiveResult activeResult = (ActiveResult) obj;
        return k.a(this.returnCode, activeResult.returnCode) && k.a(this.errorMessage, activeResult.errorMessage) && k.a(this.data, activeResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "ActiveResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public ActiveResult(String str, String str2, ActiveData activeData) {
        k.f(str, "returnCode");
        k.f(activeData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = activeData;
    }

    public final ActiveData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(ActiveData activeData) {
        k.f(activeData, "<set-?>");
        this.data = activeData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
