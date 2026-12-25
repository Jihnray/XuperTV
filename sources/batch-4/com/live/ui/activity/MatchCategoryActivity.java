package com.live.ui.activity;

import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.live.R$id;
import com.live.R$layout;
import com.live.R$string;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.widget.recyclerView.LinearLayoutManagerTV;
import com.widget.recyclerView.RecyclerViewTV;
import com.widget.utils.SimpleItemDecoration;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.Match;
import core.request.result.ShelveMatch;
import f7.j;
import f7.p;
import i7.g;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.u;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MatchCategoryActivity extends com.module.basemvp.a<i7.f> implements g {
    public Map<Integer, View> I = new LinkedHashMap();
    private final td.f F = td.g.a(d.f367e);
    private final td.f G = td.g.a(e.f368e);
    private final td.f H = td.g.a(new f());

    static final class a extends l implements ee.l<ShelveMatch, t> {
        a() {
            super(1);
        }

        public final void b(ShelveMatch shelveMatch) {
            k.f(shelveMatch, "bean");
            String matchName = shelveMatch.getMatchName();
            if (matchName != null) {
                MatchCategoryActivity matchCategoryActivity = MatchCategoryActivity.this;
                matchCategoryActivity.h5().i3();
                matchCategoryActivity.l6().d();
                matchCategoryActivity.l6().H(null);
                matchCategoryActivity.h5().u2(matchName, "");
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ShelveMatch) obj);
            return t.a;
        }
    }

    static final class b extends l implements ee.a<Boolean> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke() {
            if (MatchCategoryActivity.this.l6().f().size() > 0) {
                MatchCategoryActivity.this.h6().u(true);
                p pVarL6 = MatchCategoryActivity.this.l6();
                RecyclerViewTV recyclerViewTV = (RecyclerViewTV) MatchCategoryActivity.this.X5(R$id.mRvMatchSchedule);
                k.e(recyclerViewTV, "mRvMatchSchedule");
                pVarL6.G(recyclerViewTV);
            }
            return Boolean.TRUE;
        }
    }

    public static final class c implements View.OnKeyListener {
        c() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            k.f(view, "v");
            if (keyEvent != null && keyEvent.getAction() == 0) {
                int childAdapterPosition = ((RecyclerViewTV) MatchCategoryActivity.this.X5(R$id.mRvMatchSchedule)).getChildAdapterPosition(view);
                if (i != 19) {
                    if (i == 20 && childAdapterPosition == MatchCategoryActivity.this.l6().getItemCount() - 1) {
                        if (MatchCategoryActivity.this.h5().o3()) {
                            MatchCategoryActivity.this.h5().s3();
                        } else {
                            MatchCategoryActivity.this.q6(view);
                        }
                        return true;
                    }
                } else if (childAdapterPosition == 0) {
                    if (MatchCategoryActivity.this.h5().b2()) {
                        MatchCategoryActivity.this.h5().f2();
                    } else {
                        MatchCategoryActivity.this.q6(view);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    static final class d extends l implements ee.a<j> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f367e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final j invoke() {
            return new j();
        }
    }

    static final class e extends l implements ee.a<p> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f368e = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final p invoke() {
            return new p();
        }
    }

    static final class f extends l implements ee.a<LinearLayoutManagerTV> {
        f() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final LinearLayoutManagerTV invoke() {
            return new LinearLayoutManagerTV(MatchCategoryActivity.this);
        }
    }

    public View X5(int i) {
        Map<Integer, View> map = this.I;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    private final void c6(ArrayList<Match> arrayList) {
        u uVar = new u();
        int size = arrayList.size() - 1;
        Match match = null;
        while (-1 < size) {
            Match match2 = arrayList.get(size);
            k.e(match2, "matchList[index]");
            Match match3 = match2;
            if (match3.isGameEnd()) {
                if (match != null) {
                    uVar.a = size + 1;
                    break;
                } else {
                    uVar.a = size;
                    break;
                }
            }
            size--;
            match = match3;
        }
        m6().scrollToPositionWithOffset(uVar.a, bd.b.g(412));
        ((RecyclerViewTV) X5(R$id.mRvMatchSchedule)).postDelayed(new n7.c(this, uVar), 70L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d6(MatchCategoryActivity matchCategoryActivity, u uVar) {
        k.f(matchCategoryActivity, "this$0");
        k.f(uVar, "$focusIndex");
        matchCategoryActivity.l6().H(matchCategoryActivity.m6().findViewByPosition(uVar.a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e6(MatchCategoryActivity matchCategoryActivity) {
        k.f(matchCategoryActivity, "this$0");
        matchCategoryActivity.u6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g6(MatchCategoryActivity matchCategoryActivity) {
        k.f(matchCategoryActivity, "this$0");
        matchCategoryActivity.t6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j h6() {
        return (j) this.F.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p l6() {
        return (p) this.G.getValue();
    }

    private final LinearLayoutManagerTV m6() {
        return (LinearLayoutManagerTV) this.H.getValue();
    }

    private final void o6() {
        ((LoadingView) X5(R$id.mLoadingView)).setVisibility(8);
        ((AutoLinearLayout) X5(R$id.mLlNoInternet)).setVisibility(8);
        ((AutoLinearLayout) X5(R$id.mLlNoSchedule)).setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q6(View view) {
        new ca.b().a(view).start();
    }

    private final void t6() {
        int i = R$id.mRvMatchSchedule;
        View childAt = ((RecyclerViewTV) X5(i)).getChildAt(((RecyclerViewTV) X5(i)).getChildCount() - 1);
        if (childAt == null || ((RecyclerViewTV) X5(i)).getChildAdapterPosition(childAt) == l6().getItemCount() - 1) {
            return;
        }
        ((RecyclerViewTV) X5(i)).smoothScrollBy(0, childAt.getHeight());
    }

    private final void u6() {
        int i = R$id.mRvMatchSchedule;
        View childAt = ((RecyclerViewTV) X5(i)).getChildAt(0);
        if (childAt == null || ((RecyclerViewTV) X5(i)).getChildAdapterPosition(childAt) == 0) {
            return;
        }
        ((RecyclerViewTV) X5(i)).smoothScrollBy(0, -childAt.getHeight());
    }

    @Override // i7.g
    public void N(List<ShelveMatch> list) {
        k.f(list, "matchList");
        h6().l(list);
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        ((TextView) X5(R$id.mTvMatchScheduleHint)).setText(Html.fromHtml(getResources().getString(R$string.match_schedule_hint)));
        ((VerticalGridView) X5(R$id.mRvMatch)).setAdapter(h6());
        int i = R$id.mRvMatchSchedule;
        ((RecyclerViewTV) X5(i)).setLayoutManager(m6());
        ((RecyclerViewTV) X5(i)).addItemDecoration(new SimpleItemDecoration(bd.b.j(10), false, false, 4, null));
        ((RecyclerViewTV) X5(i)).setAdapter(l6());
        h6().v(new a());
        h6().w(new b());
        l6().I(new c());
    }

    @Override // i7.g
    public void W2(Match match) {
        k.f(match, "match");
        p pVarL6 = l6();
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) X5(R$id.mRvMatchSchedule);
        k.e(recyclerViewTV, "mRvMatchSchedule");
        c9.g gVarX = pVarL6.x(recyclerViewTV);
        if (gVarX != null) {
            l6().F(gVarX, match);
        }
    }

    @Override // i7.g
    public void f2(ArrayList<Match> arrayList, int i) {
        k.f(arrayList, "matchList");
        if (i < 0) {
            l6().c(0, arrayList);
            ((RecyclerViewTV) X5(R$id.mRvMatchSchedule)).post(new n7.a(this));
            return;
        }
        l6().b(arrayList);
        if (i == 0) {
            c6(arrayList);
        } else {
            ((RecyclerViewTV) X5(R$id.mRvMatchSchedule)).post(new n7.b(this));
        }
    }

    @Override // com.module.basemvp.a
    protected int l5() {
        return R$layout.activity_match_category;
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: n6, reason: from bridge method before code generation */
    public i7.f i5() {
        return new k7.k(this, this);
    }

    @Override // i7.g
    public void c0(boolean z) {
        o6();
        if (z) {
            ((LoadingView) X5(R$id.mLoadingView)).setVisibility(0);
        }
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onRestart() {
        super.onRestart();
        p pVarL6 = l6();
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) X5(R$id.mRvMatchSchedule);
        k.e(recyclerViewTV, "mRvMatchSchedule");
        c9.g gVarX = pVarL6.x(recyclerViewTV);
        if (gVarX != null) {
            List listF = l6().f();
            if (listF.size() > gVarX.getAdapterPosition()) {
                h5().P2((Match) listF.get(gVarX.getAdapterPosition()));
            }
        }
    }

    @Override // i7.g
    public void x() {
        o6();
        ((AutoLinearLayout) X5(R$id.mLlNoSchedule)).setVisibility(0);
    }

    @Override // i7.g
    public void y() {
        o6();
        ((AutoLinearLayout) X5(R$id.mLlNoInternet)).setVisibility(0);
    }
}
