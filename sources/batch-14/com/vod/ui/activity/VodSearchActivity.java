package com.vod.ui.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.o;
import androidx.recyclerview.widget.RecyclerView;
import ca.c0;
import ca.p1;
import ca.y;
import com.module.R;
import com.module.view.HorizontalNavBar;
import com.module.view.LeftkeybordView;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.titans.entity.CdnType;
import com.vod.R$color;
import com.vod.R$id;
import com.vod.R$layout;
import com.widget.custom.CustomViewPager;
import core.request.result.AssetList;
import core.request.result.ChildColumn;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.PersonDetailInfo;
import core.request.result.UserInfo;
import eb.e0;
import ia.t0;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import mc.c1;
import mc.q2;
import mc.v2;
import me.jessyan.autosize.utils.AutoSizeUtils;
import pc.q;
import pc.r;
import rc.h0;
import td.t;
import uc.x1;
import uc.y1;
import uc.z1;
import wc.l;
import wc.o1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VodSearchActivity extends com.module.basemvp.a<q> implements r, t0, l {
    public static final a d0 = new a(null);
    private ChildColumn H;
    private int J;
    private List<AssetList> K;
    private View L;
    private v2 V;
    private ViewGroup W;
    public Map<Integer, View> Z = new LinkedHashMap();
    private final String F = "VodSearchActivity";
    private String G = k9.d.a.x();
    private int I = -1;
    private final td.f X = td.g.a(c.e);
    private String Y = "";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ AssetList e;
        final /* synthetic */ VodSearchActivity f;
        final /* synthetic */ boolean g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AssetList assetList, VodSearchActivity vodSearchActivity, boolean z) {
            super(1);
            this.e = assetList;
            this.f = vodSearchActivity;
            this.g = z;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            intent.putExtra("extra_play_type", CdnType.DIGITAL_TYPE_ICDN);
            intent.putExtra("extra_type", this.e.getType());
            if (this.f.o6() != null) {
                ChildColumn childColumnO6 = this.f.o6();
                intent.putExtra("extra_column_id", childColumnO6 != null ? Integer.valueOf(childColumnO6.getId()) : null);
            }
            intent.putExtra("extra_content_id", this.e.getContentId());
            intent.putExtra("extra_restrict", false);
            intent.putExtra("extra_umeng_event_key", p1.c.a.f());
            intent.putExtra("extra_ts", k.a(this.e.getContentType(), CdnType.DIGITAL_TYPE_ICDN));
            if (this.g) {
                Intent intentPutExtra = intent.putExtra("extra_play_entrance", "hotSearch");
                k.e(intentPutExtra, "{\n                intent…hotSearch\")\n            }");
                return intentPutExtra;
            }
            Intent intentPutExtra2 = intent.putExtra("extra_play_entrance", "search");
            k.e(intentPutExtra2, "{\n                intent…, \"search\")\n            }");
            return intentPutExtra2;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<q2> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final q2 invoke() {
            return new q2(R$layout.item_vod_program_new_search_list);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        final /* synthetic */ PersonDetailInfo e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(PersonDetailInfo personDetailInfo) {
            super(1);
            this.e = personDetailInfo;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "intent");
            intent.putExtra("extra_detail", this.e);
            Intent intentPutExtra = intent.putExtra("extra_has_detail", true);
            k.e(intentPutExtra, "intent.putExtra(ActorDet…y.EXTRA_HAS_DETAIL, true)");
            return intentPutExtra;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<String, t> {
        e() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return t.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(VodSearchActivity vodSearchActivity, String str) {
            k.f(vodSearchActivity, "this$0");
            k.f(str, "$it");
            int selectedIndex = ((HorizontalNavBar) vodSearchActivity.X5(R$id.mHnbSearchNavBar)).getSelectedIndex();
            if (selectedIndex > -1) {
                v2 v2Var = vodSearchActivity.V;
                if ((v2Var != null ? v2Var.getCount() : 0) > selectedIndex) {
                    v2 v2Var2 = vodSearchActivity.V;
                    Fragment fragmentA = v2Var2 != null ? v2Var2.a(selectedIndex) : null;
                    k.d(fragmentA, "null cannot be cast to non-null type com.vod.ui.fragment.BaseVodSearchResultFrag<*>");
                    ((wc.d) fragmentA).G9(str);
                }
            }
        }

        public final void invoke(final String str) {
            k.f(str, "it");
            VodSearchActivity.this.t6().d();
            VodSearchActivity.this.Y = str;
            if (str.length() == 0) {
                ((VerticalGridView) VodSearchActivity.this.X5(R$id.searchGridview)).setAdapter(VodSearchActivity.this.t6());
                VodSearchActivity.this.q6();
                ((LinearLayout) VodSearchActivity.this.X5(R$id.mAllHotSearchPanel)).setVisibility(0);
                ViewGroup viewGroup = VodSearchActivity.this.W;
                if (viewGroup == null) {
                    return;
                }
                viewGroup.setVisibility(8);
                return;
            }
            VodSearchActivity.this.y6(str);
            ((LinearLayout) VodSearchActivity.this.X5(R$id.mAllHotSearchPanel)).setVisibility(8);
            ViewGroup viewGroup2 = VodSearchActivity.this.W;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            ViewGroup viewGroup3 = VodSearchActivity.this.W;
            if (viewGroup3 != null) {
                final VodSearchActivity vodSearchActivity = VodSearchActivity.this;
                viewGroup3.post(new Runnable() { // from class: com.vod.ui.activity.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        VodSearchActivity.e.d(vodSearchActivity, str);
                    }
                });
            }
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.a<t> {
        f() {
            super(0);
        }

        public final void b() {
            VodSearchActivity.this.D6();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.a<Boolean> {
        g() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke() {
            ViewGroup viewGroup = VodSearchActivity.this.W;
            boolean z = true;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                ((HorizontalNavBar) VodSearchActivity.this.X5(R$id.mHnbSearchNavBar)).h();
            } else if (((LinearLayout) VodSearchActivity.this.X5(R$id.mAllHotSearchPanel)).getVisibility() != 0) {
                z = false;
            } else if (VodSearchActivity.this.t6().getItemCount() > 0) {
                ((VerticalGridView) VodSearchActivity.this.X5(R$id.searchGridview)).requestFocus();
            }
            return Boolean.valueOf(z);
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.a<Boolean> {
        h() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke() {
            ViewGroup viewGroup = VodSearchActivity.this.W;
            boolean z = true;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                VodSearchActivity vodSearchActivity = VodSearchActivity.this;
                int i = R$id.mHnbSearchNavBar;
                int selectedIndex = ((HorizontalNavBar) vodSearchActivity.X5(i)).getSelectedIndex();
                if (selectedIndex < 0) {
                    ((HorizontalNavBar) VodSearchActivity.this.X5(i)).h();
                    return Boolean.TRUE;
                }
                v2 v2Var = VodSearchActivity.this.V;
                Fragment fragmentA = v2Var != null ? v2Var.a(selectedIndex) : null;
                k.d(fragmentA, "null cannot be cast to non-null type com.vod.ui.fragment.BaseVodSearchResultFrag<*>");
                if (!((wc.d) fragmentA).F9()) {
                    ((HorizontalNavBar) VodSearchActivity.this.X5(i)).h();
                }
            } else if (((LinearLayout) VodSearchActivity.this.X5(R$id.mAllHotSearchPanel)).getVisibility() != 0) {
                z = false;
            } else if (VodSearchActivity.this.t6().getItemCount() > 0) {
                ((VerticalGridView) VodSearchActivity.this.X5(R$id.searchGridview)).requestFocus();
            }
            return Boolean.valueOf(z);
        }
    }

    public static final class i extends RecyclerView.u {
        i() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            k.f(recyclerView, "recyclerView");
            if (m0.e.a(VodSearchActivity.this.H4())) {
                return;
            }
            if (i == 0) {
                com.bumptech.glide.c.u(VodSearchActivity.this.H4().getApplicationContext()).q();
            } else if (i == 1 || i == 2) {
                com.bumptech.glide.c.u(VodSearchActivity.this.H4().getApplicationContext()).p();
            }
        }
    }

    public static final class j implements c1 {
        j() {
        }

        @Override // mc.c1
        public boolean a(View view, int i, KeyEvent keyEvent, c9.g gVar) {
            k.f(view, "v");
            k.f(keyEvent, "event");
            k.f(gVar, "holder");
            if (keyEvent.getAction() == 0 && i == 22) {
                if (gVar.getAdapterPosition() % 5 != 4) {
                    return false;
                }
                ((VerticalGridView) VodSearchActivity.this.X5(R$id.searchGridview)).setSelectedPosition(gVar.getAdapterPosition() + 1);
                return true;
            }
            if (keyEvent.getAction() == 0 && i == 19) {
                if (gVar.getAdapterPosition() >= 5) {
                    return false;
                }
                ((TextView) VodSearchActivity.this.X5(R$id.llRefresh)).requestFocus();
                return true;
            }
            if (keyEvent.getAction() != 0 || i != 21 || gVar.getAdapterPosition() % 5 != 0) {
                return false;
            }
            ((LeftkeybordView) VodSearchActivity.this.X5(R$id.leftKeybord)).i();
            return true;
        }

        @Override // mc.c1
        public void b(AssetList assetList, int i) {
            k.f(assetList, "data");
            VodSearchActivity.this.m6(assetList, true);
        }
    }

    public View X5(int i2) {
        Map<Integer, View> map = this.Z;
        View view = map.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i2);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    @Override // ia.t0
    public boolean g1(int i2) {
        return true;
    }

    @Override // ia.t0
    public boolean n3(int i2) {
        return true;
    }

    @Override // pc.r
    public void s(String str, int i2) {
        k.f(str, "errCode");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A6(VodSearchActivity vodSearchActivity, View view) {
        k.f(vodSearchActivity, "this$0");
        ((q) vodSearchActivity.h5()).r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l6(VodSearchActivity vodSearchActivity) {
        k.f(vodSearchActivity, "this$0");
        ((LeftkeybordView) vodSearchActivity.X5(R$id.leftKeybord)).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m6(AssetList assetList, boolean z) {
        y.d(y.a, H4(), VodDetailsActivity.class, null, new b(assetList, this, z), 2, null);
    }

    static /* synthetic */ void n6(VodSearchActivity vodSearchActivity, AssetList assetList, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        vodSearchActivity.m6(assetList, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q6() {
        if (this.K == null) {
            ((q) h5()).r0();
            return;
        }
        d();
        List<AssetList> list = this.K;
        this.J = list != null ? list.size() : 0;
        ((TextView) X5(R$id.tvTotalText)).setVisibility(0);
        ((TextView) X5(R$id.llRefresh)).setVisibility(0);
        int i2 = R$id.tvMovelistNumb;
        ((TextView) X5(i2)).setVisibility(0);
        ((TextView) X5(i2)).setText(String.valueOf(this.J));
        t6().l(this.K);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q2 t6() {
        return (q2) this.X.getValue();
    }

    private final void v6() {
        String email;
        GetAuthInfoResultData data;
        String userType;
        e0 e0Var = e0.a;
        UserInfo userInfoX = e0Var.x();
        String str = "";
        if (userInfoX == null || (email = userInfoX.getEmail()) == null) {
            email = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("http://");
        sb.append(k9.d.a.o());
        sb.append("/#/feedback?appId=");
        sb.append(k2.a.a.a().j(H4()));
        sb.append("&userId=");
        sb.append(e0Var.o());
        sb.append("&lang=");
        sb.append(m2.i.b());
        sb.append("&appVersion=");
        sb.append(m2.c.l(H4()));
        sb.append("&email=");
        sb.append(email);
        sb.append("&tvType=1&userType=");
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        if (getAuthInfoResultG != null && (data = getAuthInfoResultG.getData()) != null && (userType = data.getUserType()) != null) {
            str = userType;
        }
        sb.append(str);
        sb.append("&timeStamp=");
        sb.append(new Date().getTime());
        ((q) h5()).m(sb.toString());
    }

    private final void w6() {
        if (this.L != null) {
            return;
        }
        View viewInflate = ((ViewStub) X5(R$id.flSearchFeedback)).inflate();
        this.L = viewInflate;
        if (viewInflate != null) {
            viewInflate.setOnKeyListener(new z1(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x6(VodSearchActivity vodSearchActivity, View view, int i2, KeyEvent keyEvent) {
        k.f(vodSearchActivity, "this$0");
        if (i2 != 4) {
            return true;
        }
        View view2 = vodSearchActivity.L;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        ((LeftkeybordView) vodSearchActivity.X5(R$id.leftKeybord)).getFeedbackView().requestFocus();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y6(String str) {
        if (this.W != null) {
            return;
        }
        View viewInflate = ((ViewStub) X5(R$id.mVsSearchResult)).inflate();
        k.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.W = (ViewGroup) viewInflate;
        int i2 = R$id.mVpSearchResult;
        ((CustomViewPager) X5(i2)).setScrollable(false);
        o oVarA4 = a4();
        k.e(oVarA4, "supportFragmentManager");
        this.V = new v2(oVarA4);
        ArrayList arrayList = new ArrayList();
        o1 o1Var = new o1();
        o1Var.N9(this);
        arrayList.add(o1Var);
        wc.y yVar = new wc.y();
        yVar.N9(this);
        arrayList.add(yVar);
        v2 v2Var = this.V;
        k.c(v2Var);
        v2Var.d(arrayList);
        ((CustomViewPager) X5(i2)).setAdapter(this.V);
        int i3 = R$id.mHnbSearchNavBar;
        ((HorizontalNavBar) X5(i3)).setOnNavListener(this);
        ((HorizontalNavBar) X5(i3)).setNavData(arrayList);
    }

    private final void z6() {
        int i2 = R$id.leftKeybord;
        ((LeftkeybordView) X5(i2)).setTextChangeListener(new e());
        ((LeftkeybordView) X5(i2)).setFeedbackClickListener(new f());
        ((LeftkeybordView) X5(i2)).setInputRightKeyListener(new g());
        ((LeftkeybordView) X5(i2)).setSearchRightKeyListener(new h());
        int i3 = R$id.searchGridview;
        VerticalGridView verticalGridView = (VerticalGridView) X5(i3);
        k.e(verticalGridView, "searchGridview");
        c0.p(verticalGridView, true, false, null, 6, null);
        ((VerticalGridView) X5(i3)).addOnScrollListener(new i());
        ((TextView) X5(R$id.llRefresh)).setOnClickListener(new y1(this));
        t6().w(new j());
    }

    @Override // wc.l
    public void B0(String str) {
        k.f(str, "errCode");
        com.module.basemvp.a.F5(this, str, true, null, null, null, null, null, 124, null);
    }

    public void B6(int i2) {
        this.I = i2;
    }

    @Override // ia.t0
    public View C1(int i2, Object obj) {
        k.f(obj, "data");
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.layout_vod_search_nav, (ViewGroup) null);
        k.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        TextView textView = (TextView) viewGroup.findViewById(R$id.mTvNav);
        TextView textView2 = (TextView) viewGroup.findViewById(R$id.mTvNum);
        v2 v2Var = this.V;
        Fragment fragmentA = v2Var != null ? v2Var.a(i2) : null;
        k.d(fragmentA, "null cannot be cast to non-null type com.vod.ui.fragment.BaseVodSearchResultFrag<*>");
        k.e(textView, "tvNav");
        k.e(textView2, "tvNum");
        ((wc.d) fragmentA).E9(textView, textView2);
        return viewGroup;
    }

    public void C6(String str) {
        k.f(str, "<set-?>");
        this.G = str;
    }

    @Override // wc.l
    public void D0() {
        ((LeftkeybordView) X5(R$id.leftKeybord)).i();
    }

    @Override // wc.l
    public void H2(AssetList assetList) {
        k.f(assetList, "data");
        n6(this, assetList, false, 2, null);
    }

    @Override // wc.l
    public void J() {
        ((HorizontalNavBar) X5(R$id.mHnbSearchNavBar)).h();
    }

    @Override // wc.l
    public void M2(PersonDetailInfo personDetailInfo) {
        k.f(personDetailInfo, "data");
        y.d(y.a, H4(), ActorDetailsActivity.class, null, new d(personDetailInfo), 2, null);
    }

    @Override // ia.t0
    public boolean O3(int i2) {
        ((LeftkeybordView) X5(R$id.leftKeybord)).i();
        ((HorizontalNavBar) X5(R$id.mHnbSearchNavBar)).k(i2);
        return true;
    }

    @Override // ia.t0
    public boolean R(int i2) {
        v2 v2Var = this.V;
        Fragment fragmentA = v2Var != null ? v2Var.a(i2) : null;
        k.d(fragmentA, "null cannot be cast to non-null type com.vod.ui.fragment.BaseVodSearchResultFrag<*>");
        if (!((wc.d) fragmentA).F9()) {
            return true;
        }
        ((HorizontalNavBar) X5(R$id.mHnbSearchNavBar)).k(i2);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void U4() {
        ((FrameLayout) X5(R$id.mRootView)).setBackgroundDrawable(v2.c.a(this, R$color.color_1a1a1a));
        String stringExtra = getIntent().getStringExtra("vod_type");
        if (stringExtra == null) {
            stringExtra = "";
        }
        C6(stringExtra);
        this.H = (ChildColumn) getIntent().getShortArrayExtra("childColumn");
        B6(getIntent().getIntExtra("COLUMN_ALL_ID", -1));
        ((VerticalGridView) X5(R$id.searchGridview)).setAdapter(t6());
        z6();
        int i2 = R$id.leftKeybord;
        ((LeftkeybordView) X5(i2)).setHintSize(R.string.vod_search_text_hint);
        ((LeftkeybordView) X5(i2)).post(new x1(this));
    }

    @Override // ia.t0
    public void W(int i2) {
        ((CustomViewPager) X5(R$id.mVpSearchResult)).setCurrentItem(i2, false);
        p1.a.I(String.valueOf(i2 + 1));
        v2 v2Var = this.V;
        if ((v2Var != null ? v2Var.getCount() : 0) > i2) {
            v2 v2Var2 = this.V;
            Fragment fragmentA = v2Var2 != null ? v2Var2.a(i2) : null;
            k.d(fragmentA, "null cannot be cast to non-null type com.vod.ui.fragment.BaseVodSearchResultFrag<*>");
            ((wc.d) fragmentA).G9(this.Y);
        }
    }

    @Override // pc.r
    public void c() {
        ((LoadingView) X5(R$id.loadingView)).setVisibility(0);
    }

    @Override // pc.r
    public void d() {
        ((LoadingView) X5(R$id.loadingView)).setVisibility(8);
    }

    @Override // ia.t0
    public void g2(int i2, LinearLayout.LayoutParams layoutParams) {
        k.f(layoutParams, "lps");
        layoutParams.width = AutoSizeUtils.dp2px(this, 157.0f);
        layoutParams.height = AutoSizeUtils.dp2px(this, 45.0f);
        if (i2 != 0) {
            layoutParams.leftMargin = AutoSizeUtils.dp2px(this, 27.0f);
        }
    }

    @Override // pc.r
    public void h0(String str) {
        k.f(str, "errorCode");
        if (isFinishing()) {
            return;
        }
        k.d(this, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a.F5(this, str, false, null, null, null, null, null, 126, null);
    }

    @Override // pc.r
    public void k(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ((ImageView) X5(R$id.ivFeedbackQr)).setImageBitmap(bitmap);
    }

    protected int l5() {
        return R$layout.activity_vodsearch;
    }

    public final ChildColumn o6() {
        return this.H;
    }

    /* JADX INFO: renamed from: u6, reason: from bridge method before code generation */
    public q i5() {
        return new h0(this, this);
    }

    @Override // pc.r
    public void v3(List<AssetList> list) {
        this.K = list;
        this.J = list != null ? list.size() : 0;
        ((TextView) X5(R$id.tvTotalText)).setVisibility(0);
        ((TextView) X5(R$id.llRefresh)).setVisibility(0);
        int i2 = R$id.tvMovelistNumb;
        ((TextView) X5(i2)).setVisibility(0);
        ((TextView) X5(i2)).setText(String.valueOf(this.J));
        int i3 = R$id.searchGridview;
        if (!(((VerticalGridView) X5(i3)).getAdapter() instanceof q2)) {
            ((VerticalGridView) X5(i3)).setAdapter(t6());
        }
        t6().l(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D6() {
        w6();
        v6();
        View view = this.L;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.L;
        if (view2 != null) {
            view2.requestFocus();
        }
    }
}
