package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class BindEmailBean {
    private String email;
    private String pwd;
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ BindEmailBean copy$default(BindEmailBean bindEmailBean, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bindEmailBean.email;
        }
        if ((i & 2) != 0) {
            str2 = bindEmailBean.type;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = bindEmailBean.pwd;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = bindEmailBean.userToken;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = bindEmailBean.userId;
        }
        return bindEmailBean.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.email;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.pwd;
    }

    public final String component4() {
        return this.userToken;
    }

    public final String component5() {
        return this.userId;
    }

    public final BindEmailBean copy(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "email");
        k.f(str2, "type");
        k.f(str3, "pwd");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        return new BindEmailBean(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BindEmailBean)) {
            return false;
        }
        BindEmailBean bindEmailBean = (BindEmailBean) obj;
        return k.a(this.email, bindEmailBean.email) && k.a(this.type, bindEmailBean.type) && k.a(this.pwd, bindEmailBean.pwd) && k.a(this.userToken, bindEmailBean.userToken) && k.a(this.userId, bindEmailBean.userId);
    }

    public int hashCode() {
        return (((((((this.email.hashCode() * 31) + this.type.hashCode()) * 31) + this.pwd.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "BindEmailBean(email=" + this.email + ", type=" + this.type + ", pwd=" + this.pwd + ", userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public BindEmailBean(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "email");
        k.f(str2, "type");
        k.f(str3, "pwd");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        this.email = str;
        this.type = str2;
        this.pwd = str3;
        this.userToken = str4;
        this.userId = str5;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPwd() {
        return this.pwd;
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

    public final void setPwd(String str) {
        k.f(str, "<set-?>");
        this.pwd = str;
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
