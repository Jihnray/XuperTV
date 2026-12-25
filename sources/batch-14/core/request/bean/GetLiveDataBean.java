package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetLiveDataBean implements Serializable {
    private int columnId;
    private String dataVersion;
    private String expireTimeStr;
    private Integer pageNum;
    private Integer pageSize;
    private String portalCode;
    private String userId;
    private String userToken;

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
        return this.dataVersion;
    }

    public final Integer component6() {
        return this.pageSize;
    }

    public final Integer component7() {
        return this.pageNum;
    }

    public final String component8() {
        return this.expireTimeStr;
    }

    public final GetLiveDataBean copy(String str, String str2, String str3, int i, String str4, Integer num, Integer num2, String str5) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        return new GetLiveDataBean(str, str2, str3, i, str4, num, num2, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetLiveDataBean)) {
            return false;
        }
        GetLiveDataBean getLiveDataBean = (GetLiveDataBean) obj;
        return k.a(this.userToken, getLiveDataBean.userToken) && k.a(this.userId, getLiveDataBean.userId) && k.a(this.portalCode, getLiveDataBean.portalCode) && this.columnId == getLiveDataBean.columnId && k.a(this.dataVersion, getLiveDataBean.dataVersion) && k.a(this.pageSize, getLiveDataBean.pageSize) && k.a(this.pageNum, getLiveDataBean.pageNum) && k.a(this.expireTimeStr, getLiveDataBean.expireTimeStr);
    }

    public int hashCode() {
        int iHashCode = ((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.columnId) * 31;
        String str = this.dataVersion;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.pageSize;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pageNum;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.expireTimeStr;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GetLiveDataBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", columnId=" + this.columnId + ", dataVersion=" + this.dataVersion + ", pageSize=" + this.pageSize + ", pageNum=" + this.pageNum + ", expireTimeStr=" + this.expireTimeStr + ')';
    }

    public GetLiveDataBean(String str, String str2, String str3, int i, String str4, Integer num, Integer num2, String str5) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.columnId = i;
        this.dataVersion = str4;
        this.pageSize = num;
        this.pageNum = num2;
        this.expireTimeStr = str5;
    }

    public final int getColumnId() {
        return this.columnId;
    }

    public final String getDataVersion() {
        return this.dataVersion;
    }

    public final String getExpireTimeStr() {
        return this.expireTimeStr;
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

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setColumnId(int i) {
        this.columnId = i;
    }

    public final void setDataVersion(String str) {
        this.dataVersion = str;
    }

    public final void setExpireTimeStr(String str) {
        this.expireTimeStr = str;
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

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }
}
