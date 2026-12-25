package core.request.proxy.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CommonParams {
    private final String apkVersion;
    private final String appId;
    private final String appLanguage;
    private final String b29;
    private final String cpu;
    private final String deviceToken;
    private final String hardwareInfo;
    private final String loginType;
    private final String model;
    private final String portalCode;
    private final String product;
    private final String reserve1;
    private final int sdkVer;
    private final String sn;
    private final String sysVersion;

    public CommonParams(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i) {
        k.f(str, "loginType");
        k.f(str2, "appLanguage");
        k.f(str3, "apkVersion");
        k.f(str4, "sysVersion");
        k.f(str5, "appId");
        k.f(str6, "hardwareInfo");
        k.f(str7, "model");
        k.f(str8, "product");
        k.f(str9, "cpu");
        k.f(str10, "b29");
        k.f(str11, "reserve1");
        k.f(str13, "deviceToken");
        k.f(str14, "sn");
        this.loginType = str;
        this.appLanguage = str2;
        this.apkVersion = str3;
        this.sysVersion = str4;
        this.appId = str5;
        this.hardwareInfo = str6;
        this.model = str7;
        this.product = str8;
        this.cpu = str9;
        this.b29 = str10;
        this.reserve1 = str11;
        this.portalCode = str12;
        this.deviceToken = str13;
        this.sn = str14;
        this.sdkVer = i;
    }

    public final String component1() {
        return this.loginType;
    }

    public final String component10() {
        return this.b29;
    }

    public final String component11() {
        return this.reserve1;
    }

    public final String component12() {
        return this.portalCode;
    }

    public final String component13() {
        return this.deviceToken;
    }

    public final String component14() {
        return this.sn;
    }

    public final int component15() {
        return this.sdkVer;
    }

    public final String component2() {
        return this.appLanguage;
    }

    public final String component3() {
        return this.apkVersion;
    }

    public final String component4() {
        return this.sysVersion;
    }

    public final String component5() {
        return this.appId;
    }

    public final String component6() {
        return this.hardwareInfo;
    }

    public final String component7() {
        return this.model;
    }

    public final String component8() {
        return this.product;
    }

    public final String component9() {
        return this.cpu;
    }

    public final CommonParams copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i) {
        k.f(str, "loginType");
        k.f(str2, "appLanguage");
        k.f(str3, "apkVersion");
        k.f(str4, "sysVersion");
        k.f(str5, "appId");
        k.f(str6, "hardwareInfo");
        k.f(str7, "model");
        k.f(str8, "product");
        k.f(str9, "cpu");
        k.f(str10, "b29");
        k.f(str11, "reserve1");
        k.f(str13, "deviceToken");
        k.f(str14, "sn");
        return new CommonParams(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonParams)) {
            return false;
        }
        CommonParams commonParams = (CommonParams) obj;
        return k.a(this.loginType, commonParams.loginType) && k.a(this.appLanguage, commonParams.appLanguage) && k.a(this.apkVersion, commonParams.apkVersion) && k.a(this.sysVersion, commonParams.sysVersion) && k.a(this.appId, commonParams.appId) && k.a(this.hardwareInfo, commonParams.hardwareInfo) && k.a(this.model, commonParams.model) && k.a(this.product, commonParams.product) && k.a(this.cpu, commonParams.cpu) && k.a(this.b29, commonParams.b29) && k.a(this.reserve1, commonParams.reserve1) && k.a(this.portalCode, commonParams.portalCode) && k.a(this.deviceToken, commonParams.deviceToken) && k.a(this.sn, commonParams.sn) && this.sdkVer == commonParams.sdkVer;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.loginType.hashCode() * 31) + this.appLanguage.hashCode()) * 31) + this.apkVersion.hashCode()) * 31) + this.sysVersion.hashCode()) * 31) + this.appId.hashCode()) * 31) + this.hardwareInfo.hashCode()) * 31) + this.model.hashCode()) * 31) + this.product.hashCode()) * 31) + this.cpu.hashCode()) * 31) + this.b29.hashCode()) * 31) + this.reserve1.hashCode()) * 31;
        String str = this.portalCode;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.deviceToken.hashCode()) * 31) + this.sn.hashCode()) * 31) + this.sdkVer;
    }

    public String toString() {
        return "CommonParams(loginType=" + this.loginType + ", appLanguage=" + this.appLanguage + ", apkVersion=" + this.apkVersion + ", sysVersion=" + this.sysVersion + ", appId=" + this.appId + ", hardwareInfo=" + this.hardwareInfo + ", model=" + this.model + ", product=" + this.product + ", cpu=" + this.cpu + ", b29=" + this.b29 + ", reserve1=" + this.reserve1 + ", portalCode=" + this.portalCode + ", deviceToken=" + this.deviceToken + ", sn=" + this.sn + ", sdkVer=" + this.sdkVer + ')';
    }

    public final String getApkVersion() {
        return this.apkVersion;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppLanguage() {
        return this.appLanguage;
    }

    public final String getB29() {
        return this.b29;
    }

    public final String getCpu() {
        return this.cpu;
    }

    public final String getDeviceToken() {
        return this.deviceToken;
    }

    public final String getHardwareInfo() {
        return this.hardwareInfo;
    }

    public final String getLoginType() {
        return this.loginType;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getPortalCode() {
        return this.portalCode;
    }

    public final String getProduct() {
        return this.product;
    }

    public final String getReserve1() {
        return this.reserve1;
    }

    public final int getSdkVer() {
        return this.sdkVer;
    }

    public final String getSn() {
        return this.sn;
    }

    public final String getSysVersion() {
        return this.sysVersion;
    }
}
