package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetExchangeOrderInfoBean {
    private String userId;
    private String userToken;

    public static /* synthetic */ GetExchangeOrderInfoBean copy$default(GetExchangeOrderInfoBean getExchangeOrderInfoBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getExchangeOrderInfoBean.userId;
        }
        if ((i & 2) != 0) {
            str2 = getExchangeOrderInfoBean.userToken;
        }
        return getExchangeOrderInfoBean.copy(str, str2);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.userToken;
    }

    public final GetExchangeOrderInfoBean copy(String str, String str2) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        return new GetExchangeOrderInfoBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetExchangeOrderInfoBean)) {
            return false;
        }
        GetExchangeOrderInfoBean getExchangeOrderInfoBean = (GetExchangeOrderInfoBean) obj;
        return k.a(this.userId, getExchangeOrderInfoBean.userId) && k.a(this.userToken, getExchangeOrderInfoBean.userToken);
    }

    public int hashCode() {
        return (this.userId.hashCode() * 31) + this.userToken.hashCode();
    }

    public String toString() {
        return "GetExchangeOrderInfoBean(userId=" + this.userId + ", userToken=" + this.userToken + ')';
    }

    public GetExchangeOrderInfoBean(String str, String str2) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        this.userId = str;
        this.userToken = str2;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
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
