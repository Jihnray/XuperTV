package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ActiveData implements Serializable {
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
    private String qrcodeDisplay;
    private String qrcodeMessage;
    private String recommCacheTime;
    private int remainingDays;
    private String renewFlag;
    private String restrictedStatus;
    private String showFlag;
    private String showType;
    private String tips;
    private String type;
    private String userId;
    private String userIdentity;
    private String userToken;
    private String userType;
    private int vodFreeCount;

    public ActiveData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, String str10, String str11, List<PortalCodeList> list, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i2, String str20, String str21, String str22, int i3, int i4, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, List<AuthInfoList> list2) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        k.f(str3, "customer");
        k.f(str4, "bindMail");
        k.f(str6, "hasPay");
        k.f(str7, "restrictedStatus");
        k.f(str8, "hasPwd");
        k.f(str10, "userIdentity");
        k.f(str11, "appModel");
        k.f(str16, "bindMobile");
        k.f(str19, "heartBeatTime");
        k.f(str27, "getFreeAuthFlag");
        this.userId = str;
        this.userToken = str2;
        this.customer = str3;
        this.bindMail = str4;
        this.email = str5;
        this.hasPay = str6;
        this.restrictedStatus = str7;
        this.hasPwd = str8;
        this.childLockPwd = str9;
        this.vodFreeCount = i;
        this.userIdentity = str10;
        this.appModel = str11;
        this.portalCodeList = list;
        this.accountType = str12;
        this.activeTime = str13;
        this.areaCode = str14;
        this.mobile = str15;
        this.bindMobile = str16;
        this.cacheTime = str17;
        this.recommCacheTime = str18;
        this.heartBeatTime = str19;
        this.availableTime = i2;
        this.nowTime = str20;
        this.tips = str21;
        this.type = str22;
        this.remainingDays = i3;
        this.expRemainingDays = i4;
        this.qrcodeMessage = str23;
        this.qrcodeDisplay = str24;
        this.payCoreAddress = str25;
        this.userType = str26;
        this.getFreeAuthFlag = str27;
        this.getFreeAuthDays = str28;
        this.hasFreeAuth = str29;
        this.showFlag = str30;
        this.showType = str31;
        this.renewFlag = str32;
        this.areaFlag = str33;
        this.playlistUrl = str34;
        this.chargeFlag = str35;
        this.authInfoList = list2;
    }

    public final String component1() {
        return this.userId;
    }

    public final int component10() {
        return this.vodFreeCount;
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
        return this.cacheTime;
    }

    public final String component2() {
        return this.userToken;
    }

    public final String component20() {
        return this.recommCacheTime;
    }

    public final String component21() {
        return this.heartBeatTime;
    }

    public final int component22() {
        return this.availableTime;
    }

    public final String component23() {
        return this.nowTime;
    }

    public final String component24() {
        return this.tips;
    }

    public final String component25() {
        return this.type;
    }

    public final int component26() {
        return this.remainingDays;
    }

    public final int component27() {
        return this.expRemainingDays;
    }

    public final String component28() {
        return this.qrcodeMessage;
    }

    public final String component29() {
        return this.qrcodeDisplay;
    }

    public final String component3() {
        return this.customer;
    }

    public final String component30() {
        return this.payCoreAddress;
    }

    public final String component31() {
        return this.userType;
    }

    public final String component32() {
        return this.getFreeAuthFlag;
    }

    public final String component33() {
        return this.getFreeAuthDays;
    }

    public final String component34() {
        return this.hasFreeAuth;
    }

    public final String component35() {
        return this.showFlag;
    }

    public final String component36() {
        return this.showType;
    }

    public final String component37() {
        return this.renewFlag;
    }

    public final String component38() {
        return this.areaFlag;
    }

    public final String component39() {
        return this.playlistUrl;
    }

    public final String component4() {
        return this.bindMail;
    }

    public final String component40() {
        return this.chargeFlag;
    }

    public final List<AuthInfoList> component41() {
        return this.authInfoList;
    }

    public final String component5() {
        return this.email;
    }

    public final String component6() {
        return this.hasPay;
    }

    public final String component7() {
        return this.restrictedStatus;
    }

    public final String component8() {
        return this.hasPwd;
    }

    public final String component9() {
        return this.childLockPwd;
    }

    public final ActiveData copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, String str10, String str11, List<PortalCodeList> list, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i2, String str20, String str21, String str22, int i3, int i4, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, List<AuthInfoList> list2) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        k.f(str3, "customer");
        k.f(str4, "bindMail");
        k.f(str6, "hasPay");
        k.f(str7, "restrictedStatus");
        k.f(str8, "hasPwd");
        k.f(str10, "userIdentity");
        k.f(str11, "appModel");
        k.f(str16, "bindMobile");
        k.f(str19, "heartBeatTime");
        k.f(str27, "getFreeAuthFlag");
        return new ActiveData(str, str2, str3, str4, str5, str6, str7, str8, str9, i, str10, str11, list, str12, str13, str14, str15, str16, str17, str18, str19, i2, str20, str21, str22, i3, i4, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActiveData)) {
            return false;
        }
        ActiveData activeData = (ActiveData) obj;
        return k.a(this.userId, activeData.userId) && k.a(this.userToken, activeData.userToken) && k.a(this.customer, activeData.customer) && k.a(this.bindMail, activeData.bindMail) && k.a(this.email, activeData.email) && k.a(this.hasPay, activeData.hasPay) && k.a(this.restrictedStatus, activeData.restrictedStatus) && k.a(this.hasPwd, activeData.hasPwd) && k.a(this.childLockPwd, activeData.childLockPwd) && this.vodFreeCount == activeData.vodFreeCount && k.a(this.userIdentity, activeData.userIdentity) && k.a(this.appModel, activeData.appModel) && k.a(this.portalCodeList, activeData.portalCodeList) && k.a(this.accountType, activeData.accountType) && k.a(this.activeTime, activeData.activeTime) && k.a(this.areaCode, activeData.areaCode) && k.a(this.mobile, activeData.mobile) && k.a(this.bindMobile, activeData.bindMobile) && k.a(this.cacheTime, activeData.cacheTime) && k.a(this.recommCacheTime, activeData.recommCacheTime) && k.a(this.heartBeatTime, activeData.heartBeatTime) && this.availableTime == activeData.availableTime && k.a(this.nowTime, activeData.nowTime) && k.a(this.tips, activeData.tips) && k.a(this.type, activeData.type) && this.remainingDays == activeData.remainingDays && this.expRemainingDays == activeData.expRemainingDays && k.a(this.qrcodeMessage, activeData.qrcodeMessage) && k.a(this.qrcodeDisplay, activeData.qrcodeDisplay) && k.a(this.payCoreAddress, activeData.payCoreAddress) && k.a(this.userType, activeData.userType) && k.a(this.getFreeAuthFlag, activeData.getFreeAuthFlag) && k.a(this.getFreeAuthDays, activeData.getFreeAuthDays) && k.a(this.hasFreeAuth, activeData.hasFreeAuth) && k.a(this.showFlag, activeData.showFlag) && k.a(this.showType, activeData.showType) && k.a(this.renewFlag, activeData.renewFlag) && k.a(this.areaFlag, activeData.areaFlag) && k.a(this.playlistUrl, activeData.playlistUrl) && k.a(this.chargeFlag, activeData.chargeFlag) && k.a(this.authInfoList, activeData.authInfoList);
    }

    public int hashCode() {
        int iHashCode = ((((((this.userId.hashCode() * 31) + this.userToken.hashCode()) * 31) + this.customer.hashCode()) * 31) + this.bindMail.hashCode()) * 31;
        String str = this.email;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.hasPay.hashCode()) * 31) + this.restrictedStatus.hashCode()) * 31) + this.hasPwd.hashCode()) * 31;
        String str2 = this.childLockPwd;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.vodFreeCount) * 31) + this.userIdentity.hashCode()) * 31) + this.appModel.hashCode()) * 31;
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
        String str7 = this.cacheTime;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.recommCacheTime;
        int iHashCode10 = (((((iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.heartBeatTime.hashCode()) * 31) + this.availableTime) * 31;
        String str9 = this.nowTime;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.tips;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.type;
        int iHashCode13 = (((((iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.remainingDays) * 31) + this.expRemainingDays) * 31;
        String str12 = this.qrcodeMessage;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.qrcodeDisplay;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.payCoreAddress;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.userType;
        int iHashCode17 = (((iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31) + this.getFreeAuthFlag.hashCode()) * 31;
        String str16 = this.getFreeAuthDays;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.hasFreeAuth;
        int iHashCode19 = (iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.showFlag;
        int iHashCode20 = (iHashCode19 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.showType;
        int iHashCode21 = (iHashCode20 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.renewFlag;
        int iHashCode22 = (iHashCode21 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.areaFlag;
        int iHashCode23 = (iHashCode22 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.playlistUrl;
        int iHashCode24 = (iHashCode23 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.chargeFlag;
        int iHashCode25 = (iHashCode24 + (str23 == null ? 0 : str23.hashCode())) * 31;
        List<AuthInfoList> list2 = this.authInfoList;
        return iHashCode25 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "ActiveData(userId=" + this.userId + ", userToken=" + this.userToken + ", customer=" + this.customer + ", bindMail=" + this.bindMail + ", email=" + this.email + ", hasPay=" + this.hasPay + ", restrictedStatus=" + this.restrictedStatus + ", hasPwd=" + this.hasPwd + ", childLockPwd=" + this.childLockPwd + ", vodFreeCount=" + this.vodFreeCount + ", userIdentity=" + this.userIdentity + ", appModel=" + this.appModel + ", portalCodeList=" + this.portalCodeList + ", accountType=" + this.accountType + ", activeTime=" + this.activeTime + ", areaCode=" + this.areaCode + ", mobile=" + this.mobile + ", bindMobile=" + this.bindMobile + ", cacheTime=" + this.cacheTime + ", recommCacheTime=" + this.recommCacheTime + ", heartBeatTime=" + this.heartBeatTime + ", availableTime=" + this.availableTime + ", nowTime=" + this.nowTime + ", tips=" + this.tips + ", type=" + this.type + ", remainingDays=" + this.remainingDays + ", expRemainingDays=" + this.expRemainingDays + ", qrcodeMessage=" + this.qrcodeMessage + ", qrcodeDisplay=" + this.qrcodeDisplay + ", payCoreAddress=" + this.payCoreAddress + ", userType=" + this.userType + ", getFreeAuthFlag=" + this.getFreeAuthFlag + ", getFreeAuthDays=" + this.getFreeAuthDays + ", hasFreeAuth=" + this.hasFreeAuth + ", showFlag=" + this.showFlag + ", showType=" + this.showType + ", renewFlag=" + this.renewFlag + ", areaFlag=" + this.areaFlag + ", playlistUrl=" + this.playlistUrl + ", chargeFlag=" + this.chargeFlag + ", authInfoList=" + this.authInfoList + ')';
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

    public final void setVodFreeCount(int i) {
        this.vodFreeCount = i;
    }
}
