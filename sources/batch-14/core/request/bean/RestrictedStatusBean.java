package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RestrictedStatusBean {
    private String status;
    private String userId;
    private String userToken;

    public static /* synthetic */ RestrictedStatusBean copy$default(RestrictedStatusBean restrictedStatusBean, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = restrictedStatusBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = restrictedStatusBean.userId;
        }
        if ((i & 4) != 0) {
            str3 = restrictedStatusBean.status;
        }
        return restrictedStatusBean.copy(str, str2, str3);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.status;
    }

    public final RestrictedStatusBean copy(String str, String str2, String str3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "status");
        return new RestrictedStatusBean(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestrictedStatusBean)) {
            return false;
        }
        RestrictedStatusBean restrictedStatusBean = (RestrictedStatusBean) obj;
        return k.a(this.userToken, restrictedStatusBean.userToken) && k.a(this.userId, restrictedStatusBean.userId) && k.a(this.status, restrictedStatusBean.status);
    }

    public int hashCode() {
        return (((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "RestrictedStatusBean(userToken=" + this.userToken + ", userId=" + this.userId + ", status=" + this.status + ')';
    }

    public RestrictedStatusBean(String str, String str2, String str3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "status");
        this.userToken = str;
        this.userId = str2;
        this.status = str3;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setStatus(String str) {
        k.f(str, "<set-?>");
        this.status = str;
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
