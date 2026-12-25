package p7;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.Match;
import core.request.result.Team;
import core.request.result.TeamEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import l7.k3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f2 extends g9.d<j7.k> implements j7.l, i7.h {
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

        public final f2 a(k7.l lVar, Match match) {
            kotlin.jvm.internal.k.f(lVar, "matchDetail");
            kotlin.jvm.internal.k.f(match, "match");
            f2 f2Var = new f2();
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_match_detail", lVar);
            bundle.putSerializable("key_match", match);
            f2Var.T8(bundle);
            return f2Var;
        }
    }

    public View G9(int i) {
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

    public void k9() {
        this.C0.clear();
    }

    protected void o9() {
    }

    private final void I9() {
        String teamLogo;
        Team team_b;
        String teamLogo2;
        Team team_a;
        if (this.y0 == null) {
            return;
        }
        TextView textView = (TextView) G9(R.id.mTvVisitTeam);
        Match match = this.y0;
        kotlin.jvm.internal.k.c(match);
        textView.setText(match.getTeam_a().getTeamName());
        q7.b bVar = q7.b.a;
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        ImageView imageView = (ImageView) G9(R.id.mIvVisitTeam);
        kotlin.jvm.internal.k.e(imageView, "mIvVisitTeam");
        Match match2 = this.y0;
        String str = "";
        if (match2 == null || (team_a = match2.getTeam_a()) == null || (teamLogo = team_a.getTeamLogo()) == null) {
            teamLogo = "";
        }
        bVar.c(contextK8, imageView, teamLogo);
        TextView textView2 = (TextView) G9(R.id.mTvHomeTeam);
        Match match3 = this.y0;
        kotlin.jvm.internal.k.c(match3);
        textView2.setText(match3.getTeam_b().getTeamName());
        Context contextK9 = K8();
        kotlin.jvm.internal.k.e(contextK9, "requireContext()");
        ImageView imageView2 = (ImageView) G9(R.id.mIvHomeTeam);
        kotlin.jvm.internal.k.e(imageView2, "mIvHomeTeam");
        Match match4 = this.y0;
        if (match4 != null && (team_b = match4.getTeam_b()) != null && (teamLogo2 = team_b.getTeamLogo()) != null) {
            str = teamLogo2;
        }
        bVar.c(contextK9, imageView2, str);
        int i = R.id.mEventInfoWrapper;
        ((AutoLinearLayout) G9(i)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.d2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return f2.J9(this.a, view, i2, keyEvent);
            }
        });
        ((AutoLinearLayout) G9(i)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p7.e2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                f2.K9(this.a, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J9(f2 f2Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(f2Var, "this$0");
        if (keyEvent.getAction() == 0) {
            switch (i) {
                case 19:
                    i7.i iVar = f2Var.A0;
                    if (iVar != null) {
                        iVar.J();
                    }
                    return true;
                case 21:
                    ((RecyclerView) f2Var.G9(R.id.mRvMatchEvent)).smoothScrollBy(-400, 0);
                case 20:
                    return true;
                case 22:
                    ((RecyclerView) f2Var.G9(R.id.mRvMatchEvent)).smoothScrollBy(400, 0);
                    return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K9(f2 f2Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(f2Var, "this$0");
        if (z) {
            ((RecyclerView) f2Var.G9(R.id.mRvMatchEvent)).setScrollBarSize(bd.b.j(9));
        } else {
            ((RecyclerView) f2Var.G9(R.id.mRvMatchEvent)).setScrollBarSize(0);
        }
        ((RecyclerView) f2Var.G9(R.id.mRvMatchEvent)).smoothScrollBy(1, 0);
    }

    public void H2(ArrayList<TeamEvent> arrayList, ArrayList<TeamEvent> arrayList2) {
        kotlin.jvm.internal.k.f(arrayList, "visitTeamEvent");
        kotlin.jvm.internal.k.f(arrayList2, "homeTeamEvent");
        int i = R.id.mRvMatchEvent;
        ((RecyclerView) G9(i)).setVisibility(0);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(K8());
        linearLayoutManager.setOrientation(0);
        ((RecyclerView) G9(i)).setLayoutManager(linearLayoutManager);
        f7.s sVar = new f7.s();
        sVar.a(arrayList, arrayList2);
        ((RecyclerView) G9(i)).setAdapter(sVar);
    }

    /* JADX INFO: renamed from: H9, reason: from bridge method before code generation */
    public j7.k w9() {
        return new k3(this, this);
    }

    public void L9(i7.i iVar) {
        kotlin.jvm.internal.k.f(iVar, "operateView");
        this.A0 = iVar;
    }

    public void R() {
        ((TextView) G9(R.id.mTvHint)).setVisibility(0);
    }

    public void a() {
        ((LoadingView) G9(R.id.mLoading)).setVisibility(0);
    }

    public void b() {
        ((LoadingView) G9(R.id.mLoading)).setVisibility(8);
    }

    public Match f() {
        return this.y0;
    }

    public boolean j2() {
        RecyclerView.h adapter = ((RecyclerView) G9(R.id.mRvMatchEvent)).getAdapter();
        if ((adapter != null ? adapter.getItemCount() : 0) <= 0) {
            return true;
        }
        ((AutoLinearLayout) G9(R.id.mEventInfoWrapper)).requestFocus();
        return true;
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.frag_match_detail_nav;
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
        I9();
    }
}
