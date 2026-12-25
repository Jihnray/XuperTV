package com.vod.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import ca.c0;
import com.module.view.VodSelectionView;
import com.open.leanback.widget.HorizontalGridView;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$string;
import com.zhy.autolayout.AutoFrameLayout;
import core.request.result.AssetData;
import core.request.result.AssetList;
import core.request.result.SameSeasonSeriesBean;
import core.request.result.SimpleProgramList;
import ee.l;
import ee.p;
import ia.y0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import mc.y2;
import td.t;
import ud.j;
import yc.w;
import yc.x;
import yc.y;
import yc.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VodDetailBottomScrollView extends NestedScrollView {
    private boolean C;
    private String D;
    private AssetData E;
    private int F;
    private int G;
    private p<? super Integer, ? super Boolean, t> H;
    private y2 I;
    private int J;
    private boolean K;
    private String L;
    private boolean V;
    private List<AssetList> W;
    private ee.a<t> d0;
    private l<? super String, t> e0;
    private Boolean f0;
    public Map<Integer, View> g0;

    public static final class a implements k.a.e {
        a() {
        }

        public void a(View view, int i, ViewGroup viewGroup) {
            k.f(view, "view");
            VodDetailBottomScrollView.this.addView(view);
            VodDetailBottomScrollView.this.q0();
            VodDetailBottomScrollView.this.C = true;
            AssetData assetData = VodDetailBottomScrollView.this.E;
            if (assetData != null) {
                VodDetailBottomScrollView vodDetailBottomScrollView = VodDetailBottomScrollView.this;
                vodDetailBottomScrollView.w0(assetData, vodDetailBottomScrollView.D, vodDetailBottomScrollView.L, vodDetailBottomScrollView.H);
            }
            if (VodDetailBottomScrollView.this.V) {
                VodDetailBottomScrollView vodDetailBottomScrollView2 = VodDetailBottomScrollView.this;
                vodDetailBottomScrollView2.y0(vodDetailBottomScrollView2.W, VodDetailBottomScrollView.this.J, VodDetailBottomScrollView.this.K);
            }
            Boolean bool = VodDetailBottomScrollView.this.f0;
            if (bool != null) {
                VodDetailBottomScrollView.this.setChildFocusable(bool.booleanValue());
            }
        }
    }

    public static final class b extends com.open.leanback.widget.a.f {
        public void b() {
        }

        b() {
        }

        public void a() {
            Context context = VodDetailBottomScrollView.this.getContext();
            k.e(context, "context");
            if (m0.e.a(context)) {
                return;
            }
            com.bumptech.glide.c.u(VodDetailBottomScrollView.this.getContext().getApplicationContext()).q();
        }

        public void c() {
            Context context = VodDetailBottomScrollView.this.getContext();
            k.e(context, "context");
            if (m0.e.a(context)) {
                return;
            }
            com.bumptech.glide.c.u(VodDetailBottomScrollView.this.getContext().getApplicationContext()).p();
        }
    }

    public static final class c implements VodSelectionView.b {
        c() {
        }

        public boolean a() {
            AutoFrameLayout autoFrameLayout = (AutoFrameLayout) VodDetailBottomScrollView.this.X(R$id.llSeanson);
            if (!(autoFrameLayout != null && autoFrameLayout.getVisibility() == 0)) {
                return false;
            }
            ((AutoFrameLayout) VodDetailBottomScrollView.this.X(R$id.flChoose)).requestFocus();
            return true;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<t> {
        final /* synthetic */ AssetData f;

        static final class a extends kotlin.jvm.internal.l implements p<Integer, SimpleProgramList, Boolean> {
            final /* synthetic */ VodDetailBottomScrollView e;
            final /* synthetic */ AssetData f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(VodDetailBottomScrollView vodDetailBottomScrollView, AssetData assetData) {
                super(2);
                this.e = vodDetailBottomScrollView;
                this.f = assetData;
            }

            public final Boolean b(int i, SimpleProgramList simpleProgramList) {
                boolean z;
                k.f(simpleProgramList, "simpleProgramList");
                if (this.e.F == i) {
                    p pVar = this.e.H;
                    if (pVar != null) {
                        pVar.invoke(Integer.valueOf(i), Boolean.FALSE);
                    }
                    z = true;
                } else {
                    int i2 = this.e.F;
                    List<SimpleProgramList> simpleProgramList2 = this.f.getSimpleProgramList();
                    k.c(simpleProgramList2);
                    if (i2 < simpleProgramList2.size()) {
                        p pVar2 = this.e.H;
                        if (pVar2 != null) {
                            pVar2.invoke(Integer.valueOf(i), Boolean.TRUE);
                        }
                        this.e.F = i;
                        ((VodSelectionView) this.e.X(R$id.mSelectionView)).F(this.e.F, simpleProgramList.getSeriesNumber());
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return b(((Number) obj).intValue(), (SimpleProgramList) obj2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(AssetData assetData) {
            super(0);
            this.f = assetData;
        }

        public final void b() {
            int i = VodDetailBottomScrollView.this.F;
            List<SimpleProgramList> simpleProgramList = this.f.getSimpleProgramList();
            k.c(simpleProgramList);
            if (i < simpleProgramList.size()) {
                VodSelectionView vodSelectionView = (VodSelectionView) VodDetailBottomScrollView.this.X(R$id.mSelectionView);
                int i2 = VodDetailBottomScrollView.this.F;
                List<SimpleProgramList> simpleProgramList2 = this.f.getSimpleProgramList();
                k.c(simpleProgramList2);
                vodSelectionView.F(i2, simpleProgramList2.get(VodDetailBottomScrollView.this.F).getSeriesNumber());
            }
            ((VodSelectionView) VodDetailBottomScrollView.this.X(R$id.mSelectionView)).setOnItemClickListener(new a(VodDetailBottomScrollView.this, this.f));
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements l<SameSeasonSeriesBean, t> {
        f() {
            super(1);
        }

        public final void b(SameSeasonSeriesBean sameSeasonSeriesBean) {
            k.f(sameSeasonSeriesBean, "it");
            VodDetailBottomScrollView.this.L = sameSeasonSeriesBean.getContentId();
            l lVar = VodDetailBottomScrollView.this.e0;
            if (lVar != null) {
                lVar.invoke(sameSeasonSeriesBean.getContentId());
            }
            ((VodSelectionView) VodDetailBottomScrollView.this.X(R$id.mSelectionView)).B();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((SameSeasonSeriesBean) obj);
            return t.a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VodDetailBottomScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        k.f(context, "context");
    }

    public View X(int i) {
        Map<Integer, View> map = this.g0;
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

    /* JADX WARN: Code duplicated, block: B:12:0x003a */
    /* JADX WARN: Code duplicated, block: B:14:0x0040 */
    /* JADX WARN: Code duplicated, block: B:15:0x0045 */
    /* JADX WARN: Code duplicated, block: B:42:0x0168 */
    public final void w0(AssetData assetData, String str, String str2, p<? super Integer, ? super Boolean, t> pVar) {
        List<SameSeasonSeriesBean> sameSeasonSeriesList;
        int size;
        k.f(assetData, "assetData");
        k.f(str, "type");
        k.f(str2, "contentId");
        this.E = assetData;
        this.D = str;
        this.L = str2;
        this.H = pVar;
        if (this.C) {
            if (k.a(str, "0")) {
                List<SimpleProgramList> simpleProgramList = assetData.getSimpleProgramList();
                if ((simpleProgramList != null ? simpleProgramList.size() : 0) <= 1) {
                    sameSeasonSeriesList = assetData.getSameSeasonSeriesList();
                    if (sameSeasonSeriesList != null) {
                        size = sameSeasonSeriesList.size();
                    } else {
                        size = 0;
                    }
                    if (size <= 1) {
                        int i = R$id.mSelectionView;
                        ((VodSelectionView) X(i)).setOffset(false);
                        ((AutoFrameLayout) X(R$id.flChoose)).setVisibility(8);
                        ((VodSelectionView) X(i)).setVisibility(8);
                        return;
                    }
                }
            } else {
                sameSeasonSeriesList = assetData.getSameSeasonSeriesList();
                if (sameSeasonSeriesList != null) {
                    size = sameSeasonSeriesList.size();
                } else {
                    size = 0;
                }
                if (size <= 1) {
                    int i2 = R$id.mSelectionView;
                    ((VodSelectionView) X(i2)).setOffset(false);
                    ((AutoFrameLayout) X(R$id.flChoose)).setVisibility(8);
                    ((VodSelectionView) X(i2)).setVisibility(8);
                    return;
                }
            }
            ((AutoFrameLayout) X(R$id.flChoose)).setVisibility(0);
            List<SameSeasonSeriesBean> sameSeasonSeriesList2 = assetData.getSameSeasonSeriesList();
            if ((sameSeasonSeriesList2 != null ? sameSeasonSeriesList2.size() : 0) > 1) {
                List<SameSeasonSeriesBean> sameSeasonSeriesList3 = assetData.getSameSeasonSeriesList();
                k.c(sameSeasonSeriesList3);
                Collections.sort(sameSeasonSeriesList3, new z(d.e));
                ((AutoFrameLayout) X(R$id.llSeanson)).setVisibility(0);
                ((TextView) X(R$id.mTvChoose)).setVisibility(8);
                ((VodSelectionView) X(R$id.mSelectionView)).setOffset(true);
                List<SameSeasonSeriesBean> sameSeasonSeriesList4 = assetData.getSameSeasonSeriesList();
                if (sameSeasonSeriesList4 != null) {
                    int i3 = 0;
                    for (Object obj : sameSeasonSeriesList4) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            j.l();
                        }
                        SameSeasonSeriesBean sameSeasonSeriesBean = (SameSeasonSeriesBean) obj;
                        if (k.a(this.L, sameSeasonSeriesBean.getContentId())) {
                            this.G = i3;
                            ((TextView) X(R$id.tvSeanson)).setText(n0(R$string.detail_season, Integer.valueOf(sameSeasonSeriesBean.getSeasonNumber())));
                        }
                        i3 = i4;
                    }
                }
            } else {
                ((AutoFrameLayout) X(R$id.llSeanson)).setVisibility(8);
                ((VodSelectionView) X(R$id.mSelectionView)).setOffset(false);
            }
            List<SimpleProgramList> simpleProgramList2 = assetData.getSimpleProgramList();
            if ((simpleProgramList2 != null ? simpleProgramList2.size() : 0) <= 1) {
                ((VodSelectionView) X(R$id.mSelectionView)).setVisibility(8);
                return;
            }
            int i5 = R$id.mSelectionView;
            ((VodSelectionView) X(i5)).setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            VodSelectionView vodSelectionView = (VodSelectionView) X(i5);
            k.e(vodSelectionView, "mSelectionView");
            v2.a.a(layoutParams, vodSelectionView);
            layoutParams.topMargin = bd.b.g(60);
            layoutParams.leftMargin = bd.b.g(90);
            layoutParams.bottomMargin = bd.b.g(7);
            ((TextView) X(R$id.mTextRelated)).setLayoutParams(layoutParams);
            VodSelectionView vodSelectionView2 = (VodSelectionView) X(i5);
            List<SimpleProgramList> simpleProgramList3 = assetData.getSimpleProgramList();
            k.c(simpleProgramList3);
            vodSelectionView2.H((ArrayList) simpleProgramList3, new e(assetData));
        }
    }

    static final class d extends kotlin.jvm.internal.l implements p<SameSeasonSeriesBean, SameSeasonSeriesBean, Integer> {
        public static final d e = new d();

        d() {
            super(2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Integer invoke(SameSeasonSeriesBean sameSeasonSeriesBean, SameSeasonSeriesBean sameSeasonSeriesBean2) {
            return Integer.valueOf(sameSeasonSeriesBean2.getSeasonNumber() - sameSeasonSeriesBean.getSeasonNumber());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VodDetailBottomScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k.f(context, "context");
        this.g0 = new LinkedHashMap();
        this.D = "";
        this.G = -1;
        this.L = "";
        if (!isInEditMode()) {
            new k.a(context).a(R$layout.layout_vod_detail_bottom_panel, this, new a());
            return;
        }
        LayoutInflater.from(context).inflate(R$layout.layout_vod_detail_bottom_panel, (ViewGroup) this, true);
        this.C = true;
        q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0() {
        this.I = new y2(this.d0);
        int i = R$id.mGridRelated;
        ((HorizontalGridView) X(i)).setAdapter(this.I);
        HorizontalGridView horizontalGridView = (HorizontalGridView) X(i);
        k.e(horizontalGridView, "mGridRelated");
        c0.p(horizontalGridView, false, true, null, 4, null);
        ((HorizontalGridView) X(i)).setOnScrollChangeListener(new b());
        ((HorizontalGridView) X(i)).setOnKeyInterceptListener(new w(this));
        int i2 = R$id.llSeanson;
        ((AutoFrameLayout) X(i2)).setOnKeyListener(new x(this));
        ((AutoFrameLayout) X(i2)).setOnClickListener(new y(this));
        ((VodSelectionView) X(R$id.mSelectionView)).setFocusListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r0(VodDetailBottomScrollView vodDetailBottomScrollView, KeyEvent keyEvent) {
        k.f(vodDetailBottomScrollView, "this$0");
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 19 || vodDetailBottomScrollView.getScrollY() <= 0) {
            return false;
        }
        vodDetailBottomScrollView.scrollTo(0, 0);
        int i = R$id.mSelectionView;
        if (((VodSelectionView) vodDetailBottomScrollView.X(i)).getVisibility() == 0) {
            ((VodSelectionView) vodDetailBottomScrollView.X(i)).requestFocus(33);
        } else {
            int i2 = R$id.flChoose;
            if (((AutoFrameLayout) vodDetailBottomScrollView.X(i2)).getVisibility() == 0) {
                int i3 = R$id.llSeanson;
                if (((AutoFrameLayout) vodDetailBottomScrollView.X(i3)).getVisibility() == 0) {
                    ((AutoFrameLayout) vodDetailBottomScrollView.X(i3)).requestFocus();
                } else {
                    ((AutoFrameLayout) vodDetailBottomScrollView.X(i2)).requestFocus(33);
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s0(VodDetailBottomScrollView vodDetailBottomScrollView, View view, int i, KeyEvent keyEvent) {
        k.f(vodDetailBottomScrollView, "this$0");
        if (keyEvent.getAction() == 0 && i == 20) {
            int i2 = R$id.mSelectionView;
            if (((VodSelectionView) vodDetailBottomScrollView.X(i2)).getVisibility() == 0) {
                ((VodSelectionView) vodDetailBottomScrollView.X(i2)).z();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(VodDetailBottomScrollView vodDetailBottomScrollView, View view) {
        k.f(vodDetailBottomScrollView, "this$0");
        vodDetailBottomScrollView.z0();
    }

    public static /* synthetic */ void v0(VodDetailBottomScrollView vodDetailBottomScrollView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        vodDetailBottomScrollView.u0(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int x0(p pVar, Object obj, Object obj2) {
        k.f(pVar, "$tmp0");
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    private final void z0() {
        Context context = getContext();
        k.e(context, "context");
        y0 y0Var = new y0(context);
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) X(R$id.llSeanson);
        k.e(autoFrameLayout, "llSeanson");
        AssetData assetData = this.E;
        List<SameSeasonSeriesBean> sameSeasonSeriesList = assetData != null ? assetData.getSameSeasonSeriesList() : null;
        int i = this.G;
        ImageView imageView = (ImageView) X(R$id.ivArrow);
        k.e(imageView, "ivArrow");
        y0Var.c(autoFrameLayout, sameSeasonSeriesList, i, imageView, new f());
    }

    public final int getPlayIndex() {
        return this.F;
    }

    public final Boolean o0() {
        if (!this.C || ((HorizontalGridView) X(R$id.mGridRelated)).getFocusedChild() == null) {
            return null;
        }
        int i = R$id.mSelectionView;
        if (((VodSelectionView) X(i)).getVisibility() == 0) {
            ((VodSelectionView) X(i)).requestFocus(33);
            return Boolean.TRUE;
        }
        int i2 = R$id.llSeanson;
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) X(i2);
        if (autoFrameLayout != null && autoFrameLayout.getVisibility() == 0) {
            AutoFrameLayout autoFrameLayout2 = (AutoFrameLayout) X(R$id.flChoose);
            if (autoFrameLayout2 != null && autoFrameLayout2.getVisibility() == 0) {
                ((AutoFrameLayout) X(i2)).requestFocus(33);
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public final boolean p0() {
        if (!this.C) {
            return false;
        }
        AutoFrameLayout autoFrameLayout = (AutoFrameLayout) X(R$id.llSeanson);
        if (autoFrameLayout != null && autoFrameLayout.getVisibility() == 0) {
            int i = R$id.flChoose;
            AutoFrameLayout autoFrameLayout2 = (AutoFrameLayout) X(i);
            if (autoFrameLayout2 != null && autoFrameLayout2.getVisibility() == 0) {
                ((AutoFrameLayout) X(i)).requestFocus(130);
                return true;
            }
        }
        int i2 = R$id.mSelectionView;
        if (((VodSelectionView) X(i2)).getVisibility() != 0) {
            return false;
        }
        ((VodSelectionView) X(i2)).requestFocus(130);
        return true;
    }

    public final void setSelectSeaonListener(l<? super String, t> lVar) {
        k.f(lVar, "selecteSeaonListener");
        this.e0 = lVar;
    }

    public final void setStartNewVodAtyListener(ee.a<t> aVar) {
        k.f(aVar, "startNewVodAtyListener");
        this.d0 = aVar;
    }

    public final void u0(int i, boolean z) {
        this.F = i;
        if (z || !this.C) {
            return;
        }
        VodSelectionView vodSelectionView = (VodSelectionView) X(R$id.mSelectionView);
        k.e(vodSelectionView, "mSelectionView");
        VodSelectionView.G(vodSelectionView, this.F, 0, 2, null);
    }

    public final void y0(List<AssetList> list, int i, boolean z) {
        this.W = list;
        this.J = i;
        this.K = z;
        this.V = true;
        if (this.C) {
            y2 y2Var = this.I;
            if (y2Var != null) {
                y2Var.w(i);
            }
            y2 y2Var2 = this.I;
            if (y2Var2 != null) {
                y2Var2.x(z);
            }
            if (list == null) {
                ((HorizontalGridView) X(R$id.mGridRelated)).setVisibility(8);
                ((TextView) X(R$id.mTextNoRelatedTip)).setVisibility(0);
                return;
            }
            ((HorizontalGridView) X(R$id.mGridRelated)).setVisibility(0);
            y2 y2Var3 = this.I;
            if (y2Var3 != null) {
                y2Var3.n(list);
            }
        }
    }

    private final String n0(int i, Object... objArr) {
        String string = getContext().getString(i, Arrays.copyOf(objArr, objArr.length));
        k.e(string, "context.getString(resId, *formatArgs)");
        return string;
    }

    public final void setChildFocusable(boolean z) {
        this.f0 = Boolean.valueOf(z);
        if (!this.C) {
            return;
        }
        if (z) {
            int i = R$id.mGridRelated;
            ((HorizontalGridView) X(i)).setDescendantFocusability(262144);
            ((HorizontalGridView) X(i)).setFocusable(true);
            int i2 = R$id.mSelectionView;
            ((VodSelectionView) X(i2)).setDescendantFocusability(262144);
            ((VodSelectionView) X(i2)).setFocusable(true);
            ((AutoFrameLayout) X(R$id.llSeanson)).setFocusable(true);
            return;
        }
        int i3 = R$id.mGridRelated;
        ((HorizontalGridView) X(i3)).setDescendantFocusability(393216);
        ((HorizontalGridView) X(i3)).setFocusable(false);
        int i4 = R$id.mSelectionView;
        ((VodSelectionView) X(i4)).setDescendantFocusability(393216);
        ((VodSelectionView) X(i4)).setFocusable(false);
        ((AutoFrameLayout) X(R$id.llSeanson)).setFocusable(false);
    }

    public /* synthetic */ VodDetailBottomScrollView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
