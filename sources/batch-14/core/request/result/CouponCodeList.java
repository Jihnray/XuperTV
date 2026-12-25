package core.request.result;

import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CouponCodeList {
    private Map<String, Float> couponAmount;
    private String couponCode;
    private String couponCurrency;
    private String couponEffectType;
    private String couponTitle;
    private String effectTime;
    private String id;
    private String invalidTime;
    private String packageCode;
    private String packageLabel;
    private String packageName;
    private String status;

    public final String component1() {
        return this.couponEffectType;
    }

    public final Map<String, Float> component10() {
        return this.couponAmount;
    }

    public final String component11() {
        return this.packageName;
    }

    public final String component12() {
        return this.packageLabel;
    }

    public final String component2() {
        return this.couponCode;
    }

    public final String component3() {
        return this.packageCode;
    }

    public final String component4() {
        return this.status;
    }

    public final String component5() {
        return this.couponTitle;
    }

    public final String component6() {
        return this.effectTime;
    }

    public final String component7() {
        return this.invalidTime;
    }

    public final String component8() {
        return this.couponCurrency;
    }

    public final String component9() {
        return this.id;
    }

    public final CouponCodeList copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Map<String, Float> map, String str10, String str11) {
        k.f(str, "couponEffectType");
        k.f(str2, "couponCode");
        k.f(str3, "packageCode");
        k.f(str4, "status");
        k.f(str5, "couponTitle");
        k.f(str7, "invalidTime");
        k.f(str8, "couponCurrency");
        k.f(str9, "id");
        k.f(map, "couponAmount");
        k.f(str10, "packageName");
        k.f(str11, "packageLabel");
        return new CouponCodeList(str, str2, str3, str4, str5, str6, str7, str8, str9, map, str10, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponCodeList)) {
            return false;
        }
        CouponCodeList couponCodeList = (CouponCodeList) obj;
        return k.a(this.couponEffectType, couponCodeList.couponEffectType) && k.a(this.couponCode, couponCodeList.couponCode) && k.a(this.packageCode, couponCodeList.packageCode) && k.a(this.status, couponCodeList.status) && k.a(this.couponTitle, couponCodeList.couponTitle) && k.a(this.effectTime, couponCodeList.effectTime) && k.a(this.invalidTime, couponCodeList.invalidTime) && k.a(this.couponCurrency, couponCodeList.couponCurrency) && k.a(this.id, couponCodeList.id) && k.a(this.couponAmount, couponCodeList.couponAmount) && k.a(this.packageName, couponCodeList.packageName) && k.a(this.packageLabel, couponCodeList.packageLabel);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.couponEffectType.hashCode() * 31) + this.couponCode.hashCode()) * 31) + this.packageCode.hashCode()) * 31) + this.status.hashCode()) * 31) + this.couponTitle.hashCode()) * 31;
        String str = this.effectTime;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.invalidTime.hashCode()) * 31) + this.couponCurrency.hashCode()) * 31) + this.id.hashCode()) * 31) + this.couponAmount.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.packageLabel.hashCode();
    }

    public String toString() {
        return "CouponCodeList(couponEffectType=" + this.couponEffectType + ", couponCode=" + this.couponCode + ", packageCode=" + this.packageCode + ", status=" + this.status + ", couponTitle=" + this.couponTitle + ", effectTime=" + this.effectTime + ", invalidTime=" + this.invalidTime + ", couponCurrency=" + this.couponCurrency + ", id=" + this.id + ", couponAmount=" + this.couponAmount + ", packageName=" + this.packageName + ", packageLabel=" + this.packageLabel + ')';
    }

    public CouponCodeList(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Map<String, Float> map, String str10, String str11) {
        k.f(str, "couponEffectType");
        k.f(str2, "couponCode");
        k.f(str3, "packageCode");
        k.f(str4, "status");
        k.f(str5, "couponTitle");
        k.f(str7, "invalidTime");
        k.f(str8, "couponCurrency");
        k.f(str9, "id");
        k.f(map, "couponAmount");
        k.f(str10, "packageName");
        k.f(str11, "packageLabel");
        this.couponEffectType = str;
        this.couponCode = str2;
        this.packageCode = str3;
        this.status = str4;
        this.couponTitle = str5;
        this.effectTime = str6;
        this.invalidTime = str7;
        this.couponCurrency = str8;
        this.id = str9;
        this.couponAmount = map;
        this.packageName = str10;
        this.packageLabel = str11;
    }

    public final Map<String, Float> getCouponAmount() {
        return this.couponAmount;
    }

    public final String getCouponCode() {
        return this.couponCode;
    }

    public final String getCouponCurrency() {
        return this.couponCurrency;
    }

    public final String getCouponEffectType() {
        return this.couponEffectType;
    }

    public final String getCouponTitle() {
        return this.couponTitle;
    }

    public final String getEffectTime() {
        return this.effectTime;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInvalidTime() {
        return this.invalidTime;
    }

    public final String getPackageCode() {
        return this.packageCode;
    }

    public final String getPackageLabel() {
        return this.packageLabel;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setCouponAmount(Map<String, Float> map) {
        k.f(map, "<set-?>");
        this.couponAmount = map;
    }

    public final void setCouponCode(String str) {
        k.f(str, "<set-?>");
        this.couponCode = str;
    }

    public final void setCouponCurrency(String str) {
        k.f(str, "<set-?>");
        this.couponCurrency = str;
    }

    public final void setCouponEffectType(String str) {
        k.f(str, "<set-?>");
        this.couponEffectType = str;
    }

    public final void setCouponTitle(String str) {
        k.f(str, "<set-?>");
        this.couponTitle = str;
    }

    public final void setEffectTime(String str) {
        this.effectTime = str;
    }

    public final void setId(String str) {
        k.f(str, "<set-?>");
        this.id = str;
    }

    public final void setInvalidTime(String str) {
        k.f(str, "<set-?>");
        this.invalidTime = str;
    }

    public final void setPackageCode(String str) {
        k.f(str, "<set-?>");
        this.packageCode = str;
    }

    public final void setPackageLabel(String str) {
        k.f(str, "<set-?>");
        this.packageLabel = str;
    }

    public final void setPackageName(String str) {
        k.f(str, "<set-?>");
        this.packageName = str;
    }

    public final void setStatus(String str) {
        k.f(str, "<set-?>");
        this.status = str;
    }
}
