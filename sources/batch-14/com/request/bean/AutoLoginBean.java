package com.request.bean;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AutoLoginBean {
    private String accountType;
    private String areaCode;
    private String password;
    private String userId;
    private String username;
    private String verificationCode;
    private String verificationToken;

    public AutoLoginBean() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ AutoLoginBean copy$default(AutoLoginBean autoLoginBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = autoLoginBean.accountType;
        }
        if ((i & 2) != 0) {
            str2 = autoLoginBean.username;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = autoLoginBean.password;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = autoLoginBean.areaCode;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = autoLoginBean.verificationToken;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = autoLoginBean.verificationCode;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = autoLoginBean.userId;
        }
        return autoLoginBean.copy(str, str8, str9, str10, str11, str12, str7);
    }

    public final String component1() {
        return this.accountType;
    }

    public final String component2() {
        return this.username;
    }

    public final String component3() {
        return this.password;
    }

    public final String component4() {
        return this.areaCode;
    }

    public final String component5() {
        return this.verificationToken;
    }

    public final String component6() {
        return this.verificationCode;
    }

    public final String component7() {
        return this.userId;
    }

    public final AutoLoginBean copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        k.f(str, "accountType");
        k.f(str2, "username");
        k.f(str3, "password");
        k.f(str4, "areaCode");
        k.f(str5, "verificationToken");
        k.f(str6, "verificationCode");
        k.f(str7, "userId");
        return new AutoLoginBean(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutoLoginBean)) {
            return false;
        }
        AutoLoginBean autoLoginBean = (AutoLoginBean) obj;
        return k.a(this.accountType, autoLoginBean.accountType) && k.a(this.username, autoLoginBean.username) && k.a(this.password, autoLoginBean.password) && k.a(this.areaCode, autoLoginBean.areaCode) && k.a(this.verificationToken, autoLoginBean.verificationToken) && k.a(this.verificationCode, autoLoginBean.verificationCode) && k.a(this.userId, autoLoginBean.userId);
    }

    public int hashCode() {
        return (((((((((((this.accountType.hashCode() * 31) + this.username.hashCode()) * 31) + this.password.hashCode()) * 31) + this.areaCode.hashCode()) * 31) + this.verificationToken.hashCode()) * 31) + this.verificationCode.hashCode()) * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "AutoLoginBean(accountType=" + this.accountType + ", username=" + this.username + ", password=" + this.password + ", areaCode=" + this.areaCode + ", verificationToken=" + this.verificationToken + ", verificationCode=" + this.verificationCode + ", userId=" + this.userId + ')';
    }

    public AutoLoginBean(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        k.f(str, "accountType");
        k.f(str2, "username");
        k.f(str3, "password");
        k.f(str4, "areaCode");
        k.f(str5, "verificationToken");
        k.f(str6, "verificationCode");
        k.f(str7, "userId");
        this.accountType = str;
        this.username = str2;
        this.password = str3;
        this.areaCode = str4;
        this.verificationToken = str5;
        this.verificationCode = str6;
        this.userId = str7;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getAreaCode() {
        return this.areaCode;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getVerificationCode() {
        return this.verificationCode;
    }

    public final String getVerificationToken() {
        return this.verificationToken;
    }

    public final void setAccountType(String str) {
        k.f(str, "<set-?>");
        this.accountType = str;
    }

    public final void setAreaCode(String str) {
        k.f(str, "<set-?>");
        this.areaCode = str;
    }

    public final void setPassword(String str) {
        k.f(str, "<set-?>");
        this.password = str;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUsername(String str) {
        k.f(str, "<set-?>");
        this.username = str;
    }

    public final void setVerificationCode(String str) {
        k.f(str, "<set-?>");
        this.verificationCode = str;
    }

    public final void setVerificationToken(String str) {
        k.f(str, "<set-?>");
        this.verificationToken = str;
    }

    public /* synthetic */ AutoLoginBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7);
    }
}
