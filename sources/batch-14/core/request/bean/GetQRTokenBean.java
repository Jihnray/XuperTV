package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetQRTokenBean {
    private String type;
    private String userId;
    private String userToken;

    public static /* synthetic */ GetQRTokenBean copy$default(GetQRTokenBean getQRTokenBean, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getQRTokenBean.type;
        }
        if ((i & 2) != 0) {
            str2 = getQRTokenBean.userToken;
        }
        if ((i & 4) != 0) {
            str3 = getQRTokenBean.userId;
        }
        return getQRTokenBean.copy(str, str2, str3);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.userToken;
    }

    public final String component3() {
        return this.userId;
    }

    public final GetQRTokenBean copy(String str, String str2, String str3) {
        k.f(str, "type");
        k.f(str2, "userToken");
        k.f(str3, "userId");
        return new GetQRTokenBean(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetQRTokenBean)) {
            return false;
        }
        GetQRTokenBean getQRTokenBean = (GetQRTokenBean) obj;
        return k.a(this.type, getQRTokenBean.type) && k.a(this.userToken, getQRTokenBean.userToken) && k.a(this.userId, getQRTokenBean.userId);
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "GetQRTokenBean(type=" + this.type + ", userToken=" + this.userToken + ", userId=" + this.userId + ')';
    }

    public GetQRTokenBean(String str, String str2, String str3) {
        k.f(str, "type");
        k.f(str2, "userToken");
        k.f(str3, "userId");
        this.type = str;
        this.userToken = str2;
        this.userId = str3;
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
