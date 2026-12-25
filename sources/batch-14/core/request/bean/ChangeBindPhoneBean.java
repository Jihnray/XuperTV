package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ChangeBindPhoneBean {
    private String areaCode;
    private String loginType;
    private String phone;
    private String userId;
    private String userToken;
    private String verificationCode;

    public static /* synthetic */ ChangeBindPhoneBean copy$default(ChangeBindPhoneBean changeBindPhoneBean, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = changeBindPhoneBean.phone;
        }
        if ((i & 2) != 0) {
            str2 = changeBindPhoneBean.areaCode;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = changeBindPhoneBean.verificationCode;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = changeBindPhoneBean.userToken;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = changeBindPhoneBean.userId;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = changeBindPhoneBean.loginType;
        }
        return changeBindPhoneBean.copy(str, str7, str8, str9, str10, str6);
    }

    public final String component1() {
        return this.phone;
    }

    public final String component2() {
        return this.areaCode;
    }

    public final String component3() {
        return this.verificationCode;
    }

    public final String component4() {
        return this.userToken;
    }

    public final String component5() {
        return this.userId;
    }

    public final String component6() {
        return this.loginType;
    }

    public final ChangeBindPhoneBean copy(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "phone");
        k.f(str2, "areaCode");
        k.f(str3, "verificationCode");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        k.f(str6, "loginType");
        return new ChangeBindPhoneBean(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChangeBindPhoneBean)) {
            return false;
        }
        ChangeBindPhoneBean changeBindPhoneBean = (ChangeBindPhoneBean) obj;
        return k.a(this.phone, changeBindPhoneBean.phone) && k.a(this.areaCode, changeBindPhoneBean.areaCode) && k.a(this.verificationCode, changeBindPhoneBean.verificationCode) && k.a(this.userToken, changeBindPhoneBean.userToken) && k.a(this.userId, changeBindPhoneBean.userId) && k.a(this.loginType, changeBindPhoneBean.loginType);
    }

    public int hashCode() {
        return (((((((((this.phone.hashCode() * 31) + this.areaCode.hashCode()) * 31) + this.verificationCode.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.loginType.hashCode();
    }

    public String toString() {
        return "ChangeBindPhoneBean(phone=" + this.phone + ", areaCode=" + this.areaCode + ", verificationCode=" + this.verificationCode + ", userToken=" + this.userToken + ", userId=" + this.userId + ", loginType=" + this.loginType + ')';
    }

    public ChangeBindPhoneBean(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "phone");
        k.f(str2, "areaCode");
        k.f(str3, "verificationCode");
        k.f(str4, "userToken");
        k.f(str5, "userId");
        k.f(str6, "loginType");
        this.phone = str;
        this.areaCode = str2;
        this.verificationCode = str3;
        this.userToken = str4;
        this.userId = str5;
        this.loginType = str6;
    }

    public final String getAreaCode() {
        return this.areaCode;
    }

    public final String getLoginType() {
        return this.loginType;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final String getVerificationCode() {
        return this.verificationCode;
    }

    public final void setAreaCode(String str) {
        k.f(str, "<set-?>");
        this.areaCode = str;
    }

    public final void setLoginType(String str) {
        k.f(str, "<set-?>");
        this.loginType = str;
    }

    public final void setPhone(String str) {
        k.f(str, "<set-?>");
        this.phone = str;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }

    public final void setVerificationCode(String str) {
        k.f(str, "<set-?>");
        this.verificationCode = str;
    }
}
