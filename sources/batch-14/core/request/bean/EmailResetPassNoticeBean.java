package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class EmailResetPassNoticeBean {
    private String email;
    private String lang;

    public static /* synthetic */ EmailResetPassNoticeBean copy$default(EmailResetPassNoticeBean emailResetPassNoticeBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emailResetPassNoticeBean.email;
        }
        if ((i & 2) != 0) {
            str2 = emailResetPassNoticeBean.lang;
        }
        return emailResetPassNoticeBean.copy(str, str2);
    }

    public final String component1() {
        return this.email;
    }

    public final String component2() {
        return this.lang;
    }

    public final EmailResetPassNoticeBean copy(String str, String str2) {
        k.f(str, "email");
        k.f(str2, "lang");
        return new EmailResetPassNoticeBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmailResetPassNoticeBean)) {
            return false;
        }
        EmailResetPassNoticeBean emailResetPassNoticeBean = (EmailResetPassNoticeBean) obj;
        return k.a(this.email, emailResetPassNoticeBean.email) && k.a(this.lang, emailResetPassNoticeBean.lang);
    }

    public int hashCode() {
        return (this.email.hashCode() * 31) + this.lang.hashCode();
    }

    public String toString() {
        return "EmailResetPassNoticeBean(email=" + this.email + ", lang=" + this.lang + ')';
    }

    public EmailResetPassNoticeBean(String str, String str2) {
        k.f(str, "email");
        k.f(str2, "lang");
        this.email = str;
        this.lang = str2;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getLang() {
        return this.lang;
    }

    public final void setEmail(String str) {
        k.f(str, "<set-?>");
        this.email = str;
    }

    public final void setLang(String str) {
        k.f(str, "<set-?>");
        this.lang = str;
    }
}
