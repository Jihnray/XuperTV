package core.request.result;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;
import me.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AuthInfoList implements Serializable {
    private String contentId;
    private String effectTime;
    private String expInvalidTime;
    private String invalidTime;
    private String name;
    private Float price;
    private String productCode;
    private String productName;
    private String serviceType;
    private String status;
    private String subTime;
    private String userName;

    public final String component1() {
        return this.userName;
    }

    public final String component10() {
        return this.serviceType;
    }

    public final String component2() {
        return this.productCode;
    }

    public final String component3() {
        return this.productName;
    }

    public final Float component4() {
        return this.price;
    }

    public final String component5() {
        return this.contentId;
    }

    public final String component6() {
        return this.name;
    }

    public final String component7() {
        return this.status;
    }

    public final String component8() {
        return this.effectTime;
    }

    public final String component9() {
        return this.subTime;
    }

    public final AuthInfoList copy(String str, String str2, String str3, Float f, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new AuthInfoList(str, str2, str3, f, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthInfoList)) {
            return false;
        }
        AuthInfoList authInfoList = (AuthInfoList) obj;
        return k.a(this.userName, authInfoList.userName) && k.a(this.productCode, authInfoList.productCode) && k.a(this.productName, authInfoList.productName) && k.a(this.price, authInfoList.price) && k.a(this.contentId, authInfoList.contentId) && k.a(this.name, authInfoList.name) && k.a(this.status, authInfoList.status) && k.a(this.effectTime, authInfoList.effectTime) && k.a(this.subTime, authInfoList.subTime) && k.a(this.serviceType, authInfoList.serviceType);
    }

    public int hashCode() {
        String str = this.userName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f = this.price;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        String str4 = this.contentId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.status;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.effectTime;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.subTime;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.serviceType;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "AuthInfoList(userName=" + this.userName + ", productCode=" + this.productCode + ", productName=" + this.productName + ", price=" + this.price + ", contentId=" + this.contentId + ", name=" + this.name + ", status=" + this.status + ", effectTime=" + this.effectTime + ", subTime=" + this.subTime + ", serviceType=" + this.serviceType + ')';
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final String getEffectTime() {
        return this.effectTime;
    }

    public final String getExpInvalidTime() {
        List listT;
        List listT2;
        if (!TextUtils.isEmpty(this.expInvalidTime)) {
            String str = this.expInvalidTime;
            if ((str == null || (listT2 = l.T(str, new String[]{" "}, false, 0, 6, null)) == null) ? false : !listT2.isEmpty()) {
                String str2 = this.expInvalidTime;
                if (str2 == null || (listT = l.T(str2, new String[]{" "}, false, 0, 6, null)) == null) {
                    return null;
                }
                return (String) listT.get(0);
            }
        }
        return this.expInvalidTime;
    }

    public final String getInvalidTime() {
        return this.invalidTime;
    }

    public final String getName() {
        return this.name;
    }

    public final Float getPrice() {
        return this.price;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSubTime() {
        return this.subTime;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final void setContentId(String str) {
        this.contentId = str;
    }

    public final void setEffectTime(String str) {
        this.effectTime = str;
    }

    public final void setExpInvalidTime(String str) {
        this.expInvalidTime = str;
    }

    public final void setInvalidTime(String str) {
        this.invalidTime = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPrice(Float f) {
        this.price = f;
    }

    public final void setProductCode(String str) {
        this.productCode = str;
    }

    public final void setProductName(String str) {
        this.productName = str;
    }

    public final void setServiceType(String str) {
        this.serviceType = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setSubTime(String str) {
        this.subTime = str;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    public AuthInfoList(String str, String str2, String str3, Float f, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.userName = str;
        this.productCode = str2;
        this.productName = str3;
        this.price = f;
        this.contentId = str4;
        this.name = str5;
        this.status = str6;
        this.effectTime = str7;
        this.subTime = str8;
        this.serviceType = str9;
    }
}
