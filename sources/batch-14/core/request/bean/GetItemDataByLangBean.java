package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetItemDataByLangBean implements Serializable {
    private String contentId;
    private String contentLanguage;
    private String portalCode;
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ GetItemDataByLangBean copy$default(GetItemDataByLangBean getItemDataByLangBean, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getItemDataByLangBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = getItemDataByLangBean.userId;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = getItemDataByLangBean.portalCode;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = getItemDataByLangBean.contentId;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = getItemDataByLangBean.type;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = getItemDataByLangBean.contentLanguage;
        }
        return getItemDataByLangBean.copy(str, str7, str8, str9, str10, str6);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.portalCode;
    }

    public final String component4() {
        return this.contentId;
    }

    public final String component5() {
        return this.type;
    }

    public final String component6() {
        return this.contentLanguage;
    }

    public final GetItemDataByLangBean copy(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "contentId");
        k.f(str5, "type");
        return new GetItemDataByLangBean(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetItemDataByLangBean)) {
            return false;
        }
        GetItemDataByLangBean getItemDataByLangBean = (GetItemDataByLangBean) obj;
        return k.a(this.userToken, getItemDataByLangBean.userToken) && k.a(this.userId, getItemDataByLangBean.userId) && k.a(this.portalCode, getItemDataByLangBean.portalCode) && k.a(this.contentId, getItemDataByLangBean.contentId) && k.a(this.type, getItemDataByLangBean.type) && k.a(this.contentLanguage, getItemDataByLangBean.contentLanguage);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.contentId.hashCode()) * 31) + this.type.hashCode()) * 31;
        String str = this.contentLanguage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "GetItemDataByLangBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", contentId=" + this.contentId + ", type=" + this.type + ", contentLanguage=" + this.contentLanguage + ')';
    }

    public GetItemDataByLangBean(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "contentId");
        k.f(str5, "type");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.contentId = str4;
        this.type = str5;
        this.contentLanguage = str6;
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final String getContentLanguage() {
        return this.contentLanguage;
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

    public final void setContentId(String str) {
        k.f(str, "<set-?>");
        this.contentId = str;
    }

    public final void setContentLanguage(String str) {
        this.contentLanguage = str;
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
