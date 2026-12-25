package core.request.result;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchEventTeam {
    private ArrayList<TeamEvent> teamEvent;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MatchEventTeam copy$default(MatchEventTeam matchEventTeam, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = matchEventTeam.teamEvent;
        }
        return matchEventTeam.copy(arrayList);
    }

    public final ArrayList<TeamEvent> component1() {
        return this.teamEvent;
    }

    public final MatchEventTeam copy(ArrayList<TeamEvent> arrayList) {
        k.f(arrayList, "teamEvent");
        return new MatchEventTeam(arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MatchEventTeam) && k.a(this.teamEvent, ((MatchEventTeam) obj).teamEvent);
    }

    public int hashCode() {
        return this.teamEvent.hashCode();
    }

    public String toString() {
        return "MatchEventTeam(teamEvent=" + this.teamEvent + ')';
    }

    public MatchEventTeam(ArrayList<TeamEvent> arrayList) {
        k.f(arrayList, "teamEvent");
        this.teamEvent = arrayList;
    }

    public final ArrayList<TeamEvent> getTeamEvent() {
        return this.teamEvent;
    }

    public final void setTeamEvent(ArrayList<TeamEvent> arrayList) {
        k.f(arrayList, "<set-?>");
        this.teamEvent = arrayList;
    }
}
