package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class EmailSuffixData {
    private String emailSuffixStr;

    public static /* synthetic */ EmailSuffixData copy$default(EmailSuffixData emailSuffixData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emailSuffixData.emailSuffixStr;
        }
        return emailSuffixData.copy(str);
    }

    public final String component1() {
        return this.emailSuffixStr;
    }

    public final EmailSuffixData copy(String str) {
        k.f(str, "emailSuffixStr");
        return new EmailSuffixData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EmailSuffixData) && k.a(this.emailSuffixStr, ((EmailSuffixData) obj).emailSuffixStr);
    }

    public int hashCode() {
        return this.emailSuffixStr.hashCode();
    }

    public String toString() {
        return "EmailSuffixData(emailSuffixStr=" + this.emailSuffixStr + ')';
    }

    public EmailSuffixData(String str) {
        k.f(str, "emailSuffixStr");
        this.emailSuffixStr = str;
    }

    public final String getEmailSuffixStr() {
        return this.emailSuffixStr;
    }

    public final void setEmailSuffixStr(String str) {
        k.f(str, "<set-?>");
        this.emailSuffixStr = str;
    }
}
