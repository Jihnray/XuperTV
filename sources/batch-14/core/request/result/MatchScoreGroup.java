package core.request.result;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchScoreGroup {
    private String groupName;
    private ArrayList<MatchScoreTeam> teamList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MatchScoreGroup copy$default(MatchScoreGroup matchScoreGroup, String str, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = matchScoreGroup.groupName;
        }
        if ((i & 2) != 0) {
            arrayList = matchScoreGroup.teamList;
        }
        return matchScoreGroup.copy(str, arrayList);
    }

    public final String component1() {
        return this.groupName;
    }

    public final ArrayList<MatchScoreTeam> component2() {
        return this.teamList;
    }

    public final MatchScoreGroup copy(String str, ArrayList<MatchScoreTeam> arrayList) {
        k.f(str, "groupName");
        k.f(arrayList, "teamList");
        return new MatchScoreGroup(str, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchScoreGroup)) {
            return false;
        }
        MatchScoreGroup matchScoreGroup = (MatchScoreGroup) obj;
        return k.a(this.groupName, matchScoreGroup.groupName) && k.a(this.teamList, matchScoreGroup.teamList);
    }

    public int hashCode() {
        return (this.groupName.hashCode() * 31) + this.teamList.hashCode();
    }

    public String toString() {
        return "MatchScoreGroup(groupName=" + this.groupName + ", teamList=" + this.teamList + ')';
    }

    public MatchScoreGroup(String str, ArrayList<MatchScoreTeam> arrayList) {
        k.f(str, "groupName");
        k.f(arrayList, "teamList");
        this.groupName = str;
        this.teamList = arrayList;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final ArrayList<MatchScoreTeam> getTeamList() {
        return this.teamList;
    }

    public final void setGroupName(String str) {
        k.f(str, "<set-?>");
        this.groupName = str;
    }

    public final void setTeamList(ArrayList<MatchScoreTeam> arrayList) {
        k.f(arrayList, "<set-?>");
        this.teamList = arrayList;
    }
}
