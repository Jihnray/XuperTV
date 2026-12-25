package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ExchangeResult implements Serializable {
    private ExchangeResultData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ ExchangeResult copy$default(ExchangeResult exchangeResult, String str, String str2, ExchangeResultData exchangeResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exchangeResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = exchangeResult.errorMessage;
        }
        if ((i & 4) != 0) {
            exchangeResultData = exchangeResult.data;
        }
        return exchangeResult.copy(str, str2, exchangeResultData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final ExchangeResultData component3() {
        return this.data;
    }

    public final ExchangeResult copy(String str, String str2, ExchangeResultData exchangeResultData) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        return new ExchangeResult(str, str2, exchangeResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExchangeResult)) {
            return false;
        }
        ExchangeResult exchangeResult = (ExchangeResult) obj;
        return k.a(this.returnCode, exchangeResult.returnCode) && k.a(this.errorMessage, exchangeResult.errorMessage) && k.a(this.data, exchangeResult.data);
    }

    public int hashCode() {
        int iHashCode = ((this.returnCode.hashCode() * 31) + this.errorMessage.hashCode()) * 31;
        ExchangeResultData exchangeResultData = this.data;
        return iHashCode + (exchangeResultData == null ? 0 : exchangeResultData.hashCode());
    }

    public String toString() {
        return "ExchangeResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public ExchangeResult(String str, String str2, ExchangeResultData exchangeResultData) {
        k.f(str, "returnCode");
        k.f(str2, "errorMessage");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = exchangeResultData;
    }

    public final ExchangeResultData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(ExchangeResultData exchangeResultData) {
        this.data = exchangeResultData;
    }

    public final void setErrorMessage(String str) {
        k.f(str, "<set-?>");
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
