package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetPackageBean {
    private String appVersion;
    private String packageType;
    private String userId;
    private String userToken;

    public static /* synthetic */ GetPackageBean copy$default(GetPackageBean getPackageBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getPackageBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = getPackageBean.userId;
        }
        if ((i & 4) != 0) {
            str3 = getPackageBean.packageType;
        }
        if ((i & 8) != 0) {
            str4 = getPackageBean.appVersion;
        }
        return getPackageBean.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.packageType;
    }

    public final String component4() {
        return this.appVersion;
    }

    public final GetPackageBean copy(String str, String str2, String str3, String str4) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "packageType");
        k.f(str4, "appVersion");
        return new GetPackageBean(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetPackageBean)) {
            return false;
        }
        GetPackageBean getPackageBean = (GetPackageBean) obj;
        return k.a(this.userToken, getPackageBean.userToken) && k.a(this.userId, getPackageBean.userId) && k.a(this.packageType, getPackageBean.packageType) && k.a(this.appVersion, getPackageBean.appVersion);
    }

    public int hashCode() {
        return (((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.packageType.hashCode()) * 31) + this.appVersion.hashCode();
    }

    public String toString() {
        return "GetPackageBean(userToken=" + this.userToken + ", userId=" + this.userId + ", packageType=" + this.packageType + ", appVersion=" + this.appVersion + ')';
    }

    public GetPackageBean(String str, String str2, String str3, String str4) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "packageType");
        k.f(str4, "appVersion");
        this.userToken = str;
        this.userId = str2;
        this.packageType = str3;
        this.appVersion = str4;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getPackageType() {
        return this.packageType;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setAppVersion(String str) {
        k.f(str, "<set-?>");
        this.appVersion = str;
    }

    public final void setPackageType(String str) {
        k.f(str, "<set-?>");
        this.packageType = str;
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
