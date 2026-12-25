package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PropertiesInfoBean {
    private String customerEmail;
    private String downloadNumber;
    private String downloadSpeed;
    private String shareLinkUrl;

    public static /* synthetic */ PropertiesInfoBean copy$default(PropertiesInfoBean propertiesInfoBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = propertiesInfoBean.customerEmail;
        }
        if ((i & 2) != 0) {
            str2 = propertiesInfoBean.shareLinkUrl;
        }
        if ((i & 4) != 0) {
            str3 = propertiesInfoBean.downloadNumber;
        }
        if ((i & 8) != 0) {
            str4 = propertiesInfoBean.downloadSpeed;
        }
        return propertiesInfoBean.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.customerEmail;
    }

    public final String component2() {
        return this.shareLinkUrl;
    }

    public final String component3() {
        return this.downloadNumber;
    }

    public final String component4() {
        return this.downloadSpeed;
    }

    public final PropertiesInfoBean copy(String str, String str2, String str3, String str4) {
        return new PropertiesInfoBean(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropertiesInfoBean)) {
            return false;
        }
        PropertiesInfoBean propertiesInfoBean = (PropertiesInfoBean) obj;
        return k.a(this.customerEmail, propertiesInfoBean.customerEmail) && k.a(this.shareLinkUrl, propertiesInfoBean.shareLinkUrl) && k.a(this.downloadNumber, propertiesInfoBean.downloadNumber) && k.a(this.downloadSpeed, propertiesInfoBean.downloadSpeed);
    }

    public int hashCode() {
        String str = this.customerEmail;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shareLinkUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.downloadNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.downloadSpeed;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "PropertiesInfoBean(customerEmail=" + this.customerEmail + ", shareLinkUrl=" + this.shareLinkUrl + ", downloadNumber=" + this.downloadNumber + ", downloadSpeed=" + this.downloadSpeed + ')';
    }

    public final String getCustomerEmail() {
        return this.customerEmail;
    }

    public final String getDownloadNumber() {
        return this.downloadNumber;
    }

    public final String getDownloadSpeed() {
        return this.downloadSpeed;
    }

    public final String getShareLinkUrl() {
        return this.shareLinkUrl;
    }

    public final void setCustomerEmail(String str) {
        this.customerEmail = str;
    }

    public final void setDownloadNumber(String str) {
        this.downloadNumber = str;
    }

    public final void setDownloadSpeed(String str) {
        this.downloadSpeed = str;
    }

    public final void setShareLinkUrl(String str) {
        this.shareLinkUrl = str;
    }

    public PropertiesInfoBean(String str, String str2, String str3, String str4) {
        this.customerEmail = str;
        this.shareLinkUrl = str2;
        this.downloadNumber = str3;
        this.downloadSpeed = str4;
    }
}
