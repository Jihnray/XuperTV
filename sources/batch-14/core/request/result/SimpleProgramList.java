package core.request.result;

import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SimpleProgramList {
    private String contentId;
    private String duration;
    private float fraction;
    private String hasPositive;
    private String hasTidbits;
    private String hasTrailer;
    private boolean isDownloaded;
    private boolean isDownloading;
    private boolean isSelected;
    private String name;
    private List<PosterList> posterList;
    private String quality;
    private int seriesNumber;
    private String viewPoint;

    public SimpleProgramList(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, float f, boolean z, boolean z2, boolean z3, List<PosterList> list) {
        this.contentId = str;
        this.name = str2;
        this.duration = str3;
        this.hasPositive = str4;
        this.hasTidbits = str5;
        this.hasTrailer = str6;
        this.seriesNumber = i;
        this.quality = str7;
        this.viewPoint = str8;
        this.fraction = f;
        this.isDownloading = z;
        this.isDownloaded = z2;
        this.isSelected = z3;
        this.posterList = list;
    }

    public final String component1() {
        return this.contentId;
    }

    public final float component10() {
        return this.fraction;
    }

    public final boolean component11() {
        return this.isDownloading;
    }

    public final boolean component12() {
        return this.isDownloaded;
    }

    public final boolean component13() {
        return this.isSelected;
    }

    public final List<PosterList> component14() {
        return this.posterList;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.duration;
    }

    public final String component4() {
        return this.hasPositive;
    }

    public final String component5() {
        return this.hasTidbits;
    }

    public final String component6() {
        return this.hasTrailer;
    }

    public final int component7() {
        return this.seriesNumber;
    }

    public final String component8() {
        return this.quality;
    }

    public final String component9() {
        return this.viewPoint;
    }

    public final SimpleProgramList copy(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, float f, boolean z, boolean z2, boolean z3, List<PosterList> list) {
        return new SimpleProgramList(str, str2, str3, str4, str5, str6, i, str7, str8, f, z, z2, z3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimpleProgramList)) {
            return false;
        }
        SimpleProgramList simpleProgramList = (SimpleProgramList) obj;
        return k.a(this.contentId, simpleProgramList.contentId) && k.a(this.name, simpleProgramList.name) && k.a(this.duration, simpleProgramList.duration) && k.a(this.hasPositive, simpleProgramList.hasPositive) && k.a(this.hasTidbits, simpleProgramList.hasTidbits) && k.a(this.hasTrailer, simpleProgramList.hasTrailer) && this.seriesNumber == simpleProgramList.seriesNumber && k.a(this.quality, simpleProgramList.quality) && k.a(this.viewPoint, simpleProgramList.viewPoint) && Float.compare(this.fraction, simpleProgramList.fraction) == 0 && this.isDownloading == simpleProgramList.isDownloading && this.isDownloaded == simpleProgramList.isDownloaded && this.isSelected == simpleProgramList.isSelected && k.a(this.posterList, simpleProgramList.posterList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v25, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        String str = this.contentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.duration;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.hasPositive;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.hasTidbits;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hasTrailer;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.seriesNumber) * 31;
        String str7 = this.quality;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.viewPoint;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + Float.floatToIntBits(this.fraction)) * 31;
        boolean z = this.isDownloading;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode8 + r2) * 31;
        boolean z2 = this.isDownloaded;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int i2 = (i + r3) * 31;
        boolean z3 = this.isSelected;
        int i3 = (i2 + (z3 ? 1 : z3)) * 31;
        List<PosterList> list = this.posterList;
        return i3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SimpleProgramList(contentId=" + this.contentId + ", name=" + this.name + ", duration=" + this.duration + ", hasPositive=" + this.hasPositive + ", hasTidbits=" + this.hasTidbits + ", hasTrailer=" + this.hasTrailer + ", seriesNumber=" + this.seriesNumber + ", quality=" + this.quality + ", viewPoint=" + this.viewPoint + ", fraction=" + this.fraction + ", isDownloading=" + this.isDownloading + ", isDownloaded=" + this.isDownloaded + ", isSelected=" + this.isSelected + ", posterList=" + this.posterList + ')';
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final float getFraction() {
        return this.fraction;
    }

    public final String getHasPositive() {
        return this.hasPositive;
    }

    public final String getHasTidbits() {
        return this.hasTidbits;
    }

    public final String getHasTrailer() {
        return this.hasTrailer;
    }

    public final String getName() {
        return this.name;
    }

    public final List<PosterList> getPosterList() {
        return this.posterList;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final int getSeriesNumber() {
        return this.seriesNumber;
    }

    public final String getViewPoint() {
        return this.viewPoint;
    }

    public final boolean isDownloaded() {
        return this.isDownloaded;
    }

    public final boolean isDownloading() {
        return this.isDownloading;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setContentId(String str) {
        this.contentId = str;
    }

    public final void setDownloaded(boolean z) {
        this.isDownloaded = z;
    }

    public final void setDownloading(boolean z) {
        this.isDownloading = z;
    }

    public final void setDuration(String str) {
        this.duration = str;
    }

    public final void setFraction(float f) {
        this.fraction = f;
    }

    public final void setHasPositive(String str) {
        this.hasPositive = str;
    }

    public final void setHasTidbits(String str) {
        this.hasTidbits = str;
    }

    public final void setHasTrailer(String str) {
        this.hasTrailer = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPosterList(List<PosterList> list) {
        this.posterList = list;
    }

    public final void setQuality(String str) {
        this.quality = str;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setSeriesNumber(int i) {
        this.seriesNumber = i;
    }

    public final void setViewPoint(String str) {
        this.viewPoint = str;
    }

    public /* synthetic */ SimpleProgramList(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, float f, boolean z, boolean z2, boolean z3, List list, int i2, g gVar) {
        this(str, str2, str3, str4, str5, str6, i, str7, str8, f, (i2 & 1024) != 0 ? false : z, (i2 & 2048) != 0 ? false : z2, (i2 & 4096) != 0 ? false : z3, list);
    }
}
