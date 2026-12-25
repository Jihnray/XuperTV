package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SearchROrPBean {
    private Integer pageNum;
    private Integer pageSize;
    private String portalCode;
    private String type;
    private String userId;
    private String userToken;
    private String value;

    public static /* synthetic */ SearchROrPBean copy$default(SearchROrPBean searchROrPBean, String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchROrPBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = searchROrPBean.userId;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = searchROrPBean.portalCode;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = searchROrPBean.value;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = searchROrPBean.type;
        }
        String str9 = str5;
        if ((i & 32) != 0) {
            num = searchROrPBean.pageNum;
        }
        Integer num3 = num;
        if ((i & 64) != 0) {
            num2 = searchROrPBean.pageSize;
        }
        return searchROrPBean.copy(str, str6, str7, str8, str9, num3, num2);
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

    public final String component5() {
        return this.type;
    }

    public final Integer component6() {
        return this.pageNum;
    }

    public final Integer component7() {
        return this.pageSize;
    }

    public final SearchROrPBean copy(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "value");
        return new SearchROrPBean(str, str2, str3, str4, str5, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchROrPBean)) {
            return false;
        }
        SearchROrPBean searchROrPBean = (SearchROrPBean) obj;
        return k.a(this.userToken, searchROrPBean.userToken) && k.a(this.userId, searchROrPBean.userId) && k.a(this.portalCode, searchROrPBean.portalCode) && k.a(this.value, searchROrPBean.value) && k.a(this.type, searchROrPBean.type) && k.a(this.pageNum, searchROrPBean.pageNum) && k.a(this.pageSize, searchROrPBean.pageSize);
    }

    public int hashCode() {
        int iHashCode = ((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.value.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.pageNum;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pageSize;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "SearchROrPBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", value=" + this.value + ", type=" + this.type + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ')';
    }

    public SearchROrPBean(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "value");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.value = str4;
        this.type = str5;
        this.pageNum = num;
        this.pageSize = num2;
    }

    public final Integer getPageNum() {
        return this.pageNum;
    }

    public final Integer getPageSize() {
        return this.pageSize;
    }

    public final String getPortalCode() {
        return this.portalCode;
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

    public final String getValue() {
        return this.value;
    }

    public final void setPageNum(Integer num) {
        this.pageNum = num;
    }

    public final void setPageSize(Integer num) {
        this.pageSize = num;
    }

    public final void setPortalCode(String str) {
        k.f(str, "<set-?>");
        this.portalCode = str;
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

    public final void setValue(String str) {
        k.f(str, "<set-?>");
        this.value = str;
    }
}
