package l7;

import core.request.result.Match;
import core.request.result.MatchEventData;
import core.request.result.MatchEventTeam;
import core.request.result.TeamEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k3 implements j7.k, va.b1 {
    private g9.d<j7.k> a;
    private j7.l b;
    private final cb.m1 c;

    public void h2() {
    }

    public k3(g9.d<j7.k> frag, j7.l view) {
        kotlin.jvm.internal.k.f(frag, "frag");
        kotlin.jvm.internal.k.f(view, "view");
        this.a = frag;
        this.b = view;
        this.c = new cb.m1(this);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void X1(MatchEventData matchEventData) {
        ArrayList<TeamEvent> arrayList;
        ArrayList<TeamEvent> arrayList2;
        MatchEventTeam team_b;
        MatchEventTeam team_a;
        this.b.b();
        if (matchEventData == null || (team_a = matchEventData.getTeam_a()) == null || (arrayList = team_a.getTeamEvent()) == null) {
            arrayList = new ArrayList<>();
        }
        if (matchEventData == null || (team_b = matchEventData.getTeam_b()) == null || (arrayList2 = team_b.getTeamEvent()) == null) {
            arrayList2 = new ArrayList<>();
        }
        if (wa.b.d(arrayList) && wa.b.d(arrayList2)) {
            this.b.R();
        } else {
            this.b.H2(arrayList, arrayList2);
        }
    }

    public void g5(String errCode) {
        kotlin.jvm.internal.k.f(errCode, "errCode");
        this.b.b();
        this.b.R();
    }

    public void q0() {
        String gameId;
        Match matchF = this.b.f();
        if (matchF == null || (gameId = matchF.getGameId()) == null) {
            gameId = "";
        }
        if ((matchF != null ? matchF.isNotStarted() : true) || wa.b.c(gameId)) {
            this.b.R();
        } else {
            this.b.a();
            this.c.b(gameId);
        }
    }
}
