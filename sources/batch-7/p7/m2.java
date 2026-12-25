package p7;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.Match;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import l7.z3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m2 extends g9.d<j7.q> implements j7.r, i7.h {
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

        public final m2 a(k7.l lVar, Match match) {
            kotlin.jvm.internal.k.f(lVar, "matchDetail");
            kotlin.jvm.internal.k.f(match, "match");
            m2 m2Var = new m2();
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_match_detail", lVar);
            bundle.putSerializable("key_match", match);
            m2Var.T8(bundle);
            return m2Var;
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
        if (this.y0 == null) {
            return;
        }
        int i = R.id.mRvRank;
        ((RecyclerView) G9(i)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.k2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return m2.J9(this.a, view, i2, keyEvent);
            }
        });
        ((RecyclerView) G9(i)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: p7.l2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                m2.K9(this.a, view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J9(m2 m2Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(m2Var, "this$0");
        if (keyEvent.getAction() == 0) {
            if (i == 4) {
                ((RecyclerView) m2Var.G9(R.id.mRvRank)).smoothScrollToPosition(0);
                i7.i iVar = m2Var.A0;
                if (iVar != null) {
                    iVar.J();
                }
                return true;
            }
            switch (i) {
                case 19:
                    int i2 = R.id.mRvRank;
                    if (((RecyclerView) m2Var.G9(i2)).canScrollVertically(-1)) {
                        ((RecyclerView) m2Var.G9(i2)).smoothScrollBy(0, -400);
                    } else {
                        i7.i iVar2 = m2Var.A0;
                        if (iVar2 != null) {
                            iVar2.J();
                        }
                    }
                    return true;
                case 20:
                    int i3 = R.id.mRvRank;
                    if (((RecyclerView) m2Var.G9(i3)).canScrollVertically(1)) {
                        ((RecyclerView) m2Var.G9(i3)).smoothScrollBy(0, 400);
                    }
                    return true;
                case 21:
                case 22:
                    return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K9(m2 m2Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(m2Var, "this$0");
        if (z) {
            int i = R.id.mRvRank;
            ((RecyclerView) m2Var.G9(i)).setScrollBarSize(bd.b.j(6));
            ((RecyclerView) m2Var.G9(i)).setScrollBarStyle(33554432);
        } else {
            int i2 = R.id.mRvRank;
            ((RecyclerView) m2Var.G9(i2)).setScrollBarSize(0);
            ((RecyclerView) m2Var.G9(i2)).setScrollBarStyle(33554432);
        }
    }

    /* JADX INFO: renamed from: H9, reason: from bridge method before code generation */
    public j7.q w9() {
        return new z3(this, this);
    }

    public void L(ArrayList<f7.c0> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "ranks");
        ((AutoFrameLayout) G9(R.id.mAflContent)).setVisibility(0);
        int i = R.id.mRvRank;
        ((RecyclerView) G9(i)).setVisibility(0);
        ((RecyclerView) G9(i)).setLayoutManager(new LinearLayoutManager(G6()));
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "requireContext()");
        f7.u uVar = new f7.u(contextK8);
        ((RecyclerView) G9(i)).setAdapter(uVar);
        uVar.d(arrayList);
    }

    public void L9(i7.i iVar) {
        kotlin.jvm.internal.k.f(iVar, "operateView");
        this.A0 = iVar;
    }

    public void T(f7.c0 c0Var) {
        kotlin.jvm.internal.k.f(c0Var, "rank");
        G9(R.id.mMatchDesc).setVisibility(8);
        int i = R.id.mRvRank;
        ViewGroup.LayoutParams layoutParams = ((RecyclerView) G9(i)).getLayoutParams();
        kotlin.jvm.internal.k.d(layoutParams, "null cannot be cast to non-null type com.zhy.autolayout.AutoFrameLayout.LayoutParams");
        AutoFrameLayout.a aVar = (AutoFrameLayout.a) layoutParams;
        AutoFrameLayout.a aVar2 = new AutoFrameLayout.a(((FrameLayout.LayoutParams) aVar).width, ((FrameLayout.LayoutParams) aVar).height + ((FrameLayout.LayoutParams) aVar).topMargin);
        ((FrameLayout.LayoutParams) aVar2).topMargin = 0;
        ((FrameLayout.LayoutParams) aVar2).leftMargin = ((FrameLayout.LayoutParams) aVar).leftMargin;
        ((FrameLayout.LayoutParams) aVar2).rightMargin = ((FrameLayout.LayoutParams) aVar).rightMargin;
        ((RecyclerView) G9(i)).setLayoutParams(aVar2);
        if (((RecyclerView) G9(i)).getAdapter() == null) {
            ((AutoFrameLayout) G9(R.id.mAflContent)).setVisibility(0);
            ((RecyclerView) G9(i)).setVisibility(0);
            ((RecyclerView) G9(i)).setLayoutManager(new LinearLayoutManager(G6()));
            Context contextK8 = K8();
            kotlin.jvm.internal.k.e(contextK8, "requireContext()");
            ((RecyclerView) G9(i)).setAdapter(new f7.u(contextK8));
        }
        RecyclerView.h adapter = ((RecyclerView) G9(i)).getAdapter();
        kotlin.jvm.internal.k.d(adapter, "null cannot be cast to non-null type com.live.adapter.MatchRankAdapter");
        ((f7.u) adapter).a(c0Var);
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
        int i = R.id.mRvRank;
        if (!((RecyclerView) G9(i)).canScrollVertically(1) && !((RecyclerView) G9(i)).canScrollVertically(-1)) {
            return false;
        }
        ((RecyclerView) G9(i)).requestFocus();
        return false;
    }

    public void l0() {
        ((AutoLinearLayout) G9(R.id.mAllNoData)).setVisibility(0);
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.frag_match_rank;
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
