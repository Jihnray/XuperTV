package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UnbindBean {
    private String password;
    private String thridPartName;
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ UnbindBean copy$default(UnbindBean unbindBean, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = unbindBean.password;
        }
        if ((i & 2) != 0) {
            str2 = unbindBean.type;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = unbindBean.thridPartName;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = unbindBean.userToken;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = unbindBean.userId;
        }
        return unbindBean.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.password;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.thridPartName;
    }

    public final String component4() {
        return this.userToken;
    }

    public final String component5() {
        return this.userId;
    }

    public final UnbindBean copy(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "password");
        k.f(str2, "type");
        k.f(str3, "thridPartName");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        return new UnbindBean(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnbindBean)) {
            return false;
        }
        UnbindBean unbindBean = (UnbindBean) obj;
        return k.a(this.password, unbindBean.password) && k.a(this.type, unbindBean.type) && k.a(this.thridPartName, unbindBean.thridPartName) && k.a(this.userToken, unbindBean.userToken) && k.a(this.userId, unbindBean.userId);
    }

    public int hashCode() {
        return (((((((this.password.hashCode() * 31) + this.type.hashCode()) * 31) + this.thridPartName.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "UnbindBean(password=" + this.password + ", type=" + this.type + ", thridPartName=" + this.thridPartName + ", userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public UnbindBean(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "password");
        k.f(str2, "type");
        k.f(str3, "thridPartName");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        this.password = str;
        this.type = str2;
        this.thridPartName = str3;
        this.userToken = str4;
        this.userId = str5;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getThridPartName() {
        return this.thridPartName;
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

    public final void setPassword(String str) {
        k.f(str, "<set-?>");
        this.password = str;
    }

    public final void setThridPartName(String str) {
        k.f(str, "<set-?>");
        this.thridPartName = str;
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
