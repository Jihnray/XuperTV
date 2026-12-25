package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LoginResultData implements Serializable {
    private String accountType;
    private String activeTime;
    private String appModel;
    private String areaCode;
    private String areaFlag;
    private List<AuthInfoList> authInfoList;
    private int availableTime;
    private String bindMail;
    private String bindMobile;
    private String cacheTime;
    private String chargeFlag;
    private String childLockPwd;
    private String customer;
    private String email;
    private int expRemainingDays;
    private String getFreeAuthDays;
    private String getFreeAuthFlag;
    private String hasFreeAuth;
    private String hasPay;
    private String hasPwd;
    private String heartBeatTime;
    private String mobile;
    private String nowTime;
    private String payCoreAddress;
    private String playlistUrl;
    private List<PortalCodeList> portalCodeList;
    private String pwdTip;
    private String qrcodeDisplay;
    private String qrcodeMessage;
    private String recommCacheTime;
    private int remainingDays;
    private String renewFlag;
    private String restrictedStatus;
    private String showFlag;
    private String showType;
    private String tips;
    private String token;
    private String type;
    private String userId;
    private String userIdentity;
    private String userToken;
    private String userType;
    private String verificationToken;
    private int vodFreeCount;

    public LoginResultData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, List<PortalCodeList> list, String str13, String str14, String str15, String str16, String str17, String str18, int i, String str19, String str20, String str21, String str22, String str23, String str24, int i2, int i3, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, int i4, String str36, String str37, String str38, List<AuthInfoList> list2) {
        k.f(str, "userId");
        k.f(str2, "token");
        k.f(str3, "userToken");
        k.f(str4, "customer");
        k.f(str5, "bindMail");
        k.f(str7, "hasPay");
        k.f(str8, "restrictedStatus");
        k.f(str9, "hasPwd");
        k.f(str11, "userIdentity");
        k.f(str12, "appModel");
        k.f(str17, "bindMobile");
        k.f(str21, "heartBeatTime");
        k.f(str29, "getFreeAuthFlag");
        this.userId = str;
        this.token = str2;
        this.userToken = str3;
        this.customer = str4;
        this.bindMail = str5;
        this.email = str6;
        this.hasPay = str7;
        this.restrictedStatus = str8;
        this.hasPwd = str9;
        this.childLockPwd = str10;
        this.userIdentity = str11;
        this.appModel = str12;
        this.portalCodeList = list;
        this.accountType = str13;
        this.activeTime = str14;
        this.areaCode = str15;
        this.mobile = str16;
        this.bindMobile = str17;
        this.verificationToken = str18;
        this.vodFreeCount = i;
        this.cacheTime = str19;
        this.recommCacheTime = str20;
        this.heartBeatTime = str21;
        this.nowTime = str22;
        this.tips = str23;
        this.type = str24;
        this.remainingDays = i2;
        this.expRemainingDays = i3;
        this.qrcodeMessage = str25;
        this.qrcodeDisplay = str26;
        this.payCoreAddress = str27;
        this.userType = str28;
        this.getFreeAuthFlag = str29;
        this.getFreeAuthDays = str30;
        this.hasFreeAuth = str31;
        this.showFlag = str32;
        this.showType = str33;
        this.renewFlag = str34;
        this.areaFlag = str35;
        this.availableTime = i4;
        this.playlistUrl = str36;
        this.pwdTip = str37;
        this.chargeFlag = str38;
        this.authInfoList = list2;
    }

    public final String component1() {
        return this.userId;
    }

    public final String component10() {
        return this.childLockPwd;
    }

    public final String component11() {
        return this.userIdentity;
    }

    public final String component12() {
        return this.appModel;
    }

    public final List<PortalCodeList> component13() {
        return this.portalCodeList;
    }

    public final String component14() {
        return this.accountType;
    }

    public final String component15() {
        return this.activeTime;
    }

    public final String component16() {
        return this.areaCode;
    }

    public final String component17() {
        return this.mobile;
    }

    public final String component18() {
        return this.bindMobile;
    }

    public final String component19() {
        return this.verificationToken;
    }

    public final String component2() {
        return this.token;
    }

    public final int component20() {
        return this.vodFreeCount;
    }

    public final String component21() {
        return this.cacheTime;
    }

    public final String component22() {
        return this.recommCacheTime;
    }

    public final String component23() {
        return this.heartBeatTime;
    }

    public final String component24() {
        return this.nowTime;
    }

    public final String component25() {
        return this.tips;
    }

    public final String component26() {
        return this.type;
    }

    public final int component27() {
        return this.remainingDays;
    }

    public final int component28() {
        return this.expRemainingDays;
    }

    public final String component29() {
        return this.qrcodeMessage;
    }

    public final String component3() {
        return this.userToken;
    }

    public final String component30() {
        return this.qrcodeDisplay;
    }

    public final String component31() {
        return this.payCoreAddress;
    }

    public final String component32() {
        return this.userType;
    }

    public final String component33() {
        return this.getFreeAuthFlag;
    }

    public final String component34() {
        return this.getFreeAuthDays;
    }

    public final String component35() {
        return this.hasFreeAuth;
    }

    public final String component36() {
        return this.showFlag;
    }

    public final String component37() {
        return this.showType;
    }

    public final String component38() {
        return this.renewFlag;
    }

    public final String component39() {
        return this.areaFlag;
    }

    public final String component4() {
        return this.customer;
    }

    public final int component40() {
        return this.availableTime;
    }

    public final String component41() {
        return this.playlistUrl;
    }

    public final String component42() {
        return this.pwdTip;
    }

    public final String component43() {
        return this.chargeFlag;
    }

    public final List<AuthInfoList> component44() {
        return this.authInfoList;
    }

    public final String component5() {
        return this.bindMail;
    }

    public final String component6() {
        return this.email;
    }

    public final String component7() {
        return this.hasPay;
    }

    public final String component8() {
        return this.restrictedStatus;
    }

    public final String component9() {
        return this.hasPwd;
    }

    public final LoginResultData copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, List<PortalCodeList> list, String str13, String str14, String str15, String str16, String str17, String str18, int i, String str19, String str20, String str21, String str22, String str23, String str24, int i2, int i3, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, int i4, String str36, String str37, String str38, List<AuthInfoList> list2) {
        k.f(str, "userId");
        k.f(str2, "token");
        k.f(str3, "userToken");
        k.f(str4, "customer");
        k.f(str5, "bindMail");
        k.f(str7, "hasPay");
        k.f(str8, "restrictedStatus");
        k.f(str9, "hasPwd");
        k.f(str11, "userIdentity");
        k.f(str12, "appModel");
        k.f(str17, "bindMobile");
        k.f(str21, "heartBeatTime");
        k.f(str29, "getFreeAuthFlag");
        return new LoginResultData(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, list, str13, str14, str15, str16, str17, str18, i, str19, str20, str21, str22, str23, str24, i2, i3, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, i4, str36, str37, str38, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginResultData)) {
            return false;
        }
        LoginResultData loginResultData = (LoginResultData) obj;
        return k.a(this.userId, loginResultData.userId) && k.a(this.token, loginResultData.token) && k.a(this.userToken, loginResultData.userToken) && k.a(this.customer, loginResultData.customer) && k.a(this.bindMail, loginResultData.bindMail) && k.a(this.email, loginResultData.email) && k.a(this.hasPay, loginResultData.hasPay) && k.a(this.restrictedStatus, loginResultData.restrictedStatus) && k.a(this.hasPwd, loginResultData.hasPwd) && k.a(this.childLockPwd, loginResultData.childLockPwd) && k.a(this.userIdentity, loginResultData.userIdentity) && k.a(this.appModel, loginResultData.appModel) && k.a(this.portalCodeList, loginResultData.portalCodeList) && k.a(this.accountType, loginResultData.accountType) && k.a(this.activeTime, loginResultData.activeTime) && k.a(this.areaCode, loginResultData.areaCode) && k.a(this.mobile, loginResultData.mobile) && k.a(this.bindMobile, loginResultData.bindMobile) && k.a(this.verificationToken, loginResultData.verificationToken) && this.vodFreeCount == loginResultData.vodFreeCount && k.a(this.cacheTime, loginResultData.cacheTime) && k.a(this.recommCacheTime, loginResultData.recommCacheTime) && k.a(this.heartBeatTime, loginResultData.heartBeatTime) && k.a(this.nowTime, loginResultData.nowTime) && k.a(this.tips, loginResultData.tips) && k.a(this.type, loginResultData.type) && this.remainingDays == loginResultData.remainingDays && this.expRemainingDays == loginResultData.expRemainingDays && k.a(this.qrcodeMessage, loginResultData.qrcodeMessage) && k.a(this.qrcodeDisplay, loginResultData.qrcodeDisplay) && k.a(this.payCoreAddress, loginResultData.payCoreAddress) && k.a(this.userType, loginResultData.userType) && k.a(this.getFreeAuthFlag, loginResultData.getFreeAuthFlag) && k.a(this.getFreeAuthDays, loginResultData.getFreeAuthDays) && k.a(this.hasFreeAuth, loginResultData.hasFreeAuth) && k.a(this.showFlag, loginResultData.showFlag) && k.a(this.showType, loginResultData.showType) && k.a(this.renewFlag, loginResultData.renewFlag) && k.a(this.areaFlag, loginResultData.areaFlag) && this.availableTime == loginResultData.availableTime && k.a(this.playlistUrl, loginResultData.playlistUrl) && k.a(this.pwdTip, loginResultData.pwdTip) && k.a(this.chargeFlag, loginResultData.chargeFlag) && k.a(this.authInfoList, loginResultData.authInfoList);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.userId.hashCode() * 31) + this.token.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.customer.hashCode()) * 31) + this.bindMail.hashCode()) * 31;
        String str = this.email;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.hasPay.hashCode()) * 31) + this.restrictedStatus.hashCode()) * 31) + this.hasPwd.hashCode()) * 31;
        String str2 = this.childLockPwd;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.userIdentity.hashCode()) * 31) + this.appModel.hashCode()) * 31;
        List<PortalCodeList> list = this.portalCodeList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.accountType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.activeTime;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.areaCode;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mobile;
        int iHashCode8 = (((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.bindMobile.hashCode()) * 31;
        String str7 = this.verificationToken;
        int iHashCode9 = (((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.vodFreeCount) * 31;
        String str8 = this.cacheTime;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.recommCacheTime;
        int iHashCode11 = (((iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.heartBeatTime.hashCode()) * 31;
        String str10 = this.nowTime;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.tips;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.type;
        int iHashCode14 = (((((iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31) + this.remainingDays) * 31) + this.expRemainingDays) * 31;
        String str13 = this.qrcodeMessage;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.qrcodeDisplay;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.payCoreAddress;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.userType;
        int iHashCode18 = (((iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31) + this.getFreeAuthFlag.hashCode()) * 31;
        String str17 = this.getFreeAuthDays;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.hasFreeAuth;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.showFlag;
        int iHashCode21 = (iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.showType;
        int iHashCode22 = (iHashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.renewFlag;
        int iHashCode23 = (iHashCode22 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.areaFlag;
        int iHashCode24 = (((iHashCode23 + (str22 == null ? 0 : str22.hashCode())) * 31) + this.availableTime) * 31;
        String str23 = this.playlistUrl;
        int iHashCode25 = (iHashCode24 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.pwdTip;
        int iHashCode26 = (iHashCode25 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.chargeFlag;
        int iHashCode27 = (iHashCode26 + (str25 == null ? 0 : str25.hashCode())) * 31;
        List<AuthInfoList> list2 = this.authInfoList;
        return iHashCode27 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "LoginResultData(userId=" + this.userId + ", token=" + this.token + ", userToken=" + this.userToken + ", customer=" + this.customer + ", bindMail=" + this.bindMail + ", email=" + this.email + ", hasPay=" + this.hasPay + ", restrictedStatus=" + this.restrictedStatus + ", hasPwd=" + this.hasPwd + ", childLockPwd=" + this.childLockPwd + ", userIdentity=" + this.userIdentity + ", appModel=" + this.appModel + ", portalCodeList=" + this.portalCodeList + ", accountType=" + this.accountType + ", activeTime=" + this.activeTime + ", areaCode=" + this.areaCode + ", mobile=" + this.mobile + ", bindMobile=" + this.bindMobile + ", verificationToken=" + this.verificationToken + ", vodFreeCount=" + this.vodFreeCount + ", cacheTime=" + this.cacheTime + ", recommCacheTime=" + this.recommCacheTime + ", heartBeatTime=" + this.heartBeatTime + ", nowTime=" + this.nowTime + ", tips=" + this.tips + ", type=" + this.type + ", remainingDays=" + this.remainingDays + ", expRemainingDays=" + this.expRemainingDays + ", qrcodeMessage=" + this.qrcodeMessage + ", qrcodeDisplay=" + this.qrcodeDisplay + ", payCoreAddress=" + this.payCoreAddress + ", userType=" + this.userType + ", getFreeAuthFlag=" + this.getFreeAuthFlag + ", getFreeAuthDays=" + this.getFreeAuthDays + ", hasFreeAuth=" + this.hasFreeAuth + ", showFlag=" + this.showFlag + ", showType=" + this.showType + ", renewFlag=" + this.renewFlag + ", areaFlag=" + this.areaFlag + ", availableTime=" + this.availableTime + ", playlistUrl=" + this.playlistUrl + ", pwdTip=" + this.pwdTip + ", chargeFlag=" + this.chargeFlag + ", authInfoList=" + this.authInfoList + ')';
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getActiveTime() {
        return this.activeTime;
    }

    public final String getAppModel() {
        return this.appModel;
    }

    public final String getAreaCode() {
        return this.areaCode;
    }

    public final String getAreaFlag() {
        return this.areaFlag;
    }

    public final List<AuthInfoList> getAuthInfoList() {
        return this.authInfoList;
    }

    public final int getAvailableTime() {
        return this.availableTime;
    }

    public final String getBindMail() {
        return this.bindMail;
    }

    public final String getBindMobile() {
        return this.bindMobile;
    }

    public final String getCacheTime() {
        return this.cacheTime;
    }

    public final String getChargeFlag() {
        return this.chargeFlag;
    }

    public final String getChildLockPwd() {
        return this.childLockPwd;
    }

    public final String getCustomer() {
        return this.customer;
    }

    public final String getEmail() {
        return this.email;
    }

    public final int getExpRemainingDays() {
        return this.expRemainingDays;
    }

    public final String getGetFreeAuthDays() {
        return this.getFreeAuthDays;
    }

    public final String getGetFreeAuthFlag() {
        return this.getFreeAuthFlag;
    }

    public final String getHasFreeAuth() {
        return this.hasFreeAuth;
    }

    public final String getHasPay() {
        return this.hasPay;
    }

    public final String getHasPwd() {
        return this.hasPwd;
    }

    public final String getHeartBeatTime() {
        return this.heartBeatTime;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getNowTime() {
        return this.nowTime;
    }

    public final String getPayCoreAddress() {
        return this.payCoreAddress;
    }

    public final String getPlaylistUrl() {
        return this.playlistUrl;
    }

    public final List<PortalCodeList> getPortalCodeList() {
        return this.portalCodeList;
    }

    public final String getPwdTip() {
        return this.pwdTip;
    }

    public final String getQrcodeDisplay() {
        return this.qrcodeDisplay;
    }

    public final String getQrcodeMessage() {
        return this.qrcodeMessage;
    }

    public final String getRecommCacheTime() {
        return this.recommCacheTime;
    }

    public final int getRemainingDays() {
        return this.remainingDays;
    }

    public final String getRenewFlag() {
        return this.renewFlag;
    }

    public final String getRestrictedStatus() {
        return this.restrictedStatus;
    }

    public final String getShowFlag() {
        return this.showFlag;
    }

    public final String getShowType() {
        return this.showType;
    }

    public final String getTips() {
        return this.tips;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserIdentity() {
        return this.userIdentity;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final String getUserType() {
        return this.userType;
    }

    public final String getVerificationToken() {
        return this.verificationToken;
    }

    public final int getVodFreeCount() {
        return this.vodFreeCount;
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setActiveTime(String str) {
        this.activeTime = str;
    }

    public final void setAppModel(String str) {
        k.f(str, "<set-?>");
        this.appModel = str;
    }

    public final void setAreaCode(String str) {
        this.areaCode = str;
    }

    public final void setAreaFlag(String str) {
        this.areaFlag = str;
    }

    public final void setAuthInfoList(List<AuthInfoList> list) {
        this.authInfoList = list;
    }

    public final void setAvailableTime(int i) {
        this.availableTime = i;
    }

    public final void setBindMail(String str) {
        k.f(str, "<set-?>");
        this.bindMail = str;
    }

    public final void setBindMobile(String str) {
        k.f(str, "<set-?>");
        this.bindMobile = str;
    }

    public final void setCacheTime(String str) {
        this.cacheTime = str;
    }

    public final void setChargeFlag(String str) {
        this.chargeFlag = str;
    }

    public final void setChildLockPwd(String str) {
        this.childLockPwd = str;
    }

    public final void setCustomer(String str) {
        k.f(str, "<set-?>");
        this.customer = str;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final void setExpRemainingDays(int i) {
        this.expRemainingDays = i;
    }

    public final void setGetFreeAuthDays(String str) {
        this.getFreeAuthDays = str;
    }

    public final void setGetFreeAuthFlag(String str) {
        k.f(str, "<set-?>");
        this.getFreeAuthFlag = str;
    }

    public final void setHasFreeAuth(String str) {
        this.hasFreeAuth = str;
    }

    public final void setHasPay(String str) {
        k.f(str, "<set-?>");
        this.hasPay = str;
    }

    public final void setHasPwd(String str) {
        k.f(str, "<set-?>");
        this.hasPwd = str;
    }

    public final void setHeartBeatTime(String str) {
        k.f(str, "<set-?>");
        this.heartBeatTime = str;
    }

    public final void setMobile(String str) {
        this.mobile = str;
    }

    public final void setNowTime(String str) {
        this.nowTime = str;
    }

    public final void setPayCoreAddress(String str) {
        this.payCoreAddress = str;
    }

    public final void setPlaylistUrl(String str) {
        this.playlistUrl = str;
    }

    public final void setPortalCodeList(List<PortalCodeList> list) {
        this.portalCodeList = list;
    }

    public final void setPwdTip(String str) {
        this.pwdTip = str;
    }

    public final void setQrcodeDisplay(String str) {
        this.qrcodeDisplay = str;
    }

    public final void setQrcodeMessage(String str) {
        this.qrcodeMessage = str;
    }

    public final void setRecommCacheTime(String str) {
        this.recommCacheTime = str;
    }

    public final void setRemainingDays(int i) {
        this.remainingDays = i;
    }

    public final void setRenewFlag(String str) {
        this.renewFlag = str;
    }

    public final void setRestrictedStatus(String str) {
        k.f(str, "<set-?>");
        this.restrictedStatus = str;
    }

    public final void setShowFlag(String str) {
        this.showFlag = str;
    }

    public final void setShowType(String str) {
        this.showType = str;
    }

    public final void setTips(String str) {
        this.tips = str;
    }

    public final void setToken(String str) {
        k.f(str, "<set-?>");
        this.token = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserIdentity(String str) {
        k.f(str, "<set-?>");
        this.userIdentity = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }

    public final void setUserType(String str) {
        this.userType = str;
    }

    public final void setVerificationToken(String str) {
        this.verificationToken = str;
    }

    public final void setVodFreeCount(int i) {
        this.vodFreeCount = i;
    }
}
