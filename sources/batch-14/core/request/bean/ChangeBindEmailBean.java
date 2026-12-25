package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ChangeBindEmailBean {
    private String email;
    private String type;
    private String userId;
    private String userToken;
    private String verifyCode;

    public static /* synthetic */ ChangeBindEmailBean copy$default(ChangeBindEmailBean changeBindEmailBean, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = changeBindEmailBean.email;
        }
        if ((i & 2) != 0) {
            str2 = changeBindEmailBean.type;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = changeBindEmailBean.verifyCode;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = changeBindEmailBean.userToken;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = changeBindEmailBean.userId;
        }
        return changeBindEmailBean.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.email;
    }

    public final String component2() {
        return this.type;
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

    public final ChangeBindEmailBean copy(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "email");
        k.f(str2, "type");
        k.f(str3, "verifyCode");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        return new ChangeBindEmailBean(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChangeBindEmailBean)) {
            return false;
        }
        ChangeBindEmailBean changeBindEmailBean = (ChangeBindEmailBean) obj;
        return k.a(this.email, changeBindEmailBean.email) && k.a(this.type, changeBindEmailBean.type) && k.a(this.verifyCode, changeBindEmailBean.verifyCode) && k.a(this.userToken, changeBindEmailBean.userToken) && k.a(this.userId, changeBindEmailBean.userId);
    }

    public int hashCode() {
        return (((((((this.email.hashCode() * 31) + this.type.hashCode()) * 31) + this.verifyCode.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "ChangeBindEmailBean(email=" + this.email + ", type=" + this.type + ", verifyCode=" + this.verifyCode + ", userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public ChangeBindEmailBean(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "email");
        k.f(str2, "type");
        k.f(str3, "verifyCode");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        this.email = str;
        this.type = str2;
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
