package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PasswordSetBean {
    private String password;
    private String userId;
    private String userToken;

    public static /* synthetic */ PasswordSetBean copy$default(PasswordSetBean passwordSetBean, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = passwordSetBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = passwordSetBean.userId;
        }
        if ((i & 4) != 0) {
            str3 = passwordSetBean.password;
        }
        return passwordSetBean.copy(str, str2, str3);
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

    public final PasswordSetBean copy(String str, String str2, String str3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "password");
        return new PasswordSetBean(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordSetBean)) {
            return false;
        }
        PasswordSetBean passwordSetBean = (PasswordSetBean) obj;
        return k.a(this.userToken, passwordSetBean.userToken) && k.a(this.userId, passwordSetBean.userId) && k.a(this.password, passwordSetBean.password);
    }

    public int hashCode() {
        return (((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.password.hashCode();
    }

    public String toString() {
        return "PasswordSetBean(userToken=" + this.userToken + ", userId=" + this.userId + ", password=" + this.password + ')';
    }

    public PasswordSetBean(String str, String str2, String str3) {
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
