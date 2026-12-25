package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FootballMatchData {
    private List<Match> teamList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FootballMatchData copy$default(FootballMatchData footballMatchData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = footballMatchData.teamList;
        }
        return footballMatchData.copy(list);
    }

    public final List<Match> component1() {
        return this.teamList;
    }

    public final FootballMatchData copy(List<Match> list) {
        return new FootballMatchData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FootballMatchData) && k.a(this.teamList, ((FootballMatchData) obj).teamList);
    }

    public int hashCode() {
        List<Match> list = this.teamList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "FootballMatchData(teamList=" + this.teamList + ')';
    }

    public final List<Match> getTeamList() {
        return this.teamList;
    }

    public final void setTeamList(List<Match> list) {
        this.teamList = list;
    }

    public FootballMatchData(List<Match> list) {
        this.teamList = list;
    }
}
