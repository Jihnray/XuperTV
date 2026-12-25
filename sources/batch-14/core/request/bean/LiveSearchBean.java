package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LiveSearchBean {
    private int pageNum;
    private int pageSize;
    private String portalCode;
    private String userId;
    private String userToken;
    private String value;

    public static /* synthetic */ LiveSearchBean copy$default(LiveSearchBean liveSearchBean, String str, String str2, String str3, String str4, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = liveSearchBean.userToken;
        }
        if ((i3 & 2) != 0) {
            str2 = liveSearchBean.userId;
        }
        String str5 = str2;
        if ((i3 & 4) != 0) {
            str3 = liveSearchBean.portalCode;
        }
        String str6 = str3;
        if ((i3 & 8) != 0) {
            str4 = liveSearchBean.value;
        }
        String str7 = str4;
        if ((i3 & 16) != 0) {
            i = liveSearchBean.pageSize;
        }
        int i4 = i;
        if ((i3 & 32) != 0) {
            i2 = liveSearchBean.pageNum;
        }
        return liveSearchBean.copy(str, str5, str6, str7, i4, i2);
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
        return this.value;
    }

    public final int component5() {
        return this.pageSize;
    }

    public final int component6() {
        return this.pageNum;
    }

    public final LiveSearchBean copy(String str, String str2, String str3, String str4, int i, int i2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "value");
        return new LiveSearchBean(str, str2, str3, str4, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveSearchBean)) {
            return false;
        }
        LiveSearchBean liveSearchBean = (LiveSearchBean) obj;
        return k.a(this.userToken, liveSearchBean.userToken) && k.a(this.userId, liveSearchBean.userId) && k.a(this.portalCode, liveSearchBean.portalCode) && k.a(this.value, liveSearchBean.value) && this.pageSize == liveSearchBean.pageSize && this.pageNum == liveSearchBean.pageNum;
    }

    public int hashCode() {
        return (((((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.value.hashCode()) * 31) + this.pageSize) * 31) + this.pageNum;
    }

    public String toString() {
        return "LiveSearchBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", value=" + this.value + ", pageSize=" + this.pageSize + ", pageNum=" + this.pageNum + ')';
    }

    public LiveSearchBean(String str, String str2, String str3, String str4, int i, int i2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "value");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.value = str4;
        this.pageSize = i;
        this.pageNum = i2;
    }

    public final int getPageNum() {
        return this.pageNum;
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

    public final String getValue() {
        return this.value;
    }

    public final void setPageNum(int i) {
        this.pageNum = i;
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

    public final void setValue(String str) {
        k.f(str, "<set-?>");
        this.value = str;
    }
}
