package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Team implements Serializable {
    private String teamAlias;
    private List<TeamEvent> teamEvent;
    private String teamId;
    private String teamLogo;
    private String teamName;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Team copy$default(Team team, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = team.teamId;
        }
        if ((i & 2) != 0) {
            str2 = team.teamName;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = team.teamAlias;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = team.teamLogo;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            list = team.teamEvent;
        }
        return team.copy(str, str5, str6, str7, list);
    }

    public final String component1() {
        return this.teamId;
    }

    public final String component2() {
        return this.teamName;
    }

    public final String component3() {
        return this.teamAlias;
    }

    public final String component4() {
        return this.teamLogo;
    }

    public final List<TeamEvent> component5() {
        return this.teamEvent;
    }

    public final Team copy(String str, String str2, String str3, String str4, List<TeamEvent> list) {
        k.f(str, "teamId");
        k.f(str2, "teamName");
        k.f(str3, "teamAlias");
        return new Team(str, str2, str3, str4, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Team)) {
            return false;
        }
        Team team = (Team) obj;
        return k.a(this.teamId, team.teamId) && k.a(this.teamName, team.teamName) && k.a(this.teamAlias, team.teamAlias) && k.a(this.teamLogo, team.teamLogo) && k.a(this.teamEvent, team.teamEvent);
    }

    public int hashCode() {
        int iHashCode = ((((this.teamId.hashCode() * 31) + this.teamName.hashCode()) * 31) + this.teamAlias.hashCode()) * 31;
        String str = this.teamLogo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<TeamEvent> list = this.teamEvent;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "Team(teamId=" + this.teamId + ", teamName=" + this.teamName + ", teamAlias=" + this.teamAlias + ", teamLogo=" + this.teamLogo + ", teamEvent=" + this.teamEvent + ')';
    }

    public Team(String str, String str2, String str3, String str4, List<TeamEvent> list) {
        k.f(str, "teamId");
        k.f(str2, "teamName");
        k.f(str3, "teamAlias");
        this.teamId = str;
        this.teamName = str2;
        this.teamAlias = str3;
        this.teamLogo = str4;
        this.teamEvent = list;
    }

    public final String getTeamAlias() {
        return this.teamAlias;
    }

    public final List<TeamEvent> getTeamEvent() {
        return this.teamEvent;
    }

    public final String getTeamId() {
        return this.teamId;
    }

    public final String getTeamLogo() {
        return this.teamLogo;
    }

    public final String getTeamName() {
        return this.teamName;
    }

    public final void setTeamAlias(String str) {
        k.f(str, "<set-?>");
        this.teamAlias = str;
    }

    public final void setTeamEvent(List<TeamEvent> list) {
        this.teamEvent = list;
    }

    public final void setTeamId(String str) {
        k.f(str, "<set-?>");
        this.teamId = str;
    }

    public final void setTeamLogo(String str) {
        this.teamLogo = str;
    }

    public final void setTeamName(String str) {
        k.f(str, "<set-?>");
        this.teamName = str;
    }
}
