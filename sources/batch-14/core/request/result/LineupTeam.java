package core.request.result;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LineupTeam {
    private LineupPlayer goalkeeper;
    private ArrayList<ArrayList<LineupPlayer>> playerList;
    private String squad;
    private int teamId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LineupTeam copy$default(LineupTeam lineupTeam, int i, String str, LineupPlayer lineupPlayer, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lineupTeam.teamId;
        }
        if ((i2 & 2) != 0) {
            str = lineupTeam.squad;
        }
        if ((i2 & 4) != 0) {
            lineupPlayer = lineupTeam.goalkeeper;
        }
        if ((i2 & 8) != 0) {
            arrayList = lineupTeam.playerList;
        }
        return lineupTeam.copy(i, str, lineupPlayer, arrayList);
    }

    public final int component1() {
        return this.teamId;
    }

    public final String component2() {
        return this.squad;
    }

    public final LineupPlayer component3() {
        return this.goalkeeper;
    }

    public final ArrayList<ArrayList<LineupPlayer>> component4() {
        return this.playerList;
    }

    public final LineupTeam copy(int i, String str, LineupPlayer lineupPlayer, ArrayList<ArrayList<LineupPlayer>> arrayList) {
        k.f(str, "squad");
        k.f(lineupPlayer, "goalkeeper");
        k.f(arrayList, "playerList");
        return new LineupTeam(i, str, lineupPlayer, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LineupTeam)) {
            return false;
        }
        LineupTeam lineupTeam = (LineupTeam) obj;
        return this.teamId == lineupTeam.teamId && k.a(this.squad, lineupTeam.squad) && k.a(this.goalkeeper, lineupTeam.goalkeeper) && k.a(this.playerList, lineupTeam.playerList);
    }

    public int hashCode() {
        return (((((this.teamId * 31) + this.squad.hashCode()) * 31) + this.goalkeeper.hashCode()) * 31) + this.playerList.hashCode();
    }

    public String toString() {
        return "LineupTeam(teamId=" + this.teamId + ", squad=" + this.squad + ", goalkeeper=" + this.goalkeeper + ", playerList=" + this.playerList + ')';
    }

    public LineupTeam(int i, String str, LineupPlayer lineupPlayer, ArrayList<ArrayList<LineupPlayer>> arrayList) {
        k.f(str, "squad");
        k.f(lineupPlayer, "goalkeeper");
        k.f(arrayList, "playerList");
        this.teamId = i;
        this.squad = str;
        this.goalkeeper = lineupPlayer;
        this.playerList = arrayList;
    }

    public final LineupPlayer getGoalkeeper() {
        return this.goalkeeper;
    }

    public final ArrayList<ArrayList<LineupPlayer>> getPlayerList() {
        return this.playerList;
    }

    public final String getSquad() {
        return this.squad;
    }

    public final int getTeamId() {
        return this.teamId;
    }

    public final void setGoalkeeper(LineupPlayer lineupPlayer) {
        k.f(lineupPlayer, "<set-?>");
        this.goalkeeper = lineupPlayer;
    }

    public final void setPlayerList(ArrayList<ArrayList<LineupPlayer>> arrayList) {
        k.f(arrayList, "<set-?>");
        this.playerList = arrayList;
    }

    public final void setSquad(String str) {
        k.f(str, "<set-?>");
        this.squad = str;
    }

    public final void setTeamId(int i) {
        this.teamId = i;
    }
}
