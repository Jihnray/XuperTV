package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SendPackageEmailBean {
    private String appId;
    private String appName;
    private String appVersion;
    private String buyerEmail;
    private String exprireTime;
    private String lang;
    private String loginType;
    private int packageId;
    private int packageType;
    private String sn;
    private String userId;
    private String userToken;

    public final String component1() {
        return this.lang;
    }

    public final String component10() {
        return this.sn;
    }

    public final String component11() {
        return this.userToken;
    }

    public final String component12() {
        return this.loginType;
    }

    public final String component2() {
        return this.userId;
    }

    public final int component3() {
        return this.packageId;
    }

    public final String component4() {
        return this.appId;
    }

    public final int component5() {
        return this.packageType;
    }

    public final String component6() {
        return this.exprireTime;
    }

    public final String component7() {
        return this.appName;
    }

    public final String component8() {
        return this.buyerEmail;
    }

    public final String component9() {
        return this.appVersion;
    }

    public final SendPackageEmailBean copy(String str, String str2, int i, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        k.f(str, "lang");
        k.f(str2, "userId");
        k.f(str3, "appId");
        k.f(str4, "exprireTime");
        k.f(str5, "appName");
        k.f(str6, "buyerEmail");
        k.f(str7, "appVersion");
        k.f(str8, "sn");
        k.f(str9, "userToken");
        k.f(str10, "loginType");
        return new SendPackageEmailBean(str, str2, i, str3, i2, str4, str5, str6, str7, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SendPackageEmailBean)) {
            return false;
        }
        SendPackageEmailBean sendPackageEmailBean = (SendPackageEmailBean) obj;
        return k.a(this.lang, sendPackageEmailBean.lang) && k.a(this.userId, sendPackageEmailBean.userId) && this.packageId == sendPackageEmailBean.packageId && k.a(this.appId, sendPackageEmailBean.appId) && this.packageType == sendPackageEmailBean.packageType && k.a(this.exprireTime, sendPackageEmailBean.exprireTime) && k.a(this.appName, sendPackageEmailBean.appName) && k.a(this.buyerEmail, sendPackageEmailBean.buyerEmail) && k.a(this.appVersion, sendPackageEmailBean.appVersion) && k.a(this.sn, sendPackageEmailBean.sn) && k.a(this.userToken, sendPackageEmailBean.userToken) && k.a(this.loginType, sendPackageEmailBean.loginType);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.lang.hashCode() * 31) + this.userId.hashCode()) * 31) + this.packageId) * 31) + this.appId.hashCode()) * 31) + this.packageType) * 31) + this.exprireTime.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.buyerEmail.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.sn.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.loginType.hashCode();
    }

    public String toString() {
        return "SendPackageEmailBean(lang=" + this.lang + ", userId=" + this.userId + ", packageId=" + this.packageId + ", appId=" + this.appId + ", packageType=" + this.packageType + ", exprireTime=" + this.exprireTime + ", appName=" + this.appName + ", buyerEmail=" + this.buyerEmail + ", appVersion=" + this.appVersion + ", sn=" + this.sn + ", userToken=" + this.userToken + ", loginType=" + this.loginType + ')';
    }

    public SendPackageEmailBean(String str, String str2, int i, String str3, int i2, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        k.f(str, "lang");
        k.f(str2, "userId");
        k.f(str3, "appId");
        k.f(str4, "exprireTime");
        k.f(str5, "appName");
        k.f(str6, "buyerEmail");
        k.f(str7, "appVersion");
        k.f(str8, "sn");
        k.f(str9, "userToken");
        k.f(str10, "loginType");
        this.lang = str;
        this.userId = str2;
        this.packageId = i;
        this.appId = str3;
        this.packageType = i2;
        this.exprireTime = str4;
        this.appName = str5;
        this.buyerEmail = str6;
        this.appVersion = str7;
        this.sn = str8;
        this.userToken = str9;
        this.loginType = str10;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getBuyerEmail() {
        return this.buyerEmail;
    }

    public final String getExprireTime() {
        return this.exprireTime;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getLoginType() {
        return this.loginType;
    }

    public final int getPackageId() {
        return this.packageId;
    }

    public final int getPackageType() {
        return this.packageType;
    }

    public final String getSn() {
        return this.sn;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setAppId(String str) {
        k.f(str, "<set-?>");
        this.appId = str;
    }

    public final void setAppName(String str) {
        k.f(str, "<set-?>");
        this.appName = str;
    }

    public final void setAppVersion(String str) {
        k.f(str, "<set-?>");
        this.appVersion = str;
    }

    public final void setBuyerEmail(String str) {
        k.f(str, "<set-?>");
        this.buyerEmail = str;
    }

    public final void setExprireTime(String str) {
        k.f(str, "<set-?>");
        this.exprireTime = str;
    }

    public final void setLang(String str) {
        k.f(str, "<set-?>");
        this.lang = str;
    }

    public final void setLoginType(String str) {
        k.f(str, "<set-?>");
        this.loginType = str;
    }

    public final void setPackageId(int i) {
        this.packageId = i;
    }

    public final void setPackageType(int i) {
        this.packageType = i;
    }

    public final void setSn(String str) {
        k.f(str, "<set-?>");
        this.sn = str;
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
