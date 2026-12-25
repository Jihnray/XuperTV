package core.request.bean;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UserFeedBackBean {
    private String appVersion;
    private String customer;
    private String email;
    private String mobile;
    private String pictureUrl;
    private String pkg;
    private String programName;
    private String questionsId;
    private String sysVersion;
    private String type;
    private String typeId;
    private String userId;
    private String userName;
    private String userOperateSys;
    private String userSug;

    public UserFeedBackBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        k.f(str, "type");
        k.f(str2, "userSug");
        k.f(str3, "email");
        k.f(str4, "mobile");
        k.f(str5, "appVersion");
        k.f(str6, "pkg");
        k.f(str7, "userOperateSys");
        k.f(str8, "userName");
        k.f(str9, "sysVersion");
        k.f(str10, "programName");
        k.f(str12, "customer");
        this.type = str;
        this.userSug = str2;
        this.email = str3;
        this.mobile = str4;
        this.appVersion = str5;
        this.pkg = str6;
        this.userOperateSys = str7;
        this.userName = str8;
        this.sysVersion = str9;
        this.programName = str10;
        this.pictureUrl = str11;
        this.customer = str12;
        this.userId = str13;
        this.typeId = str14;
        this.questionsId = str15;
    }

    public final String component1() {
        return this.type;
    }

    public final String component10() {
        return this.programName;
    }

    public final String component11() {
        return this.pictureUrl;
    }

    public final String component12() {
        return this.customer;
    }

    public final String component13() {
        return this.userId;
    }

    public final String component14() {
        return this.typeId;
    }

    public final String component15() {
        return this.questionsId;
    }

    public final String component2() {
        return this.userSug;
    }

    public final String component3() {
        return this.email;
    }

    public final String component4() {
        return this.mobile;
    }

    public final String component5() {
        return this.appVersion;
    }

    public final String component6() {
        return this.pkg;
    }

    public final String component7() {
        return this.userOperateSys;
    }

    public final String component8() {
        return this.userName;
    }

    public final String component9() {
        return this.sysVersion;
    }

    public final UserFeedBackBean copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        k.f(str, "type");
        k.f(str2, "userSug");
        k.f(str3, "email");
        k.f(str4, "mobile");
        k.f(str5, "appVersion");
        k.f(str6, "pkg");
        k.f(str7, "userOperateSys");
        k.f(str8, "userName");
        k.f(str9, "sysVersion");
        k.f(str10, "programName");
        k.f(str12, "customer");
        return new UserFeedBackBean(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserFeedBackBean)) {
            return false;
        }
        UserFeedBackBean userFeedBackBean = (UserFeedBackBean) obj;
        return k.a(this.type, userFeedBackBean.type) && k.a(this.userSug, userFeedBackBean.userSug) && k.a(this.email, userFeedBackBean.email) && k.a(this.mobile, userFeedBackBean.mobile) && k.a(this.appVersion, userFeedBackBean.appVersion) && k.a(this.pkg, userFeedBackBean.pkg) && k.a(this.userOperateSys, userFeedBackBean.userOperateSys) && k.a(this.userName, userFeedBackBean.userName) && k.a(this.sysVersion, userFeedBackBean.sysVersion) && k.a(this.programName, userFeedBackBean.programName) && k.a(this.pictureUrl, userFeedBackBean.pictureUrl) && k.a(this.customer, userFeedBackBean.customer) && k.a(this.userId, userFeedBackBean.userId) && k.a(this.typeId, userFeedBackBean.typeId) && k.a(this.questionsId, userFeedBackBean.questionsId);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.type.hashCode() * 31) + this.userSug.hashCode()) * 31) + this.email.hashCode()) * 31) + this.mobile.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.pkg.hashCode()) * 31) + this.userOperateSys.hashCode()) * 31) + this.userName.hashCode()) * 31) + this.sysVersion.hashCode()) * 31) + this.programName.hashCode()) * 31;
        String str = this.pictureUrl;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.customer.hashCode()) * 31;
        String str2 = this.userId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.typeId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.questionsId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "UserFeedBackBean(type=" + this.type + ", userSug=" + this.userSug + ", email=" + this.email + ", mobile=" + this.mobile + ", appVersion=" + this.appVersion + ", pkg=" + this.pkg + ", userOperateSys=" + this.userOperateSys + ", userName=" + this.userName + ", sysVersion=" + this.sysVersion + ", programName=" + this.programName + ", pictureUrl=" + this.pictureUrl + ", customer=" + this.customer + ", userId=" + this.userId + ", typeId=" + this.typeId + ", questionsId=" + this.questionsId + ')';
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getCustomer() {
        return this.customer;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getPictureUrl() {
        return this.pictureUrl;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final String getProgramName() {
        return this.programName;
    }

    public final String getQuestionsId() {
        return this.questionsId;
    }

    public final String getSysVersion() {
        return this.sysVersion;
    }

    public final String getType() {
        return this.type;
    }

    public final String getTypeId() {
        return this.typeId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getUserOperateSys() {
        return this.userOperateSys;
    }

    public final String getUserSug() {
        return this.userSug;
    }

    public final void setAppVersion(String str) {
        k.f(str, "<set-?>");
        this.appVersion = str;
    }

    public final void setCustomer(String str) {
        k.f(str, "<set-?>");
        this.customer = str;
    }

    public final void setEmail(String str) {
        k.f(str, "<set-?>");
        this.email = str;
    }

    public final void setMobile(String str) {
        k.f(str, "<set-?>");
        this.mobile = str;
    }

    public final void setPictureUrl(String str) {
        this.pictureUrl = str;
    }

    public final void setPkg(String str) {
        k.f(str, "<set-?>");
        this.pkg = str;
    }

    public final void setProgramName(String str) {
        k.f(str, "<set-?>");
        this.programName = str;
    }

    public final void setQuestionsId(String str) {
        this.questionsId = str;
    }

    public final void setSysVersion(String str) {
        k.f(str, "<set-?>");
        this.sysVersion = str;
    }

    public final void setType(String str) {
        k.f(str, "<set-?>");
        this.type = str;
    }

    public final void setTypeId(String str) {
        this.typeId = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setUserName(String str) {
        k.f(str, "<set-?>");
        this.userName = str;
    }

    public final void setUserOperateSys(String str) {
        k.f(str, "<set-?>");
        this.userOperateSys = str;
    }

    public final void setUserSug(String str) {
        k.f(str, "<set-?>");
        this.userSug = str;
    }

    public /* synthetic */ UserFeedBackBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, int i, g gVar) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, (i & 8192) != 0 ? null : str14, (i & 16384) != 0 ? null : str15);
    }
}
