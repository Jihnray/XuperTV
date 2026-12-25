package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetSubscribeBean {
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ GetSubscribeBean copy$default(GetSubscribeBean getSubscribeBean, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getSubscribeBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = getSubscribeBean.userId;
        }
        if ((i & 4) != 0) {
            str3 = getSubscribeBean.type;
        }
        return getSubscribeBean.copy(str, str2, str3);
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

    public final GetSubscribeBean copy(String str, String str2, String str3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        return new GetSubscribeBean(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetSubscribeBean)) {
            return false;
        }
        GetSubscribeBean getSubscribeBean = (GetSubscribeBean) obj;
        return k.a(this.userToken, getSubscribeBean.userToken) && k.a(this.userId, getSubscribeBean.userId) && k.a(this.type, getSubscribeBean.type);
    }

    public int hashCode() {
        int iHashCode = ((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31;
        String str = this.type;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "GetSubscribeBean(userToken=" + this.userToken + ", userId=" + this.userId + ", type=" + this.type + ')';
    }

    public GetSubscribeBean(String str, String str2, String str3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        this.userToken = str;
        this.userId = str2;
        this.type = str3;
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

    public final void setType(String str) {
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
