package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VerifyEmailCodeBean {
    private String email;
    private String type;
    private String userId;
    private String userToken;
    private String verifyCode;

    public static /* synthetic */ VerifyEmailCodeBean copy$default(VerifyEmailCodeBean verifyEmailCodeBean, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = verifyEmailCodeBean.type;
        }
        if ((i & 2) != 0) {
            str2 = verifyEmailCodeBean.email;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = verifyEmailCodeBean.verifyCode;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = verifyEmailCodeBean.userToken;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = verifyEmailCodeBean.userId;
        }
        return verifyEmailCodeBean.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.email;
    }

    public final String component3() {
        return this.verifyCode;
    }

    public final String component4() {
        return this.userToken;
    }

    public final String component5() {
        return this.userId;
    }

    public final VerifyEmailCodeBean copy(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "type");
        k.f(str2, "email");
        k.f(str3, "verifyCode");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        return new VerifyEmailCodeBean(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerifyEmailCodeBean)) {
            return false;
        }
        VerifyEmailCodeBean verifyEmailCodeBean = (VerifyEmailCodeBean) obj;
        return k.a(this.type, verifyEmailCodeBean.type) && k.a(this.email, verifyEmailCodeBean.email) && k.a(this.verifyCode, verifyEmailCodeBean.verifyCode) && k.a(this.userToken, verifyEmailCodeBean.userToken) && k.a(this.userId, verifyEmailCodeBean.userId);
    }

    public int hashCode() {
        return (((((((this.type.hashCode() * 31) + this.email.hashCode()) * 31) + this.verifyCode.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "VerifyEmailCodeBean(type=" + this.type + ", email=" + this.email + ", verifyCode=" + this.verifyCode + ", userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public VerifyEmailCodeBean(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "type");
        k.f(str2, "email");
        k.f(str3, "verifyCode");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        this.type = str;
        this.email = str2;
        this.verifyCode = str3;
        this.userToken = str4;
        this.userId = str5;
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

    public final String getVerifyCode() {
        return this.verifyCode;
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

    public final void setVerifyCode(String str) {
        k.f(str, "<set-?>");
        this.verifyCode = str;
    }
}
