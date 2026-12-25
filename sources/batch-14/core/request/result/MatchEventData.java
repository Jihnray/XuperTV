package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchEventData {
    private MatchEventTeam team_a;
    private MatchEventTeam team_b;

    public static /* synthetic */ MatchEventData copy$default(MatchEventData matchEventData, MatchEventTeam matchEventTeam, MatchEventTeam matchEventTeam2, int i, Object obj) {
        if ((i & 1) != 0) {
            matchEventTeam = matchEventData.team_a;
        }
        if ((i & 2) != 0) {
            matchEventTeam2 = matchEventData.team_b;
        }
        return matchEventData.copy(matchEventTeam, matchEventTeam2);
    }

    public final MatchEventTeam component1() {
        return this.team_a;
    }

    public final MatchEventTeam component2() {
        return this.team_b;
    }

    public final MatchEventData copy(MatchEventTeam matchEventTeam, MatchEventTeam matchEventTeam2) {
        k.f(matchEventTeam, "team_a");
        k.f(matchEventTeam2, "team_b");
        return new MatchEventData(matchEventTeam, matchEventTeam2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchEventData)) {
            return false;
        }
        MatchEventData matchEventData = (MatchEventData) obj;
        return k.a(this.team_a, matchEventData.team_a) && k.a(this.team_b, matchEventData.team_b);
    }

    public int hashCode() {
        return (this.team_a.hashCode() * 31) + this.team_b.hashCode();
    }

    public String toString() {
        return "MatchEventData(team_a=" + this.team_a + ", team_b=" + this.team_b + ')';
    }

    public MatchEventData(MatchEventTeam matchEventTeam, MatchEventTeam matchEventTeam2) {
        k.f(matchEventTeam, "team_a");
        k.f(matchEventTeam2, "team_b");
        this.team_a = matchEventTeam;
        this.team_b = matchEventTeam2;
    }

    public final MatchEventTeam getTeam_a() {
        return this.team_a;
    }

    public final MatchEventTeam getTeam_b() {
        return this.team_b;
    }

    public final void setTeam_a(MatchEventTeam matchEventTeam) {
        k.f(matchEventTeam, "<set-?>");
        this.team_a = matchEventTeam;
    }

    public final void setTeam_b(MatchEventTeam matchEventTeam) {
        k.f(matchEventTeam, "<set-?>");
        this.team_b = matchEventTeam;
    }
}
