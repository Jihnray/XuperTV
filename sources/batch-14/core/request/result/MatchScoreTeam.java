package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MatchScoreTeam {
    private String concedeCount;
    private String drawCount;
    private String gameCount;
    private String goalCount;
    private String goalDifference;
    private String isLight;
    private String logo;
    private String lossCount;
    private String point;
    private String teamName;
    private String winCount;

    public final String component1() {
        return this.teamName;
    }

    public final String component10() {
        return this.point;
    }

    public final String component11() {
        return this.isLight;
    }

    public final String component2() {
        return this.logo;
    }

    public final String component3() {
        return this.gameCount;
    }

    public final String component4() {
        return this.winCount;
    }

    public final String component5() {
        return this.drawCount;
    }

    public final String component6() {
        return this.lossCount;
    }

    public final String component7() {
        return this.goalCount;
    }

    public final String component8() {
        return this.concedeCount;
    }

    public final String component9() {
        return this.goalDifference;
    }

    public final MatchScoreTeam copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        k.f(str, "teamName");
        k.f(str2, "logo");
        k.f(str3, "gameCount");
        k.f(str4, "winCount");
        k.f(str5, "drawCount");
        k.f(str6, "lossCount");
        k.f(str7, "goalCount");
        k.f(str8, "concedeCount");
        k.f(str9, "goalDifference");
        k.f(str10, "point");
        k.f(str11, "isLight");
        return new MatchScoreTeam(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchScoreTeam)) {
            return false;
        }
        MatchScoreTeam matchScoreTeam = (MatchScoreTeam) obj;
        return k.a(this.teamName, matchScoreTeam.teamName) && k.a(this.logo, matchScoreTeam.logo) && k.a(this.gameCount, matchScoreTeam.gameCount) && k.a(this.winCount, matchScoreTeam.winCount) && k.a(this.drawCount, matchScoreTeam.drawCount) && k.a(this.lossCount, matchScoreTeam.lossCount) && k.a(this.goalCount, matchScoreTeam.goalCount) && k.a(this.concedeCount, matchScoreTeam.concedeCount) && k.a(this.goalDifference, matchScoreTeam.goalDifference) && k.a(this.point, matchScoreTeam.point) && k.a(this.isLight, matchScoreTeam.isLight);
    }

    public int hashCode() {
        return (((((((((((((((((((this.teamName.hashCode() * 31) + this.logo.hashCode()) * 31) + this.gameCount.hashCode()) * 31) + this.winCount.hashCode()) * 31) + this.drawCount.hashCode()) * 31) + this.lossCount.hashCode()) * 31) + this.goalCount.hashCode()) * 31) + this.concedeCount.hashCode()) * 31) + this.goalDifference.hashCode()) * 31) + this.point.hashCode()) * 31) + this.isLight.hashCode();
    }

    public String toString() {
        return "MatchScoreTeam(teamName=" + this.teamName + ", logo=" + this.logo + ", gameCount=" + this.gameCount + ", winCount=" + this.winCount + ", drawCount=" + this.drawCount + ", lossCount=" + this.lossCount + ", goalCount=" + this.goalCount + ", concedeCount=" + this.concedeCount + ", goalDifference=" + this.goalDifference + ", point=" + this.point + ", isLight=" + this.isLight + ')';
    }

    public MatchScoreTeam(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        k.f(str, "teamName");
        k.f(str2, "logo");
        k.f(str3, "gameCount");
        k.f(str4, "winCount");
        k.f(str5, "drawCount");
        k.f(str6, "lossCount");
        k.f(str7, "goalCount");
        k.f(str8, "concedeCount");
        k.f(str9, "goalDifference");
        k.f(str10, "point");
        k.f(str11, "isLight");
        this.teamName = str;
        this.logo = str2;
        this.gameCount = str3;
        this.winCount = str4;
        this.drawCount = str5;
        this.lossCount = str6;
        this.goalCount = str7;
        this.concedeCount = str8;
        this.goalDifference = str9;
        this.point = str10;
        this.isLight = str11;
    }

    public final String getConcedeCount() {
        return this.concedeCount;
    }

    public final String getDrawCount() {
        return this.drawCount;
    }

    public final String getGameCount() {
        return this.gameCount;
    }

    public final String getGoalCount() {
        return this.goalCount;
    }

    public final String getGoalDifference() {
        return this.goalDifference;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getLossCount() {
        return this.lossCount;
    }

    public final String getPoint() {
        return this.point;
    }

    public final String getTeamName() {
        return this.teamName;
    }

    public final String getWinCount() {
        return this.winCount;
    }

    public final String isLight() {
        return this.isLight;
    }

    public final void setConcedeCount(String str) {
        k.f(str, "<set-?>");
        this.concedeCount = str;
    }

    public final void setDrawCount(String str) {
        k.f(str, "<set-?>");
        this.drawCount = str;
    }

    public final void setGameCount(String str) {
        k.f(str, "<set-?>");
        this.gameCount = str;
    }

    public final void setGoalCount(String str) {
        k.f(str, "<set-?>");
        this.goalCount = str;
    }

    public final void setGoalDifference(String str) {
        k.f(str, "<set-?>");
        this.goalDifference = str;
    }

    public final void setLight(String str) {
        k.f(str, "<set-?>");
        this.isLight = str;
    }

    public final void setLogo(String str) {
        k.f(str, "<set-?>");
        this.logo = str;
    }

    public final void setLossCount(String str) {
        k.f(str, "<set-?>");
        this.lossCount = str;
    }

    public final void setPoint(String str) {
        k.f(str, "<set-?>");
        this.point = str;
    }

    public final void setTeamName(String str) {
        k.f(str, "<set-?>");
        this.teamName = str;
    }

    public final void setWinCount(String str) {
        k.f(str, "<set-?>");
        this.winCount = str;
    }
}
