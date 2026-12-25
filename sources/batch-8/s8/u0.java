package s8;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import ca.p1;
import com.advertlib.bean.AdInfo;
import com.mine.R;
import com.module.event.AuthAndSlbRefreshSource;
import com.module.event.RefreshAuthAndSlbEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.ui.activity.WebActivity;
import com.module.view.LoadingView;
import com.open.leanback.widget.HorizontalGridView;
import com.widget.recyclerView.RecyclerViewTV;
import com.widget.utils.SimpleItemDecoration;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.AuthInfoList;
import core.request.result.ConfigInfoBean;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.PackageInfo;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u0 extends c<m8.w> implements m8.x {
    private AdInfo D0;
    private View J0;
    private boolean K0;
    private String N0;
    private String O0;
    private int R0;
    private Disposable S0;
    public Map<Integer, View> T0 = new LinkedHashMap();
    private final String B0 = "PurchaseActivity";
    private boolean C0 = true;
    private final td.f E0 = td.g.a(d.e);
    private final td.f F0 = td.g.a(e.e);
    private ArrayList<i8.k0> G0 = new ArrayList<>();
    private HashMap<String, List<PackageInfo>> H0 = new HashMap<>();
    private int I0 = -1;
    private String L0 = "";
    private final SimpleItemDecoration M0 = new SimpleItemDecoration(bd.b.j(20), false, false, 4, null);
    private int P0 = -1;
    private int Q0 = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ka(PackageInfo packageInfo) {
        String userType;
        GetAuthInfoResultData data;
        this.K0 = true;
        this.I0 = packageInfo.getId();
        ab.a aVar = ab.a.a;
        GetAuthInfoResult getAuthInfoResultG = aVar.g();
        GetAuthInfoResultData data2 = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        if (!kotlin.jvm.internal.k.a("0", data2 != null ? data2.getQrcodeDisplay() : null)) {
            TextView textView = (TextView) ea(R.id.mTextSanTip);
            if (textView != null) {
                textView.setVisibility(8);
            }
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) ea(R.id.mLayoutTips1);
            if (autoLinearLayout != null) {
                autoLinearLayout.setVisibility(8);
            }
            TextView textView2 = (TextView) ea(R.id.mTvTips2);
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        int i = R.id.mTextSanTip;
        TextView textView3 = (TextView) ea(i);
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = (TextView) ea(i);
        if (textView4 != null) {
            Context contextG6 = G6();
            textView4.setText(contextG6 != null ? contextG6.getString(R.string.purchase_scan_with_the_folling_tools) : null);
        }
        AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) ea(R.id.mLayoutTips1);
        if (autoLinearLayout2 != null) {
            autoLinearLayout2.setVisibility(0);
        }
        TextView textView5 = (TextView) ea(R.id.mTvTips2);
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        String qrcodeMessage = data2 != null ? data2.getQrcodeMessage() : null;
        String strB = m2.i.b();
        eb.e0 e0Var = eb.e0.a;
        String strO = e0Var.o();
        int i2 = this.I0;
        String strJ = k2.a.a.a().j(d9.b.d.a());
        String strMa = ma();
        int iL = m2.c.l(G6());
        GetAuthInfoResult getAuthInfoResultG2 = aVar.g();
        if (getAuthInfoResultG2 == null || (data = getAuthInfoResultG2.getData()) == null || (userType = data.getUserType()) == null) {
            userType = "";
        }
        Ga(qrcodeMessage + "?lang=" + strB + "&userId=" + strO + "&packageId=" + i2 + "&appId=" + strJ + "&packageType=2&expireTime=" + strMa + "&appVersion=" + iL + "&userType=" + userType + "&timestamp=" + new Date().getTime() + "&sn=" + e0Var.v() + "&tk=" + e0Var.p() + "&loginType=" + na());
    }

    protected boolean F9() {
        return false;
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public void c4(boolean z) {
    }

    public void d() {
        i2.b.b("PurchaseFragment", "dismissLoadingView", new Object[0]);
        LoadingView loadingView = (LoadingView) ea(R.id.mLoadingView);
        if (loadingView == null) {
            return;
        }
        loadingView.setVisibility(8);
    }

    public View ea(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.T0;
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

    public void k9() {
        this.T0.clear();
    }

    protected void o9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Aa(u0 u0Var) {
        View childAt;
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) u0Var.ea(R.id.mRecyclerView);
        if (recyclerViewTV == null || (childAt = recyclerViewTV.getChildAt(0)) == null) {
            return;
        }
        childAt.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ba(u0 u0Var) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        HorizontalGridView horizontalGridView = (HorizontalGridView) u0Var.ea(R.id.mGridTab);
        View childAt = horizontalGridView != null ? horizontalGridView.getChildAt(0) : null;
        if (childAt == null) {
            return;
        }
        childAt.setSelected(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ca(u0 u0Var) {
        View childAt;
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) u0Var.ea(R.id.mRecyclerView);
        if (recyclerViewTV == null || (childAt = recyclerViewTV.getChildAt(0)) == null) {
            return;
        }
        childAt.requestFocus();
    }

    private final void Da() {
        ((Button) ea(R.id.mBtnBind)).setOnClickListener(new n0(this));
        oa().D(new f(this));
        ((HorizontalGridView) ea(R.id.mGridTab)).setOnChildSelectedListener(new o0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ea(u0 u0Var, View view) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        r8.m mVar = new r8.m();
        Context contextG6 = u0Var.G6();
        kotlin.jvm.internal.k.d(contextG6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) contextG6).a4();
        kotlin.jvm.internal.k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
        mVar.B9(oVarA4, "SelectBindMethodDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fa(u0 u0Var, ViewGroup viewGroup, View view, int i, long j) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        u0Var.R0 = i;
        u0Var.wa(i);
    }

    private final void Ha() {
        eb.e0 e0Var = eb.e0.a;
        UserInfo userInfoX = e0Var.x();
        if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getBindMail() : null, "0")) {
            UserInfo userInfoX2 = e0Var.x();
            if (kotlin.jvm.internal.k.a(userInfoX2 != null ? userInfoX2.getBindMobile() : null, "0")) {
                AutoLinearLayout autoLinearLayout = (AutoLinearLayout) ea(R.id.mAlPurChase);
                if (autoLinearLayout != null) {
                    autoLinearLayout.setVisibility(8);
                }
                Button button = (Button) ea(R.id.mBtnBind);
                if (button != null) {
                    button.setVisibility(0);
                }
                AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) ea(R.id.mAlBindTip);
                if (autoLinearLayout2 != null) {
                    autoLinearLayout2.setVisibility(0);
                }
                TextView textView = (TextView) ea(R.id.mTvBindTips);
                if (textView == null) {
                    return;
                }
                textView.setText(a7().getString(R.string.vistorbindtip));
                return;
            }
        }
        Button button2 = (Button) ea(R.id.mBtnBind);
        if (button2 != null) {
            button2.setVisibility(8);
        }
        AutoLinearLayout autoLinearLayout3 = (AutoLinearLayout) ea(R.id.mAlBindTip);
        if (autoLinearLayout3 != null) {
            autoLinearLayout3.setVisibility(8);
        }
        AutoLinearLayout autoLinearLayout4 = (AutoLinearLayout) ea(R.id.mAlPurChase);
        if (autoLinearLayout4 == null) {
            return;
        }
        autoLinearLayout4.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ia(u0 u0Var) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        HorizontalGridView horizontalGridView = (HorizontalGridView) u0Var.ea(R.id.mGridTab);
        View childAt = horizontalGridView != null ? horizontalGridView.getChildAt(0) : null;
        if (childAt == null) {
            return;
        }
        childAt.setSelected(true);
    }

    private final void La() {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) ea(R.id.mLayoutTips1);
        if (autoLinearLayout != null) {
            autoLinearLayout.setVisibility(4);
        }
        TextView textView = (TextView) ea(R.id.mTvTips2);
        if (textView != null) {
            textView.setVisibility(4);
        }
        int i = R.id.mTextSanTip;
        TextView textView2 = (TextView) ea(i);
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = (TextView) ea(i);
        if (textView3 != null) {
            textView3.setText(R.string.help_center_net_fail_notice);
        }
        ImageView imageView = (ImageView) ea(R.id.mImgQrCode);
        if (imageView != null) {
            imageView.setImageResource(R.mipmap.vod_image_help_center_net_fail);
        }
    }

    private final void g() {
        eb.e0 e0Var = eb.e0.a;
        UserInfo userInfoX = e0Var.x();
        if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getBindMail() : null, "0")) {
            UserInfo userInfoX2 = e0Var.x();
            if (kotlin.jvm.internal.k.a(userInfoX2 != null ? userInfoX2.getBindMobile() : null, "0")) {
                AutoLinearLayout autoLinearLayout = (AutoLinearLayout) ea(R.id.mAlBindTip);
                if (autoLinearLayout != null) {
                    autoLinearLayout.setVisibility(0);
                }
                AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) ea(R.id.mAlPurChase);
                if (autoLinearLayout2 != null) {
                    autoLinearLayout2.setVisibility(8);
                }
                TextView textView = (TextView) ea(R.id.mTvBindTips);
                if (textView == null) {
                    return;
                }
                textView.setText(a7().getString(R.string.vistorbindtip));
                return;
            }
        }
        AutoLinearLayout autoLinearLayout3 = (AutoLinearLayout) ea(R.id.mAlBindTip);
        if (autoLinearLayout3 != null) {
            autoLinearLayout3.setVisibility(8);
        }
        AutoLinearLayout autoLinearLayout4 = (AutoLinearLayout) ea(R.id.mAlPurChase);
        if (autoLinearLayout4 == null) {
            return;
        }
        autoLinearLayout4.setVisibility(0);
    }

    private final void ga() {
        AdInfo adInfo = this.D0;
        if (adInfo != null) {
            o0.s sVar = o0.s.a;
            Context contextK8 = K8();
            kotlin.jvm.internal.k.e(contextK8, "this.requireContext()");
            sVar.h(contextK8, eb.e0.a.y(), m0.a.a.a(), adInfo);
            String action = adInfo.getAction();
            if (action != null) {
                if (me.l.t(action, "toInviteFriends", false, 2, null)) {
                    p1.a.p("1");
                }
                WebActivity.a aVar = WebActivity.I;
                Context contextK9 = K8();
                kotlin.jvm.internal.k.e(contextK9, "this.requireContext()");
                aVar.a(contextK9, action);
            }
        }
    }

    private final void ha(String str) {
        Disposable disposable = this.S0;
        boolean z = false;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        }
        if (z) {
            Disposable disposable2 = this.S0;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.S0 = null;
        }
        this.S0 = Observable.just(str).map(new p0(a.e)).compose(N3()).compose(v2.f.a()).subscribe(new q0(new b(this)), new r0(c.e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap ia(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Bitmap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ja(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ka(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String na() {
        return m2.n.a.c() ? "2" : "1";
    }

    private final i8.g0 oa() {
        return (i8.g0) this.E0.getValue();
    }

    private final i8.j0 pa() {
        return (i8.j0) this.F0.getValue();
    }

    private final void sa() {
        String userIdentity;
        String hasPay;
        o0.o oVar = o0.o.a;
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "this.requireContext()");
        String strA = m0.a.a.a();
        eb.e0 e0Var = eb.e0.a;
        UserInfo userInfoX = e0Var.x();
        if (userInfoX == null || (userIdentity = userInfoX.getUserIdentity()) == null) {
            userIdentity = "1";
        }
        UserInfo userInfoX2 = e0Var.x();
        ArrayList<AdInfo> arrayListM = o0.o.M(oVar, contextK8, strA, userIdentity, null, false, (userInfoX2 == null || (hasPay = userInfoX2.getHasPay()) == null) ? "" : hasPay, 24, null);
        String str = (String) l2.a.a.a(d9.b.d.a(), m2.h.a.l(), "");
        ((FrameLayout) ea(R.id.mFlAd)).setVisibility(8);
        if (wa.b.g(arrayListM)) {
            if (!kotlin.jvm.internal.k.a(str, "2")) {
                if (kotlin.jvm.internal.k.a(str, "0")) {
                    kotlin.jvm.internal.k.c(arrayListM);
                    for (AdInfo adInfo : arrayListM) {
                        if (kotlin.jvm.internal.k.a("yes", adInfo.is_dealer()) || kotlin.jvm.internal.k.a("default", adInfo.is_dealer())) {
                            kotlin.jvm.internal.k.e(adInfo, "adInfo");
                            Ja(adInfo);
                            break;
                        }
                    }
                }
            } else {
                kotlin.jvm.internal.k.c(arrayListM);
                for (AdInfo adInfo2 : arrayListM) {
                    if (kotlin.jvm.internal.k.a("no", adInfo2.is_dealer()) || kotlin.jvm.internal.k.a("default", adInfo2.is_dealer())) {
                        kotlin.jvm.internal.k.e(adInfo2, "adInfo");
                        Ja(adInfo2);
                        break;
                    }
                }
            }
        }
        ((FrameLayout) ea(R.id.mFlAd)).setOnClickListener(new m0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ta(u0 u0Var, View view) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        AdInfo adInfo = u0Var.D0;
        if (kotlin.jvm.internal.k.a(adInfo != null ? adInfo.getAction_type() : null, "1")) {
            AdInfo adInfo2 = u0Var.D0;
            if (TextUtils.isEmpty(adInfo2 != null ? adInfo2.getAction() : null)) {
                return;
            }
            u0Var.ga();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ua(u0 u0Var) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        View childAt = ((HorizontalGridView) u0Var.ea(R.id.mGridTab)).getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setSelected(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void va(u0 u0Var) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        View childAt = ((HorizontalGridView) u0Var.ea(R.id.mGridTab)).getChildAt(u0Var.R0);
        if (childAt == null) {
            return;
        }
        childAt.setSelected(true);
    }

    private final void wa(int i) {
        List<PackageInfo> list = this.H0.get(this.G0.get(i).b());
        if (list == null) {
            oa().l(new ArrayList());
            La();
        } else {
            oa().l(list);
            if (this.N0 == null) {
                Ka(list.get(0));
            }
        }
    }

    private final void xa(ArrayList<i8.k0> arrayList, HashMap<String, List<PackageInfo>> map) {
        PackageInfo packageInfo;
        PackageInfo packageInfo2;
        PackageInfo packageInfo3;
        i2.b.b(this.B0, "setCouponFocus", new Object[0]);
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                ud.j.l();
            }
            if (kotlin.jvm.internal.k.a(arrayList.get(i).b(), this.O0)) {
                this.P0 = i;
                if (i != -1) {
                    int i3 = R.id.mGridTab;
                    HorizontalGridView horizontalGridView = (HorizontalGridView) ea(i3);
                    if (horizontalGridView != null) {
                        horizontalGridView.setSelectedPosition(this.P0);
                    }
                    HorizontalGridView horizontalGridView2 = (HorizontalGridView) ea(i3);
                    if (horizontalGridView2 != null) {
                        horizontalGridView2.post(new t0(this));
                    }
                }
                List<PackageInfo> list = map.get(this.O0);
                if (list != null) {
                    int i4 = 0;
                    for (Object obj2 : list) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            ud.j.l();
                        }
                        List<PackageInfo> list2 = map.get(this.O0);
                        if (kotlin.jvm.internal.k.a((list2 == null || (packageInfo3 = list2.get(i4)) == null) ? null : packageInfo3.getPackageCode(), this.N0)) {
                            this.Q0 = i4;
                        }
                        i4 = i5;
                    }
                }
                if (this.Q0 != -1) {
                    RecyclerViewTV recyclerViewTV = (RecyclerViewTV) ea(R.id.mRecyclerView);
                    if (recyclerViewTV != null) {
                        recyclerViewTV.post(new h0(this));
                    }
                    List<PackageInfo> list3 = map.get(this.O0);
                    if (list3 != null && (packageInfo2 = list3.get(this.Q0)) != null) {
                        Ka(packageInfo2);
                    }
                } else {
                    RecyclerViewTV recyclerViewTV2 = (RecyclerViewTV) ea(R.id.mRecyclerView);
                    if (recyclerViewTV2 != null) {
                        recyclerViewTV2.post(new i0(this));
                    }
                }
            }
            i = i2;
        }
        if (this.P0 == -1) {
            int i6 = R.id.mGridTab;
            HorizontalGridView horizontalGridView3 = (HorizontalGridView) ea(i6);
            if (horizontalGridView3 != null) {
                horizontalGridView3.setSelectedPosition(0);
            }
            HorizontalGridView horizontalGridView4 = (HorizontalGridView) ea(i6);
            if (horizontalGridView4 != null) {
                horizontalGridView4.post(new j0(this));
            }
            RecyclerViewTV recyclerViewTV3 = (RecyclerViewTV) ea(R.id.mRecyclerView);
            if (recyclerViewTV3 != null) {
                recyclerViewTV3.post(new k0(this));
            }
            List<PackageInfo> list4 = map.get(arrayList.get(0).b());
            if (list4 == null || (packageInfo = list4.get(0)) == null) {
                return;
            }
            Ka(packageInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ya(u0 u0Var) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        HorizontalGridView horizontalGridView = (HorizontalGridView) u0Var.ea(R.id.mGridTab);
        View childAt = horizontalGridView != null ? horizontalGridView.getChildAt(u0Var.P0) : null;
        if (childAt == null) {
            return;
        }
        childAt.setSelected(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void za(u0 u0Var) {
        View childAt;
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) u0Var.ea(R.id.mRecyclerView);
        if (recyclerViewTV == null || (childAt = recyclerViewTV.getChildAt(u0Var.Q0)) == null) {
            return;
        }
        childAt.requestFocus();
    }

    public boolean G9() {
        int i = R.id.mFlAd;
        if (((FrameLayout) ea(i)).getVisibility() != 0) {
            return ((HorizontalGridView) ea(R.id.mGridTab)).hasFocus();
        }
        FrameLayout frameLayout = (FrameLayout) ea(i);
        return frameLayout != null && frameLayout.hasFocus();
    }

    public boolean J9() {
        HorizontalGridView horizontalGridView = (HorizontalGridView) ea(R.id.mGridTab);
        if (horizontalGridView != null && horizontalGridView.getVisibility() == 0) {
            return true;
        }
        Button button = (Button) ea(R.id.mBtnBind);
        return (button != null && button.getVisibility() == 0) || ((FrameLayout) ea(R.id.mFlAd)).getVisibility() == 0;
    }

    public final void Ja(AdInfo adInfo) {
        kotlin.jvm.internal.k.f(adInfo, "adInfo");
        this.D0 = adInfo;
        o0.o oVar = o0.o.a;
        Context contextK8 = K8();
        kotlin.jvm.internal.k.e(contextK8, "this.requireContext()");
        m0.a aVar = m0.a.a;
        oVar.l0(contextK8, aVar.a(), adInfo.getAd_id());
        ((FrameLayout) ea(R.id.mFlAd)).setVisibility(0);
        Context contextK9 = K8();
        kotlin.jvm.internal.k.e(contextK9, "this.requireContext()");
        ImageView imageView = (ImageView) ea(R.id.mIvAd);
        kotlin.jvm.internal.k.e(imageView, "mIvAd");
        o0.o.p0(oVar, contextK9, imageView, aVar.a(), adInfo, null, new g(this, adInfo), null, false, 0, 464, null);
    }

    public boolean K9() {
        View childAt;
        HorizontalGridView horizontalGridView;
        HorizontalGridView horizontalGridView2;
        View childAt2;
        View childAt3;
        String str = this.B0;
        int i = R.id.mGridTab;
        HorizontalGridView horizontalGridView3 = (HorizontalGridView) ea(i);
        i2.b.b(str, "mGridTab:" + ((horizontalGridView3 == null || (childAt3 = horizontalGridView3.getChildAt(0)) == null) ? null : Boolean.valueOf(childAt3.hasFocus())) + "；", new Object[0]);
        HorizontalGridView horizontalGridView4 = (HorizontalGridView) ea(i);
        if (((horizontalGridView4 == null || (childAt2 = horizontalGridView4.getChildAt(0)) == null || !childAt2.hasFocus()) ? false : true) && (horizontalGridView2 = (HorizontalGridView) ea(i)) != null) {
            horizontalGridView2.post(new g0(this));
        }
        int i2 = R.id.mRecyclerView;
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) ea(i2);
        if ((recyclerViewTV != null && recyclerViewTV.hasFocus()) && (horizontalGridView = (HorizontalGridView) ea(i)) != null) {
            horizontalGridView.post(new l0(this));
        }
        RecyclerViewTV recyclerViewTV2 = (RecyclerViewTV) ea(i2);
        if (!(recyclerViewTV2 != null && recyclerViewTV2.hasFocus())) {
            HorizontalGridView horizontalGridView5 = (HorizontalGridView) ea(i);
            if (!((horizontalGridView5 == null || (childAt = horizontalGridView5.getChildAt(0)) == null || !childAt.hasFocus()) ? false : true)) {
                return false;
            }
        }
        return true;
    }

    public void L9() {
        int i = R.id.mFlAd;
        if (((FrameLayout) ea(i)).getVisibility() == 0) {
            FrameLayout frameLayout = (FrameLayout) ea(i);
            if (frameLayout != null) {
                frameLayout.requestFocus();
                return;
            }
            return;
        }
        HorizontalGridView horizontalGridView = (HorizontalGridView) ea(R.id.mGridTab);
        if (horizontalGridView != null) {
            horizontalGridView.requestFocus();
        }
    }

    public void c() {
        LoadingView loadingView = (LoadingView) ea(R.id.mLoadingView);
        if (loadingView == null) {
            return;
        }
        loadingView.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0099 */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb */
    public void g1(ConfigInfoBean configInfoBean) {
        String str;
        String strSubstring;
        String strSubstring2;
        kotlin.jvm.internal.k.f(configInfoBean, "bean");
        if (!wa.b.f(configInfoBean.getWhatsApp1())) {
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) ea(R.id.mTvContactWhatsApp1);
            if (autoLinearLayout != null) {
                autoLinearLayout.setVisibility(8);
            }
            TextView textView = (TextView) ea(R.id.mTvWhatsApp1Time);
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        String whatsApp1 = configInfoBean.getWhatsApp1();
        AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) ea(R.id.mTvContactWhatsApp1);
        if (autoLinearLayout2 != null) {
            autoLinearLayout2.setVisibility(0);
        }
        int i = R.id.mTvWhatsApp1Time;
        TextView textView2 = (TextView) ea(i);
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        Integer numValueOf = whatsApp1 != null ? Integer.valueOf(me.l.C(whatsApp1, "/“", 0, false, 6, null)) : null;
        Integer numValueOf2 = whatsApp1 != null ? Integer.valueOf(me.l.C(whatsApp1, "”/", 0, false, 6, null)) : null;
        if (numValueOf2 != null) {
            int iIntValue = numValueOf2.intValue();
            if (whatsApp1 == null) {
                strSubstring2 = null;
            } else {
                String str2 = whatsApp1.length() > 0 ? whatsApp1 : null;
                if (str2 == null) {
                    strSubstring2 = null;
                } else {
                    int iA = je.d.a(numValueOf != null ? numValueOf.intValue() + 2 : 0, 0);
                    if (iA > iIntValue || iIntValue > str2.length()) {
                        strSubstring2 = null;
                    } else {
                        strSubstring2 = str2.substring(iA, iIntValue);
                        kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                }
            }
            str = strSubstring2;
        } else {
            str = null;
        }
        if (whatsApp1 == null) {
            strSubstring = null;
        } else {
            if (!(whatsApp1.length() > 0)) {
                whatsApp1 = null;
            }
            if (whatsApp1 != null) {
                strSubstring = whatsApp1.substring(je.d.f(numValueOf2 != null ? numValueOf2.intValue() + 2 : 0, 0, whatsApp1.length()), whatsApp1.length());
                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = null;
            }
        }
        TextView textView3 = (TextView) ea(R.id.mTvWhatsApp1);
        if (textView3 != null) {
            textView3.setText(str != null ? me.l.m(str, "“", "", false, 4, null) : null);
        }
        TextView textView4 = (TextView) ea(i);
        if (textView4 != null) {
            textView4.setText(strSubstring != null ? me.l.m(strSubstring, "“", "", false, 4, null) : null);
        }
        ImageView imageView = (ImageView) ea(R.id.ivWhatsAppLogo1);
        if (imageView != null) {
            imageView.setImageResource(R.mipmap.icon_whatsapp);
        }
    }

    public void l4(ArrayList<i8.k0> arrayList, HashMap<String, List<PackageInfo>> map) {
        kotlin.jvm.internal.k.f(arrayList, "arrayTab");
        kotlin.jvm.internal.k.f(map, "packageMap");
        int i = R.id.mGridTab;
        ((HorizontalGridView) ea(i)).setAdapter(pa());
        pa().n(arrayList);
        this.G0.clear();
        this.H0.clear();
        this.G0.addAll(arrayList);
        this.H0 = map;
        wa(0);
        HorizontalGridView horizontalGridView = (HorizontalGridView) ea(i);
        if (horizontalGridView != null) {
            horizontalGridView.post(new s0(this));
        }
        if (wa.b.f(this.N0)) {
            xa(arrayList, map);
        }
    }

    public void l9() {
        Intent intent = new Intent();
        this.N0 = intent.getStringExtra("packageCode");
        this.O0 = intent.getStringExtra("packageLabel");
        ((AutoFrameLayout) ea(R.id.mRootView)).setBackgroundDrawable(v2.c.a(G6(), R.color.color_000000));
        int i = R.id.mRecyclerView;
        ((RecyclerViewTV) ea(i)).setLayoutManager(new LinearLayoutManager(G6(), 1, false));
        ((RecyclerViewTV) ea(i)).addItemDecoration(this.M0);
        oa().setHasStableIds(true);
        ((RecyclerViewTV) ea(i)).setAdapter(oa());
        Da();
        Ha();
        ra();
        sa();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0099 */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb */
    public void la() {
        String str;
        String strSubstring;
        String strSubstring2;
        ca.w wVar = ca.w.a;
        if (TextUtils.isEmpty(wVar.u())) {
            ((m8.w) u9()).getConfig();
            return;
        }
        String strH = wVar.H();
        if (!wa.b.f(strH)) {
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) ea(R.id.mTvContactWhatsApp1);
            if (autoLinearLayout != null) {
                autoLinearLayout.setVisibility(8);
            }
            TextView textView = (TextView) ea(R.id.mTvWhatsApp1Time);
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) ea(R.id.mTvContactWhatsApp1);
        if (autoLinearLayout2 != null) {
            autoLinearLayout2.setVisibility(0);
        }
        int i = R.id.mTvWhatsApp1Time;
        TextView textView2 = (TextView) ea(i);
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        Integer numValueOf = strH != null ? Integer.valueOf(me.l.C(strH, "/“", 0, false, 6, null)) : null;
        Integer numValueOf2 = strH != null ? Integer.valueOf(me.l.C(strH, "”/", 0, false, 6, null)) : null;
        if (numValueOf2 != null) {
            int iIntValue = numValueOf2.intValue();
            if (strH == null) {
                strSubstring2 = null;
            } else {
                String str2 = strH.length() > 0 ? strH : null;
                if (str2 == null) {
                    strSubstring2 = null;
                } else {
                    int iA = je.d.a(numValueOf != null ? numValueOf.intValue() + 2 : 0, 0);
                    if (iA > iIntValue || iIntValue > str2.length()) {
                        strSubstring2 = null;
                    } else {
                        strSubstring2 = str2.substring(iA, iIntValue);
                        kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                }
            }
            str = strSubstring2;
        } else {
            str = null;
        }
        if (strH == null) {
            strSubstring = null;
        } else {
            if (!(strH.length() > 0)) {
                strH = null;
            }
            if (strH != null) {
                strSubstring = strH.substring(je.d.f(numValueOf2 != null ? numValueOf2.intValue() + 2 : 0, 0, strH.length()), strH.length());
                kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = null;
            }
        }
        TextView textView3 = (TextView) ea(R.id.mTvWhatsApp1);
        if (textView3 != null) {
            textView3.setText(str != null ? me.l.m(str, "“", "", false, 4, null) : null);
        }
        TextView textView4 = (TextView) ea(i);
        if (textView4 != null) {
            textView4.setText(strSubstring != null ? me.l.m(strSubstring, "“", "", false, 4, null) : null);
        }
        ImageView imageView = (ImageView) ea(R.id.ivWhatsAppLogo1);
        if (imageView != null) {
            imageView.setImageResource(R.mipmap.icon_whatsapp);
        }
    }

    public String ma() {
        if (this.L0.length() == 0) {
            GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
            GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
            if (data != null && data.getRemainingDays() > 0) {
                List authInfoList = data.getAuthInfoList();
                AuthInfoList authInfoList2 = authInfoList != null ? (AuthInfoList) authInfoList.get(0) : null;
                kotlin.jvm.internal.k.c(authInfoList2);
                String invalidTime = authInfoList2.getInvalidTime();
                if (invalidTime == null) {
                    invalidTime = "";
                }
                this.L0 = invalidTime;
            }
        }
        return this.L0;
    }

    public void n0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        androidx.fragment.app.e eVarZ6 = z6();
        kotlin.jvm.internal.k.d(eVarZ6, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
        com.module.basemvp.a.F5((com.module.basemvp.a) eVarZ6, str, false, null, null, null, null, null, 124, null);
        La();
    }

    public void n6(int i) {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) ea(R.id.mTvContactWhatsApp1);
        if (autoLinearLayout != null) {
            autoLinearLayout.setVisibility(8);
        }
        TextView textView = (TextView) ea(R.id.mTvWhatsApp1Time);
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i == 22) {
            int i2 = R.id.mRecyclerView;
            if (((RecyclerViewTV) ea(i2)).getFocusedChild() != null) {
                this.J0 = ((RecyclerViewTV) ea(i2)).getFocusedChild();
                int i3 = R.id.mBtnBind;
                if (((Button) ea(i3)).getVisibility() == 0) {
                    ((Button) ea(i3)).requestFocus();
                }
                return true;
            }
            int i4 = R.id.mGridTab;
            if (((HorizontalGridView) ea(i4)).getFocusedChild() != null && ((HorizontalGridView) ea(i4)).getSelectedPosition() == pa().getItemCount() - 1) {
                ((HorizontalGridView) ea(i4)).getFocusedChild().setSelected(true);
                int i5 = R.id.mBtnBind;
                if (((Button) ea(i5)).getVisibility() == 0) {
                    ((Button) ea(i5)).requestFocus();
                }
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: renamed from: qa, reason: from bridge method before code generation */
    public m8.w w9() {
        return new o8.a0(this, this);
    }

    public void ra() {
        eb.e0.a.D();
    }

    @re.m
    public final void refreshUerInfoDisplayMessage(RefreshUerInfoDisplayEvent refreshUerInfoDisplayEvent) {
        kotlin.jvm.internal.k.f(refreshUerInfoDisplayEvent, "event");
        g();
        Ha();
    }

    public boolean v9() {
        return this.C0;
    }

    public int y9() {
        return R.layout.fragment_purchase;
    }

    private final void Ga(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (me.l.o(str, "http", false, 2, null) || me.l.o(str, "https", false, 2, null)) {
                ha(str);
            }
        }
    }

    public void F4() {
        La();
    }

    public void O7() {
        super.O7();
    }

    public void Z7() {
        super.Z7();
        if (this.K0) {
            re.c.d().m(new RefreshAuthAndSlbEvent(AuthAndSlbRefreshSource.PURCHASE_RETURN));
        }
    }

    public void e8() {
        super.e8();
        la();
        ((m8.w) u9()).C2();
        Ha();
    }
}
