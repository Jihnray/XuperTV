package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetFavoritesBean implements Serializable {
    private String blFlag;
    private String queryType;
    private String userId;
    private String userToken;

    public static /* synthetic */ GetFavoritesBean copy$default(GetFavoritesBean getFavoritesBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getFavoritesBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = getFavoritesBean.userId;
        }
        if ((i & 4) != 0) {
            str3 = getFavoritesBean.queryType;
        }
        if ((i & 8) != 0) {
            str4 = getFavoritesBean.blFlag;
        }
        return getFavoritesBean.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.queryType;
    }

    public final String component4() {
        return this.blFlag;
    }

    public final GetFavoritesBean copy(String str, String str2, String str3, String str4) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "queryType");
        k.f(str4, "blFlag");
        return new GetFavoritesBean(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetFavoritesBean)) {
            return false;
        }
        GetFavoritesBean getFavoritesBean = (GetFavoritesBean) obj;
        return k.a(this.userToken, getFavoritesBean.userToken) && k.a(this.userId, getFavoritesBean.userId) && k.a(this.queryType, getFavoritesBean.queryType) && k.a(this.blFlag, getFavoritesBean.blFlag);
    }

    public int hashCode() {
        return (((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.queryType.hashCode()) * 31) + this.blFlag.hashCode();
    }

    public String toString() {
        return "GetFavoritesBean(userToken=" + this.userToken + ", userId=" + this.userId + ", queryType=" + this.queryType + ", blFlag=" + this.blFlag + ')';
    }

    public GetFavoritesBean(String str, String str2, String str3, String str4) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "queryType");
        k.f(str4, "blFlag");
        this.userToken = str;
        this.userId = str2;
        this.queryType = str3;
        this.blFlag = str4;
    }

    public final String getBlFlag() {
        return this.blFlag;
    }

    public final String getQueryType() {
        return this.queryType;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setBlFlag(String str) {
        k.f(str, "<set-?>");
        this.blFlag = str;
    }

    public final void setQueryType(String str) {
        k.f(str, "<set-?>");
        this.queryType = str;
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
