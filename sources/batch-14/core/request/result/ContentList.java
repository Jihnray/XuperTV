package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ContentList implements Serializable {
    private String alias;
    private String columnAlias;
    private List<PosterList> columnPosterList;
    private String contentId;
    private String description;
    private String name;
    private List<PosterList> posterList;
    private String programType;
    private String releaseTime;
    private String remark;
    private String restricted;
    private String specialFlag;
    private String tags;
    private String type;
    private String updateCount;
    private String url;
    private String viewPoint;

    public ContentList(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<PosterList> list, List<PosterList> list2, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        k.f(str, "contentId");
        k.f(str4, "type");
        this.contentId = str;
        this.name = str2;
        this.viewPoint = str3;
        this.type = str4;
        this.url = str5;
        this.description = str6;
        this.remark = str7;
        this.posterList = list;
        this.columnPosterList = list2;
        this.programType = str8;
        this.updateCount = str9;
        this.specialFlag = str10;
        this.restricted = str11;
        this.columnAlias = str12;
        this.tags = str13;
        this.releaseTime = str14;
        this.alias = str15;
    }

    public final String component1() {
        return this.contentId;
    }

    public final String component10() {
        return this.programType;
    }

    public final String component11() {
        return this.updateCount;
    }

    public final String component12() {
        return this.specialFlag;
    }

    public final String component13() {
        return this.restricted;
    }

    public final String component14() {
        return this.columnAlias;
    }

    public final String component15() {
        return this.tags;
    }

    public final String component16() {
        return this.releaseTime;
    }

    public final String component17() {
        return this.alias;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.viewPoint;
    }

    public final String component4() {
        return this.type;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.description;
    }

    public final String component7() {
        return this.remark;
    }

    public final List<PosterList> component8() {
        return this.posterList;
    }

    public final List<PosterList> component9() {
        return this.columnPosterList;
    }

    public final ContentList copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<PosterList> list, List<PosterList> list2, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        k.f(str, "contentId");
        k.f(str4, "type");
        return new ContentList(str, str2, str3, str4, str5, str6, str7, list, list2, str8, str9, str10, str11, str12, str13, str14, str15);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentList)) {
            return false;
        }
        ContentList contentList = (ContentList) obj;
        return k.a(this.contentId, contentList.contentId) && k.a(this.name, contentList.name) && k.a(this.viewPoint, contentList.viewPoint) && k.a(this.type, contentList.type) && k.a(this.url, contentList.url) && k.a(this.description, contentList.description) && k.a(this.remark, contentList.remark) && k.a(this.posterList, contentList.posterList) && k.a(this.columnPosterList, contentList.columnPosterList) && k.a(this.programType, contentList.programType) && k.a(this.updateCount, contentList.updateCount) && k.a(this.specialFlag, contentList.specialFlag) && k.a(this.restricted, contentList.restricted) && k.a(this.columnAlias, contentList.columnAlias) && k.a(this.tags, contentList.tags) && k.a(this.releaseTime, contentList.releaseTime) && k.a(this.alias, contentList.alias);
    }

    public int hashCode() {
        int iHashCode = this.contentId.hashCode() * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.viewPoint;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type.hashCode()) * 31;
        String str3 = this.url;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.remark;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<PosterList> list = this.posterList;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<PosterList> list2 = this.columnPosterList;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str6 = this.programType;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.updateCount;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.specialFlag;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.restricted;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.columnAlias;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.tags;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.releaseTime;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.alias;
        return iHashCode15 + (str13 != null ? str13.hashCode() : 0);
    }

    public String toString() {
        return "ContentList(contentId=" + this.contentId + ", name=" + this.name + ", viewPoint=" + this.viewPoint + ", type=" + this.type + ", url=" + this.url + ", description=" + this.description + ", remark=" + this.remark + ", posterList=" + this.posterList + ", columnPosterList=" + this.columnPosterList + ", programType=" + this.programType + ", updateCount=" + this.updateCount + ", specialFlag=" + this.specialFlag + ", restricted=" + this.restricted + ", columnAlias=" + this.columnAlias + ", tags=" + this.tags + ", releaseTime=" + this.releaseTime + ", alias=" + this.alias + ')';
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getColumnAlias() {
        return this.columnAlias;
    }

    public final List<PosterList> getColumnPosterList() {
        return this.columnPosterList;
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final List<PosterList> getPosterList() {
        return this.posterList;
    }

    public final String getProgramType() {
        return this.programType;
    }

    public final String getReleaseTime() {
        return this.releaseTime;
    }

    public final String getRemark() {
        return this.remark;
    }

    public final String getRestricted() {
        return this.restricted;
    }

    public final String getSpecialFlag() {
        return this.specialFlag;
    }

    public final String getTags() {
        return this.tags;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUpdateCount() {
        return this.updateCount;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getViewPoint() {
        return this.viewPoint;
    }

    public final void setAlias(String str) {
        this.alias = str;
    }

    public final void setColumnAlias(String str) {
        this.columnAlias = str;
    }

    public final void setColumnPosterList(List<PosterList> list) {
        this.columnPosterList = list;
    }

    public final void setContentId(String str) {
        k.f(str, "<set-?>");
        this.contentId = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPosterList(List<PosterList> list) {
        this.posterList = list;
    }

    public final void setProgramType(String str) {
        this.programType = str;
    }

    public final void setReleaseTime(String str) {
        this.releaseTime = str;
    }

    public final void setRemark(String str) {
        this.remark = str;
    }

    public final void setRestricted(String str) {
        this.restricted = str;
    }

    public final void setSpecialFlag(String str) {
        this.specialFlag = str;
    }

    public final void setTags(String str) {
        this.tags = str;
    }

    public final void setType(String str) {
        k.f(str, "<set-?>");
        this.type = str;
    }

    public final void setUpdateCount(String str) {
        this.updateCount = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setViewPoint(String str) {
        this.viewPoint = str;
    }

    public /* synthetic */ ContentList(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, int i, g gVar) {
        this(str, str2, str3, str4, str5, str6, str7, list, (i & 256) != 0 ? null : list2, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : str11, (i & 8192) != 0 ? null : str12, (i & 16384) != 0 ? null : str13, (32768 & i) != 0 ? null : str14, (i & 65536) != 0 ? null : str15);
    }
}
