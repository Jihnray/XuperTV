package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetHomeBean {
    private String homePageCode;
    private String portalCode;
    private String userId;
    private String userToken;
    private String version;

    public static /* synthetic */ GetHomeBean copy$default(GetHomeBean getHomeBean, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getHomeBean.userId;
        }
        if ((i & 2) != 0) {
            str2 = getHomeBean.userToken;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = getHomeBean.portalCode;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = getHomeBean.homePageCode;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = getHomeBean.version;
        }
        return getHomeBean.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.userToken;
    }

    public final String component3() {
        return this.portalCode;
    }

    public final String component4() {
        return this.homePageCode;
    }

    public final String component5() {
        return this.version;
    }

    public final GetHomeBean copy(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        k.f(str3, "portalCode");
        k.f(str4, "homePageCode");
        k.f(str5, "version");
        return new GetHomeBean(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetHomeBean)) {
            return false;
        }
        GetHomeBean getHomeBean = (GetHomeBean) obj;
        return k.a(this.userId, getHomeBean.userId) && k.a(this.userToken, getHomeBean.userToken) && k.a(this.portalCode, getHomeBean.portalCode) && k.a(this.homePageCode, getHomeBean.homePageCode) && k.a(this.version, getHomeBean.version);
    }

    public int hashCode() {
        return (((((((this.userId.hashCode() * 31) + this.userToken.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.homePageCode.hashCode()) * 31) + this.version.hashCode();
    }

    public String toString() {
        return "GetHomeBean(userId=" + this.userId + ", userToken=" + this.userToken + ", portalCode=" + this.portalCode + ", homePageCode=" + this.homePageCode + ", version=" + this.version + ')';
    }

    public GetHomeBean(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        k.f(str3, "portalCode");
        k.f(str4, "homePageCode");
        k.f(str5, "version");
        this.userId = str;
        this.userToken = str2;
        this.portalCode = str3;
        this.homePageCode = str4;
        this.version = str5;
    }

    public final String getHomePageCode() {
        return this.homePageCode;
    }

    public final String getPortalCode() {
        return this.portalCode;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setHomePageCode(String str) {
        k.f(str, "<set-?>");
        this.homePageCode = str;
    }

    public final void setPortalCode(String str) {
        k.f(str, "<set-?>");
        this.portalCode = str;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }

    public final void setVersion(String str) {
        k.f(str, "<set-?>");
        this.version = str;
    }
}
