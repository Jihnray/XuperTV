package p7;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.live.R;
import com.live.view.LineUpView;
import com.module.view.LoadingView;
import core.request.result.LineupPlayer;
import core.request.result.Match;
import core.request.result.Team;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l7.l3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g2 extends g9.d<j7.m> implements j7.n, i7.h {
    public static final a D0 = new a(null);
    private i7.i A0;
    private boolean B0;
    public Map<Integer, View> C0 = new LinkedHashMap();
    private Match y0;
    private k7.l z0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final g2 a(k7.l lVar, Match match) {
            kotlin.jvm.internal.k.f(lVar, "matchDetail");
            kotlin.jvm.internal.k.f(match, "match");
            g2 g2Var = new g2();
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_match_detail", lVar);
            bundle.putSerializable("key_match", match);
            g2Var.T8(bundle);
            return g2Var;
        }
    }

    public View E9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.C0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public boolean j2() {
        return false;
    }

    public void k9() {
        this.C0.clear();
    }

    protected void o9() {
    }

    private final void G9() {
        String teamLogo;
        Team team_b;
        String teamLogo2;
        Team team_a;
        if (this.y0 == null) {
            return;
        }
        TextView textView = (TextView) E9(R.id.mTvVisitTeam);
        Match match = this.y0;
        kotlin.jvm.internal.k.c(match);
        textView.setText(match.getTeam_a().getTeamName());
        q7.b bVar = q7.b.a;
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        ImageView imageView = (ImageView) E9(R.id.mIvVisitTeam);
        kotlin.jvm.internal.k.e(imageView, "mIvVisitTeam");
        Match match2 = this.y0;
        String str = "";
        if (match2 == null || (team_a = match2.getTeam_a()) == null || (teamLogo = team_a.getTeamLogo()) == null) {
            teamLogo = "";
        }
        bVar.c(contextK8, imageView, teamLogo);
        TextView textView2 = (TextView) E9(R.id.mTvHomeTeam);
        Match match3 = this.y0;
        kotlin.jvm.internal.k.c(match3);
        textView2.setText(match3.getTeam_b().getTeamName());
        Context contextK9 = K8();
        kotlin.jvm.internal.k.e(contextK9, "requireContext()");
        ImageView imageView2 = (ImageView) E9(R.id.mIvHomeTeam);
        kotlin.jvm.internal.k.e(imageView2, "mIvHomeTeam");
        Match match4 = this.y0;
        if (match4 != null && (team_b = match4.getTeam_b()) != null && (teamLogo2 = team_b.getTeamLogo()) != null) {
            str = teamLogo2;
        }
        bVar.c(contextK9, imageView2, str);
    }

    /* JADX INFO: renamed from: F9, reason: from bridge method before code generation */
    public j7.m w9() {
        return new l3(this, this);
    }

    public void H9(i7.i iVar) {
        kotlin.jvm.internal.k.f(iVar, "operateView");
        this.A0 = iVar;
    }

    public void R() {
        ((TextView) E9(R.id.mTvHint)).setVisibility(0);
    }

    public void a() {
        ((LoadingView) E9(R.id.mLoading)).setVisibility(0);
    }

    public void b() {
        ((LoadingView) E9(R.id.mLoading)).setVisibility(8);
    }

    public Match f() {
        return this.y0;
    }

    public void s5(LineupPlayer lineupPlayer, List<? extends List<LineupPlayer>> list, LineupPlayer lineupPlayer2, List<? extends List<LineupPlayer>> list2) {
        kotlin.jvm.internal.k.f(lineupPlayer, "visitKeeper");
        kotlin.jvm.internal.k.f(list, "visitPlayers");
        kotlin.jvm.internal.k.f(lineupPlayer2, "homeKeeper");
        kotlin.jvm.internal.k.f(list2, "homePlayers");
        ((LineUpView) E9(R.id.mLvLineUp)).j(lineupPlayer, list, lineupPlayer2, list2);
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.frag_match_line_up;
    }

    public void l9() {
        Serializable serializable;
        Bundle bundleE6 = E6();
        Serializable serializable2 = null;
        if (bundleE6 != null) {
            serializable = bundleE6.getSerializable("key_match");
        } else {
            serializable = null;
        }
        this.y0 = (Match) serializable;
        Bundle bundleE7 = E6();
        if (bundleE7 != null) {
            serializable2 = bundleE7.getSerializable("key_match_detail");
        }
        this.z0 = (k7.l) serializable2;
        G9();
    }
}
