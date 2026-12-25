package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NearestMatchBean {
    private int pageSize;
    private String portalCode;
    private String userId;
    private String userToken;

    public static /* synthetic */ NearestMatchBean copy$default(NearestMatchBean nearestMatchBean, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nearestMatchBean.userToken;
        }
        if ((i2 & 2) != 0) {
            str2 = nearestMatchBean.userId;
        }
        if ((i2 & 4) != 0) {
            str3 = nearestMatchBean.portalCode;
        }
        if ((i2 & 8) != 0) {
            i = nearestMatchBean.pageSize;
        }
        return nearestMatchBean.copy(str, str2, str3, i);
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

    public final int component4() {
        return this.pageSize;
    }

    public final NearestMatchBean copy(String str, String str2, String str3, int i) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        return new NearestMatchBean(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearestMatchBean)) {
            return false;
        }
        NearestMatchBean nearestMatchBean = (NearestMatchBean) obj;
        return k.a(this.userToken, nearestMatchBean.userToken) && k.a(this.userId, nearestMatchBean.userId) && k.a(this.portalCode, nearestMatchBean.portalCode) && this.pageSize == nearestMatchBean.pageSize;
    }

    public int hashCode() {
        return (((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.pageSize;
    }

    public String toString() {
        return "NearestMatchBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", pageSize=" + this.pageSize + ')';
    }

    public NearestMatchBean(String str, String str2, String str3, int i) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.pageSize = i;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final String getPortalCode() {
        return this.portalCode;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }

    public final void setPortalCode(String str) {
        k.f(str, "<set-?>");
        this.portalCode = str;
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
