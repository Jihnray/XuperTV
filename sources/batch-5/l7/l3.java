package l7;

import core.request.result.LineupData;
import core.request.result.LineupPlayer;
import core.request.result.LineupTeam;
import core.request.result.Match;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l3 implements j7.m, va.v0 {
    private g9.d<j7.m> a;
    private j7.n b;
    private final cb.f1 c;

    public void h2() {
    }

    public l3(g9.d<j7.m> frag, j7.n view) {
        kotlin.jvm.internal.k.f(frag, "frag");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = frag;
        this.b = view;
        this.c = new cb.f1(this);
    }

    public void H1(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        this.b.b();
        this.b.R();
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void S0(LineupData lineupData) {
        kotlin.jvm.internal.k.f(lineupData, "lineupData");
        this.b.b();
        if (lineupData.getTeam_a() == null || lineupData.getTeam_b() == null) {
            this.b.R();
            return;
        }
        j7.n nVar = this.b;
        LineupTeam team_a = lineupData.getTeam_a();
        kotlin.jvm.internal.k.c(team_a);
        LineupPlayer goalkeeper = team_a.getGoalkeeper();
        LineupTeam team_a2 = lineupData.getTeam_a();
        kotlin.jvm.internal.k.c(team_a2);
        ArrayList playerList = team_a2.getPlayerList();
        LineupTeam team_b = lineupData.getTeam_b();
        kotlin.jvm.internal.k.c(team_b);
        LineupPlayer goalkeeper2 = team_b.getGoalkeeper();
        LineupTeam team_b2 = lineupData.getTeam_b();
        kotlin.jvm.internal.k.c(team_b2);
        nVar.s5(goalkeeper, playerList, goalkeeper2, team_b2.getPlayerList());
    }

    public void q0() {
        Match matchF = this.b.f();
        String gameId = matchF != null ? matchF.getGameId() : null;
        if (wa.b.c(gameId)) {
            this.b.R();
            return;
        }
        this.b.a();
        cb.f1 f1Var = this.c;
        kotlin.jvm.internal.k.c(gameId);
        f1Var.b(gameId);
    }
}
