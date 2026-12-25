package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FilterGenreResultData implements Serializable {
    private List<FilterInfo> audio;
    private List<FilterInfo> fixYear;
    private List<String> originalCountry;
    private List<String> tags;
    private List<String> year;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterGenreResultData copy$default(FilterGenreResultData filterGenreResultData, List list, List list2, List list3, List list4, List list5, int i, Object obj) {
        if ((i & 1) != 0) {
            list = filterGenreResultData.originalCountry;
        }
        if ((i & 2) != 0) {
            list2 = filterGenreResultData.tags;
        }
        List list6 = list2;
        if ((i & 4) != 0) {
            list3 = filterGenreResultData.year;
        }
        List list7 = list3;
        if ((i & 8) != 0) {
            list4 = filterGenreResultData.audio;
        }
        List list8 = list4;
        if ((i & 16) != 0) {
            list5 = filterGenreResultData.fixYear;
        }
        return filterGenreResultData.copy(list, list6, list7, list8, list5);
    }

    public final List<String> component1() {
        return this.originalCountry;
    }

    public final List<String> component2() {
        return this.tags;
    }

    public final List<String> component3() {
        return this.year;
    }

    public final List<FilterInfo> component4() {
        return this.audio;
    }

    public final List<FilterInfo> component5() {
        return this.fixYear;
    }

    public final FilterGenreResultData copy(List<String> list, List<String> list2, List<String> list3, List<FilterInfo> list4, List<FilterInfo> list5) {
        k.f(list, "originalCountry");
        k.f(list2, "tags");
        k.f(list3, "year");
        k.f(list4, "audio");
        k.f(list5, "fixYear");
        return new FilterGenreResultData(list, list2, list3, list4, list5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterGenreResultData)) {
            return false;
        }
        FilterGenreResultData filterGenreResultData = (FilterGenreResultData) obj;
        return k.a(this.originalCountry, filterGenreResultData.originalCountry) && k.a(this.tags, filterGenreResultData.tags) && k.a(this.year, filterGenreResultData.year) && k.a(this.audio, filterGenreResultData.audio) && k.a(this.fixYear, filterGenreResultData.fixYear);
    }

    public int hashCode() {
        return (((((((this.originalCountry.hashCode() * 31) + this.tags.hashCode()) * 31) + this.year.hashCode()) * 31) + this.audio.hashCode()) * 31) + this.fixYear.hashCode();
    }

    public String toString() {
        return "FilterGenreResultData(originalCountry=" + this.originalCountry + ", tags=" + this.tags + ", year=" + this.year + ", audio=" + this.audio + ", fixYear=" + this.fixYear + ')';
    }

    public FilterGenreResultData(List<String> list, List<String> list2, List<String> list3, List<FilterInfo> list4, List<FilterInfo> list5) {
        k.f(list, "originalCountry");
        k.f(list2, "tags");
        k.f(list3, "year");
        k.f(list4, "audio");
        k.f(list5, "fixYear");
        this.originalCountry = list;
        this.tags = list2;
        this.year = list3;
        this.audio = list4;
        this.fixYear = list5;
    }

    public final List<FilterInfo> getAudio() {
        return this.audio;
    }

    public final List<FilterInfo> getFixYear() {
        return this.fixYear;
    }

    public final List<String> getOriginalCountry() {
        return this.originalCountry;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final List<String> getYear() {
        return this.year;
    }

    public final void setAudio(List<FilterInfo> list) {
        k.f(list, "<set-?>");
        this.audio = list;
    }

    public final void setFixYear(List<FilterInfo> list) {
        k.f(list, "<set-?>");
        this.fixYear = list;
    }

    public final void setOriginalCountry(List<String> list) {
        k.f(list, "<set-?>");
        this.originalCountry = list;
    }

    public final void setTags(List<String> list) {
        k.f(list, "<set-?>");
        this.tags = list;
    }

    public final void setYear(List<String> list) {
        k.f(list, "<set-?>");
        this.year = list;
    }
}
