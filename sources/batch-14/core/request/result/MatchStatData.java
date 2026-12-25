package core.request.result;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchStatData {
    private ArrayList<HistoryStat> historyList;
    private MatchStat statistics;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MatchStatData copy$default(MatchStatData matchStatData, MatchStat matchStat, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            matchStat = matchStatData.statistics;
        }
        if ((i & 2) != 0) {
            arrayList = matchStatData.historyList;
        }
        return matchStatData.copy(matchStat, arrayList);
    }

    public final MatchStat component1() {
        return this.statistics;
    }

    public final ArrayList<HistoryStat> component2() {
        return this.historyList;
    }

    public final MatchStatData copy(MatchStat matchStat, ArrayList<HistoryStat> arrayList) {
        return new MatchStatData(matchStat, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchStatData)) {
            return false;
        }
        MatchStatData matchStatData = (MatchStatData) obj;
        return k.a(this.statistics, matchStatData.statistics) && k.a(this.historyList, matchStatData.historyList);
    }

    public int hashCode() {
        MatchStat matchStat = this.statistics;
        int iHashCode = (matchStat == null ? 0 : matchStat.hashCode()) * 31;
        ArrayList<HistoryStat> arrayList = this.historyList;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "MatchStatData(statistics=" + this.statistics + ", historyList=" + this.historyList + ')';
    }

    public final ArrayList<HistoryStat> getHistoryList() {
        return this.historyList;
    }

    public final MatchStat getStatistics() {
        return this.statistics;
    }

    public final void setHistoryList(ArrayList<HistoryStat> arrayList) {
        this.historyList = arrayList;
    }

    public final void setStatistics(MatchStat matchStat) {
        this.statistics = matchStat;
    }

    public MatchStatData(MatchStat matchStat, ArrayList<HistoryStat> arrayList) {
        this.statistics = matchStat;
        this.historyList = arrayList;
    }
}
