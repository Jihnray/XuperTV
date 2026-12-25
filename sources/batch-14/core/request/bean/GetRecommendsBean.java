package core.request.bean;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetRecommendsBean implements Serializable {
    private String portalCode;
    private String[] recommendCodeArr;
    private String userId;
    private String userToken;

    public static /* synthetic */ GetRecommendsBean copy$default(GetRecommendsBean getRecommendsBean, String str, String str2, String str3, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getRecommendsBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = getRecommendsBean.userId;
        }
        if ((i & 4) != 0) {
            str3 = getRecommendsBean.portalCode;
        }
        if ((i & 8) != 0) {
            strArr = getRecommendsBean.recommendCodeArr;
        }
        return getRecommendsBean.copy(str, str2, str3, strArr);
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

    public final String[] component4() {
        return this.recommendCodeArr;
    }

    public final GetRecommendsBean copy(String str, String str2, String str3, String[] strArr) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(strArr, "recommendCodeArr");
        return new GetRecommendsBean(str, str2, str3, strArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetRecommendsBean)) {
            return false;
        }
        GetRecommendsBean getRecommendsBean = (GetRecommendsBean) obj;
        return k.a(this.userToken, getRecommendsBean.userToken) && k.a(this.userId, getRecommendsBean.userId) && k.a(this.portalCode, getRecommendsBean.portalCode) && k.a(this.recommendCodeArr, getRecommendsBean.recommendCodeArr);
    }

    public int hashCode() {
        return (((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + Arrays.hashCode(this.recommendCodeArr);
    }

    public String toString() {
        return "GetRecommendsBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", recommendCodeArr=" + Arrays.toString(this.recommendCodeArr) + ')';
    }

    public GetRecommendsBean(String str, String str2, String str3, String[] strArr) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(strArr, "recommendCodeArr");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.recommendCodeArr = strArr;
    }

    public final String getPortalCode() {
        return this.portalCode;
    }

    public final String[] getRecommendCodeArr() {
        return this.recommendCodeArr;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setPortalCode(String str) {
        k.f(str, "<set-?>");
        this.portalCode = str;
    }

    public final void setRecommendCodeArr(String[] strArr) {
        k.f(strArr, "<set-?>");
        this.recommendCodeArr = strArr;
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
