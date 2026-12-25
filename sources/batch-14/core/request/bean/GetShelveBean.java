package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetShelveBean implements Serializable {
    private int columnId;
    private String columnType;
    private Integer encryptVersion;
    private Integer numDisplay;
    private int pageNum;
    private int pageSize;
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
        return this.columnType;
    }

    public final int component6() {
        return this.pageSize;
    }

    public final int component7() {
        return this.pageNum;
    }

    public final Integer component8() {
        return this.numDisplay;
    }

    public final Integer component9() {
        return this.encryptVersion;
    }

    public final GetShelveBean copy(String str, String str2, String str3, int i, String str4, int i2, int i3, Integer num, Integer num2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "columnType");
        return new GetShelveBean(str, str2, str3, i, str4, i2, i3, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetShelveBean)) {
            return false;
        }
        GetShelveBean getShelveBean = (GetShelveBean) obj;
        return k.a(this.userToken, getShelveBean.userToken) && k.a(this.userId, getShelveBean.userId) && k.a(this.portalCode, getShelveBean.portalCode) && this.columnId == getShelveBean.columnId && k.a(this.columnType, getShelveBean.columnType) && this.pageSize == getShelveBean.pageSize && this.pageNum == getShelveBean.pageNum && k.a(this.numDisplay, getShelveBean.numDisplay) && k.a(this.encryptVersion, getShelveBean.encryptVersion);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.columnId) * 31) + this.columnType.hashCode()) * 31) + this.pageSize) * 31) + this.pageNum) * 31;
        Integer num = this.numDisplay;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.encryptVersion;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "GetShelveBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", columnId=" + this.columnId + ", columnType=" + this.columnType + ", pageSize=" + this.pageSize + ", pageNum=" + this.pageNum + ", numDisplay=" + this.numDisplay + ", encryptVersion=" + this.encryptVersion + ')';
    }

    public GetShelveBean(String str, String str2, String str3, int i, String str4, int i2, int i3, Integer num, Integer num2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "columnType");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.columnId = i;
        this.columnType = str4;
        this.pageSize = i2;
        this.pageNum = i3;
        this.numDisplay = num;
        this.encryptVersion = num2;
    }

    public final int getColumnId() {
        return this.columnId;
    }

    public final String getColumnType() {
        return this.columnType;
    }

    public final Integer getEncryptVersion() {
        return this.encryptVersion;
    }

    public final Integer getNumDisplay() {
        return this.numDisplay;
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

    public final void setColumnId(int i) {
        this.columnId = i;
    }

    public final void setColumnType(String str) {
        k.f(str, "<set-?>");
        this.columnType = str;
    }

    public final void setEncryptVersion(Integer num) {
        this.encryptVersion = num;
    }

    public final void setNumDisplay(Integer num) {
        this.numDisplay = num;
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
}
