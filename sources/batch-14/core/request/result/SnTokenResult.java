package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SnTokenResult implements Serializable {
    private SnTokenData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ SnTokenResult copy$default(SnTokenResult snTokenResult, String str, String str2, SnTokenData snTokenData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = snTokenResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = snTokenResult.errorMessage;
        }
        if ((i & 4) != 0) {
            snTokenData = snTokenResult.data;
        }
        return snTokenResult.copy(str, str2, snTokenData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final SnTokenData component3() {
        return this.data;
    }

    public final SnTokenResult copy(String str, String str2, SnTokenData snTokenData) {
        k.f(str, "returnCode");
        k.f(snTokenData, "data");
        return new SnTokenResult(str, str2, snTokenData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SnTokenResult)) {
            return false;
        }
        SnTokenResult snTokenResult = (SnTokenResult) obj;
        return k.a(this.returnCode, snTokenResult.returnCode) && k.a(this.errorMessage, snTokenResult.errorMessage) && k.a(this.data, snTokenResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "SnTokenResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public SnTokenResult(String str, String str2, SnTokenData snTokenData) {
        k.f(str, "returnCode");
        k.f(snTokenData, "data");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = snTokenData;
    }

    public final SnTokenData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(SnTokenData snTokenData) {
        k.f(snTokenData, "<set-?>");
        this.data = snTokenData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
