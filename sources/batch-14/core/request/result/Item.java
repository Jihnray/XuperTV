package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Item implements Serializable {
    private String actorDisplay;
    private String contentId;
    private String director;
    private String name;
    private String originalCountry;
    private List<PosterList> posterList;
    private String programType;
    private String releaseTime;
    private String tags;
    private String type;

    public final String component1() {
        return this.type;
    }

    public final List<PosterList> component10() {
        return this.posterList;
    }

    public final String component2() {
        return this.contentId;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.director;
    }

    public final String component5() {
        return this.actorDisplay;
    }

    public final String component6() {
        return this.originalCountry;
    }

    public final String component7() {
        return this.releaseTime;
    }

    public final String component8() {
        return this.tags;
    }

    public final String component9() {
        return this.programType;
    }

    public final Item copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<PosterList> list) {
        return new Item(str, str2, str3, str4, str5, str6, str7, str8, str9, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        return k.a(this.type, item.type) && k.a(this.contentId, item.contentId) && k.a(this.name, item.name) && k.a(this.director, item.director) && k.a(this.actorDisplay, item.actorDisplay) && k.a(this.originalCountry, item.originalCountry) && k.a(this.releaseTime, item.releaseTime) && k.a(this.tags, item.tags) && k.a(this.programType, item.programType) && k.a(this.posterList, item.posterList);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.director;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.actorDisplay;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.originalCountry;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.releaseTime;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.tags;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.programType;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<PosterList> list = this.posterList;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "Item(type=" + this.type + ", contentId=" + this.contentId + ", name=" + this.name + ", director=" + this.director + ", actorDisplay=" + this.actorDisplay + ", originalCountry=" + this.originalCountry + ", releaseTime=" + this.releaseTime + ", tags=" + this.tags + ", programType=" + this.programType + ", posterList=" + this.posterList + ')';
    }

    public final String getActorDisplay() {
        return this.actorDisplay;
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final String getDirector() {
        return this.director;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOriginalCountry() {
        return this.originalCountry;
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

    public final String getTags() {
        return this.tags;
    }

    public final String getType() {
        return this.type;
    }

    public final void setActorDisplay(String str) {
        this.actorDisplay = str;
    }

    public final void setContentId(String str) {
        this.contentId = str;
    }

    public final void setDirector(String str) {
        this.director = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOriginalCountry(String str) {
        this.originalCountry = str;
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

    public final void setTags(String str) {
        this.tags = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public Item(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<PosterList> list) {
        this.type = str;
        this.contentId = str2;
        this.name = str3;
        this.director = str4;
        this.actorDisplay = str5;
        this.originalCountry = str6;
        this.releaseTime = str7;
        this.tags = str8;
        this.programType = str9;
        this.posterList = list;
    }
}
