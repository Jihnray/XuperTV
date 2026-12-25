package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class TerminalAuthResult implements Serializable {
    private String data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ TerminalAuthResult copy$default(TerminalAuthResult terminalAuthResult, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = terminalAuthResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = terminalAuthResult.errorMessage;
        }
        if ((i & 4) != 0) {
            str3 = terminalAuthResult.data;
        }
        return terminalAuthResult.copy(str, str2, str3);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final String component3() {
        return this.data;
    }

    public final TerminalAuthResult copy(String str, String str2, String str3) {
        return new TerminalAuthResult(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TerminalAuthResult)) {
            return false;
        }
        TerminalAuthResult terminalAuthResult = (TerminalAuthResult) obj;
        return k.a(this.returnCode, terminalAuthResult.returnCode) && k.a(this.errorMessage, terminalAuthResult.errorMessage) && k.a(this.data, terminalAuthResult.data);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.data;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "TerminalAuthResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public final String getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        this.returnCode = str;
    }

    public TerminalAuthResult(String str, String str2, String str3) {
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = str3;
    }
}
