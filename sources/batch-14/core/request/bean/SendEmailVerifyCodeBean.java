package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SendEmailVerifyCodeBean {
    private String email;
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ SendEmailVerifyCodeBean copy$default(SendEmailVerifyCodeBean sendEmailVerifyCodeBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sendEmailVerifyCodeBean.email;
        }
        if ((i & 2) != 0) {
            str2 = sendEmailVerifyCodeBean.type;
        }
        if ((i & 4) != 0) {
            str3 = sendEmailVerifyCodeBean.userToken;
        }
        if ((i & 8) != 0) {
            str4 = sendEmailVerifyCodeBean.userId;
        }
        return sendEmailVerifyCodeBean.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.email;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.userToken;
    }

    public final String component4() {
        return this.userId;
    }

    public final SendEmailVerifyCodeBean copy(String str, String str2, String str3, String str4) {
        k.f(str, "email");
        k.f(str2, "type");
        k.f(str3, "userToken");
        k.f(str4, "userId");
        return new SendEmailVerifyCodeBean(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SendEmailVerifyCodeBean)) {
            return false;
        }
        SendEmailVerifyCodeBean sendEmailVerifyCodeBean = (SendEmailVerifyCodeBean) obj;
        return k.a(this.email, sendEmailVerifyCodeBean.email) && k.a(this.type, sendEmailVerifyCodeBean.type) && k.a(this.userToken, sendEmailVerifyCodeBean.userToken) && k.a(this.userId, sendEmailVerifyCodeBean.userId);
    }

    public int hashCode() {
        return (((((this.email.hashCode() * 31) + this.type.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "SendEmailVerifyCodeBean(email=" + this.email + ", type=" + this.type + ", userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public SendEmailVerifyCodeBean(String str, String str2, String str3, String str4) {
        k.f(str, "email");
        k.f(str2, "type");
        k.f(str3, "userToken");
        k.f(str4, "userId");
        this.email = str;
        this.type = str2;
        this.userToken = str3;
        this.userId = str4;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setEmail(String str) {
        k.f(str, "<set-?>");
        this.email = str;
    }

    public final void setType(String str) {
        k.f(str, "<set-?>");
        this.type = str;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }
}
