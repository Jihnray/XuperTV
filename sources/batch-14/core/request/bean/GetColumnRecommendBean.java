package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetColumnRecommendBean implements Serializable {
    private int columnId;
    private String columnType;
    private String portalCode;
    private String userId;
    private String userToken;

    public static /* synthetic */ GetColumnRecommendBean copy$default(GetColumnRecommendBean getColumnRecommendBean, String str, String str2, String str3, int i, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = getColumnRecommendBean.userToken;
        }
        if ((i2 & 2) != 0) {
            str2 = getColumnRecommendBean.userId;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = getColumnRecommendBean.portalCode;
        }
        String str6 = str3;
        if ((i2 & 8) != 0) {
            i = getColumnRecommendBean.columnId;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str4 = getColumnRecommendBean.columnType;
        }
        return getColumnRecommendBean.copy(str, str5, str6, i3, str4);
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
        return this.columnId;
    }

    public final String component5() {
        return this.columnType;
    }

    public final GetColumnRecommendBean copy(String str, String str2, String str3, int i, String str4) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "columnType");
        return new GetColumnRecommendBean(str, str2, str3, i, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetColumnRecommendBean)) {
            return false;
        }
        GetColumnRecommendBean getColumnRecommendBean = (GetColumnRecommendBean) obj;
        return k.a(this.userToken, getColumnRecommendBean.userToken) && k.a(this.userId, getColumnRecommendBean.userId) && k.a(this.portalCode, getColumnRecommendBean.portalCode) && this.columnId == getColumnRecommendBean.columnId && k.a(this.columnType, getColumnRecommendBean.columnType);
    }

    public int hashCode() {
        return (((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.columnId) * 31) + this.columnType.hashCode();
    }

    public String toString() {
        return "GetColumnRecommendBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", columnId=" + this.columnId + ", columnType=" + this.columnType + ')';
    }

    public GetColumnRecommendBean(String str, String str2, String str3, int i, String str4) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "columnType");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.columnId = i;
        this.columnType = str4;
    }

    public final int getColumnId() {
        return this.columnId;
    }

    public final String getColumnType() {
        return this.columnType;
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

    public final void setColumnId(int i) {
        this.columnId = i;
    }

    public final void setColumnType(String str) {
        k.f(str, "<set-?>");
        this.columnType = str;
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
