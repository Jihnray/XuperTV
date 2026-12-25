package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LineupData {
    private LineupTeam team_a;
    private LineupTeam team_b;

    public static /* synthetic */ LineupData copy$default(LineupData lineupData, LineupTeam lineupTeam, LineupTeam lineupTeam2, int i, Object obj) {
        if ((i & 1) != 0) {
            lineupTeam = lineupData.team_a;
        }
        if ((i & 2) != 0) {
            lineupTeam2 = lineupData.team_b;
        }
        return lineupData.copy(lineupTeam, lineupTeam2);
    }

    public final LineupTeam component1() {
        return this.team_a;
    }

    public final LineupTeam component2() {
        return this.team_b;
    }

    public final LineupData copy(LineupTeam lineupTeam, LineupTeam lineupTeam2) {
        return new LineupData(lineupTeam, lineupTeam2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LineupData)) {
            return false;
        }
        LineupData lineupData = (LineupData) obj;
        return k.a(this.team_a, lineupData.team_a) && k.a(this.team_b, lineupData.team_b);
    }

    public int hashCode() {
        LineupTeam lineupTeam = this.team_a;
        int iHashCode = (lineupTeam == null ? 0 : lineupTeam.hashCode()) * 31;
        LineupTeam lineupTeam2 = this.team_b;
        return iHashCode + (lineupTeam2 != null ? lineupTeam2.hashCode() : 0);
    }

    public String toString() {
        return "LineupData(team_a=" + this.team_a + ", team_b=" + this.team_b + ')';
    }

    public final LineupTeam getTeam_a() {
        return this.team_a;
    }

    public final LineupTeam getTeam_b() {
        return this.team_b;
    }

    public final void setTeam_a(LineupTeam lineupTeam) {
        this.team_a = lineupTeam;
    }

    public final void setTeam_b(LineupTeam lineupTeam) {
        this.team_b = lineupTeam;
    }

    public LineupData(LineupTeam lineupTeam, LineupTeam lineupTeam2) {
        this.team_a = lineupTeam;
        this.team_b = lineupTeam2;
    }
}
