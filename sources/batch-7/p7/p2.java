package p7;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.live.R;
import com.live.view.match.MatchDataStat;
import com.live.view.match.MatchPercentStat;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.HistoryStat;
import core.request.result.Match;
import core.request.result.Team;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l7.a4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p2 extends g9.d<j7.s> implements j7.t, i7.h {
    public static final a F0 = new a(null);
    private Match A0;
    private k7.l B0;
    private i7.i C0;
    private boolean D0;
    public Map<Integer, View> E0 = new LinkedHashMap();
    private boolean y0;
    private boolean z0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final p2 a(k7.l lVar, Match match) {
            kotlin.jvm.internal.k.f(lVar, "matchDetail");
            kotlin.jvm.internal.k.f(match, "match");
            p2 p2Var = new p2();
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_match_detail", lVar);
            bundle.putSerializable("key_match", match);
            p2Var.T8(bundle);
            return p2Var;
        }
    }

    public View G9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.E0;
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

    public void k9() {
        this.E0.clear();
    }

    protected void o9() {
    }

    private final void I9() {
        if (this.A0 == null) {
            return;
        }
        int i = R.id.mSvStat;
        ((ScrollView) G9(i)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p7.n2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                p2.J9(this.a, view, z);
            }
        });
        ((ScrollView) G9(i)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.o2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return p2.K9(this.a, view, i2, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J9(p2 p2Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(p2Var, "this$0");
        if (z) {
            int i = R.id.mSvStat;
            ((ScrollView) p2Var.G9(i)).setScrollBarSize(bd.b.j(36));
            ((ScrollView) p2Var.G9(i)).setScrollBarStyle(33554432);
        } else {
            int i2 = R.id.mSvStat;
            ((ScrollView) p2Var.G9(i2)).setScrollBarSize(0);
            ((ScrollView) p2Var.G9(i2)).setScrollBarStyle(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K9(p2 p2Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(p2Var, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (i == 4) {
            ((ScrollView) p2Var.G9(R.id.mSvStat)).fullScroll(33);
            i7.i iVar = p2Var.C0;
            if (iVar != null) {
                iVar.J();
            }
            return true;
        }
        switch (i) {
            case 19:
                if (((ScrollView) p2Var.G9(R.id.mSvStat)).canScrollVertically(-1)) {
                    return false;
                }
                i7.i iVar2 = p2Var.C0;
                if (iVar2 != null) {
                    iVar2.J();
                }
                return true;
            case 20:
                return !((ScrollView) p2Var.G9(R.id.mSvStat)).canScrollVertically(1);
            case 21:
            case 22:
                return true;
            default:
                return false;
        }
    }

    public void A3(ArrayList<HistoryStat> arrayList) {
        Team team_b;
        String teamLogo;
        Team team_b2;
        String teamName;
        Team team_a;
        String teamLogo2;
        Team team_a2;
        String teamName2;
        kotlin.jvm.internal.k.f(arrayList, "historyStats");
        if (!this.z0) {
            ((ViewStub) G9(R.id.mVbConfrontationRecords)).inflate();
            this.z0 = true;
        }
        Match match = this.A0;
        String str = (match == null || (team_a2 = match.getTeam_a()) == null || (teamName2 = team_a2.getTeamName()) == null) ? "" : teamName2;
        Match match2 = this.A0;
        String str2 = (match2 == null || (team_a = match2.getTeam_a()) == null || (teamLogo2 = team_a.getTeamLogo()) == null) ? "" : teamLogo2;
        Match match3 = this.A0;
        String str3 = (match3 == null || (team_b2 = match3.getTeam_b()) == null || (teamName = team_b2.getTeamName()) == null) ? "" : teamName;
        Match match4 = this.A0;
        String str4 = (match4 == null || (team_b = match4.getTeam_b()) == null || (teamLogo = team_b.getTeamLogo()) == null) ? "" : teamLogo;
        ViewStub viewStub = (ViewStub) G9(R.id.mFirstRecord);
        kotlin.jvm.internal.k.e(viewStub, "mFirstRecord");
        int i = 0;
        ViewStub viewStub2 = (ViewStub) G9(R.id.mSecondRecord);
        kotlin.jvm.internal.k.e(viewStub2, "mSecondRecord");
        ViewStub viewStub3 = (ViewStub) G9(R.id.mThirdRecord);
        kotlin.jvm.internal.k.e(viewStub3, "mThirdRecord");
        ViewStub viewStub4 = (ViewStub) G9(R.id.mFourthRecord);
        kotlin.jvm.internal.k.e(viewStub4, "mFourthRecord");
        ViewStub viewStub5 = (ViewStub) G9(R.id.mFifthRecord);
        kotlin.jvm.internal.k.e(viewStub5, "mFifthRecord");
        int i2 = 4;
        List listH = ud.j.h(new ViewStub[]{viewStub, viewStub2, viewStub3, viewStub4, viewStub5});
        for (Object obj : arrayList) {
            int i3 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            HistoryStat historyStat = (HistoryStat) obj;
            if (i <= i2) {
                View viewInflate = ((ViewStub) listH.get(i)).inflate();
                TextView textView = (TextView) viewInflate.findViewById(R.id.mTvVisitTeamName);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.mTvScore);
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.mTvHomeTeamName);
                TextView textView4 = (TextView) viewInflate.findViewById(R.id.mTvDate);
                TextView textView5 = (TextView) viewInflate.findViewById(R.id.mTvChampionship);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.mIvVisitTeamLogo);
                ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.mIvHomeTeamLogo);
                textView.setText(historyStat.getTeam_a_name());
                textView2.setText(historyStat.getScore());
                textView3.setText(historyStat.getTeam_b_name());
                textView4.setText(historyStat.getGameTime());
                textView5.setText(historyStat.getLeague());
                kotlin.jvm.internal.k.e(imageView, "ivVisitTeamLogo");
                String str5 = str;
                String str6 = str2;
                String str7 = str3;
                String str8 = str4;
                M9(imageView, historyStat.getTeam_a_name(), str5, str6, str7, str8);
                kotlin.jvm.internal.k.e(imageView2, "ivHomeTeamLogo");
                M9(imageView2, historyStat.getTeam_b_name(), str5, str6, str7, str8);
            }
            i = i3;
            i2 = 4;
        }
    }

    /* JADX INFO: renamed from: H9, reason: from bridge method before code generation */
    public j7.s w9() {
        return new a4(this, this);
    }

    public void L9(i7.i iVar) {
        kotlin.jvm.internal.k.f(iVar, "operateView");
        this.C0 = iVar;
    }

    public void Z3(ArrayList<r7.b> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "percentStats");
        if (!this.y0) {
            ((ViewStub) G9(R.id.mVbMatchStatistics)).inflate();
            this.y0 = true;
        }
        ((MatchPercentStat) G9(R.id.mMpsPercentStat)).setPercentStats(arrayList);
    }

    public void a() {
        ((LoadingView) G9(R.id.mLoading)).setVisibility(0);
    }

    public void b() {
        ((LoadingView) G9(R.id.mLoading)).setVisibility(8);
    }

    public Match f() {
        return this.A0;
    }

    public boolean j2() {
        int i = R.id.mSvStat;
        if (!((ScrollView) G9(i)).canScrollVertically(-1) && !((ScrollView) G9(i)).canScrollVertically(1)) {
            return false;
        }
        ((ScrollView) G9(i)).requestFocus();
        return false;
    }

    public void l0() {
        ((AutoLinearLayout) G9(R.id.mAllNoData)).setVisibility(0);
    }

    public void q5(ArrayList<r7.a> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "dataStats");
        if (!this.y0) {
            ((ViewStub) G9(R.id.mVbMatchStatistics)).inflate();
            this.y0 = true;
        }
        ((MatchDataStat) G9(R.id.mMdsDataStat)).setDataStats(arrayList);
    }

    public void v3() {
        String teamName;
        String teamLogo;
        String teamName2;
        Team team_b;
        String teamLogo2;
        Team team_b2;
        Team team_a;
        Team team_a2;
        if (!this.y0) {
            ((ViewStub) G9(R.id.mVbMatchStatistics)).inflate();
            this.y0 = true;
        }
        Match match = this.A0;
        String str = "";
        if (match == null || (team_a2 = match.getTeam_a()) == null || (teamName = team_a2.getTeamName()) == null) {
            teamName = "";
        }
        Match match2 = this.A0;
        if (match2 == null || (team_a = match2.getTeam_a()) == null || (teamLogo = team_a.getTeamLogo()) == null) {
            teamLogo = "";
        }
        Match match3 = this.A0;
        if (match3 == null || (team_b2 = match3.getTeam_b()) == null || (teamName2 = team_b2.getTeamName()) == null) {
            teamName2 = "";
        }
        Match match4 = this.A0;
        if (match4 != null && (team_b = match4.getTeam_b()) != null && (teamLogo2 = team_b.getTeamLogo()) != null) {
            str = teamLogo2;
        }
        q7.b bVar = q7.b.a;
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        ImageView imageView = (ImageView) G9(R.id.mIvLeftVisitLogo);
        kotlin.jvm.internal.k.e(imageView, "mIvLeftVisitLogo");
        bVar.c(contextK8, imageView, teamLogo);
        ((TextView) G9(R.id.mTvLeftVisitName)).setText(teamName);
        ((TextView) G9(R.id.mTvLeftHomeName)).setText(teamName2);
        Context contextK9 = K8();
        kotlin.jvm.internal.k.e(contextK9, "requireContext()");
        ImageView imageView2 = (ImageView) G9(R.id.mIvLeftHomeLogo);
        kotlin.jvm.internal.k.e(imageView2, "mIvLeftHomeLogo");
        bVar.c(contextK9, imageView2, str);
        Context contextK10 = K8();
        kotlin.jvm.internal.k.e(contextK10, "requireContext()");
        ImageView imageView3 = (ImageView) G9(R.id.mIvRightVisitLogo);
        kotlin.jvm.internal.k.e(imageView3, "mIvRightVisitLogo");
        bVar.c(contextK10, imageView3, teamLogo);
        ((TextView) G9(R.id.mTvRightVisitName)).setText(teamName);
        ((TextView) G9(R.id.mTvRightHomeName)).setText(teamName2);
        Context contextK11 = K8();
        kotlin.jvm.internal.k.e(contextK11, "requireContext()");
        ImageView imageView4 = (ImageView) G9(R.id.mIvRightHomeLogo);
        kotlin.jvm.internal.k.e(imageView4, "mIvRightHomeLogo");
        bVar.c(contextK11, imageView4, str);
    }

    public boolean v9() {
        return this.D0;
    }

    public int y9() {
        return R.layout.frag_match_stat;
    }

    private final void M9(ImageView imageView, String str, String str2, String str3, String str4, String str5) {
        if (kotlin.jvm.internal.k.a(str, str2)) {
            q7.b bVar = q7.b.a;
            Context contextK8 = K8();
            kotlin.jvm.internal.k.e(contextK8, "requireContext()");
            bVar.c(contextK8, imageView, str3);
            return;
        }
        if (kotlin.jvm.internal.k.a(str, str4)) {
            q7.b bVar2 = q7.b.a;
            Context contextK9 = K8();
            kotlin.jvm.internal.k.e(contextK9, "requireContext()");
            bVar2.c(contextK9, imageView, str5);
        }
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
        this.A0 = (Match) serializable;
        Bundle bundleE7 = E6();
        if (bundleE7 != null) {
            serializable2 = bundleE7.getSerializable("key_match_detail");
        }
        this.B0 = (k7.l) serializable2;
        I9();
    }
}
