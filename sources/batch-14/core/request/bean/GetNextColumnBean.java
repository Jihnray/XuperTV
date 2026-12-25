package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetNextColumnBean {
    private String columnCode;
    private int pageNum;
    private Integer pageSize;
    private String portalCode;
    private String userId;
    private String userToken;
    private String version;

    public static /* synthetic */ GetNextColumnBean copy$default(GetNextColumnBean getNextColumnBean, String str, String str2, String str3, int i, Integer num, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getNextColumnBean.userId;
        }
        if ((i2 & 2) != 0) {
            str2 = getNextColumnBean.userToken;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = getNextColumnBean.portalCode;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            i = getNextColumnBean.pageNum;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            num = getNextColumnBean.pageSize;
        }
        Integer num2 = num;
        if ((i2 & 32) != 0) {
            str4 = getNextColumnBean.columnCode;
        }
        String str8 = str4;
        if ((i2 & 64) != 0) {
            str5 = getNextColumnBean.version;
        }
        return getNextColumnBean.copy(str, str6, str7, i3, num2, str8, str5);
    }

    public final String component1() {
        return this.userId;
    }

    public final String component2() {
        return this.userToken;
    }

    public final String component3() {
        return this.portalCode;
    }

    public final int component4() {
        return this.pageNum;
    }

    public final Integer component5() {
        return this.pageSize;
    }

    public final String component6() {
        return this.columnCode;
    }

    public final String component7() {
        return this.version;
    }

    public final GetNextColumnBean copy(String str, String str2, String str3, int i, Integer num, String str4, String str5) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        k.f(str3, "portalCode");
        k.f(str4, "columnCode");
        k.f(str5, "version");
        return new GetNextColumnBean(str, str2, str3, i, num, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetNextColumnBean)) {
            return false;
        }
        GetNextColumnBean getNextColumnBean = (GetNextColumnBean) obj;
        return k.a(this.userId, getNextColumnBean.userId) && k.a(this.userToken, getNextColumnBean.userToken) && k.a(this.portalCode, getNextColumnBean.portalCode) && this.pageNum == getNextColumnBean.pageNum && k.a(this.pageSize, getNextColumnBean.pageSize) && k.a(this.columnCode, getNextColumnBean.columnCode) && k.a(this.version, getNextColumnBean.version);
    }

    public int hashCode() {
        int iHashCode = ((((((this.userId.hashCode() * 31) + this.userToken.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.pageNum) * 31;
        Integer num = this.pageSize;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.columnCode.hashCode()) * 31) + this.version.hashCode();
    }

    public String toString() {
        return "GetNextColumnBean(userId=" + this.userId + ", userToken=" + this.userToken + ", portalCode=" + this.portalCode + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ", columnCode=" + this.columnCode + ", version=" + this.version + ')';
    }

    public GetNextColumnBean(String str, String str2, String str3, int i, Integer num, String str4, String str5) {
        k.f(str, "userId");
        k.f(str2, "userToken");
        k.f(str3, "portalCode");
        k.f(str4, "columnCode");
        k.f(str5, "version");
        this.userId = str;
        this.userToken = str2;
        this.portalCode = str3;
        this.pageNum = i;
        this.pageSize = num;
        this.columnCode = str4;
        this.version = str5;
    }

    public final String getColumnCode() {
        return this.columnCode;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final Integer getPageSize() {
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

    public final String getVersion() {
        return this.version;
    }

    public final void setColumnCode(String str) {
        k.f(str, "<set-?>");
        this.columnCode = str;
    }

    public final void setPageNum(int i) {
        this.pageNum = i;
    }

    public final void setPageSize(Integer num) {
        this.pageSize = num;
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

    public final void setVersion(String str) {
        k.f(str, "<set-?>");
        this.version = str;
    }
}
