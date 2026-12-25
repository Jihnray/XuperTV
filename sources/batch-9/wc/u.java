package wc;

import android.view.KeyEvent;
import android.view.View;
import com.common.utils.mark.home.SeriesRooView;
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
public final class u extends e9.g<sc.y> implements qc.d {
    private boolean E0;
    public Map<Integer, View> G0 = new LinkedHashMap();
    private boolean F0 = true;

    private final void T9() {
        for (PosterView posterView : ud.j.c(new PosterView[]{(PosterView) O9(R.id.mPosterView01), (PosterView) O9(R.id.mPosterView02), (PosterView) O9(R.id.mPosterView03), (PosterView) O9(R.id.mPosterView04), (PosterView) O9(R.id.mPosterView05), (PosterView) O9(R.id.mPosterView06), (PosterView) O9(R.id.mPosterView07)})) {
            posterView.setOnClickListener(new s(this));
            posterView.setOnFocusChangeListener(new t(this));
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
    public static final void U9(u uVar, View view) {
        kotlin.jvm.internal.k.f(uVar, "this$0");
        kotlin.jvm.internal.k.e(view, "view");
        uVar.R9(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V9(u uVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(uVar, "this$0");
        kotlin.jvm.internal.k.e(view, "v");
        FocusBorderView focusBorderView = (FocusBorderView) uVar.O9(R.id.mFocusBorderView);
        kotlin.jvm.internal.k.e(focusBorderView, "mFocusBorderView");
        uVar.G9(view, z, focusBorderView);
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
        return this.F0;
    }

    public int y9() {
        return R.layout.fragment_series;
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
            qc.c.a.a(cVar, contentList, dVar.w0(), "series/" + dVar.l0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView02) {
            qc.c cVar2 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList2 = ((PosterView) view).getContentList();
            k9.d dVar2 = k9.d.a;
            qc.c.a.a(cVar2, contentList2, dVar2.w0(), "series/" + dVar2.m0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView03) {
            qc.c cVar3 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList3 = ((PosterView) view).getContentList();
            k9.d dVar3 = k9.d.a;
            qc.c.a.a(cVar3, contentList3, dVar3.w0(), "series/" + dVar3.n0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView04) {
            qc.c cVar4 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList4 = ((PosterView) view).getContentList();
            k9.d dVar4 = k9.d.a;
            qc.c.a.a(cVar4, contentList4, dVar4.w0(), "series/" + dVar4.o0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView05) {
            qc.c cVar5 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList5 = ((PosterView) view).getContentList();
            k9.d dVar5 = k9.d.a;
            qc.c.a.a(cVar5, contentList5, dVar5.w0(), "series/" + dVar5.p0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView06) {
            qc.c cVar6 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList6 = ((PosterView) view).getContentList();
            k9.d dVar6 = k9.d.a;
            qc.c.a.a(cVar6, contentList6, dVar6.w0(), "series/" + dVar6.q0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView07) {
            qc.c cVar7 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList7 = ((PosterView) view).getContentList();
            k9.d dVar7 = k9.d.a;
            qc.c.a.a(cVar7, contentList7, dVar7.w0(), "series/" + dVar7.r0(), false, 8, null);
            return;
        }
        qc.c cVar8 = (qc.c) u9();
        kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
        qc.c.a.a(cVar8, ((PosterView) view).getContentList(), k9.d.a.w0(), "series", false, 8, null);
    }

    public void I9() {
        super.I9();
        if (!((sc.y) u9()).L3()) {
            Q9();
        }
        int i = R.id.mPosterView01;
        if (!((PosterView) O9(i)).hasFocus()) {
            ((PosterView) O9(i)).g(true);
        }
    }

    public void L9() {
        super.L9();
        ((PosterView) O9(R.id.mPosterView01)).g(false);
    }

    public boolean S9() {
        if (!H9()) {
            return false;
        }
        if (!((PosterView) O9(R.id.mPosterView01)).hasFocus() && !((PosterView) O9(R.id.mPosterView06)).hasFocus() && !((PosterView) O9(R.id.mPosterView07)).hasFocus()) {
            return false;
        }
        return true;
    }

    public boolean T2() {
        if (!H9()) {
            return false;
        }
        return ((SeriesRooView) O9(R.id.mLayoutPoster)).requestFocus();
    }

    public boolean U4() {
        if (!H9() || ((SeriesRooView) O9(R.id.mLayoutPoster)).getFocusedChild() == null) {
            return false;
        }
        return true;
    }

    public void j5(ArrayList<RecommendList> arrayList, boolean z) {
        if (G6() != null && !r7() && arrayList != null) {
            this.E0 = z;
            for (RecommendList recommendList : arrayList) {
                String recommendCode = recommendList.getRecommendCode();
                k9.d dVar = k9.d.a;
                if (kotlin.jvm.internal.k.a(recommendCode, dVar.l0())) {
                    ((PosterView) O9(R.id.mPosterView01)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.m0())) {
                    ((PosterView) O9(R.id.mPosterView02)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.n0())) {
                    ((PosterView) O9(R.id.mPosterView03)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.o0())) {
                    ((PosterView) O9(R.id.mPosterView04)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.p0())) {
                    ((PosterView) O9(R.id.mPosterView05)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.q0())) {
                    ((PosterView) O9(R.id.mPosterView06)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.r0())) {
                    ((PosterView) O9(R.id.mPosterView07)).setRcmbData(recommendList);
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
        int i = R.id.mPosterView01;
        if (!((PosterView) O9(i)).hasFocus()) {
            ((PosterView) O9(i)).g(true);
        }
    }
}
