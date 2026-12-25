package l7;

import com.live.R;
import core.request.result.HistoryStat;
import core.request.result.Match;
import core.request.result.MatchStat;
import core.request.result.MatchStatData;
import core.request.result.Team;
import core.request.result.TeamStat;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a4 implements j7.s, va.a1 {
    private g9.d<j7.s> a;
    private j7.t b;
    private final cb.o1 c;

    public void h2() {
    }

    public a4(g9.d<j7.s> frag, j7.t view) {
        kotlin.jvm.internal.k.f(frag, "frag");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = frag;
        this.b = view;
        this.c = new cb.o1(this);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void V4(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        this.b.b();
        this.b.l0();
    }

    public void q0() {
        String gameId;
        String teamName;
        Team team_b;
        String teamName2;
        Team team_a;
        Match matchF = this.b.f();
        String str = "";
        if (matchF == null || (gameId = matchF.getGameId()) == null) {
            gameId = "";
        }
        if (matchF == null || (team_a = matchF.getTeam_a()) == null || (teamName = team_a.getTeamName()) == null) {
            teamName = "";
        }
        if (matchF != null && (team_b = matchF.getTeam_b()) != null && (teamName2 = team_b.getTeamName()) != null) {
            str = teamName2;
        }
        if (wa.b.c(gameId) || wa.b.c(teamName) || wa.b.c(str)) {
            this.b.l0();
        } else {
            this.b.a();
            this.c.b(gameId, teamName, str);
        }
    }

    public void t5(MatchStatData matchStatData) {
        this.b.b();
        if (matchStatData == null || (matchStatData.getStatistics() == null && wa.b.d(matchStatData.getHistoryList()))) {
            this.b.l0();
            return;
        }
        MatchStat statistics = matchStatData.getStatistics();
        if (statistics != null) {
            this.b.v3();
            z3(statistics);
            I0(statistics);
        }
        ArrayList<HistoryStat> historyList = matchStatData.getHistoryList();
        if (historyList == null || wa.b.d(historyList)) {
            return;
        }
        this.b.A3(historyList);
    }

    private final void I0(MatchStat matchStat) {
        TeamStat team_a = matchStat.getTeam_a();
        TeamStat team_b = matchStat.getTeam_b();
        ArrayList<r7.b> arrayList = new ArrayList<>();
        int iH = wa.b.h(team_a.getPossession());
        int iH2 = wa.b.h(team_b.getPossession());
        if (iH == 0 && iH2 == 0) {
            iH = 50;
            iH2 = 50;
        }
        String strG7 = this.a.g7(R.string.match_stat_possession);
        kotlin.jvm.internal.k.e(strG7, "frag.getString(R.string.match_stat_possession)");
        arrayList.add(new r7.b(iH, iH2, strG7, true));
        int iH3 = wa.b.h(team_a.getTargetCount());
        int iH4 = wa.b.h(team_b.getTargetCount());
        String strG8 = this.a.g7(R.string.match_stat_inside_the_box);
        kotlin.jvm.internal.k.e(strG8, "frag.getString(R.string.match_stat_inside_the_box)");
        arrayList.add(new r7.b(iH3, iH4, strG8, false));
        int iH5 = wa.b.h(team_a.getShotCount());
        int iH6 = wa.b.h(team_b.getShotCount());
        String strG9 = this.a.g7(R.string.match_stat_outside_the_box);
        kotlin.jvm.internal.k.e(strG9, "frag.getString(R.string.…tch_stat_outside_the_box)");
        arrayList.add(new r7.b(iH5, iH6, strG9, false));
        this.b.Z3(arrayList);
    }

    private final void z3(MatchStat matchStat) {
        TeamStat team_a = matchStat.getTeam_a();
        TeamStat team_b = matchStat.getTeam_b();
        ArrayList<r7.a> arrayList = new ArrayList<>();
        String fouls = team_a.getFouls();
        String fouls2 = team_b.getFouls();
        String strG7 = this.a.g7(R.string.match_stat_faults);
        kotlin.jvm.internal.k.e(strG7, "frag.getString(R.string.match_stat_faults)");
        arrayList.add(new r7.a(fouls, fouls2, strG7));
        String yellowCards = team_a.getYellowCards();
        String yellowCards2 = team_b.getYellowCards();
        String strG8 = this.a.g7(R.string.match_stat_yellow_cards);
        kotlin.jvm.internal.k.e(strG8, "frag.getString(R.string.match_stat_yellow_cards)");
        arrayList.add(new r7.a(yellowCards, yellowCards2, strG8));
        String redCards = team_a.getRedCards();
        String redCards2 = team_b.getRedCards();
        String strG9 = this.a.g7(R.string.match_stat_red_cards);
        kotlin.jvm.internal.k.e(strG9, "frag.getString(R.string.match_stat_red_cards)");
        arrayList.add(new r7.a(redCards, redCards2, strG9));
        String offsides = team_a.getOffsides();
        String offsides2 = team_b.getOffsides();
        String strG10 = this.a.g7(R.string.match_stat_offside);
        kotlin.jvm.internal.k.e(strG10, "frag.getString(R.string.match_stat_offside)");
        arrayList.add(new r7.a(offsides, offsides2, strG10));
        String cornerKicks = team_a.getCornerKicks();
        String cornerKicks2 = team_b.getCornerKicks();
        String strG11 = this.a.g7(R.string.match_stat_corner_kick);
        kotlin.jvm.internal.k.e(strG11, "frag.getString(R.string.match_stat_corner_kick)");
        arrayList.add(new r7.a(cornerKicks, cornerKicks2, strG11));
        String saveS = team_a.getSaveS();
        String saveS2 = team_b.getSaveS();
        String strG12 = this.a.g7(R.string.match_stat_save);
        kotlin.jvm.internal.k.e(strG12, "frag.getString(R.string.match_stat_save)");
        arrayList.add(new r7.a(saveS, saveS2, strG12));
        this.b.q5(arrayList);
    }
}
