package wc;

import android.view.KeyEvent;
import android.view.View;
import com.common.utils.mark.home.KidsRooView;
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
public final class o extends e9.g<sc.y> implements qc.d {
    private boolean E0;
    public Map<Integer, View> G0 = new LinkedHashMap();
    private boolean F0 = true;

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

    private final void T9() {
        for (PosterView posterView : ud.j.c(new PosterView[]{(PosterView) O9(R.id.mPosterView01), (PosterView) O9(R.id.mPosterView02), (PosterView) O9(R.id.mPosterView03), (PosterView) O9(R.id.mPosterView04), (PosterView) O9(R.id.mPosterView05), (PosterView) O9(R.id.mPosterView06), (PosterView) O9(R.id.mPosterView07), (PosterView) O9(R.id.mPosterView08)})) {
            posterView.setOnClickListener(new m(this));
            posterView.setOnFocusChangeListener(new n(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U9(o oVar, View view) {
        kotlin.jvm.internal.k.f(oVar, "this$0");
        kotlin.jvm.internal.k.e(view, "view");
        oVar.R9(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V9(o oVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(oVar, "this$0");
        kotlin.jvm.internal.k.e(view, "v");
        FocusBorderView focusBorderView = (FocusBorderView) oVar.O9(R.id.mFocusBorderView);
        kotlin.jvm.internal.k.e(focusBorderView, "mFocusBorderView");
        oVar.G9(view, z, focusBorderView);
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
        return R.layout.fragment_kids;
    }

    private final void Q9() {
        ((sc.y) u9()).P3();
    }

    private final void R9(View view) {
        int id = view.getId();
        if (id == R.id.mPosterView01) {
            sc.y yVar = (sc.y) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList = ((PosterView) view).getContentList();
            k9.d dVar = k9.d.a;
            yVar.Z0(contentList, dVar.v(), "kids/" + dVar.W(), true);
            return;
        }
        if (id == R.id.mPosterView02) {
            sc.y yVar2 = (sc.y) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList2 = ((PosterView) view).getContentList();
            k9.d dVar2 = k9.d.a;
            yVar2.Z0(contentList2, dVar2.v(), "kids/" + dVar2.X(), true);
            return;
        }
        if (id == R.id.mPosterView03) {
            sc.y yVar3 = (sc.y) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList3 = ((PosterView) view).getContentList();
            k9.d dVar3 = k9.d.a;
            yVar3.Z0(contentList3, dVar3.v(), "kids/" + dVar3.Y(), true);
            return;
        }
        if (id == R.id.mPosterView04) {
            sc.y yVar4 = (sc.y) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList4 = ((PosterView) view).getContentList();
            k9.d dVar4 = k9.d.a;
            yVar4.Z0(contentList4, dVar4.v(), "kids/" + dVar4.Z(), true);
            return;
        }
        if (id == R.id.mPosterView05) {
            sc.y yVar5 = (sc.y) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList5 = ((PosterView) view).getContentList();
            k9.d dVar5 = k9.d.a;
            yVar5.Z0(contentList5, dVar5.v(), "kids/" + dVar5.a0(), true);
            return;
        }
        if (id == R.id.mPosterView06) {
            sc.y yVar6 = (sc.y) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList6 = ((PosterView) view).getContentList();
            k9.d dVar6 = k9.d.a;
            yVar6.Z0(contentList6, dVar6.v(), "kids/" + dVar6.b0(), true);
            return;
        }
        if (id == R.id.mPosterView07) {
            sc.y yVar7 = (sc.y) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList7 = ((PosterView) view).getContentList();
            k9.d dVar7 = k9.d.a;
            yVar7.Z0(contentList7, dVar7.v(), "kids/" + dVar7.c0(), true);
            return;
        }
        if (id == R.id.mPosterView08) {
            sc.y yVar8 = (sc.y) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList8 = ((PosterView) view).getContentList();
            k9.d dVar8 = k9.d.a;
            yVar8.Z0(contentList8, dVar8.v(), "kids/" + dVar8.d0(), true);
            return;
        }
        qc.c cVar = (qc.c) u9();
        kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
        qc.c.a.a(cVar, ((PosterView) view).getContentList(), k9.d.a.v(), "kids", false, 8, null);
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
        if (!((PosterView) O9(R.id.mPosterView01)).hasFocus() && !((PosterView) O9(R.id.mPosterView02)).hasFocus() && !((PosterView) O9(R.id.mPosterView07)).hasFocus()) {
            return false;
        }
        return true;
    }

    public boolean T2() {
        if (!H9()) {
            return false;
        }
        return ((KidsRooView) O9(R.id.mLayoutPoster)).requestFocus();
    }

    public boolean U4() {
        if (!H9() || ((KidsRooView) O9(R.id.mLayoutPoster)).getFocusedChild() == null) {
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
                if (kotlin.jvm.internal.k.a(recommendCode, dVar.W())) {
                    ((PosterView) O9(R.id.mPosterView01)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.X())) {
                    ((PosterView) O9(R.id.mPosterView02)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.Y())) {
                    ((PosterView) O9(R.id.mPosterView03)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.Z())) {
                    ((PosterView) O9(R.id.mPosterView04)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.a0())) {
                    ((PosterView) O9(R.id.mPosterView05)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.b0())) {
                    ((PosterView) O9(R.id.mPosterView06)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.c0())) {
                    ((PosterView) O9(R.id.mPosterView07)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.d0())) {
                    ((PosterView) O9(R.id.mPosterView08)).setRcmbData(recommendList);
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
