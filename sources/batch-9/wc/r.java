package wc;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.advertlib.bean.AdInfo;
import com.common.utils.mark.home.MovieRooView;
import com.common.utils.mark.live.FocusBorderView;
import com.module.event.RecommendGetSucEvent;
import com.vod.R;
import com.vod.view.PosterView;
import core.request.result.ContentList;
import core.request.result.RecommendList;
import core.request.result.UserInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r extends e9.g<sc.y> implements qc.d {
    private boolean E0;
    public Map<Integer, View> G0 = new LinkedHashMap();
    private boolean F0 = true;

    private final void U9() {
        for (PosterView posterView : ud.j.c(new PosterView[]{(PosterView) O9(R.id.mPosterView01), (PosterView) O9(R.id.mPosterView02), (PosterView) O9(R.id.mPosterView03), (PosterView) O9(R.id.mPosterView04), (PosterView) O9(R.id.mPosterView05), (PosterView) O9(R.id.mPosterView06), (PosterView) O9(R.id.mPosterView07)})) {
            posterView.setOnClickListener(new p(this));
            posterView.setOnFocusChangeListener(new q(this));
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

    private final RecommendList P9(RecommendList recommendList) {
        String userIdentity;
        String hasPay;
        o0.o oVar = o0.o.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strE = m0.a.a.e();
        eb.e0 e0Var = eb.e0.a;
        UserInfo userInfoX = e0Var.x();
        String str = "1";
        if (userInfoX == null || (userIdentity = userInfoX.getUserIdentity()) == null) {
            userIdentity = "1";
        }
        UserInfo userInfoX2 = e0Var.x();
        if (userInfoX2 != null && (hasPay = userInfoX2.getHasPay()) != null) {
            str = hasPay;
        }
        List<AdInfo> listD = o0.o.D(oVar, contextG6, strE, userIdentity, false, str, 8, null);
        ArrayList arrayList = new ArrayList();
        if (wa.b.g(listD)) {
            String str2 = (String) l2.a.a.a(d9.b.d.a(), m2.h.a.l(), "");
            if (kotlin.jvm.internal.k.a(str2, "2")) {
                kotlin.jvm.internal.k.c(listD);
                for (AdInfo adInfo : listD) {
                    if (kotlin.jvm.internal.k.a("no", adInfo.is_dealer()) || kotlin.jvm.internal.k.a("default", adInfo.is_dealer())) {
                        if (me.l.h("picture", adInfo.getMedia_type(), true)) {
                            arrayList.add(PosterView.l.a(adInfo, m0.a.a.e()));
                            if (recommendList.getContentList() != null) {
                                List contentList = recommendList.getContentList();
                                kotlin.jvm.internal.k.c(contentList);
                                arrayList.addAll(contentList);
                            }
                        }
                    }
                }
            } else if (kotlin.jvm.internal.k.a(str2, "0")) {
                kotlin.jvm.internal.k.c(listD);
                for (AdInfo adInfo2 : listD) {
                    if (kotlin.jvm.internal.k.a("yes", adInfo2.is_dealer()) || kotlin.jvm.internal.k.a("default", adInfo2.is_dealer())) {
                        if (me.l.h("picture", adInfo2.getMedia_type(), true)) {
                            arrayList.add(PosterView.l.a(adInfo2, m0.a.a.e()));
                            if (recommendList.getContentList() != null) {
                                List contentList2 = recommendList.getContentList();
                                kotlin.jvm.internal.k.c(contentList2);
                                arrayList.addAll(contentList2);
                            }
                        }
                    }
                }
            }
        }
        if (wa.b.d(arrayList) && recommendList.getContentList() != null) {
            List contentList3 = recommendList.getContentList();
            kotlin.jvm.internal.k.c(contentList3);
            arrayList.addAll(contentList3);
        }
        return new RecommendList(recommendList.getRecommendCode(), recommendList.getScheduleName(), recommendList.getChangeSeconds(), arrayList, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V9(r rVar, View view) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        kotlin.jvm.internal.k.e(view, "view");
        rVar.S9(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W9(r rVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        kotlin.jvm.internal.k.e(view, "v");
        FocusBorderView focusBorderView = (FocusBorderView) rVar.O9(R.id.mFocusBorderView);
        kotlin.jvm.internal.k.e(focusBorderView, "mFocusBorderView");
        rVar.G9(view, z, focusBorderView);
    }

    /* JADX INFO: renamed from: Q9, reason: from bridge method before code generation */
    public sc.y w9() {
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.base.BaseActivity");
        return new sc.y((e9.a) eVarZ6, this);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i != 4 && (i != 19 || !T9())) {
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
            R9();
        }
    }

    public boolean v9() {
        return this.F0;
    }

    public int y9() {
        return R.layout.fragment_movies;
    }

    private final void R9() {
        ((sc.y) u9()).P3();
    }

    private final void S9(View view) {
        int id = view.getId();
        if (id == R.id.mPosterView01) {
            qc.c cVar = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList = ((PosterView) view).getContentList();
            k9.d dVar = k9.d.a;
            qc.c.a.a(cVar, contentList, dVar.x(), "movies/" + dVar.e0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView02) {
            qc.c cVar2 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList2 = ((PosterView) view).getContentList();
            k9.d dVar2 = k9.d.a;
            qc.c.a.a(cVar2, contentList2, dVar2.x(), "movies/" + dVar2.f0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView03) {
            qc.c cVar3 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList3 = ((PosterView) view).getContentList();
            k9.d dVar3 = k9.d.a;
            qc.c.a.a(cVar3, contentList3, dVar3.x(), "movies/" + dVar3.g0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView04) {
            qc.c cVar4 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList4 = ((PosterView) view).getContentList();
            k9.d dVar4 = k9.d.a;
            qc.c.a.a(cVar4, contentList4, dVar4.x(), "movies/" + dVar4.h0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView05) {
            qc.c cVar5 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList5 = ((PosterView) view).getContentList();
            k9.d dVar5 = k9.d.a;
            qc.c.a.a(cVar5, contentList5, dVar5.x(), "movies/" + dVar5.i0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView06) {
            qc.c cVar6 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList6 = ((PosterView) view).getContentList();
            k9.d dVar6 = k9.d.a;
            qc.c.a.a(cVar6, contentList6, dVar6.x(), "movies/" + dVar6.j0(), false, 8, null);
            return;
        }
        if (id == R.id.mPosterView07) {
            qc.c cVar7 = (qc.c) u9();
            kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
            ContentList contentList7 = ((PosterView) view).getContentList();
            k9.d dVar7 = k9.d.a;
            qc.c.a.a(cVar7, contentList7, dVar7.x(), "movies/" + dVar7.k0(), false, 8, null);
            return;
        }
        qc.c cVar8 = (qc.c) u9();
        kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type com.vod.view.PosterView");
        qc.c.a.a(cVar8, ((PosterView) view).getContentList(), k9.d.a.x(), "movies", false, 8, null);
    }

    public void I9() {
        super.I9();
        if (!((sc.y) u9()).L3()) {
            R9();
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

    public boolean T2() {
        if (!H9()) {
            return false;
        }
        return ((MovieRooView) O9(R.id.mLayoutPoster)).requestFocus();
    }

    public boolean T9() {
        if (!H9()) {
            return false;
        }
        if (!((PosterView) O9(R.id.mPosterView01)).hasFocus() && !((PosterView) O9(R.id.mPosterView06)).hasFocus() && !((PosterView) O9(R.id.mPosterView07)).hasFocus()) {
            return false;
        }
        return true;
    }

    public boolean U4() {
        View focusedChild;
        if (!H9()) {
            return false;
        }
        MovieRooView movieRooView = (MovieRooView) O9(R.id.mLayoutPoster);
        if (movieRooView != null) {
            focusedChild = movieRooView.getFocusedChild();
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
            this.E0 = z;
            for (RecommendList recommendList : arrayList) {
                String recommendCode = recommendList.getRecommendCode();
                k9.d dVar = k9.d.a;
                if (kotlin.jvm.internal.k.a(recommendCode, dVar.e0())) {
                    ((PosterView) O9(R.id.mPosterView01)).setRcmbData(P9(recommendList));
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.f0())) {
                    ((PosterView) O9(R.id.mPosterView02)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.g0())) {
                    ((PosterView) O9(R.id.mPosterView03)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.h0())) {
                    ((PosterView) O9(R.id.mPosterView04)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.i0())) {
                    ((PosterView) O9(R.id.mPosterView05)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.j0())) {
                    ((PosterView) O9(R.id.mPosterView06)).setRcmbData(recommendList);
                } else if (kotlin.jvm.internal.k.a(recommendCode, dVar.k0())) {
                    ((PosterView) O9(R.id.mPosterView07)).setRcmbData(recommendList);
                }
            }
        }
    }

    public void l9() {
        U9();
    }

    protected void o9() {
        super.o9();
        R9();
        int i = R.id.mPosterView01;
        if (!((PosterView) O9(i)).hasFocus()) {
            ((PosterView) O9(i)).g(true);
        }
    }
}
