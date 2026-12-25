package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetEmailSuffixResult {
    private EmailSuffixData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ GetEmailSuffixResult copy$default(GetEmailSuffixResult getEmailSuffixResult, String str, String str2, EmailSuffixData emailSuffixData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getEmailSuffixResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = getEmailSuffixResult.errorMessage;
        }
        if ((i & 4) != 0) {
            emailSuffixData = getEmailSuffixResult.data;
        }
        return getEmailSuffixResult.copy(str, str2, emailSuffixData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final EmailSuffixData component3() {
        return this.data;
    }

    public final GetEmailSuffixResult copy(String str, String str2, EmailSuffixData emailSuffixData) {
        k.f(str, "returnCode");
        return new GetEmailSuffixResult(str, str2, emailSuffixData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetEmailSuffixResult)) {
            return false;
        }
        GetEmailSuffixResult getEmailSuffixResult = (GetEmailSuffixResult) obj;
        return k.a(this.returnCode, getEmailSuffixResult.returnCode) && k.a(this.errorMessage, getEmailSuffixResult.errorMessage) && k.a(this.data, getEmailSuffixResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EmailSuffixData emailSuffixData = this.data;
        return iHashCode2 + (emailSuffixData != null ? emailSuffixData.hashCode() : 0);
    }

    public String toString() {
        return "GetEmailSuffixResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public GetEmailSuffixResult(String str, String str2, EmailSuffixData emailSuffixData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = emailSuffixData;
    }

    public final EmailSuffixData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(EmailSuffixData emailSuffixData) {
        this.data = emailSuffixData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
