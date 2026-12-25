package core.request.result;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchScoreBoardData {
    private ArrayList<MatchScoreGroup> groupList;
    private String matchAliasName;
    private String matchId;
    private String matchName;
    private MatchPromotion promotionList;
    private String seasonNum;
    private ArrayList<MatchScoreTeam> teamList;
    private String type;

    public final String component1() {
        return this.matchId;
    }

    public final String component2() {
        return this.type;
    }

    public final String component3() {
        return this.matchName;
    }

    public final String component4() {
        return this.matchAliasName;
    }

    public final String component5() {
        return this.seasonNum;
    }

    public final ArrayList<MatchScoreTeam> component6() {
        return this.teamList;
    }

    public final ArrayList<MatchScoreGroup> component7() {
        return this.groupList;
    }

    public final MatchPromotion component8() {
        return this.promotionList;
    }

    public final MatchScoreBoardData copy(String str, String str2, String str3, String str4, String str5, ArrayList<MatchScoreTeam> arrayList, ArrayList<MatchScoreGroup> arrayList2, MatchPromotion matchPromotion) {
        k.f(str, "matchId");
        k.f(str3, "matchName");
        k.f(str4, "matchAliasName");
        k.f(str5, "seasonNum");
        return new MatchScoreBoardData(str, str2, str3, str4, str5, arrayList, arrayList2, matchPromotion);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchScoreBoardData)) {
            return false;
        }
        MatchScoreBoardData matchScoreBoardData = (MatchScoreBoardData) obj;
        return k.a(this.matchId, matchScoreBoardData.matchId) && k.a(this.type, matchScoreBoardData.type) && k.a(this.matchName, matchScoreBoardData.matchName) && k.a(this.matchAliasName, matchScoreBoardData.matchAliasName) && k.a(this.seasonNum, matchScoreBoardData.seasonNum) && k.a(this.teamList, matchScoreBoardData.teamList) && k.a(this.groupList, matchScoreBoardData.groupList) && k.a(this.promotionList, matchScoreBoardData.promotionList);
    }

    public int hashCode() {
        int iHashCode = this.matchId.hashCode() * 31;
        String str = this.type;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.matchName.hashCode()) * 31) + this.matchAliasName.hashCode()) * 31) + this.seasonNum.hashCode()) * 31;
        ArrayList<MatchScoreTeam> arrayList = this.teamList;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<MatchScoreGroup> arrayList2 = this.groupList;
        int iHashCode4 = (iHashCode3 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        MatchPromotion matchPromotion = this.promotionList;
        return iHashCode4 + (matchPromotion != null ? matchPromotion.hashCode() : 0);
    }

    public String toString() {
        return "MatchScoreBoardData(matchId=" + this.matchId + ", type=" + this.type + ", matchName=" + this.matchName + ", matchAliasName=" + this.matchAliasName + ", seasonNum=" + this.seasonNum + ", teamList=" + this.teamList + ", groupList=" + this.groupList + ", promotionList=" + this.promotionList + ')';
    }

    public MatchScoreBoardData(String str, String str2, String str3, String str4, String str5, ArrayList<MatchScoreTeam> arrayList, ArrayList<MatchScoreGroup> arrayList2, MatchPromotion matchPromotion) {
        k.f(str, "matchId");
        k.f(str3, "matchName");
        k.f(str4, "matchAliasName");
        k.f(str5, "seasonNum");
        this.matchId = str;
        this.type = str2;
        this.matchName = str3;
        this.matchAliasName = str4;
        this.seasonNum = str5;
        this.teamList = arrayList;
        this.groupList = arrayList2;
        this.promotionList = matchPromotion;
    }

    public final ArrayList<MatchScoreGroup> getGroupList() {
        return this.groupList;
    }

    public final String getMatchAliasName() {
        return this.matchAliasName;
    }

    public final String getMatchId() {
        return this.matchId;
    }

    public final String getMatchName() {
        return this.matchName;
    }

    public final MatchPromotion getPromotionList() {
        return this.promotionList;
    }

    public final String getSeasonNum() {
        return this.seasonNum;
    }

    public final ArrayList<MatchScoreTeam> getTeamList() {
        return this.teamList;
    }

    public final String getType() {
        return this.type;
    }

    public final void setGroupList(ArrayList<MatchScoreGroup> arrayList) {
        this.groupList = arrayList;
    }

    public final void setMatchAliasName(String str) {
        k.f(str, "<set-?>");
        this.matchAliasName = str;
    }

    public final void setMatchId(String str) {
        k.f(str, "<set-?>");
        this.matchId = str;
    }

    public final void setMatchName(String str) {
        k.f(str, "<set-?>");
        this.matchName = str;
    }

    public final void setPromotionList(MatchPromotion matchPromotion) {
        this.promotionList = matchPromotion;
    }

    public final void setSeasonNum(String str) {
        k.f(str, "<set-?>");
        this.seasonNum = str;
    }

    public final void setTeamList(ArrayList<MatchScoreTeam> arrayList) {
        this.teamList = arrayList;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
