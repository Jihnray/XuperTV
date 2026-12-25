package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ApkReceiveCouponBean {
    private String userId;
    private String userToken;

    public static /* synthetic */ ApkReceiveCouponBean copy$default(ApkReceiveCouponBean apkReceiveCouponBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = apkReceiveCouponBean.userId;
        }
        if ((i & 2) != 0) {
            str2 = apkReceiveCouponBean.userToken;
        }
        return apkReceiveCouponBean.copy(str, str2);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.userToken;
    }

    public final ApkReceiveCouponBean copy(String str, String str2) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        return new ApkReceiveCouponBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApkReceiveCouponBean)) {
            return false;
        }
        ApkReceiveCouponBean apkReceiveCouponBean = (ApkReceiveCouponBean) obj;
        return k.a(this.userId, apkReceiveCouponBean.userId) && k.a(this.userToken, apkReceiveCouponBean.userToken);
    }

    public int hashCode() {
        return (this.userId.hashCode() * 31) + this.userToken.hashCode();
    }

    public String toString() {
        return "ApkReceiveCouponBean(userId=" + this.userId + ", userToken=" + this.userToken + ')';
    }

    public ApkReceiveCouponBean(String str, String str2) {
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
