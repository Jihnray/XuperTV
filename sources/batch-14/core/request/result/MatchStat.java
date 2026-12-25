package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchStat {
    private TeamStat team_a;
    private TeamStat team_b;

    public static /* synthetic */ MatchStat copy$default(MatchStat matchStat, TeamStat teamStat, TeamStat teamStat2, int i, Object obj) {
        if ((i & 1) != 0) {
            teamStat = matchStat.team_a;
        }
        if ((i & 2) != 0) {
            teamStat2 = matchStat.team_b;
        }
        return matchStat.copy(teamStat, teamStat2);
    }

    public final TeamStat component1() {
        return this.team_a;
    }

    public final TeamStat component2() {
        return this.team_b;
    }

    public final MatchStat copy(TeamStat teamStat, TeamStat teamStat2) {
        k.f(teamStat, "team_a");
        k.f(teamStat2, "team_b");
        return new MatchStat(teamStat, teamStat2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchStat)) {
            return false;
        }
        MatchStat matchStat = (MatchStat) obj;
        return k.a(this.team_a, matchStat.team_a) && k.a(this.team_b, matchStat.team_b);
    }

    public int hashCode() {
        return (this.team_a.hashCode() * 31) + this.team_b.hashCode();
    }

    public String toString() {
        return "MatchStat(team_a=" + this.team_a + ", team_b=" + this.team_b + ')';
    }

    public MatchStat(TeamStat teamStat, TeamStat teamStat2) {
        k.f(teamStat, "team_a");
        k.f(teamStat2, "team_b");
        this.team_a = teamStat;
        this.team_b = teamStat2;
    }

    public final TeamStat getTeam_a() {
        return this.team_a;
    }

    public final TeamStat getTeam_b() {
        return this.team_b;
    }

    public final void setTeam_a(TeamStat teamStat) {
        k.f(teamStat, "<set-?>");
        this.team_a = teamStat;
    }

    public final void setTeam_b(TeamStat teamStat) {
        k.f(teamStat, "<set-?>");
        this.team_b = teamStat;
    }
}
