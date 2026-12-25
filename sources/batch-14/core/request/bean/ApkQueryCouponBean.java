package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ApkQueryCouponBean {
    private String activityFlag;
    private String status;
    private String userId;
    private String userToken;

    public static /* synthetic */ ApkQueryCouponBean copy$default(ApkQueryCouponBean apkQueryCouponBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = apkQueryCouponBean.userId;
        }
        if ((i & 2) != 0) {
            str2 = apkQueryCouponBean.userToken;
        }
        if ((i & 4) != 0) {
            str3 = apkQueryCouponBean.status;
        }
        if ((i & 8) != 0) {
            str4 = apkQueryCouponBean.activityFlag;
        }
        return apkQueryCouponBean.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.userToken;
    }

    public final String component3() {
        return this.status;
    }

    public final String component4() {
        return this.activityFlag;
    }

    public final ApkQueryCouponBean copy(String str, String str2, String str3, String str4) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        return new ApkQueryCouponBean(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApkQueryCouponBean)) {
            return false;
        }
        ApkQueryCouponBean apkQueryCouponBean = (ApkQueryCouponBean) obj;
        return k.a(this.userId, apkQueryCouponBean.userId) && k.a(this.userToken, apkQueryCouponBean.userToken) && k.a(this.status, apkQueryCouponBean.status) && k.a(this.activityFlag, apkQueryCouponBean.activityFlag);
    }

    public int hashCode() {
        int iHashCode = ((this.userId.hashCode() * 31) + this.userToken.hashCode()) * 31;
        String str = this.status;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.activityFlag;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ApkQueryCouponBean(userId=" + this.userId + ", userToken=" + this.userToken + ", status=" + this.status + ", activityFlag=" + this.activityFlag + ')';
    }

    public ApkQueryCouponBean(String str, String str2, String str3, String str4) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        this.userId = str;
        this.userToken = str2;
        this.status = str3;
        this.activityFlag = str4;
    }

    public final String getActivityFlag() {
        return this.activityFlag;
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

    public final void setActivityFlag(String str) {
        this.activityFlag = str;
    }

    public final void setStatus(String str) {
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
