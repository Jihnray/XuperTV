package core.request.result;

import java.util.ArrayList;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FavoriteList {
    private String actorDisplay;
    private String alias;
    private String contentId;
    private String contentType;
    private String description;
    private String director;
    private String duration;
    private int id;
    private int moreAudio;
    private int moreSubtitle;
    private String name;
    private ArrayList<PosterList> posterList;
    private String posterUrl;
    private String programType;
    private float score;
    private String shelve_time;
    private String supportVideoType;
    private String tags;
    private String type;
    private int updateCount;
    private String updateTime;
    private String viewpoint;
    private int volumnCount;

    public FavoriteList(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, int i3, String str7, String str8, float f, String str9, String str10, String str11, int i4, int i5, String str12, String str13, String str14, ArrayList<PosterList> arrayList, String str15, String str16) {
        this.id = i;
        this.contentId = str;
        this.name = str2;
        this.actorDisplay = str3;
        this.type = str4;
        this.duration = str5;
        this.programType = str6;
        this.volumnCount = i2;
        this.updateCount = i3;
        this.alias = str7;
        this.director = str8;
        this.score = f;
        this.viewpoint = str9;
        this.updateTime = str10;
        this.shelve_time = str11;
        this.moreAudio = i4;
        this.moreSubtitle = i5;
        this.contentType = str12;
        this.tags = str13;
        this.description = str14;
        this.posterList = arrayList;
        this.supportVideoType = str15;
        this.posterUrl = str16;
    }

    public final int component1() {
        return this.id;
    }

    public final String component10() {
        return this.alias;
    }

    public final String component11() {
        return this.director;
    }

    public final float component12() {
        return this.score;
    }

    public final String component13() {
        return this.viewpoint;
    }

    public final String component14() {
        return this.updateTime;
    }

    public final String component15() {
        return this.shelve_time;
    }

    public final int component16() {
        return this.moreAudio;
    }

    public final int component17() {
        return this.moreSubtitle;
    }

    public final String component18() {
        return this.contentType;
    }

    public final String component19() {
        return this.tags;
    }

    public final String component2() {
        return this.contentId;
    }

    public final String component20() {
        return this.description;
    }

    public final ArrayList<PosterList> component21() {
        return this.posterList;
    }

    public final String component22() {
        return this.supportVideoType;
    }

    public final String component23() {
        return this.posterUrl;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.actorDisplay;
    }

    public final String component5() {
        return this.type;
    }

    public final String component6() {
        return this.duration;
    }

    public final String component7() {
        return this.programType;
    }

    public final int component8() {
        return this.volumnCount;
    }

    public final int component9() {
        return this.updateCount;
    }

    public final FavoriteList copy(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, int i3, String str7, String str8, float f, String str9, String str10, String str11, int i4, int i5, String str12, String str13, String str14, ArrayList<PosterList> arrayList, String str15, String str16) {
        return new FavoriteList(i, str, str2, str3, str4, str5, str6, i2, i3, str7, str8, f, str9, str10, str11, i4, i5, str12, str13, str14, arrayList, str15, str16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FavoriteList)) {
            return false;
        }
        FavoriteList favoriteList = (FavoriteList) obj;
        return this.id == favoriteList.id && k.a(this.contentId, favoriteList.contentId) && k.a(this.name, favoriteList.name) && k.a(this.actorDisplay, favoriteList.actorDisplay) && k.a(this.type, favoriteList.type) && k.a(this.duration, favoriteList.duration) && k.a(this.programType, favoriteList.programType) && this.volumnCount == favoriteList.volumnCount && this.updateCount == favoriteList.updateCount && k.a(this.alias, favoriteList.alias) && k.a(this.director, favoriteList.director) && Float.compare(this.score, favoriteList.score) == 0 && k.a(this.viewpoint, favoriteList.viewpoint) && k.a(this.updateTime, favoriteList.updateTime) && k.a(this.shelve_time, favoriteList.shelve_time) && this.moreAudio == favoriteList.moreAudio && this.moreSubtitle == favoriteList.moreSubtitle && k.a(this.contentType, favoriteList.contentType) && k.a(this.tags, favoriteList.tags) && k.a(this.description, favoriteList.description) && k.a(this.posterList, favoriteList.posterList) && k.a(this.supportVideoType, favoriteList.supportVideoType) && k.a(this.posterUrl, favoriteList.posterUrl);
    }

    public int hashCode() {
        int i = this.id * 31;
        String str = this.contentId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.actorDisplay;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.duration;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.programType;
        int iHashCode6 = (((((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.volumnCount) * 31) + this.updateCount) * 31;
        String str7 = this.alias;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.director;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + Float.floatToIntBits(this.score)) * 31;
        String str9 = this.viewpoint;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.updateTime;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.shelve_time;
        int iHashCode11 = (((((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.moreAudio) * 31) + this.moreSubtitle) * 31;
        String str12 = this.contentType;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.tags;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.description;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        ArrayList<PosterList> arrayList = this.posterList;
        int iHashCode15 = (iHashCode14 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str15 = this.supportVideoType;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.posterUrl;
        return iHashCode16 + (str16 != null ? str16.hashCode() : 0);
    }

    public String toString() {
        return "FavoriteList(id=" + this.id + ", contentId=" + this.contentId + ", name=" + this.name + ", actorDisplay=" + this.actorDisplay + ", type=" + this.type + ", duration=" + this.duration + ", programType=" + this.programType + ", volumnCount=" + this.volumnCount + ", updateCount=" + this.updateCount + ", alias=" + this.alias + ", director=" + this.director + ", score=" + this.score + ", viewpoint=" + this.viewpoint + ", updateTime=" + this.updateTime + ", shelve_time=" + this.shelve_time + ", moreAudio=" + this.moreAudio + ", moreSubtitle=" + this.moreSubtitle + ", contentType=" + this.contentType + ", tags=" + this.tags + ", description=" + this.description + ", posterList=" + this.posterList + ", supportVideoType=" + this.supportVideoType + ", posterUrl=" + this.posterUrl + ')';
    }

    public final String getActorDisplay() {
        return this.actorDisplay;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDirector() {
        return this.director;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final int getId() {
        return this.id;
    }

    public final int getMoreAudio() {
        return this.moreAudio;
    }

    public final int getMoreSubtitle() {
        return this.moreSubtitle;
    }

    public final String getName() {
        return this.name;
    }

    public final ArrayList<PosterList> getPosterList() {
        return this.posterList;
    }

    public final String getPosterUrl() {
        return this.posterUrl;
    }

    public final String getProgramType() {
        return this.programType;
    }

    public final float getScore() {
        return this.score;
    }

    public final String getShelve_time() {
        return this.shelve_time;
    }

    public final String getSupportVideoType() {
        return this.supportVideoType;
    }

    public final String getTags() {
        return this.tags;
    }

    public final String getType() {
        return this.type;
    }

    public final int getUpdateCount() {
        return this.updateCount;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    public final String getViewpoint() {
        return this.viewpoint;
    }

    public final int getVolumnCount() {
        return this.volumnCount;
    }

    public final void setActorDisplay(String str) {
        this.actorDisplay = str;
    }

    public final void setAlias(String str) {
        this.alias = str;
    }

    public final void setContentId(String str) {
        this.contentId = str;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDirector(String str) {
        this.director = str;
    }

    public final void setDuration(String str) {
        this.duration = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setMoreAudio(int i) {
        this.moreAudio = i;
    }

    public final void setMoreSubtitle(int i) {
        this.moreSubtitle = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPosterList(ArrayList<PosterList> arrayList) {
        this.posterList = arrayList;
    }

    public final void setPosterUrl(String str) {
        this.posterUrl = str;
    }

    public final void setProgramType(String str) {
        this.programType = str;
    }

    public final void setScore(float f) {
        this.score = f;
    }

    public final void setShelve_time(String str) {
        this.shelve_time = str;
    }

    public final void setSupportVideoType(String str) {
        this.supportVideoType = str;
    }

    public final void setTags(String str) {
        this.tags = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUpdateCount(int i) {
        this.updateCount = i;
    }

    public final void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public final void setViewpoint(String str) {
        this.viewpoint = str;
    }

    public final void setVolumnCount(int i) {
        this.volumnCount = i;
    }

    public /* synthetic */ FavoriteList(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, int i3, String str7, String str8, float f, String str9, String str10, String str11, int i4, int i5, String str12, String str13, String str14, ArrayList arrayList, String str15, String str16, int i6, g gVar) {
        this(i, str, str2, (i6 & 8) != 0 ? null : str3, (i6 & 16) != 0 ? null : str4, (i6 & 32) != 0 ? null : str5, (i6 & 64) != 0 ? null : str6, (i6 & 128) != 0 ? 0 : i2, (i6 & 256) != 0 ? 0 : i3, (i6 & 512) != 0 ? null : str7, (i6 & 1024) != 0 ? null : str8, (i6 & 2048) != 0 ? 0.0f : f, (i6 & 4096) != 0 ? null : str9, (i6 & 8192) != 0 ? null : str10, (i6 & 16384) != 0 ? null : str11, (32768 & i6) != 0 ? 0 : i4, (65536 & i6) != 0 ? 0 : i5, (131072 & i6) != 0 ? null : str12, (262144 & i6) != 0 ? null : str13, (524288 & i6) != 0 ? null : str14, (1048576 & i6) != 0 ? null : arrayList, (2097152 & i6) != 0 ? null : str15, (i6 & 4194304) != 0 ? null : str16);
    }
}
