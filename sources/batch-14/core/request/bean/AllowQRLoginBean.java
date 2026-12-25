package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AllowQRLoginBean {
    private String isAllow;
    private String qrtoken;
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ AllowQRLoginBean copy$default(AllowQRLoginBean allowQRLoginBean, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = allowQRLoginBean.type;
        }
        if ((i & 2) != 0) {
            str2 = allowQRLoginBean.userToken;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = allowQRLoginBean.userId;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = allowQRLoginBean.qrtoken;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = allowQRLoginBean.isAllow;
        }
        return allowQRLoginBean.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.userToken;
    }

    public final String component3() {
        return this.userId;
    }

    public final String component4() {
        return this.qrtoken;
    }

    public final String component5() {
        return this.isAllow;
    }

    public final AllowQRLoginBean copy(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "type");
        k.f(str2, "userToken");
        k.f(str3, "userId");
        k.f(str4, "qrtoken");
        k.f(str5, "isAllow");
        return new AllowQRLoginBean(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AllowQRLoginBean)) {
            return false;
        }
        AllowQRLoginBean allowQRLoginBean = (AllowQRLoginBean) obj;
        return k.a(this.type, allowQRLoginBean.type) && k.a(this.userToken, allowQRLoginBean.userToken) && k.a(this.userId, allowQRLoginBean.userId) && k.a(this.qrtoken, allowQRLoginBean.qrtoken) && k.a(this.isAllow, allowQRLoginBean.isAllow);
    }

    public int hashCode() {
        return (((((((this.type.hashCode() * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.qrtoken.hashCode()) * 31) + this.isAllow.hashCode();
    }

    public String toString() {
        return "AllowQRLoginBean(type=" + this.type + ", userToken=" + this.userToken + ", userId=" + this.userId + ", qrtoken=" + this.qrtoken + ", isAllow=" + this.isAllow + ')';
    }

    public AllowQRLoginBean(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "type");
        k.f(str2, "userToken");
        k.f(str3, "userId");
        k.f(str4, "qrtoken");
        k.f(str5, "isAllow");
        this.type = str;
        this.userToken = str2;
        this.userId = str3;
        this.qrtoken = str4;
        this.isAllow = str5;
    }

    public final String getQrtoken() {
        return this.qrtoken;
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

    public final String isAllow() {
        return this.isAllow;
    }

    public final void setAllow(String str) {
        k.f(str, "<set-?>");
        this.isAllow = str;
    }

    public final void setQrtoken(String str) {
        k.f(str, "<set-?>");
        this.qrtoken = str;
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
