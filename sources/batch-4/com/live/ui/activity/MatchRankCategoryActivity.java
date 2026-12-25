package com.live.ui.activity;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R$id;
import com.live.R$layout;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.ShelveMatch;
import f7.c0;
import f7.j;
import f7.v;
import i7.l;
import i7.m;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import td.f;
import td.g;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MatchRankCategoryActivity extends com.module.basemvp.a<l> implements m {
    public Map<Integer, View> H = new LinkedHashMap();
    private final f F = g.a(c.f374e);
    private final f G = g.a(new d());

    static final class a extends kotlin.jvm.internal.l implements ee.l<ShelveMatch, t> {
        a() {
            super(1);
        }

        public final void b(ShelveMatch shelveMatch) {
            k.f(shelveMatch, "bean");
            String matchName = shelveMatch.getMatchName();
            if (matchName != null) {
                MatchRankCategoryActivity matchRankCategoryActivity = MatchRankCategoryActivity.this;
                matchRankCategoryActivity.W5(R$id.mMatchDesc).setVisibility(8);
                matchRankCategoryActivity.d6().a();
                matchRankCategoryActivity.h5().f1(matchName);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ShelveMatch) obj);
            return t.a;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<Boolean> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke() {
            if (MatchRankCategoryActivity.this.d6().getItemCount() > 0) {
                MatchRankCategoryActivity matchRankCategoryActivity = MatchRankCategoryActivity.this;
                int i = R$id.mRvRank;
                if (((RecyclerView) matchRankCategoryActivity.W5(i)).canScrollVertically(1) || ((RecyclerView) MatchRankCategoryActivity.this.W5(i)).canScrollVertically(-1)) {
                    MatchRankCategoryActivity.this.c6().u(true);
                    ((RecyclerView) MatchRankCategoryActivity.this.W5(i)).requestFocus();
                }
            }
            return Boolean.TRUE;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<j> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f374e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final j invoke() {
            return new j();
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<v> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final v invoke() {
            return new v(MatchRankCategoryActivity.this);
        }
    }

    public View W5(int i) {
        Map<Integer, View> map = this.H;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z5(MatchRankCategoryActivity matchRankCategoryActivity, View view, int i, KeyEvent keyEvent) {
        k.f(matchRankCategoryActivity, "this$0");
        if (keyEvent.getAction() == 0) {
            if (i == 19) {
                int i2 = R$id.mRvRank;
                if (((RecyclerView) matchRankCategoryActivity.W5(i2)).canScrollVertically(-1)) {
                    ((RecyclerView) matchRankCategoryActivity.W5(i2)).smoothScrollBy(0, -400);
                }
                return true;
            }
            if (i == 20) {
                int i3 = R$id.mRvRank;
                if (((RecyclerView) matchRankCategoryActivity.W5(i3)).canScrollVertically(1)) {
                    ((RecyclerView) matchRankCategoryActivity.W5(i3)).smoothScrollBy(0, 400);
                }
                return true;
            }
            if (i == 22) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b6(MatchRankCategoryActivity matchRankCategoryActivity, View view, boolean z) {
        k.f(matchRankCategoryActivity, "this$0");
        if (z) {
            int i = R$id.mRvRank;
            ((RecyclerView) matchRankCategoryActivity.W5(i)).setScrollBarSize(bd.b.j(6));
            ((RecyclerView) matchRankCategoryActivity.W5(i)).setScrollBarStyle(33554432);
        } else {
            int i2 = R$id.mRvRank;
            ((RecyclerView) matchRankCategoryActivity.W5(i2)).setScrollBarSize(0);
            ((RecyclerView) matchRankCategoryActivity.W5(i2)).setScrollBarStyle(33554432);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j c6() {
        return (j) this.F.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final v d6() {
        return (v) this.G.getValue();
    }

    @Override // i7.m
    public void G0() {
        ((LoadingView) W5(R$id.mLoading)).setVisibility(8);
        ((AutoLinearLayout) W5(R$id.mLlNoInternet)).setVisibility(8);
        ((AutoLinearLayout) W5(R$id.mAllNoData)).setVisibility(8);
    }

    @Override // i7.m
    public void L(ArrayList<c0> arrayList) {
        k.f(arrayList, "ranks");
        W5(R$id.mMatchDesc).setVisibility(0);
        int i = R$id.mRvRank;
        ViewGroup.LayoutParams layoutParams = ((RecyclerView) W5(i)).getLayoutParams();
        k.d(layoutParams, "null cannot be cast to non-null type com.zhy.autolayout.AutoFrameLayout.LayoutParams");
        AutoFrameLayout.a aVar = (AutoFrameLayout.a) layoutParams;
        AutoFrameLayout.a aVar2 = new AutoFrameLayout.a(-1, -1);
        ((FrameLayout.LayoutParams) aVar2).topMargin = bd.b.j(140);
        ((FrameLayout.LayoutParams) aVar2).leftMargin = ((FrameLayout.LayoutParams) aVar).leftMargin;
        ((FrameLayout.LayoutParams) aVar2).rightMargin = ((FrameLayout.LayoutParams) aVar).rightMargin;
        ((RecyclerView) W5(i)).setLayoutParams(aVar2);
        ((RecyclerView) W5(i)).setVisibility(0);
        ((RecyclerView) W5(i)).setLayoutManager(new LinearLayoutManager(H4()));
        ((RecyclerView) W5(i)).setAdapter(d6());
        d6().e(arrayList);
    }

    @Override // i7.m
    public void N(List<ShelveMatch> list) {
        k.f(list, "matchList");
        ((VerticalGridView) W5(R$id.mRvMatch)).setVisibility(0);
        W5(R$id.mVLine).setVisibility(0);
        c6().l(list);
    }

    @Override // i7.m
    public void T(c0 c0Var) {
        k.f(c0Var, "rank");
        int i = R$id.mMatchDesc;
        W5(i).setVisibility(8);
        int i2 = R$id.mRvRank;
        ViewGroup.LayoutParams layoutParams = ((RecyclerView) W5(i2)).getLayoutParams();
        k.d(layoutParams, "null cannot be cast to non-null type com.zhy.autolayout.AutoFrameLayout.LayoutParams");
        AutoFrameLayout.a aVar = (AutoFrameLayout.a) layoutParams;
        AutoFrameLayout.a aVar2 = new AutoFrameLayout.a(-1, -1);
        ((FrameLayout.LayoutParams) aVar2).topMargin = 0;
        ((FrameLayout.LayoutParams) aVar2).leftMargin = ((FrameLayout.LayoutParams) aVar).leftMargin;
        ((FrameLayout.LayoutParams) aVar2).rightMargin = ((FrameLayout.LayoutParams) aVar).rightMargin;
        ((RecyclerView) W5(i2)).setLayoutParams(aVar2);
        if (((RecyclerView) W5(i2)).getAdapter() == null) {
            W5(i).setVisibility(0);
            ((RecyclerView) W5(i2)).setVisibility(0);
            ((RecyclerView) W5(i2)).setLayoutManager(new LinearLayoutManager(H4()));
            ((RecyclerView) W5(i2)).setAdapter(d6());
        }
        d6().b(c0Var);
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        ((VerticalGridView) W5(R$id.mRvMatch)).setAdapter(c6());
        c6().v(new a());
        c6().w(new b());
        int i = R$id.mRvRank;
        ((RecyclerView) W5(i)).setOnKeyListener(new n7.l(this));
        ((RecyclerView) W5(i)).setOnFocusChangeListener(new n7.m(this));
    }

    @Override // i7.m
    public void c0(boolean z) {
        if (z) {
            ((LoadingView) W5(R$id.mLoading)).setVisibility(0);
        } else {
            ((LoadingView) W5(R$id.mLoading)).setVisibility(8);
        }
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: e6, reason: from bridge method before code generation */
    public l i5() {
        return new k7.c0(this, this);
    }

    @Override // com.module.basemvp.a
    protected int l5() {
        return R$layout.activity_match_rank_category;
    }

    @Override // i7.m
    public void x() {
        ((AutoLinearLayout) W5(R$id.mAllNoData)).setVisibility(0);
    }

    @Override // i7.m
    public void y() {
        ((AutoLinearLayout) W5(R$id.mLlNoInternet)).setVisibility(0);
    }
}
