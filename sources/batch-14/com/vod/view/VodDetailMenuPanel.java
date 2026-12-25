package com.vod.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.e;
import androidx.fragment.app.o;
import com.titans.entity.CdnType;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$mipmap;
import com.vod.R$string;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.AssetData;
import core.request.result.SimpleProgramList;
import ee.p;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;
import yc.i0;
import yc.j0;
import yc.k0;
import yc.l0;
import yc.m0;
import yc.n0;
import yc.o0;
import yc.p0;
import yc.q0;
import yc.r0;
import yc.s0;
import yc.t0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VodDetailMenuPanel extends AutoLinearLayout {
    public static final a n = new a(null);
    private boolean a;
    private String b;
    private boolean c;
    private boolean d;
    private AssetData e;
    private Boolean f;
    private Boolean g;
    private Boolean h;
    private Boolean i;
    private Boolean j;
    private p<? super View, ? super Integer, t> k;
    private o l;
    public Map<Integer, View> m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    static final class b extends l implements ee.a<t> {
        b() {
            super(0);
        }

        public final void b() {
            VodDetailMenuPanel vodDetailMenuPanel = VodDetailMenuPanel.this;
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) vodDetailMenuPanel.o(R$id.mLayoutSubtitle);
            k.e(autoLinearLayout, "mLayoutSubtitle");
            vodDetailMenuPanel.O(autoLinearLayout);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    static final class c extends l implements ee.a<t> {
        c() {
            super(0);
        }

        public final void b() {
            VodDetailMenuPanel vodDetailMenuPanel = VodDetailMenuPanel.this;
            int i = R$id.mLayoutQuality;
            if (((AutoRelativeLayout) vodDetailMenuPanel.o(i)).getVisibility() == 0) {
                VodDetailMenuPanel vodDetailMenuPanel2 = VodDetailMenuPanel.this;
                AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) vodDetailMenuPanel2.o(i);
                k.e(autoRelativeLayout, "mLayoutQuality");
                vodDetailMenuPanel2.K(autoRelativeLayout);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VodDetailMenuPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        k.f(context, "context");
    }

    private final Activity t(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return t(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public View o(int i) {
        Map<Integer, View> map = this.m;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VodDetailMenuPanel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k.f(context, "context");
        this.m = new LinkedHashMap();
        this.b = "";
        if (isInEditMode()) {
            LayoutInflater.from(context).inflate(R$layout.layout_vod_detail_menu_panel, this);
            this.a = true;
        } else {
            this.l = ((androidx.appcompat.app.c) context).a4();
            new k.a(context).a(R$layout.layout_vod_detail_menu_panel, this, new l0(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(VodDetailMenuPanel vodDetailMenuPanel, View view) {
        k.f(vodDetailMenuPanel, "this$0");
        p<? super View, ? super Integer, t> pVar = vodDetailMenuPanel.k;
        if (pVar != null) {
            k.e(view, "it");
            pVar.invoke(view, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(VodDetailMenuPanel vodDetailMenuPanel, View view) {
        k.f(vodDetailMenuPanel, "this$0");
        p<? super View, ? super Integer, t> pVar = vodDetailMenuPanel.k;
        if (pVar != null) {
            k.e(view, "it");
            pVar.invoke(view, 6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(VodDetailMenuPanel vodDetailMenuPanel, View view) {
        k.f(vodDetailMenuPanel, "this$0");
        p<? super View, ? super Integer, t> pVar = vodDetailMenuPanel.k;
        if (pVar != null) {
            k.e(view, "it");
            pVar.invoke(view, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(VodDetailMenuPanel vodDetailMenuPanel, View view, boolean z) {
        k.f(vodDetailMenuPanel, "this$0");
        ((TextView) vodDetailMenuPanel.o(R$id.mTvFullScreen)).setSelected(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(VodDetailMenuPanel vodDetailMenuPanel, View view) {
        k.f(vodDetailMenuPanel, "this$0");
        p<? super View, ? super Integer, t> pVar = vodDetailMenuPanel.k;
        if (pVar != null) {
            k.e(view, "it");
            pVar.invoke(view, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(VodDetailMenuPanel vodDetailMenuPanel, View view) {
        k.f(vodDetailMenuPanel, "this$0");
        p<? super View, ? super Integer, t> pVar = vodDetailMenuPanel.k;
        if (pVar != null) {
            k.e(view, "it");
            pVar.invoke(view, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(VodDetailMenuPanel vodDetailMenuPanel, View view) {
        k.f(vodDetailMenuPanel, "this$0");
        p<? super View, ? super Integer, t> pVar = vodDetailMenuPanel.k;
        if (pVar != null) {
            k.e(view, "it");
            pVar.invoke(view, 5);
        }
    }

    private final void H() {
        if (this.c) {
            ((AutoLinearLayout) o(R$id.mLayoutSubscribe)).setVisibility(8);
            return;
        }
        AssetData assetData = this.e;
        if (k.a(CdnType.DIGITAL_TYPE_ICDN, assetData != null ? assetData.getHasSubscribe() : null)) {
            ((TextView) o(R$id.mTextSubscribe)).setText(getContext().getString(R$string.rm_subscription));
            ((ImageView) o(R$id.mImgSubscribe)).setImageResource(R$mipmap.icon_detail_subscribed);
        } else {
            ((TextView) o(R$id.mTextSubscribe)).setText(getContext().getString(R$string.subscription));
            ((ImageView) o(R$id.mImgSubscribe)).setImageResource(R$mipmap.icon_detail_subscribe);
        }
    }

    private final void I(View view) {
        ia.l.a aVar = ia.l.P0;
        if (aVar.a() || ((AutoLinearLayout) o(R$id.mLayoutDownload)).getVisibility() != 0 || aVar.b(ia.l.c.q)) {
            return;
        }
        aVar.c(true);
        ia.l lVar = new ia.l();
        lVar.ba(view);
        lVar.Z9(ia.l.b.e);
        lVar.Y9(bd.b.j(-50), bd.b.g(-30));
        lVar.X9(R$layout.layout_guide_vod_detail_download);
        view.postDelayed(new k0(lVar, this), 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(ia.l lVar, VodDetailMenuPanel vodDetailMenuPanel) {
        k.f(lVar, "$guideDialog");
        k.f(vodDetailMenuPanel, "this$0");
        Context context = vodDetailMenuPanel.getContext();
        k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        o oVarA4 = ((e) context).a4();
        k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
        lVar.B9(oVarA4, "GuideDialog");
        ia.l.P0.d(ia.l.c.q, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(View view) {
        ia.l.a aVar = ia.l.P0;
        if (aVar.a()) {
            return;
        }
        boolean zB0 = k2.a.a.a().b0();
        if (aVar.b(ia.l.c.p)) {
            if (zB0) {
                AutoLinearLayout autoLinearLayout = (AutoLinearLayout) o(R$id.mLayoutDownload);
                k.e(autoLinearLayout, "mLayoutDownload");
                I(autoLinearLayout);
                return;
            }
            return;
        }
        aVar.c(true);
        ia.l lVar = new ia.l();
        lVar.ba(view);
        lVar.Z9(ia.l.b.f);
        lVar.Y9(bd.b.j(100), bd.b.g(10));
        lVar.X9(R$layout.layout_guide_vod_play_quality);
        if (!zB0) {
            String string = getContext().getString(R$string.dialog_guide_ok);
            k.e(string, "context.getString(R.string.dialog_guide_ok)");
            lVar.V9(string);
        }
        if (zB0) {
            if (((AutoLinearLayout) o(R$id.mLayoutSubscribe)).getVisibility() == 0) {
                M();
            } else {
                AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) o(R$id.mLayoutDownload);
                k.e(autoLinearLayout2, "mLayoutDownload");
                I(autoLinearLayout2);
            }
        }
        view.postDelayed(new j0(lVar, this), 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(ia.l lVar, VodDetailMenuPanel vodDetailMenuPanel) {
        k.f(lVar, "$guideDialog");
        k.f(vodDetailMenuPanel, "this$0");
        Context context = vodDetailMenuPanel.getContext();
        k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        o oVarA4 = ((e) context).a4();
        k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
        lVar.B9(oVarA4, "GuideDialog");
        ia.l.P0.d(ia.l.c.p, true);
    }

    private final void M() {
        ia.l.a aVar = ia.l.P0;
        if (aVar.a()) {
            return;
        }
        if (this.i == null && k2.a.a.a().b0()) {
            return;
        }
        if (aVar.b(ia.l.c.a)) {
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) o(R$id.mLayoutSubtitle);
            k.e(autoLinearLayout, "mLayoutSubtitle");
            O(autoLinearLayout);
            return;
        }
        aVar.c(true);
        ia.l lVar = new ia.l();
        AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) o(R$id.mLayoutSubscribe);
        k.e(autoLinearLayout2, "mLayoutSubscribe");
        lVar.ba(autoLinearLayout2);
        lVar.Z9(ia.l.b.e);
        lVar.X9(R$layout.layout_guide_subscribe);
        lVar.Y9(bd.b.j(-20), 0);
        if (!aVar.b(ia.l.c.m)) {
            String string = getContext().getString(R$string.dialog_guide_next);
            k.e(string, "context.getString(R.string.dialog_guide_next)");
            lVar.V9(string);
        }
        lVar.aa(new b());
        ((ImageView) o(R$id.mImgSubscribe)).postDelayed(new i0(this, lVar), 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(VodDetailMenuPanel vodDetailMenuPanel, ia.l lVar) {
        o oVar;
        k.f(vodDetailMenuPanel, "this$0");
        k.f(lVar, "$guideDialog");
        if (vodDetailMenuPanel.s() || (oVar = vodDetailMenuPanel.l) == null) {
            return;
        }
        k.c(oVar);
        lVar.B9(oVar, "GuideDialog");
        ia.l.P0.d(ia.l.c.a, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(View view) {
        ia.l.a aVar = ia.l.P0;
        if (aVar.a()) {
            return;
        }
        if (aVar.b(ia.l.c.m)) {
            AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) o(R$id.mLayoutQuality);
            k.e(autoRelativeLayout, "mLayoutQuality");
            K(autoRelativeLayout);
            return;
        }
        aVar.c(true);
        ia.l lVar = new ia.l();
        lVar.ba(view);
        lVar.Z9(ia.l.b.e);
        lVar.Y9(bd.b.j(-30), bd.b.g(-30));
        lVar.X9(R$layout.layout_guide_vod_detail_subtitle);
        lVar.aa(new c());
        view.postDelayed(new t0(this, lVar), 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(VodDetailMenuPanel vodDetailMenuPanel, ia.l lVar) {
        o oVar;
        k.f(vodDetailMenuPanel, "this$0");
        k.f(lVar, "$guideDialog");
        if (vodDetailMenuPanel.s() || (oVar = vodDetailMenuPanel.l) == null) {
            return;
        }
        k.c(oVar);
        lVar.B9(oVar, "GuideDialog");
        ia.l.P0.d(ia.l.c.m, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(VodDetailMenuPanel vodDetailMenuPanel, View view, int i, ViewGroup viewGroup) {
        k.f(vodDetailMenuPanel, "this$0");
        k.f(view, "view");
        ViewGroup viewGroup2 = (ViewGroup) view;
        int childCount = viewGroup2.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup2.getChildAt(0);
            viewGroup2.removeViewAt(0);
            vodDetailMenuPanel.addView(childAt);
        }
        vodDetailMenuPanel.a = true;
        vodDetailMenuPanel.z();
        AssetData assetData = vodDetailMenuPanel.e;
        if (assetData != null) {
            vodDetailMenuPanel.x(assetData, vodDetailMenuPanel.b, vodDetailMenuPanel.c, vodDetailMenuPanel.d);
        }
        Boolean bool = vodDetailMenuPanel.f;
        if (bool != null) {
            vodDetailMenuPanel.setDownloadSelectState(bool.booleanValue());
        }
        Boolean bool2 = vodDetailMenuPanel.g;
        if (bool2 != null) {
            vodDetailMenuPanel.setFavoriteState(bool2.booleanValue());
        }
        Boolean bool3 = vodDetailMenuPanel.h;
        if (bool3 != null) {
            vodDetailMenuPanel.setSubscribeState(bool3.booleanValue());
        }
    }

    private final void setUpdateInfo(AssetData assetData) {
        if (k.a(this.b, "0")) {
            if (assetData.getUpdateCount() == assetData.getVolumnCount() || this.c) {
                ((AutoLinearLayout) o(R$id.mLayoutSubscribe)).setVisibility(8);
                return;
            } else {
                ((AutoLinearLayout) o(R$id.mLayoutSubscribe)).setVisibility(0);
                M();
                return;
            }
        }
        this.d = k.a(assetData.getContentType(), CdnType.DIGITAL_TYPE_ICDN);
        if (k.a(this.b, CdnType.DIGITAL_TYPE_ICDN) && this.d) {
            ((AutoLinearLayout) o(R$id.mLayoutSubscribe)).setVisibility(0);
            M();
        }
    }

    private final void v(AssetData assetData) {
        if (!k.a(this.b, CdnType.DIGITAL_TYPE_ICDN) || this.d || wa.b.d(assetData.getSimpleProgramList())) {
            return;
        }
        List<SimpleProgramList> simpleProgramList = assetData.getSimpleProgramList();
        k.c(simpleProgramList);
        if (k.a(simpleProgramList.get(0).getHasPositive(), "0")) {
            List<SimpleProgramList> simpleProgramList2 = assetData.getSimpleProgramList();
            k.c(simpleProgramList2);
            if (k.a(simpleProgramList2.get(0).getHasTrailer(), CdnType.DIGITAL_TYPE_ICDN)) {
                ((AutoLinearLayout) o(R$id.mLayoutSubscribe)).setVisibility(0);
                M();
            }
        }
    }

    private final void y() {
        ((AutoLinearLayout) o(R$id.mLayoutFavorite)).setVisibility(0);
        AssetData assetData = this.e;
        if (k.a(CdnType.DIGITAL_TYPE_ICDN, assetData != null ? assetData.getHasFavorite() : null)) {
            ((TextView) o(R$id.mTextFavorite)).setText(getContext().getString(R$string.remove_from_favorite));
            ((ImageView) o(R$id.mImgFavorite)).setImageResource(R$mipmap.icon_detail_favorited);
        } else {
            ((TextView) o(R$id.mTextFavorite)).setText(getContext().getString(R$string.detail_collect));
            ((ImageView) o(R$id.mImgFavorite)).setImageResource(R$mipmap.icon_detail_favorite);
        }
    }

    private final void z() {
        setShowDownload(this.i);
        int i = R$id.mLayoutFullscreen;
        ((AutoLinearLayout) o(i)).setOnClickListener(new m0(this));
        ((AutoLinearLayout) o(i)).setOnFocusChangeListener(new n0(this));
        ((AutoLinearLayout) o(R$id.mLayoutFavorite)).setOnClickListener(new o0(this));
        ((AutoLinearLayout) o(R$id.mLayoutDownload)).setOnClickListener(new p0(this));
        ((AutoLinearLayout) o(R$id.mLayoutSubscribe)).setOnClickListener(new q0(this));
        ((AutoLinearLayout) o(R$id.mLayoutSubtitle)).setOnClickListener(new r0(this));
        ((AutoRelativeLayout) o(R$id.mLayoutQuality)).setOnClickListener(new s0(this));
    }

    public final void setChildClickListener(p<? super View, ? super Integer, t> pVar) {
        k.f(pVar, "childClickListener");
        this.k = pVar;
    }

    public final void setShowDownload(Boolean bool) {
        this.i = bool;
        if (!this.a || bool == null) {
            return;
        }
        ((AutoLinearLayout) o(R$id.mLayoutDownload)).setVisibility((bool.booleanValue() && k2.a.a.a().b0() && !this.c) ? 0 : 8);
        if (((AutoLinearLayout) o(R$id.mLayoutSubscribe)).getVisibility() == 0) {
            M();
        }
    }

    public final void setShowQuality(Boolean bool) {
        this.j = bool;
        ve.b.a("VodDetailMenuPanel", "setShowQuality:" + bool);
        if (!this.a || bool == null) {
            return;
        }
        ve.b.a("VodDetailMenuPanel", "setShowQuality:" + bool);
        ((AutoRelativeLayout) o(R$id.mLayoutQuality)).setVisibility(bool.booleanValue() ? 0 : 8);
        if (((AutoLinearLayout) o(R$id.mLayoutSubscribe)).getVisibility() == 0) {
            M();
        }
    }

    public final boolean u() {
        if (this.a) {
            return ((AutoLinearLayout) o(R$id.mLayoutFullscreen)).hasFocus() || ((AutoLinearLayout) o(R$id.mLayoutSubtitle)).hasFocus() || ((AutoRelativeLayout) o(R$id.mLayoutQuality)).hasFocus() || ((AutoLinearLayout) o(R$id.mLayoutFavorite)).hasFocus();
        }
        return false;
    }

    public final void w(int i) {
        if (this.a) {
            ((AutoLinearLayout) o(R$id.mLayoutFullscreen)).requestFocus(i);
        }
    }

    public final void x(AssetData assetData, String str, boolean z, boolean z2) {
        k.f(assetData, "assetData");
        k.f(str, "type");
        this.e = assetData;
        this.b = str;
        this.c = z;
        this.d = z2;
        if (this.a) {
            setUpdateInfo(assetData);
            v(assetData);
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) o(R$id.mLayoutSubtitle);
            k.e(autoLinearLayout, "mLayoutSubtitle");
            O(autoLinearLayout);
            y();
            setShowDownload(this.i);
            H();
        }
    }

    private final boolean s() {
        Activity activityT = t(getContext());
        if (activityT != null) {
            return activityT.isFinishing();
        }
        return true;
    }

    public final void setDownloadSelectState(boolean z) {
        this.f = Boolean.valueOf(z);
        if (!this.a) {
            return;
        }
        ((AutoLinearLayout) o(R$id.mLayoutDownload)).setSelected(z);
    }

    public final void setFavoriteState(boolean z) {
        this.g = Boolean.valueOf(z);
        if (!this.a) {
            return;
        }
        if (z) {
            ((TextView) o(R$id.mTextFavorite)).setText(getContext().getString(R$string.remove_from_favorite));
            ((ImageView) o(R$id.mImgFavorite)).setImageResource(R$mipmap.icon_detail_favorited);
        } else {
            ((TextView) o(R$id.mTextFavorite)).setText(getContext().getString(R$string.detail_collect));
            ((ImageView) o(R$id.mImgFavorite)).setImageResource(R$mipmap.icon_detail_favorite);
        }
    }

    public final void setSubscribeState(boolean z) {
        this.h = Boolean.valueOf(z);
        if (!this.a) {
            return;
        }
        if (z) {
            ((TextView) o(R$id.mTextSubscribe)).setText(getContext().getString(R$string.rm_subscription));
            ((ImageView) o(R$id.mImgSubscribe)).setImageResource(R$mipmap.icon_detail_subscribed);
        } else {
            ((TextView) o(R$id.mTextSubscribe)).setText(getContext().getString(R$string.subscription));
            ((ImageView) o(R$id.mImgSubscribe)).setImageResource(R$mipmap.icon_detail_subscribe);
        }
    }

    public /* synthetic */ VodDetailMenuPanel(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
