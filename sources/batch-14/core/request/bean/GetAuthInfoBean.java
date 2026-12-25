package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetAuthInfoBean implements Serializable {
    private String lang;
    private String portalCode;
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ GetAuthInfoBean copy$default(GetAuthInfoBean getAuthInfoBean, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getAuthInfoBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = getAuthInfoBean.userId;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = getAuthInfoBean.type;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = getAuthInfoBean.portalCode;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = getAuthInfoBean.lang;
        }
        return getAuthInfoBean.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.portalCode;
    }

    public final String component5() {
        return this.lang;
    }

    public final GetAuthInfoBean copy(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "type");
        k.f(str4, "portalCode");
        k.f(str5, "lang");
        return new GetAuthInfoBean(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetAuthInfoBean)) {
            return false;
        }
        GetAuthInfoBean getAuthInfoBean = (GetAuthInfoBean) obj;
        return k.a(this.userToken, getAuthInfoBean.userToken) && k.a(this.userId, getAuthInfoBean.userId) && k.a(this.type, getAuthInfoBean.type) && k.a(this.portalCode, getAuthInfoBean.portalCode) && k.a(this.lang, getAuthInfoBean.lang);
    }

    public int hashCode() {
        return (((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.type.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.lang.hashCode();
    }

    public String toString() {
        return "GetAuthInfoBean(userToken=" + this.userToken + ", userId=" + this.userId + ", type=" + this.type + ", portalCode=" + this.portalCode + ", lang=" + this.lang + ')';
    }

    public GetAuthInfoBean(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "type");
        k.f(str4, "portalCode");
        k.f(str5, "lang");
        this.userToken = str;
        this.userId = str2;
        this.type = str3;
        this.portalCode = str4;
        this.lang = str5;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getPortalCode() {
        return this.portalCode;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setLang(String str) {
        k.f(str, "<set-?>");
        this.lang = str;
    }

    public final void setPortalCode(String str) {
        k.f(str, "<set-?>");
        this.portalCode = str;
    }

    public final void setType(String str) {
        k.f(str, "<set-?>");
        this.type = str;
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
