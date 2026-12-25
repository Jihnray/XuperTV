package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetColumnContentsBean implements Serializable {
    private Integer columnId;
    private String isAv1;
    private Integer numDisplay;
    private int pageNum;
    private Integer pageSize;
    private String portalCode;
    private String specialFlag;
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

    public final Integer component4() {
        return this.columnId;
    }

    public final String component5() {
        return this.specialFlag;
    }

    public final int component6() {
        return this.pageNum;
    }

    public final Integer component7() {
        return this.pageSize;
    }

    public final Integer component8() {
        return this.numDisplay;
    }

    public final String component9() {
        return this.isAv1;
    }

    public final GetColumnContentsBean copy(String str, String str2, String str3, Integer num, String str4, int i, Integer num2, Integer num3, String str5) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        return new GetColumnContentsBean(str, str2, str3, num, str4, i, num2, num3, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetColumnContentsBean)) {
            return false;
        }
        GetColumnContentsBean getColumnContentsBean = (GetColumnContentsBean) obj;
        return k.a(this.userToken, getColumnContentsBean.userToken) && k.a(this.userId, getColumnContentsBean.userId) && k.a(this.portalCode, getColumnContentsBean.portalCode) && k.a(this.columnId, getColumnContentsBean.columnId) && k.a(this.specialFlag, getColumnContentsBean.specialFlag) && this.pageNum == getColumnContentsBean.pageNum && k.a(this.pageSize, getColumnContentsBean.pageSize) && k.a(this.numDisplay, getColumnContentsBean.numDisplay) && k.a(this.isAv1, getColumnContentsBean.isAv1);
    }

    public int hashCode() {
        int iHashCode = ((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31;
        Integer num = this.columnId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.specialFlag;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.pageNum) * 31;
        Integer num2 = this.pageSize;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.numDisplay;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.isAv1;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GetColumnContentsBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", columnId=" + this.columnId + ", specialFlag=" + this.specialFlag + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ", numDisplay=" + this.numDisplay + ", isAv1=" + this.isAv1 + ')';
    }

    public GetColumnContentsBean(String str, String str2, String str3, Integer num, String str4, int i, Integer num2, Integer num3, String str5) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.columnId = num;
        this.specialFlag = str4;
        this.pageNum = i;
        this.pageSize = num2;
        this.numDisplay = num3;
        this.isAv1 = str5;
    }

    public final Integer getColumnId() {
        return this.columnId;
    }

    public final Integer getNumDisplay() {
        return this.numDisplay;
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

    public final String getSpecialFlag() {
        return this.specialFlag;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final String isAv1() {
        return this.isAv1;
    }

    public final void setAv1(String str) {
        this.isAv1 = str;
    }

    public final void setColumnId(Integer num) {
        this.columnId = num;
    }

    public final void setNumDisplay(Integer num) {
        this.numDisplay = num;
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

    public final void setSpecialFlag(String str) {
        this.specialFlag = str;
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
