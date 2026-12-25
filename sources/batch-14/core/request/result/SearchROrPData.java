package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SearchROrPData {
    private PersonSearchResult personResult;
    private ProgramSearchResult programResult;
    private ResourceSearchResult resourceResult;
    private SeriesSearchResult seriesResult;

    public static /* synthetic */ SearchROrPData copy$default(SearchROrPData searchROrPData, ProgramSearchResult programSearchResult, SeriesSearchResult seriesSearchResult, PersonSearchResult personSearchResult, ResourceSearchResult resourceSearchResult, int i, Object obj) {
        if ((i & 1) != 0) {
            programSearchResult = searchROrPData.programResult;
        }
        if ((i & 2) != 0) {
            seriesSearchResult = searchROrPData.seriesResult;
        }
        if ((i & 4) != 0) {
            personSearchResult = searchROrPData.personResult;
        }
        if ((i & 8) != 0) {
            resourceSearchResult = searchROrPData.resourceResult;
        }
        return searchROrPData.copy(programSearchResult, seriesSearchResult, personSearchResult, resourceSearchResult);
    }

    public final ProgramSearchResult component1() {
        return this.programResult;
    }

    public final SeriesSearchResult component2() {
        return this.seriesResult;
    }

    public final PersonSearchResult component3() {
        return this.personResult;
    }

    public final ResourceSearchResult component4() {
        return this.resourceResult;
    }

    public final SearchROrPData copy(ProgramSearchResult programSearchResult, SeriesSearchResult seriesSearchResult, PersonSearchResult personSearchResult, ResourceSearchResult resourceSearchResult) {
        return new SearchROrPData(programSearchResult, seriesSearchResult, personSearchResult, resourceSearchResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchROrPData)) {
            return false;
        }
        SearchROrPData searchROrPData = (SearchROrPData) obj;
        return k.a(this.programResult, searchROrPData.programResult) && k.a(this.seriesResult, searchROrPData.seriesResult) && k.a(this.personResult, searchROrPData.personResult) && k.a(this.resourceResult, searchROrPData.resourceResult);
    }

    public int hashCode() {
        ProgramSearchResult programSearchResult = this.programResult;
        int iHashCode = (programSearchResult == null ? 0 : programSearchResult.hashCode()) * 31;
        SeriesSearchResult seriesSearchResult = this.seriesResult;
        int iHashCode2 = (iHashCode + (seriesSearchResult == null ? 0 : seriesSearchResult.hashCode())) * 31;
        PersonSearchResult personSearchResult = this.personResult;
        int iHashCode3 = (iHashCode2 + (personSearchResult == null ? 0 : personSearchResult.hashCode())) * 31;
        ResourceSearchResult resourceSearchResult = this.resourceResult;
        return iHashCode3 + (resourceSearchResult != null ? resourceSearchResult.hashCode() : 0);
    }

    public String toString() {
        return "SearchROrPData(programResult=" + this.programResult + ", seriesResult=" + this.seriesResult + ", personResult=" + this.personResult + ", resourceResult=" + this.resourceResult + ')';
    }

    public final PersonSearchResult getPersonResult() {
        return this.personResult;
    }

    public final ProgramSearchResult getProgramResult() {
        return this.programResult;
    }

    public final ResourceSearchResult getResourceResult() {
        return this.resourceResult;
    }

    public final SeriesSearchResult getSeriesResult() {
        return this.seriesResult;
    }

    public final void setPersonResult(PersonSearchResult personSearchResult) {
        this.personResult = personSearchResult;
    }

    public final void setProgramResult(ProgramSearchResult programSearchResult) {
        this.programResult = programSearchResult;
    }

    public final void setResourceResult(ResourceSearchResult resourceSearchResult) {
        this.resourceResult = resourceSearchResult;
    }

    public final void setSeriesResult(SeriesSearchResult seriesSearchResult) {
        this.seriesResult = seriesSearchResult;
    }

    public SearchROrPData(ProgramSearchResult programSearchResult, SeriesSearchResult seriesSearchResult, PersonSearchResult personSearchResult, ResourceSearchResult resourceSearchResult) {
        this.programResult = programSearchResult;
        this.seriesResult = seriesSearchResult;
        this.personResult = personSearchResult;
        this.resourceResult = resourceSearchResult;
    }
}
