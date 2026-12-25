package core.request.result;

import android.text.TextUtils;
import com.titans.entity.CdnType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kd.b;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Match implements Serializable {
    private String channelCode;
    private ArrayList<MatchChannel> channelInfoList;
    private String channelName;
    private String gameId;
    private String gameStatus;
    private String gameTime;
    private boolean isInFifteenMinutes;
    private boolean isInTenMinutes;
    private boolean isSubscribed;
    private String matchAlias;
    private String matchId;
    private String matchLogo;
    private String matchName;
    private String playBackType;
    private String playBackUrl;
    private String score;
    private Team team_a;
    private Team team_b;

    public Match(String str, Team team, Team team2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, ArrayList<MatchChannel> arrayList) {
        k.f(str, "gameId");
        k.f(team, "team_a");
        k.f(team2, "team_b");
        k.f(str2, "matchId");
        k.f(str3, "matchName");
        k.f(str4, "matchAlias");
        k.f(str6, "channelName");
        k.f(str7, "channelCode");
        k.f(str10, "gameTime");
        k.f(str11, "score");
        k.f(str12, "gameStatus");
        k.f(arrayList, "channelInfoList");
        this.gameId = str;
        this.team_a = team;
        this.team_b = team2;
        this.matchId = str2;
        this.matchName = str3;
        this.matchAlias = str4;
        this.matchLogo = str5;
        this.channelName = str6;
        this.channelCode = str7;
        this.playBackType = str8;
        this.playBackUrl = str9;
        this.gameTime = str10;
        this.score = str11;
        this.gameStatus = str12;
        this.channelInfoList = arrayList;
    }

    public final String component1() {
        return this.gameId;
    }

    public final String component10() {
        return this.playBackType;
    }

    public final String component11() {
        return this.playBackUrl;
    }

    public final String component12() {
        return this.gameTime;
    }

    public final String component13() {
        return this.score;
    }

    public final String component14() {
        return this.gameStatus;
    }

    public final ArrayList<MatchChannel> component15() {
        return this.channelInfoList;
    }

    public final Team component2() {
        return this.team_a;
    }

    public final Team component3() {
        return this.team_b;
    }

    public final String component4() {
        return this.matchId;
    }

    public final String component5() {
        return this.matchName;
    }

    public final String component6() {
        return this.matchAlias;
    }

    public final String component7() {
        return this.matchLogo;
    }

    public final String component8() {
        return this.channelName;
    }

    public final String component9() {
        return this.channelCode;
    }

    public final Match copy(String str, Team team, Team team2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, ArrayList<MatchChannel> arrayList) {
        k.f(str, "gameId");
        k.f(team, "team_a");
        k.f(team2, "team_b");
        k.f(str2, "matchId");
        k.f(str3, "matchName");
        k.f(str4, "matchAlias");
        k.f(str6, "channelName");
        k.f(str7, "channelCode");
        k.f(str10, "gameTime");
        k.f(str11, "score");
        k.f(str12, "gameStatus");
        k.f(arrayList, "channelInfoList");
        return new Match(str, team, team2, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Match)) {
            return false;
        }
        Match match = (Match) obj;
        return k.a(this.gameId, match.gameId) && k.a(this.team_a, match.team_a) && k.a(this.team_b, match.team_b) && k.a(this.matchId, match.matchId) && k.a(this.matchName, match.matchName) && k.a(this.matchAlias, match.matchAlias) && k.a(this.matchLogo, match.matchLogo) && k.a(this.channelName, match.channelName) && k.a(this.channelCode, match.channelCode) && k.a(this.playBackType, match.playBackType) && k.a(this.playBackUrl, match.playBackUrl) && k.a(this.gameTime, match.gameTime) && k.a(this.score, match.score) && k.a(this.gameStatus, match.gameStatus) && k.a(this.channelInfoList, match.channelInfoList);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.gameId.hashCode() * 31) + this.team_a.hashCode()) * 31) + this.team_b.hashCode()) * 31) + this.matchId.hashCode()) * 31) + this.matchName.hashCode()) * 31) + this.matchAlias.hashCode()) * 31;
        String str = this.matchLogo;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.channelName.hashCode()) * 31) + this.channelCode.hashCode()) * 31;
        String str2 = this.playBackType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.playBackUrl;
        return ((((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.gameTime.hashCode()) * 31) + this.score.hashCode()) * 31) + this.gameStatus.hashCode()) * 31) + this.channelInfoList.hashCode();
    }

    public String toString() {
        return "Match(gameId=" + this.gameId + ", team_a=" + this.team_a + ", team_b=" + this.team_b + ", matchId=" + this.matchId + ", matchName=" + this.matchName + ", matchAlias=" + this.matchAlias + ", matchLogo=" + this.matchLogo + ", channelName=" + this.channelName + ", channelCode=" + this.channelCode + ", playBackType=" + this.playBackType + ", playBackUrl=" + this.playBackUrl + ", gameTime=" + this.gameTime + ", score=" + this.score + ", gameStatus=" + this.gameStatus + ", channelInfoList=" + this.channelInfoList + ')';
    }

    public final boolean calcInFifteenMinutes() {
        return b.c("yyyy-MM-dd HH:mm").compareTo(this.gameTime) < 0 && b.e("yyyy-MM-dd HH:mm", 900000L).compareTo(this.gameTime) >= 0;
    }

    public final boolean calcInTenMinutes() {
        return b.c("yyyy-MM-dd HH:mm").compareTo(this.gameTime) < 0 && b.e("yyyy-MM-dd HH:mm", 600000L).compareTo(this.gameTime) >= 0;
    }

    public final boolean calcOutFifteenMinutes() {
        return b.c("yyyy-MM-dd HH:mm").compareTo(this.gameTime) < 0 && b.e("yyyy-MM-dd HH:mm", 900000L).compareTo(this.gameTime) < 0;
    }

    public final boolean compareToGameTime() {
        return b.c("yyyy-MM-dd HH:mm").compareTo(this.gameTime) < 0;
    }

    public final boolean findTeamEvent() {
        if (this.team_a.getTeamEvent() != null) {
            List<TeamEvent> teamEvent = this.team_a.getTeamEvent();
            k.c(teamEvent);
            if (!teamEvent.isEmpty()) {
                return true;
            }
        }
        if (this.team_b.getTeamEvent() != null) {
            List<TeamEvent> teamEvent2 = this.team_b.getTeamEvent();
            k.c(teamEvent2);
            if (!teamEvent2.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final ArrayList<MatchChannel> getChannelInfoList() {
        return this.channelInfoList;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final MatchChannel getFirstChannel() {
        ArrayList<MatchChannel> arrayList = this.channelInfoList;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return this.channelInfoList.get(0);
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getGameStatus() {
        return this.gameStatus;
    }

    public final String getGameTime() {
        return this.gameTime;
    }

    public final String getMatchAlias() {
        return this.matchAlias;
    }

    public final String getMatchId() {
        return this.matchId;
    }

    public final String getMatchLogo() {
        return this.matchLogo;
    }

    public final String getMatchName() {
        return this.matchName;
    }

    public final String getPlayBackType() {
        return this.playBackType;
    }

    public final String getPlayBackUrl() {
        return this.playBackUrl;
    }

    public final String getScore() {
        return this.score;
    }

    public final Team getTeam_a() {
        return this.team_a;
    }

    public final Team getTeam_b() {
        return this.team_b;
    }

    public final boolean isGameEnd() {
        return k.a(this.gameStatus, CdnType.DIGITAL_TYPE_QINIU);
    }

    public final boolean isGameOnGoing() {
        return (k.a(this.gameStatus, CdnType.DIGITAL_TYPE_WANGSU) || (k.a(this.gameStatus, CdnType.DIGITAL_TYPE_ICDN) && b.c("yyyy-MM-dd HH:mm").compareTo(this.gameTime) >= 0)) && !isGameOut();
    }

    public final boolean isGameReadied() {
        return k.a(this.gameStatus, CdnType.DIGITAL_TYPE_ICDN) && calcInFifteenMinutes();
    }

    public final boolean isInFifteenMinutes() {
        return this.isInFifteenMinutes;
    }

    public final boolean isInTenMinutes() {
        return this.isInTenMinutes;
    }

    public final boolean isNotStarted() {
        return k.a(this.gameStatus, CdnType.DIGITAL_TYPE_ICDN) && compareToGameTime();
    }

    public final boolean isStartGame() {
        return k.a(this.gameStatus, CdnType.DIGITAL_TYPE_ICDN) || k.a(this.gameStatus, CdnType.DIGITAL_TYPE_WANGSU);
    }

    public final boolean isSubscribe() {
        return k.a(this.gameStatus, CdnType.DIGITAL_TYPE_ICDN) && calcOutFifteenMinutes() && findFirstChannel();
    }

    public final boolean isSubscribeWithoutChannel() {
        return k.a(this.gameStatus, CdnType.DIGITAL_TYPE_ICDN) && calcOutFifteenMinutes();
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public final void setChannelCode(String str) {
        k.f(str, "<set-?>");
        this.channelCode = str;
    }

    public final void setChannelInfoList(ArrayList<MatchChannel> arrayList) {
        k.f(arrayList, "<set-?>");
        this.channelInfoList = arrayList;
    }

    public final void setChannelName(String str) {
        k.f(str, "<set-?>");
        this.channelName = str;
    }

    public final void setGameId(String str) {
        k.f(str, "<set-?>");
        this.gameId = str;
    }

    public final void setGameStatus(String str) {
        k.f(str, "<set-?>");
        this.gameStatus = str;
    }

    public final void setGameTime(String str) {
        k.f(str, "<set-?>");
        this.gameTime = str;
    }

    public final void setInFifteenMinutes(boolean z) {
        this.isInFifteenMinutes = z;
    }

    public final void setInTenMinutes(boolean z) {
        this.isInTenMinutes = z;
    }

    public final void setMatchAlias(String str) {
        k.f(str, "<set-?>");
        this.matchAlias = str;
    }

    public final void setMatchId(String str) {
        k.f(str, "<set-?>");
        this.matchId = str;
    }

    public final void setMatchLogo(String str) {
        this.matchLogo = str;
    }

    public final void setMatchName(String str) {
        k.f(str, "<set-?>");
        this.matchName = str;
    }

    public final void setPlayBackType(String str) {
        this.playBackType = str;
    }

    public final void setPlayBackUrl(String str) {
        this.playBackUrl = str;
    }

    public final void setScore(String str) {
        k.f(str, "<set-?>");
        this.score = str;
    }

    public final void setSubscribed(boolean z) {
        this.isSubscribed = z;
    }

    public final void setTeam_a(Team team) {
        k.f(team, "<set-?>");
        this.team_a = team;
    }

    public final void setTeam_b(Team team) {
        k.f(team, "<set-?>");
        this.team_b = team;
    }

    public final boolean findFirstChannel() {
        MatchChannel firstChannel = getFirstChannel();
        if (firstChannel == null || TextUtils.isEmpty(firstChannel.getChannelCode()) || TextUtils.isEmpty(firstChannel.getChannelName())) {
            return false;
        }
        return true;
    }

    public final boolean isGameOut() {
        String strE = b.e("yyyy-MM-dd HH:mm", -10800000L);
        String str = this.gameTime;
        k.e(strE, "inThreeHours");
        if (str.compareTo(strE) < 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Match(Team team) {
        this("", team, team, "", "", "", "", "", "", "", "", "", "", "", new ArrayList());
        k.f(team, "team");
    }
}
