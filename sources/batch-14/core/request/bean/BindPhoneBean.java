package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class BindPhoneBean {
    private String areaCode;
    private String phone;
    private String pwd;
    private String userId;
    private String userToken;
    private String verificationCode;

    public static /* synthetic */ BindPhoneBean copy$default(BindPhoneBean bindPhoneBean, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bindPhoneBean.phone;
        }
        if ((i & 2) != 0) {
            str2 = bindPhoneBean.areaCode;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = bindPhoneBean.verificationCode;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = bindPhoneBean.pwd;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = bindPhoneBean.userId;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = bindPhoneBean.userToken;
        }
        return bindPhoneBean.copy(str, str7, str8, str9, str10, str6);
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
        return this.pwd;
    }

    public final String component5() {
        return this.userId;
    }

    public final String component6() {
        return this.userToken;
    }

    public final BindPhoneBean copy(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "phone");
        k.f(str2, "areaCode");
        k.f(str3, "verificationCode");
        k.f(str5, "userId");
        k.f(str6, "userToken");
        return new BindPhoneBean(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BindPhoneBean)) {
            return false;
        }
        BindPhoneBean bindPhoneBean = (BindPhoneBean) obj;
        return k.a(this.phone, bindPhoneBean.phone) && k.a(this.areaCode, bindPhoneBean.areaCode) && k.a(this.verificationCode, bindPhoneBean.verificationCode) && k.a(this.pwd, bindPhoneBean.pwd) && k.a(this.userId, bindPhoneBean.userId) && k.a(this.userToken, bindPhoneBean.userToken);
    }

    public int hashCode() {
        int iHashCode = ((((this.phone.hashCode() * 31) + this.areaCode.hashCode()) * 31) + this.verificationCode.hashCode()) * 31;
        String str = this.pwd;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.userId.hashCode()) * 31) + this.userToken.hashCode();
    }

    public String toString() {
        return "BindPhoneBean(phone=" + this.phone + ", areaCode=" + this.areaCode + ", verificationCode=" + this.verificationCode + ", pwd=" + this.pwd + ", userId=" + this.userId + ", userToken=" + this.userToken + ')';
    }

    public BindPhoneBean(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "phone");
        k.f(str2, "areaCode");
        k.f(str3, "verificationCode");
        k.f(str5, "userId");
        k.f(str6, "userToken");
        this.phone = str;
        this.areaCode = str2;
        this.verificationCode = str3;
        this.pwd = str4;
        this.userId = str5;
        this.userToken = str6;
    }

    public final String getAreaCode() {
        return this.areaCode;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getPwd() {
        return this.pwd;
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

    public final void setPhone(String str) {
        k.f(str, "<set-?>");
        this.phone = str;
    }

    public final void setPwd(String str) {
        this.pwd = str;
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
