package wc;

import android.view.KeyEvent;
import android.view.View;
import com.common.utils.mark.home.FeaturesRooView;
import com.common.utils.mark.live.FocusBorderView;
import com.module.event.RecommendGetSucEvent;
import com.vod.R;
import com.vod.view.PosterView;
import core.request.result.ContentList;
import core.request.result.RecommendList;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j extends e9.g<sc.y> implements qc.d {
    private boolean F0;
    public Map<Integer, View> G0 = new LinkedHashMap();
    private boolean E0 = true;

    private final void T9() {
        for (PosterView posterView : ud.j.c(new PosterView[]{(PosterView) O9(R.id.mPosterView01), (PosterView) O9(R.id.mPosterView02), (PosterView) O9(R.id.mPosterView03), (PosterView) O9(R.id.mPosterView04), (PosterView) O9(R.id.mPosterView05)})) {
            posterView.setOnClickListener(new h(this));
            posterView.setOnFocusChangeListener(new i(this));
        }
    }

    public View O9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.G0;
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

    public void g() {
    }

    public void k9() {
        this.G0.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U9(j jVar, View view) {
        kotlin.jvm.internal.k.f(jVar, "this$0");
        kotlin.jvm.internal.k.e(view, "view");
        jVar.R9(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V9(j jVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(jVar, "this$0");
        kotlin.jvm.internal.k.e(view, "v");
        FocusBorderView focusBorderView = (FocusBorderView) jVar.O9(R.id.mFocusBorderView);
        kotlin.jvm.internal.k.e(focusBorderView, "mFocusBorderView");
        jVar.G9(view, z, focusBorderView);
    }

    /* JADX INFO: renamed from: P9, reason: from bridge method before code generation */
    public sc.y w9() {
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.base.BaseActivity");
        return new sc.y((e9.a) eVarZ6, this);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i != 4 && (i != 19 || !S9())) {
            return false;
        }
        ee.a aVarE9 = E9();
        if (aVarE9 == null) {
            return true;
        }
        aVarE9.invoke();
        return true;
    }

    @re.m
    public final void onRecommendGetSucMessage(RecommendGetSucEvent recommendGetSucEvent) {
        kotlin.jvm.internal.k.f(recommendGetSucEvent, "event");
        if (H9()) {
            Q9();
        }
    }

    public boolean v9() {
        return this.E0;
    }

    public int y9() {
        return R.layout.fragment_featured;
    }

    private final void Q9() {
        ((sc.y) u9()).P3();
    }

    private final void R9(View view) {
        int id = view.getId();
        if (id == R.id.mPosterView01) {
            qc.c cVar = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList = ((PosterView) view).getContentList();
            k9.d dVar = k9.d.a;
            qc.c.a.a(cVar, contentList, dVar.q(), "featured/" + dVar.R(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView02) {
            qc.c cVar2 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList2 = ((PosterView) view).getContentList();
            k9.d dVar2 = k9.d.a;
            qc.c.a.a(cVar2, contentList2, dVar2.q(), "featured/" + dVar2.S(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView03) {
            qc.c cVar3 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList3 = ((PosterView) view).getContentList();
            k9.d dVar3 = k9.d.a;
            qc.c.a.a(cVar3, contentList3, dVar3.q(), "featured/" + dVar3.T(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView04) {
            qc.c cVar4 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList4 = ((PosterView) view).getContentList();
            k9.d dVar4 = k9.d.a;
            qc.c.a.a(cVar4, contentList4, dVar4.q(), "featured/" + dVar4.U(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView05) {
            qc.c cVar5 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList5 = ((PosterView) view).getContentList();
            k9.d dVar5 = k9.d.a;
            qc.c.a.a(cVar5, contentList5, dVar5.q(), "featured/" + dVar5.V(), false, 8, null);
            return;
        }
        qc.c cVar6 = (qc.c) u9();
        kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
        qc.c.a.a(cVar6, ((PosterView) view).getContentList(), k9.d.a.q(), "featured", false, 8, null);
    }

    public void I9() {
        super.I9();
        if (!((sc.y) u9()).L3()) {
            Q9();
        }
    }

    public void L9() {
        super.L9();
    }

    public boolean S9() {
        if (!H9()) {
            return false;
        }
        if (!((PosterView) O9(R.id.mPosterView01)).hasFocus() && !((PosterView) O9(R.id.mPosterView02)).hasFocus() && !((PosterView) O9(R.id.mPosterView03)).hasFocus() && !((PosterView) O9(R.id.mPosterView04)).hasFocus()) {
            return false;
        }
        return true;
    }

    public boolean T2() {
        if (!H9()) {
            return false;
        }
        return ((FeaturesRooView) O9(R.id.mLayoutPoster)).requestFocus();
    }

    public boolean U4() {
        View focusedChild;
        if (!H9()) {
            return false;
        }
        FeaturesRooView featuresRooView = (FeaturesRooView) O9(R.id.mLayoutPoster);
        if (featuresRooView != null) {
            focusedChild = featuresRooView.getFocusedChild();
        } else {
            focusedChild = null;
        }
        if (focusedChild == null) {
            return false;
        }
        return true;
    }

    public void j5(ArrayList<RecommendList> arrayList, boolean z) {
        if (G6() != null && !r7() && arrayList != null) {
            this.F0 = z;
            for (RecommendList recommendList : arrayList) {
                String recommendCode = recommendList.getRecommendCode();
                k9.d dVar = k9.d.a;
                if (kotlin.jvm.internal.k.a(recommendCode, dVar.R())) {
                    ((PosterView) O9(R.id.mPosterView01)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.S())) {
                    ((PosterView) O9(R.id.mPosterView02)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.T())) {
                    ((PosterView) O9(R.id.mPosterView03)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.U())) {
                    ((PosterView) O9(R.id.mPosterView04)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.V())) {
                    ((PosterView) O9(R.id.mPosterView05)).setRcmbData(recommendList);
                }
            }
        }
    }

    public void l9() {
        T9();
    }

    protected void o9() {
        super.o9();
        Q9();
    }
}
