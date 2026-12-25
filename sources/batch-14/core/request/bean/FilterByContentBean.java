package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FilterByContentBean implements Serializable {
    private String audio;
    private Integer columnId;
    private String language;
    private String originalCountry;
    private int pageNum;
    private int pageSize;
    private String portalCode;
    private String score;
    private String tags;
    private String userId;
    private String userToken;
    private String year;

    public final String component1() {
        return this.userToken;
    }

    public final String component10() {
        return this.language;
    }

    public final int component11() {
        return this.pageSize;
    }

    public final int component12() {
        return this.pageNum;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.portalCode;
    }

    public final String component4() {
        return this.originalCountry;
    }

    public final String component5() {
        return this.tags;
    }

    public final String component6() {
        return this.year;
    }

    public final String component7() {
        return this.audio;
    }

    public final String component8() {
        return this.score;
    }

    public final Integer component9() {
        return this.columnId;
    }

    public final FilterByContentBean copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, int i, int i2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        return new FilterByContentBean(str, str2, str3, str4, str5, str6, str7, str8, num, str9, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterByContentBean)) {
            return false;
        }
        FilterByContentBean filterByContentBean = (FilterByContentBean) obj;
        return k.a(this.userToken, filterByContentBean.userToken) && k.a(this.userId, filterByContentBean.userId) && k.a(this.portalCode, filterByContentBean.portalCode) && k.a(this.originalCountry, filterByContentBean.originalCountry) && k.a(this.tags, filterByContentBean.tags) && k.a(this.year, filterByContentBean.year) && k.a(this.audio, filterByContentBean.audio) && k.a(this.score, filterByContentBean.score) && k.a(this.columnId, filterByContentBean.columnId) && k.a(this.language, filterByContentBean.language) && this.pageSize == filterByContentBean.pageSize && this.pageNum == filterByContentBean.pageNum;
    }

    public int hashCode() {
        int iHashCode = ((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31;
        String str = this.originalCountry;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tags;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.year;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.audio;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.score;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.columnId;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.language;
        return ((((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.pageSize) * 31) + this.pageNum;
    }

    public String toString() {
        return "FilterByContentBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", originalCountry=" + this.originalCountry + ", tags=" + this.tags + ", year=" + this.year + ", audio=" + this.audio + ", score=" + this.score + ", columnId=" + this.columnId + ", language=" + this.language + ", pageSize=" + this.pageSize + ", pageNum=" + this.pageNum + ')';
    }

    public FilterByContentBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, int i, int i2) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.originalCountry = str4;
        this.tags = str5;
        this.year = str6;
        this.audio = str7;
        this.score = str8;
        this.columnId = num;
        this.language = str9;
        this.pageSize = i;
        this.pageNum = i2;
    }

    public final String getAudio() {
        return this.audio;
    }

    public final Integer getColumnId() {
        return this.columnId;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getOriginalCountry() {
        return this.originalCountry;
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

    public final String getScore() {
        return this.score;
    }

    public final String getTags() {
        return this.tags;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final String getYear() {
        return this.year;
    }

    public final void setAudio(String str) {
        this.audio = str;
    }

    public final void setColumnId(Integer num) {
        this.columnId = num;
    }

    public final void setLanguage(String str) {
        this.language = str;
    }

    public final void setOriginalCountry(String str) {
        this.originalCountry = str;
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

    public final void setScore(String str) {
        this.score = str;
    }

    public final void setTags(String str) {
        this.tags = str;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }

    public final void setYear(String str) {
        this.year = str;
    }
}
