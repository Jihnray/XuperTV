package core.request.result;

import ca.b1;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PackageInfo {
    private String appId;
    private String area;
    private int authorizedDays;
    private String currency;
    private double currentPrice;
    private Double firstPeriodPrice;
    private int id;
    private int isRecommend;
    private String labelCode;
    private String labelDescription;
    private String labelRemark;
    private int labelSequence;
    private String labelTitle;
    private String limitNum;
    private double originalPrice;
    private String packageCode;
    private String packageLanguage;
    private String packageName;
    private String packagePlanName;
    private int packageType;
    private String portalId;
    private String sort;
    private String specialType;
    private String status;

    public PackageInfo(int i, String str, String str2, String str3, String str4, String str5, int i2, String str6, int i3, int i4, String str7, String str8, String str9, String str10, double d, double d2, Double d3, String str11, String str12, int i5, String str13, String str14, String str15, String str16) {
        k.f(str, "packageName");
        k.f(str2, "packageCode");
        k.f(str3, "sort");
        k.f(str4, "portalId");
        k.f(str5, "status");
        k.f(str6, "appId");
        k.f(str7, "packageLanguage");
        k.f(str8, "packagePlanName");
        k.f(str9, "area");
        k.f(str10, "currency");
        k.f(str11, "labelCode");
        k.f(str12, "labelTitle");
        k.f(str13, "labelDescription");
        this.id = i;
        this.packageName = str;
        this.packageCode = str2;
        this.sort = str3;
        this.portalId = str4;
        this.status = str5;
        this.authorizedDays = i2;
        this.appId = str6;
        this.isRecommend = i3;
        this.packageType = i4;
        this.packageLanguage = str7;
        this.packagePlanName = str8;
        this.area = str9;
        this.currency = str10;
        this.originalPrice = d;
        this.currentPrice = d2;
        this.firstPeriodPrice = d3;
        this.labelCode = str11;
        this.labelTitle = str12;
        this.labelSequence = i5;
        this.labelDescription = str13;
        this.labelRemark = str14;
        this.specialType = str15;
        this.limitNum = str16;
    }

    public final int component1() {
        return this.id;
    }

    public final int component10() {
        return this.packageType;
    }

    public final String component11() {
        return this.packageLanguage;
    }

    public final String component12() {
        return this.packagePlanName;
    }

    public final String component13() {
        return this.area;
    }

    public final String component14() {
        return this.currency;
    }

    public final double component15() {
        return this.originalPrice;
    }

    public final double component16() {
        return this.currentPrice;
    }

    public final Double component17() {
        return this.firstPeriodPrice;
    }

    public final String component18() {
        return this.labelCode;
    }

    public final String component19() {
        return this.labelTitle;
    }

    public final String component2() {
        return this.packageName;
    }

    public final int component20() {
        return this.labelSequence;
    }

    public final String component21() {
        return this.labelDescription;
    }

    public final String component22() {
        return this.labelRemark;
    }

    public final String component23() {
        return this.specialType;
    }

    public final String component24() {
        return this.limitNum;
    }

    public final String component3() {
        return this.packageCode;
    }

    public final String component4() {
        return this.sort;
    }

    public final String component5() {
        return this.portalId;
    }

    public final String component6() {
        return this.status;
    }

    public final int component7() {
        return this.authorizedDays;
    }

    public final String component8() {
        return this.appId;
    }

    public final int component9() {
        return this.isRecommend;
    }

    public final PackageInfo copy(int i, String str, String str2, String str3, String str4, String str5, int i2, String str6, int i3, int i4, String str7, String str8, String str9, String str10, double d, double d2, Double d3, String str11, String str12, int i5, String str13, String str14, String str15, String str16) {
        k.f(str, "packageName");
        k.f(str2, "packageCode");
        k.f(str3, "sort");
        k.f(str4, "portalId");
        k.f(str5, "status");
        k.f(str6, "appId");
        k.f(str7, "packageLanguage");
        k.f(str8, "packagePlanName");
        k.f(str9, "area");
        k.f(str10, "currency");
        k.f(str11, "labelCode");
        k.f(str12, "labelTitle");
        k.f(str13, "labelDescription");
        return new PackageInfo(i, str, str2, str3, str4, str5, i2, str6, i3, i4, str7, str8, str9, str10, d, d2, d3, str11, str12, i5, str13, str14, str15, str16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PackageInfo)) {
            return false;
        }
        PackageInfo packageInfo = (PackageInfo) obj;
        return this.id == packageInfo.id && k.a(this.packageName, packageInfo.packageName) && k.a(this.packageCode, packageInfo.packageCode) && k.a(this.sort, packageInfo.sort) && k.a(this.portalId, packageInfo.portalId) && k.a(this.status, packageInfo.status) && this.authorizedDays == packageInfo.authorizedDays && k.a(this.appId, packageInfo.appId) && this.isRecommend == packageInfo.isRecommend && this.packageType == packageInfo.packageType && k.a(this.packageLanguage, packageInfo.packageLanguage) && k.a(this.packagePlanName, packageInfo.packagePlanName) && k.a(this.area, packageInfo.area) && k.a(this.currency, packageInfo.currency) && Double.compare(this.originalPrice, packageInfo.originalPrice) == 0 && Double.compare(this.currentPrice, packageInfo.currentPrice) == 0 && k.a(this.firstPeriodPrice, packageInfo.firstPeriodPrice) && k.a(this.labelCode, packageInfo.labelCode) && k.a(this.labelTitle, packageInfo.labelTitle) && this.labelSequence == packageInfo.labelSequence && k.a(this.labelDescription, packageInfo.labelDescription) && k.a(this.labelRemark, packageInfo.labelRemark) && k.a(this.specialType, packageInfo.specialType) && k.a(this.limitNum, packageInfo.limitNum);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((this.id * 31) + this.packageName.hashCode()) * 31) + this.packageCode.hashCode()) * 31) + this.sort.hashCode()) * 31) + this.portalId.hashCode()) * 31) + this.status.hashCode()) * 31) + this.authorizedDays) * 31) + this.appId.hashCode()) * 31) + this.isRecommend) * 31) + this.packageType) * 31) + this.packageLanguage.hashCode()) * 31) + this.packagePlanName.hashCode()) * 31) + this.area.hashCode()) * 31) + this.currency.hashCode()) * 31) + b1.a(this.originalPrice)) * 31) + b1.a(this.currentPrice)) * 31;
        Double d = this.firstPeriodPrice;
        int iHashCode2 = (((((((((iHashCode + (d == null ? 0 : d.hashCode())) * 31) + this.labelCode.hashCode()) * 31) + this.labelTitle.hashCode()) * 31) + this.labelSequence) * 31) + this.labelDescription.hashCode()) * 31;
        String str = this.labelRemark;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.specialType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.limitNum;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PackageInfo(id=" + this.id + ", packageName=" + this.packageName + ", packageCode=" + this.packageCode + ", sort=" + this.sort + ", portalId=" + this.portalId + ", status=" + this.status + ", authorizedDays=" + this.authorizedDays + ", appId=" + this.appId + ", isRecommend=" + this.isRecommend + ", packageType=" + this.packageType + ", packageLanguage=" + this.packageLanguage + ", packagePlanName=" + this.packagePlanName + ", area=" + this.area + ", currency=" + this.currency + ", originalPrice=" + this.originalPrice + ", currentPrice=" + this.currentPrice + ", firstPeriodPrice=" + this.firstPeriodPrice + ", labelCode=" + this.labelCode + ", labelTitle=" + this.labelTitle + ", labelSequence=" + this.labelSequence + ", labelDescription=" + this.labelDescription + ", labelRemark=" + this.labelRemark + ", specialType=" + this.specialType + ", limitNum=" + this.limitNum + ')';
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getArea() {
        return this.area;
    }

    public final int getAuthorizedDays() {
        return this.authorizedDays;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final double getCurrentPrice() {
        return this.currentPrice;
    }

    public final Double getFirstPeriodPrice() {
        return this.firstPeriodPrice;
    }

    public final int getId() {
        return this.id;
    }

    public final String getLabelCode() {
        return this.labelCode;
    }

    public final String getLabelDescription() {
        return this.labelDescription;
    }

    public final String getLabelRemark() {
        return this.labelRemark;
    }

    public final int getLabelSequence() {
        return this.labelSequence;
    }

    public final String getLabelTitle() {
        return this.labelTitle;
    }

    public final String getLimitNum() {
        return this.limitNum;
    }

    public final double getOriginalPrice() {
        return this.originalPrice;
    }

    public final String getPackageCode() {
        return this.packageCode;
    }

    public final String getPackageLanguage() {
        return this.packageLanguage;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPackagePlanName() {
        return this.packagePlanName;
    }

    public final int getPackageType() {
        return this.packageType;
    }

    public final String getPortalId() {
        return this.portalId;
    }

    public final String getSort() {
        return this.sort;
    }

    public final String getSpecialType() {
        return this.specialType;
    }

    public final String getStatus() {
        return this.status;
    }

    public final int isRecommend() {
        return this.isRecommend;
    }

    public final void setAppId(String str) {
        k.f(str, "<set-?>");
        this.appId = str;
    }

    public final void setArea(String str) {
        k.f(str, "<set-?>");
        this.area = str;
    }

    public final void setAuthorizedDays(int i) {
        this.authorizedDays = i;
    }

    public final void setCurrency(String str) {
        k.f(str, "<set-?>");
        this.currency = str;
    }

    public final void setCurrentPrice(double d) {
        this.currentPrice = d;
    }

    public final void setFirstPeriodPrice(Double d) {
        this.firstPeriodPrice = d;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setLabelCode(String str) {
        k.f(str, "<set-?>");
        this.labelCode = str;
    }

    public final void setLabelDescription(String str) {
        k.f(str, "<set-?>");
        this.labelDescription = str;
    }

    public final void setLabelRemark(String str) {
        this.labelRemark = str;
    }

    public final void setLabelSequence(int i) {
        this.labelSequence = i;
    }

    public final void setLabelTitle(String str) {
        k.f(str, "<set-?>");
        this.labelTitle = str;
    }

    public final void setLimitNum(String str) {
        this.limitNum = str;
    }

    public final void setOriginalPrice(double d) {
        this.originalPrice = d;
    }

    public final void setPackageCode(String str) {
        k.f(str, "<set-?>");
        this.packageCode = str;
    }

    public final void setPackageLanguage(String str) {
        k.f(str, "<set-?>");
        this.packageLanguage = str;
    }

    public final void setPackageName(String str) {
        k.f(str, "<set-?>");
        this.packageName = str;
    }

    public final void setPackagePlanName(String str) {
        k.f(str, "<set-?>");
        this.packagePlanName = str;
    }

    public final void setPackageType(int i) {
        this.packageType = i;
    }

    public final void setPortalId(String str) {
        k.f(str, "<set-?>");
        this.portalId = str;
    }

    public final void setRecommend(int i) {
        this.isRecommend = i;
    }

    public final void setSort(String str) {
        k.f(str, "<set-?>");
        this.sort = str;
    }

    public final void setSpecialType(String str) {
        this.specialType = str;
    }

    public final void setStatus(String str) {
        k.f(str, "<set-?>");
        this.status = str;
    }
}
