package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PasswordCheckBean {
    private String password;
    private String userId;
    private String userToken;

    public static /* synthetic */ PasswordCheckBean copy$default(PasswordCheckBean passwordCheckBean, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = passwordCheckBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = passwordCheckBean.userId;
        }
        if ((i & 4) != 0) {
            str3 = passwordCheckBean.password;
        }
        return passwordCheckBean.copy(str, str2, str3);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.password;
    }

    public final PasswordCheckBean copy(String str, String str2, String str3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "password");
        return new PasswordCheckBean(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordCheckBean)) {
            return false;
        }
        PasswordCheckBean passwordCheckBean = (PasswordCheckBean) obj;
        return k.a(this.userToken, passwordCheckBean.userToken) && k.a(this.userId, passwordCheckBean.userId) && k.a(this.password, passwordCheckBean.password);
    }

    public int hashCode() {
        return (((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.password.hashCode();
    }

    public String toString() {
        return "PasswordCheckBean(userToken=" + this.userToken + ", userId=" + this.userId + ", password=" + this.password + ')';
    }

    public PasswordCheckBean(String str, String str2, String str3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "password");
        this.userToken = str;
        this.userId = str2;
        this.password = str3;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setPassword(String str) {
        k.f(str, "<set-?>");
        this.password = str;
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
