package com.main.ui.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.o;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import av.e;
import av.n;
import c8.r;
import c9.y;
import ca.d1;
import ca.o1;
import ca.t1;
import ca.u1;
import ca.w;
import ca.w1;
import ca.z0;
import com.advertlib.bean.AdInfo;
import com.common.utils.mark.live.NotificationBarRootView;
import com.google.firebase.iid.FirebaseInstanceId;
import com.live.R$layout;
import com.live.ui.activity.LiveVoiceSearchActivity;
import com.main.R;
import com.module.bean.TabBean;
import com.module.db.UmengPushDao;
import com.module.event.AdLoadCompleteEvent;
import com.module.event.AuthAndSlbRefreshSource;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.ChangeUserAccountSuccessEvent;
import com.module.event.MsgUnReadSizeUpdateEvent;
import com.module.event.OrderPaymentSuccessfulEvent;
import com.module.event.PlayVoiceSearchLiveEvent;
import com.module.event.RefreshAuthAndSlbEvent;
import com.module.event.RefreshTableTitleEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.event.ShowErrorMsgEvent;
import com.module.event.ShowJoinMembershipEvent;
import com.module.event.StopWhenPlayVoiceLiveEvent;
import com.module.event.TimeChangedEvent;
import com.module.event.UpdateCouponReceiveStatus;
import com.module.event.UsbChangedEvent;
import com.module.view.AdvertiseLayout;
import com.module.view.notice.NoticeTextView;
import com.open.leanback.widget.VerticalGridView;
import com.vod.view.NotificationBar;
import com.zhy.autolayout.AutoFrameLayout;
import core.request.result.CouponCodeList;
import core.request.result.DeviceData;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.UserInfo;
import eb.d0;
import eb.e0;
import f8.h;
import g7.c0;
import ia.l;
import ia.s0;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.z;
import m9.i;
import m9.m;
import m9.v;
import m9.x0;
import me.jessyan.autosize.utils.AutoSizeUtils;
import org.greenrobot.eventbus.ThreadMode;
import org.model.notice.NoticeManagerNew;
import p7.t;
import td.f;
import td.g;
import v4.Task;
import w8.c;
import x4.d;
import z7.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class HomeActivity extends com.module.basemvp.a<r> implements a8.b, c {
    private boolean F;
    private final int G;
    private y J;
    private j K;
    private int W;
    private lb.a X;
    private GetAuthInfoResultData Z;
    private m g0;
    private boolean h0;
    private boolean i0;
    private i j0;
    private v k0;
    private boolean m0;
    private int o0;
    public Map<Integer, View> v0 = new LinkedHashMap();
    private final f H = g.a(new q(this));
    private final String I = "HomeActivity";
    private ArrayList<f9.b> L = new ArrayList<>();
    private ArrayList<String> V = new ArrayList<>();
    private t Y = new t();
    private final f d0 = g.a(b.e);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final f f441e0 = g.a(a.e);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private List<String> f442f0 = new ArrayList();
    private final f l0 = g.a(m.e);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f443n0 = 1;
    private final f p0 = g.a(new e(this));
    private final f q0 = g.a(new d(this));
    private final p r0 = new p(this);
    private final o s0 = new o(this);
    private final f t0 = g.a(new n(this));
    private h u0 = new h(this);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C6(l lVar, HomeActivity homeActivity) {
    }

    private final void h7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j7(boolean z, boolean z2) {
        aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            o oVarA4 = a4();
            k.e(oVarA4, "supportFragmentManager");
            aa.a.a.a(aVar, oVarA4, z, null, new c0(z2), 4, null);
        }
    }

    private final void m7() {
    }

    private final void n7() {
    }

    public void B2(int i) {
    }

    public void N0() {
    }

    public void P() {
        aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            o oVarA4 = a4();
            k.e(oVarA4, "supportFragmentManager");
            aa.a.a.a(aVar, oVarA4, true, null, d0.e, 4, null);
        }
    }

    public void a2(AdInfo adInfo) {
    }

    public View g6(int i) {
        Map<Integer, View> map = this.v0;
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

    public void k3(AdInfo adInfo) {
    }

    public void l0() {
    }

    @Override // com.module.basemvp.a
    protected boolean n5() {
        return true;
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        e.g();
        d.p(d9.b.f469d.a());
        H6();
        k9.b.c(getApplicationContext());
        if (bundle != null) {
            bundle.remove("android:support:fragments");
        }
        v2.e.b("f");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onCreate(bundle);
        fa.d.a.j(this);
        V6();
        U6();
        v2.e.c("g", System.currentTimeMillis() - jCurrentTimeMillis);
        Looper.myQueue().addIdleHandler(new f8.f(this));
        c7();
    }

    public void y2(int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A6(boolean z) {
        int i = R.id.mGridTab;
        ViewGroup.LayoutParams layoutParams = ((VerticalGridView) g6(i)).getLayoutParams();
        if (!z && layoutParams.width != L6()) {
            layoutParams.width = L6();
            ((VerticalGridView) g6(i)).setLayoutParams(layoutParams);
            g6(R.id.mGridTabBg).setVisibility(0);
        } else {
            if (!z || layoutParams.width == K6()) {
                return;
            }
            layoutParams.width = K6();
            ((VerticalGridView) g6(i)).setLayoutParams(layoutParams);
            g6(R.id.mGridTabBg).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B6(View view) {
        l.a aVar = l.P0;
        if (aVar.a() || !t1.a() || aVar.b(l.c.t)) {
            return;
        }
        l lVar = new l();
        lVar.ba(view);
        lVar.Z9(l.b.f);
        lVar.X9(R$layout.layout_guide_global_search);
        lVar.Y9(AutoSizeUtils.dp2px(this, 3.0f), -AutoSizeUtils.dp2px(this, 13.0f));
        view.postDelayed(new f8.j(lVar, this), 100L);
    }

    private final void D6() {
        if (!this.i0 || this.j0 == null || ((ViewPager2) g6(R.id.mViewPager)).getCurrentItem() != 0) {
            this.j0 = null;
            return;
        }
        i iVar = this.j0;
        if (iVar != null) {
            o oVarA4 = a4();
            k.e(oVarA4, "supportFragmentManager");
            iVar.B9(oVarA4, "CommonTipDialog");
        }
        this.i0 = false;
        this.j0 = null;
    }

    private final int G6() {
        return ((Number) this.d0.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I6(HomeActivity homeActivity, Task task) {
        k.f(homeActivity, "this$0");
        k.f(task, "task");
        if (task.o()) {
            com.google.firebase.iid.l lVar = (com.google.firebase.iid.l) task.k();
            String strA = lVar != null ? lVar.a() : null;
            com.google.firebase.iid.l lVar2 = (com.google.firebase.iid.l) task.k();
            if (lVar2 != null) {
                lVar2.getId();
            }
            if (!TextUtils.isEmpty(strA)) {
                m2.c.q(strA);
                jd.a aVar = jd.a.a;
                if (strA == null) {
                    strA = "";
                }
                aVar.l(strA);
            }
            homeActivity.o7();
        }
    }

    private final boolean J6(int i) {
        View viewFindViewByPosition;
        RecyclerView.p layoutManager = ((VerticalGridView) g6(R.id.mGridTab)).getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(i)) == null) {
            return false;
        }
        return viewFindViewByPosition.hasFocus();
    }

    private final int K6() {
        return ((Number) this.q0.getValue()).intValue();
    }

    private final int L6() {
        return ((Number) this.p0.getValue()).intValue();
    }

    private final g8.c M6() {
        return (g8.c) this.l0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<TabBean> O6() {
        return (ArrayList) this.H.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer Q6() {
        return Integer.valueOf(new UmengPushDao().queryMessageUnReadSize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R6(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S6(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void T6() {
        this.Y.sa(new i(this));
    }

    private final void U6() {
        NotificationBar notificationBar = (NotificationBar) g6(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.setOnGuideCallback(new j(this));
        }
    }

    private final void V6() {
        y yVar = new y(H4());
        this.J = yVar;
        yVar.k(O6());
        int i = R.id.mGridTab;
        ((VerticalGridView) g6(i)).setAdapter(this.J);
        ((VerticalGridView) g6(i)).setHasFixedSize(true);
        ((VerticalGridView) g6(i)).setOnUnhandledKeyListener(new f8.i(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W6(HomeActivity homeActivity, KeyEvent keyEvent) {
        k.f(homeActivity, "this$0");
        boolean z = false;
        if (keyEvent.getKeyCode() != 22 || ((VerticalGridView) homeActivity.g6(R.id.mGridTab)).getFocusedChild() == null) {
            return false;
        }
        j jVar = homeActivity.K;
        if (jVar != null && jVar.c(((ViewPager2) homeActivity.g6(R.id.mViewPager)).getCurrentItem())) {
            z = true;
        }
        if (z) {
            y yVar = homeActivity.J;
            if (yVar != null) {
                yVar.n(true);
            }
            homeActivity.A6(true);
            j jVar2 = homeActivity.K;
            if (jVar2 != null) {
                jVar2.f(((ViewPager2) homeActivity.g6(R.id.mViewPager)).getCurrentItem());
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y6(HomeActivity homeActivity) {
        k.f(homeActivity, "this$0");
        if (homeActivity.Y.na()) {
            return;
        }
        ((VerticalGridView) homeActivity.g6(R.id.mGridTab)).requestFocus();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x010f */
    private final void Z6() {
        int iG6;
        if (e0.a.K() && k2.a.a.a().a0()) {
            j jVar = this.K;
            if ((jVar != null ? jVar.d(G6()) : null) instanceof g8.c) {
                iG6 = -1;
            } else {
                if (this.Y.na()) {
                    this.Y.ta(false);
                }
                iG6 = G6();
                ((VerticalGridView) g6(R.id.mGridTab)).setSelectedPosition(iG6);
                ArrayList<TabBean> arrayListO6 = O6();
                int iG7 = G6();
                String string = getResources().getString(R.string.home_category_free);
                k.e(string, "resources.getString(R.string.home_category_free)");
                arrayListO6.add(iG7, new TabBean(string, 0, 2, null));
                this.V.add(G6(), k9.d.a.H());
                y yVar = this.J;
                if (yVar != null) {
                    yVar.k(O6());
                }
                this.L.add(G6(), M6());
                j jVar2 = this.K;
                if (jVar2 != null) {
                    jVar2.g(this.L, O6(), this.V, this.Y);
                }
                ((ViewPager2) g6(R.id.mViewPager)).setAdapter(this.K);
            }
        } else {
            j jVar3 = this.K;
            if ((jVar3 != null ? jVar3.d(G6()) : null) instanceof g8.c) {
                ((VerticalGridView) g6(R.id.mGridTab)).setSelectedPosition(0);
                O6().remove(G6());
                this.V.remove(G6());
                y yVar2 = this.J;
                if (yVar2 != null) {
                    yVar2.k(O6());
                }
                this.L.remove(G6());
                j jVar4 = this.K;
                if (jVar4 != null) {
                    jVar4.g(this.L, O6(), this.V, this.Y);
                }
                ((ViewPager2) g6(R.id.mViewPager)).setAdapter(this.K);
                iG6 = 0;
            } else {
                iG6 = -1;
            }
        }
        if (iG6 != -1) {
            this.W = iG6;
            ((ViewPager2) g6(R.id.mViewPager)).setCurrentItem(iG6, false);
            y yVar3 = this.J;
            if (yVar3 != null) {
                yVar3.l(iG6);
            }
            ((AdvertiseLayout) g6(R.id.adLayout)).setColumnUrl(ca.l.a.b(O6().get(iG6).getTitleStr(), H4()));
        }
    }

    private final void a7(String str) {
        if (k.a(d0.a.f(str, "yyyy-MM-dd"), m2.d.h("yyyy-MM-dd"))) {
            return;
        }
        o1 o1Var = o1.a;
        Context contextH4 = H4();
        String string = H4().getString(com.module.R.string.to_set_system_time);
        k.e(string, "context.getString(com.mo…tring.to_set_system_time)");
        o1.d(o1Var, contextH4, string, 0, 0, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b7(HomeActivity homeActivity) {
        k.f(homeActivity, "this$0");
        v2.e.b("h");
        long jCurrentTimeMillis = System.currentTimeMillis();
        homeActivity.r5();
        homeActivity.h5().z4();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (k2.a.a.a().U()) {
            w1 w1Var = w1.a;
            if (w1Var.f() != null) {
                AwakenVoiceAssistEvent awakenVoiceAssistEventF = w1Var.f();
                k.c(awakenVoiceAssistEventF);
                homeActivity.j5(awakenVoiceAssistEventF);
                w1Var.i(null);
            }
        }
        v2.e.c("j", jCurrentTimeMillis2 - jCurrentTimeMillis);
        return false;
    }

    private final void c7() {
        if (Build.VERSION.SDK_INT == 30) {
            z8.c.h(new f8.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d7() {
        try {
            int size = eb.a.a.c().size();
            for (int i = 0; i < size; i++) {
                eb.a aVar = eb.a.a;
                if (i != aVar.c().size() - 1) {
                    ((Activity) aVar.c().get(i)).finish();
                }
            }
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    private final void e7(boolean z) {
        ((NotificationBar) g6(R.id.mNotificationBar)).setVisibility(z ? 0 : 8);
        ((NotificationBarRootView) g6(R.id.mViewLogo)).setVisibility(z ? 0 : 8);
    }

    private final void g7() {
        m2.e eVar = m2.e.a;
        if (eVar.c(1)) {
            int i = R.id.mIvLogoCover;
            ((ImageView) g6(i)).setImageResource(R.mipmap.icon_cover_halloween);
            ((ImageView) g6(i)).setVisibility(0);
        } else if (eVar.c(2)) {
            int i2 = R.id.mIvLogoCover;
            ((ImageView) g6(i2)).setImageResource(R.mipmap.icon_cover_christmas);
            ((ImageView) g6(i2)).setVisibility(0);
        } else {
            if (!eVar.c(3)) {
                ((ImageView) g6(R.id.mIvLogoCover)).setVisibility(8);
                return;
            }
            int i3 = R.id.mIvLogoCover;
            ((ImageView) g6(i3)).setImageResource(R.mipmap.icon_cover_newyear);
            ((ImageView) g6(i3)).setVisibility(0);
        }
    }

    static /* synthetic */ void k7(HomeActivity homeActivity, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        homeActivity.j7(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p7(HomeActivity homeActivity) {
        k.f(homeActivity, "this$0");
        ((NoticeTextView) homeActivity.g6(R.id.mTextNotice)).n();
    }

    public final void F6(boolean z) {
        int i = R.id.mGridTab;
        ((VerticalGridView) g6(i)).setFocusable(z);
        ((NotificationBar) g6(R.id.mNotificationBar)).m(z);
        this.Y.X9(z);
        if (!z) {
            ((VerticalGridView) g6(i)).setDescendantFocusability(393216);
            return;
        }
        ((VerticalGridView) g6(i)).setDescendantFocusability(262144);
        RecyclerView.p layoutManager = ((VerticalGridView) g6(i)).getLayoutManager();
        View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(0) : null;
        if (viewFindViewByPosition == null) {
            return;
        }
        viewFindViewByPosition.setSelected(true);
    }

    public int J3() {
        return this.f443n0;
    }

    public final yc.k N6() {
        return (yc.k) this.t0.getValue();
    }

    public void P2() {
        AdvertiseLayout advertiseLayout;
        int i = R.id.adLayout;
        AdvertiseLayout advertiseLayout2 = (AdvertiseLayout) g6(i);
        Object tag = advertiseLayout2 != null ? advertiseLayout2.getTag() : null;
        TextView textView = tag instanceof TextView ? (TextView) tag : null;
        if (textView != null && (advertiseLayout = (AdvertiseLayout) g6(i)) != null) {
            advertiseLayout.removeView(textView);
        }
        AdvertiseLayout advertiseLayout3 = (AdvertiseLayout) g6(i);
        if (advertiseLayout3 != null) {
            advertiseLayout3.setTag(null);
        }
        z8.c.b(H4(), z8.c.d(H4(), d9.b.f469d.b()), this.F);
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: P6, reason: from bridge method before code generation */
    public r i5() {
        return new r(this, this);
    }

    public void S() {
        int i = R.id.adLayout;
        if (((AdvertiseLayout) g6(i)) == null) {
            return;
        }
        TextView textView = new TextView(this);
        textView.setTextColor(getResources().getColor(R.color.color_main));
        textView.setTextSize(0, bd.b.g(30));
        AutoFrameLayout.a aVar = new AutoFrameLayout.a(-2, -2);
        ((FrameLayout.LayoutParams) aVar).gravity = 85;
        ((FrameLayout.LayoutParams) aVar).rightMargin = bd.b.j(60);
        ((FrameLayout.LayoutParams) aVar).bottomMargin = bd.b.j(60);
        ((AdvertiseLayout) g6(i)).setTag(textView);
        ((AdvertiseLayout) g6(i)).addView(textView, aVar);
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        eb.i.a.b("setModuleBridging");
        this.f443n0 = getIntent().getIntExtra("formPageKey", 1);
        y yVar = this.J;
        if (yVar != null) {
            yVar.m(this.r0);
        }
        T6();
        X6();
        h5().b6();
        NotificationBar notificationBar = (NotificationBar) g6(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.setOnIconClickListener(new c(this));
        }
        t8.a.f().i(this);
    }

    public void V1() {
        new s0(this).show();
    }

    @re.m
    public final void adLoadCompleteMessage(AdLoadCompleteEvent adLoadCompleteEvent) {
        k.f(adLoadCompleteEvent, "event");
        ((AdvertiseLayout) g6(R.id.adLayout)).c();
        h5().b6();
    }

    @Override // com.module.basemvp.a, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        if (keyEvent.isLongPress()) {
            this.o0 = keyEvent.getKeyCode();
        }
        if (keyEvent.getKeyCode() != this.o0 && keyEvent.getAction() == 0) {
            this.o0 = keyEvent.getKeyCode();
            gc.d.c(String.valueOf(keyEvent.getKeyCode()), "start");
        } else if (keyEvent.getAction() == 1) {
            this.o0 = 0;
            gc.d.c(String.valueOf(keyEvent.getKeyCode()), "stop");
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void e() {
        sb.c cVarT = ob.i.d("http://module_login/ForcePasswordChangeActivity").t(262144);
        Context contextH4 = H4();
        k.c(contextH4);
        sb.c.q(cVarT, contextH4, null, 2, null);
    }

    public void f(String str) {
        k.f(str, "areaFlag");
        if (!(str.length() > 0)) {
            ((TextView) g6(R.id.mTextAreaFlag)).setVisibility(8);
            return;
        }
        int i = R.id.mTextAreaFlag;
        ((TextView) g6(i)).setVisibility(0);
        ((TextView) g6(i)).setText(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033 */
    /* JADX WARN: Code duplicated, block: B:12:0x0035 */
    /* JADX WARN: Code duplicated, block: B:14:0x0041 */
    public final void f7(boolean z) {
        int i;
        F6(!z);
        e7(!z);
        ((VerticalGridView) g6(R.id.mGridTab)).setVisibility(z ? 8 : 0);
        if (z) {
            int i2 = R.id.mGridTabBg;
            if (g6(i2).getVisibility() == 0) {
                g6(i2).setVisibility(4);
            } else if (!z) {
                i = R.id.mGridTabBg;
                if (g6(i).getVisibility() == 4) {
                    g6(i).setVisibility(0);
                }
            }
        } else if (!z) {
            i = R.id.mGridTabBg;
            if (g6(i).getVisibility() == 4) {
                g6(i).setVisibility(0);
            }
        }
        if (z) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            int i3 = R.id.mViewPager;
            ((ViewPager2) g6(i3)).setLayoutParams(layoutParams);
            ((ViewPager2) g6(i3)).setPadding(0, 0, 0, 0);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.topMargin = AutoSizeUtils.dp2px(this, 80.0f);
        int i4 = R.id.mViewPager;
        ((ViewPager2) g6(i4)).setLayoutParams(layoutParams2);
        ((ViewPager2) g6(i4)).setPadding(0, AutoSizeUtils.dp2px(this, 13.0f), 0, 0);
    }

    public void h1(long j, long j2) {
        AdvertiseLayout advertiseLayout = (AdvertiseLayout) g6(R.id.adLayout);
        Object tag = advertiseLayout != null ? advertiseLayout.getTag() : null;
        TextView textView = tag instanceof TextView ? (TextView) tag : null;
        long j3 = (((long) 100) * j) / j2;
        String string = H4().getString(com.mobile.autoupdate.R.string.download_ing_notify);
        k.e(string, "context.getString(com.mo…ring.download_ing_notify)");
        z zVar = z.a;
        String str = String.format("%s%d%%", Arrays.copyOf(new Object[]{string, Long.valueOf(j3)}, 2));
        k.e(str, "format(format, *args)");
        if (textView == null) {
            return;
        }
        textView.setText(Html.fromHtml(str));
    }

    public void h2(List<CouponCodeList> list) {
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    ud.j.l();
                }
                this.f442f0.add(list.get(i).getId());
                i = i2;
            }
        }
    }

    @re.m
    public final void handleExchangeSuccess(h2.b bVar) {
        k.f(bVar, "event");
        if (e0.a.x() != null) {
            h5().g2();
            a8.a.a.a(h5(), false, 1, null);
        }
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void handleMessageUpdateEvent(MsgUnReadSizeUpdateEvent msgUnReadSizeUpdateEvent) {
        k.f(msgUnReadSizeUpdateEvent, "event");
        Observable.fromCallable(new f8.a()).compose(v2.f.b()).subscribe(new f8.b(new f(this)), new f8.c(g.e));
    }

    @Override // com.module.basemvp.a
    public void j5(AwakenVoiceAssistEvent awakenVoiceAssistEvent) {
        t tVar;
        k.f(awakenVoiceAssistEvent, "event");
        if (((ViewPager2) g6(R.id.mViewPager)).getCurrentItem() != this.G || (tVar = this.Y) == null) {
            return;
        }
        tVar.Z9(awakenVoiceAssistEvent);
    }

    public void l(List<DeviceData> list, String str, boolean z) {
        k.f(list, "deviceList");
        k.f(str, "tempToken");
        if (z) {
            v vVar = this.k0;
            if (vVar != null) {
                vVar.N9(list);
                return;
            }
            return;
        }
        v.a aVar = v.P0;
        Context contextH4 = H4();
        k.c(contextH4);
        v vVarA = aVar.a(contextH4, list, str, false);
        vVarA.S9(new v(this, vVarA));
        this.k0 = vVarA;
    }

    @Override // com.module.basemvp.a
    protected int l5() {
        return R.layout.activity_home;
    }

    public void n(GetAuthInfoResult getAuthInfoResult) {
        k.f(getAuthInfoResult, "result");
        GetAuthInfoResultData data = getAuthInfoResult.getData();
        a7(String.valueOf(data != null ? data.getNowTime() : null));
        v2.e.b("k");
        GetAuthInfoResultData data2 = getAuthInfoResult.getData();
        k.c(data2);
        this.Z = data2;
        e0 e0Var = e0.a;
        if (e0Var.L()) {
            GetAuthInfoResultData getAuthInfoResultData = this.Z;
            if (getAuthInfoResultData == null) {
                k.u("freeData");
                getAuthInfoResultData = null;
            }
            if (k.a(getAuthInfoResultData.getGetFreeAuthFlag(), "yes")) {
                GetAuthInfoResultData getAuthInfoResultData2 = this.Z;
                if (getAuthInfoResultData2 == null) {
                    k.u("freeData");
                    getAuthInfoResultData2 = null;
                }
                if (k.a(getAuthInfoResultData2.getUserIdentity(), "1")) {
                    GetAuthInfoResultData getAuthInfoResultData3 = this.Z;
                    if (getAuthInfoResultData3 == null) {
                        k.u("freeData");
                        getAuthInfoResultData3 = null;
                    }
                    if (k.a(getAuthInfoResultData3.getHasPay(), "0")) {
                        GetAuthInfoResultData getAuthInfoResultData4 = this.Z;
                        if (getAuthInfoResultData4 == null) {
                            k.u("freeData");
                            getAuthInfoResultData4 = null;
                        }
                        if (k.a(getAuthInfoResultData4.getHasFreeAuth(), "0")) {
                            if (!k2.a.a.a().E()) {
                                h5().p5();
                                return;
                            }
                            x0 x0Var = new x0();
                            o oVarA4 = a4();
                            k.e(oVarA4, "supportFragmentManager");
                            x0Var.B9(oVarA4, "NewUserFirstDialog");
                            return;
                        }
                    }
                }
            }
        }
        d1 d1Var = d1.a;
        o oVarA5 = a4();
        k.e(oVarA5, "supportFragmentManager");
        d1Var.a(oVarA5, "CommonTipDialog");
        NotificationBar notificationBar = (NotificationBar) g6(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.H();
        }
        Z6();
        if (e0Var.L()) {
            GetAuthInfoResultData data3 = getAuthInfoResult.getData();
            if (e0Var.D()) {
                m7();
            } else {
                GetAuthInfoResultData data4 = getAuthInfoResult.getData();
                if (wa.b.f(data4 != null ? data4.getTips() : null) && !h5().Y5()) {
                    if (k.a(data3 != null ? data3.getRenewFlag() : null, "2")) {
                        String string = H4().getString(com.swlauthnew.R.string.authmanager_purchase);
                        lb.a aVar = this.X;
                        if (aVar != null) {
                            aVar.q();
                        }
                        String type = data3 != null ? data3.getType() : null;
                        String tips = data3 != null ? data3.getTips() : null;
                        int remainingDays = data3 != null ? data3.getRemainingDays() : 0;
                        UserInfo userInfoX = e0Var.x();
                        this.X = new lb.a(this, type, tips, remainingDays, userInfoX != null ? userInfoX.getUserId() : null, string);
                        h5().u6(true);
                    } else {
                        if (k.a(data3 != null ? data3.getShowType() : null, "1")) {
                            String string2 = H4().getString(com.vod.R.string.have_activation_code_new);
                            lb.a aVar2 = this.X;
                            if (aVar2 != null) {
                                aVar2.q();
                            }
                            String type2 = data3 != null ? data3.getType() : null;
                            String tips2 = data3 != null ? data3.getTips() : null;
                            int remainingDays2 = data3 != null ? data3.getRemainingDays() : 0;
                            UserInfo userInfoX2 = e0Var.x();
                            this.X = new lb.a(this, type2, tips2, remainingDays2, userInfoX2 != null ? userInfoX2.getUserId() : null, string2);
                            h5().u6(true);
                        }
                    }
                }
            }
        }
        UserInfo userInfoX3 = e0Var.x();
        if (!k.a(userInfoX3 != null ? userInfoX3.getAccountType() : null, "2") || k2.a.a.a().v()) {
            return;
        }
        n7();
    }

    public void o3() {
        this.Y.ua();
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onDestroy() {
        fa.d.a.h();
        t8.a.f().m(this);
        NoticeManagerNew.getInstance().closeNotice();
        lb.a aVar = this.X;
        if (aVar != null) {
            aVar.q();
        }
        z0.a.x(true);
        ca.e0.b(this);
        super.onDestroy();
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onEventShowErrorMsg(ShowErrorMsgEvent showErrorMsgEvent) {
        k.f(showErrorMsgEvent, "event");
        re.c.d().t(showErrorMsgEvent);
        w.w(w.a, new r(this, showErrorMsgEvent), null, null, 6, null);
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void onEventTimeChanged(TimeChangedEvent timeChangedEvent) {
        k.f(timeChangedEvent, "event");
        NotificationBar notificationBar = (NotificationBar) g6(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.setTime(timeChangedEvent.getTimeInfo());
        }
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void onEventUsbChanged(UsbChangedEvent usbChangedEvent) {
        k.f(usbChangedEvent, "event");
        NotificationBar notificationBar = (NotificationBar) g6(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.G();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean zOnKeyDown;
        f9.b bVarD;
        k.f(keyEvent, "event");
        v2.e.d(2, "c" + i);
        if (i == 82 && keyEvent.getAction() == 0) {
            lb.a aVar = this.X;
            zOnKeyDown = aVar != null ? aVar.u() : false;
            if (zOnKeyDown) {
                return true;
            }
        } else {
            zOnKeyDown = false;
        }
        if (i == 19) {
            int i2 = R.id.mGridTab;
            if (((VerticalGridView) g6(i2)).getFocusedChild() != null && ((VerticalGridView) g6(i2)).getSelectedPosition() == 0) {
                y yVar = this.J;
                if (yVar != null) {
                    yVar.n(true);
                }
                A6(true);
                if (J6(0) || J6(1)) {
                    ((NotificationBar) g6(R.id.mNotificationBar)).o();
                } else {
                    ((NotificationBar) g6(R.id.mNotificationBar)).v();
                }
                zOnKeyDown = true;
            }
        } else if (i == 20) {
            if (((NotificationBar) g6(R.id.mNotificationBar)).getFocusedChild() != null) {
                y yVar2 = this.J;
                if (yVar2 != null) {
                    yVar2.n(false);
                }
                A6(false);
                ((VerticalGridView) g6(R.id.mGridTab)).requestFocus();
            } else {
                int i3 = R.id.mGridTab;
                if (((VerticalGridView) g6(i3)).getFocusedChild() != null && ((VerticalGridView) g6(i3)).getSelectedPosition() == ((VerticalGridView) g6(i3)).getChildCount() - 1) {
                }
            }
            zOnKeyDown = true;
        }
        if (!zOnKeyDown && this.Y.na()) {
            zOnKeyDown = this.Y.onKeyDown(i, keyEvent);
        }
        if (!zOnKeyDown) {
            int i4 = R.id.mViewPager;
            if (((ViewPager2) g6(i4)).getCurrentItem() < this.V.size()) {
                j jVar = this.K;
                if ((jVar == null || (bVarD = jVar.d(((ViewPager2) g6(i4)).getCurrentItem())) == null || !bVarD.U4()) ? false : true) {
                    j jVar2 = this.K;
                    k.c(jVar2);
                    f9.b bVarD2 = jVar2.d(((ViewPager2) g6(i4)).getCurrentItem());
                    k.c(bVarD2);
                    zOnKeyDown = bVarD2.onKeyDown(i, keyEvent);
                }
            }
        }
        return zOnKeyDown ? zOnKeyDown : super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        boolean zOa = this.Y.na() ? this.Y.oa(i, keyEvent) : false;
        return zOa ? zOa : super.onKeyUp(i, keyEvent);
    }

    @re.m
    public final void orderPaymentSuccessfulEvent(OrderPaymentSuccessfulEvent orderPaymentSuccessfulEvent) {
        k.f(orderPaymentSuccessfulEvent, "event");
        i2.b.d(this.I, "收到订单支付成功，刷新授权信息和SLB", new Object[0]);
        h5().g6(AuthAndSlbRefreshSource.ORDER_SUCCESS);
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void playSearchLiveChannel(PlayVoiceSearchLiveEvent playVoiceSearchLiveEvent) {
        k.f(playVoiceSearchLiveEvent, "event");
        if (!g7.f.a.B() || wa.b.c(playVoiceSearchLiveEvent.getChannelCode())) {
            return;
        }
        ca.y.d(ca.y.a, this, LiveVoiceSearchActivity.class, null, new s(playVoiceSearchLiveEvent), 2, null);
        w1.a.e();
        re.c.d().m(new StopWhenPlayVoiceLiveEvent());
    }

    public void r(String str) {
        ab.a aVar = ab.a.a;
        if (aVar.g() != null) {
            GetAuthInfoResult getAuthInfoResultG = aVar.g();
            GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
            k.c(data);
            this.Z = data;
        }
        e0 e0Var = e0.a;
        if (e0Var.L()) {
            GetAuthInfoResultData getAuthInfoResultData = this.Z;
            if (getAuthInfoResultData == null) {
                k.u("freeData");
                getAuthInfoResultData = null;
            }
            if (k.a(getAuthInfoResultData.getGetFreeAuthFlag(), "yes")) {
                GetAuthInfoResultData getAuthInfoResultData2 = this.Z;
                if (getAuthInfoResultData2 == null) {
                    k.u("freeData");
                    getAuthInfoResultData2 = null;
                }
                if (k.a(getAuthInfoResultData2.getUserIdentity(), "1")) {
                    GetAuthInfoResultData getAuthInfoResultData3 = this.Z;
                    if (getAuthInfoResultData3 == null) {
                        k.u("freeData");
                        getAuthInfoResultData3 = null;
                    }
                    if (k.a(getAuthInfoResultData3.getHasPay(), "0")) {
                        GetAuthInfoResultData getAuthInfoResultData4 = this.Z;
                        if (getAuthInfoResultData4 == null) {
                            k.u("freeData");
                            getAuthInfoResultData4 = null;
                        }
                        if (k.a(getAuthInfoResultData4.getHasFreeAuth(), "0")) {
                            if (!k2.a.a.a().E()) {
                                h5().p5();
                                return;
                            }
                            x0 x0Var = new x0();
                            o oVarA4 = a4();
                            k.e(oVarA4, "supportFragmentManager");
                            x0Var.B9(oVarA4, "NewUserFirstDialog");
                            return;
                        }
                    }
                }
            }
        }
        k2.a aVar2 = k2.a.a;
        if (!aVar2.a().H()) {
            UserInfo userInfoX = e0Var.x();
            if (userInfoX != null) {
                userInfoX.setHasPay("0");
            }
            if (str == null) {
                str = "";
            }
            com.module.basemvp.a.F5(this, str, false, "apk", null, null, null, null, 122, null);
            return;
        }
        d1 d1Var = d1.a;
        o oVarA5 = a4();
        k.e(oVarA5, "supportFragmentManager");
        d1Var.a(oVarA5, "CommonTipDialog");
        this.j0 = null;
        NotificationBar notificationBar = (NotificationBar) g6(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.H();
        }
        Z6();
        UserInfo userInfoX2 = e0Var.x();
        if (k.a(userInfoX2 != null ? userInfoX2.getAccountType() : null, "2") && !aVar2.a().v()) {
            n7();
        } else if (e0Var.L() && e0Var.D()) {
            m7();
        }
    }

    public void r0(Exception exc) {
        AdvertiseLayout advertiseLayout;
        int i = R.id.adLayout;
        AdvertiseLayout advertiseLayout2 = (AdvertiseLayout) g6(i);
        Object tag = advertiseLayout2 != null ? advertiseLayout2.getTag() : null;
        TextView textView = tag instanceof TextView ? (TextView) tag : null;
        if (textView != null && (advertiseLayout = (AdvertiseLayout) g6(i)) != null) {
            advertiseLayout.removeView(textView);
        }
        AdvertiseLayout advertiseLayout3 = (AdvertiseLayout) g6(i);
        if (advertiseLayout3 == null) {
            return;
        }
        advertiseLayout3.setTag(null);
    }

    @re.m
    public final void refreshAuthAndSlbEvent(RefreshAuthAndSlbEvent refreshAuthAndSlbEvent) {
        k.f(refreshAuthAndSlbEvent, "event");
        h5().g6(refreshAuthAndSlbEvent.getSource());
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void refreshTableMessage(RefreshTableTitleEvent refreshTableTitleEvent) {
        y yVar;
        k.f(refreshTableTitleEvent, "event");
        y yVar2 = this.J;
        boolean z = false;
        if (yVar2 != null && !yVar2.d()) {
            z = true;
        }
        if (z && (yVar = this.J) != null) {
            yVar.notifyDataSetChanged();
        }
        re.c.d().t(refreshTableTitleEvent);
    }

    @re.m
    public final void refreshUerInfoDisplayMessage(RefreshUerInfoDisplayEvent refreshUerInfoDisplayEvent) {
        k.f(refreshUerInfoDisplayEvent, "event");
        NotificationBar notificationBar = (NotificationBar) g6(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.H();
        }
        if (refreshUerInfoDisplayEvent.getUserIdentityChanged()) {
            re.c.d().m(new ChangeUserAccountSuccessEvent());
            d1 d1Var = d1.a;
            o oVarA4 = a4();
            k.e(oVarA4, "supportFragmentManager");
            d1Var.a(oVarA4, "CommonTipDialog");
        }
    }

    @re.m
    public final void showJoinMembershipMessage(ShowJoinMembershipEvent showJoinMembershipEvent) {
        k.f(showJoinMembershipEvent, "event");
        this.i0 = true;
        D6();
    }

    @re.m
    public final void updateCouponReceiveStatus(UpdateCouponReceiveStatus updateCouponReceiveStatus) {
        k.f(updateCouponReceiveStatus, "event");
        NotificationBar notificationBar = (NotificationBar) g6(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.F();
        }
    }

    public void w(boolean z) {
        v vVar;
        if (z && (vVar = this.k0) != null) {
            vVar.n9();
        }
        d1 d1Var = d1.a;
        o oVarA4 = a4();
        k.e(oVarA4, "supportFragmentManager");
        String string = H4().getString(com.module.R.string.login_invaild_text);
        if (string == null) {
            string = "";
        }
        String string2 = H4().getString(com.module.R.string.commmon_refresh_text);
        if (string2 == null) {
            string2 = "";
        }
        d1.j(d1Var, oVarA4, string, "", string2, true, new e0(this), false, null, false, 384, null);
    }

    public void w0() {
        runOnUiThread(new f8.e(this));
    }

    public void x0(String str, List<String> list) {
        k.f(str, "msg");
        int iHashCode = str.hashCode();
        if (iHashCode == -1867169789) {
            if (str.equals("success")) {
                o1 o1Var = o1.a;
                Context contextH4 = H4();
                String string = H4().getResources().getString(com.module.R.string.home_coupon_receive);
                k.e(string, "context.resources.getStr…ring.home_coupon_receive)");
                o1.d(o1Var, contextH4, string, 0, 0, 12, null);
                e0 e0Var = e0.a;
                e0Var.Z(false);
                e0Var.b();
                e0Var.h0(0);
                String json = v2.d.a().toJson(this.f442f0);
                NotificationBar notificationBar = (NotificationBar) g6(R.id.mNotificationBar);
                if (notificationBar != null) {
                    notificationBar.F();
                }
                m mVar = this.g0;
                k.c(mVar);
                mVar.m9();
                this.g0 = null;
                sb.c.q(ob.i.d("http://module_mine/UserCenterActivity").u("SELECTED_POSITION", 1).w("couponIdList", json).u("SELECTED_FRAGMENT_POSITION", 1), H4(), null, 2, null);
                return;
            }
            return;
        }
        if (iHashCode != -1787829842) {
            if (iHashCode == -1281977283 && str.equals("failed")) {
                if (e0.a.t() > 2) {
                    String string2 = getResources().getString(com.module.R.string.coupons_retrieve_failed_again);
                    k.e(string2, "resources.getString(com.…ns_retrieve_failed_again)");
                    Toast.makeText(H4(), string2, 1).show();
                    return;
                } else {
                    String string3 = getResources().getString(com.module.R.string.coupons_retrieve_failed);
                    k.e(string3, "resources.getString(com.….coupons_retrieve_failed)");
                    Toast.makeText(H4(), string3, 0).show();
                    return;
                }
            }
            return;
        }
        if (str.equals("noQualification")) {
            String string4 = getResources().getString(com.module.R.string.coupons_activity_expired);
            k.e(string4, "resources.getString(com.…coupons_activity_expired)");
            e0 e0Var2 = e0.a;
            e0Var2.b();
            e0Var2.h0(0);
            e0Var2.Z(false);
            NotificationBar notificationBar2 = (NotificationBar) g6(R.id.mNotificationBar);
            if (notificationBar2 != null) {
                notificationBar2.F();
            }
            Toast.makeText(H4(), string4, 0).show();
            m mVar2 = this.g0;
            k.c(mVar2);
            mVar2.m9();
            this.g0 = null;
        }
    }

    private final void E6() {
        N6().dismiss();
        NotificationBar notificationBar = (NotificationBar) g6(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.p();
        }
    }

    private final void H6() {
        FirebaseInstanceId.i().j().c(new h(this));
    }

    private final void X6() {
        Iterator<TabBean> it = O6().iterator();
        while (it.hasNext()) {
            String titleStr = it.next().getTitleStr();
            if (k.a(titleStr, getResources().getString(R.string.home_category_live))) {
                this.V.add(k9.d.a.J());
            } else if (k.a(titleStr, getResources().getString(R.string.home_category_featured))) {
                this.V.add(k9.d.a.G());
            } else if (k.a(titleStr, getResources().getString(R.string.home_category_movies))) {
                this.V.add(k9.d.a.K());
            } else if (k.a(titleStr, getResources().getString(R.string.home_category_series))) {
                this.V.add(k9.d.a.L());
            } else if (k.a(titleStr, getResources().getString(R.string.home_category_kids))) {
                this.V.add(k9.d.a.I());
            } else if (k.a(titleStr, getResources().getString(R.string.home_category_anime))) {
                this.V.add(k9.d.a.E());
            } else if (k.a(titleStr, getResources().getString(R.string.home_category_showtime))) {
                this.V.add(k9.d.a.F());
            }
        }
        l lVar = new l(this);
        k kVar = new k(this);
        j jVar = new j(this);
        this.K = jVar;
        jVar.h(lVar, kVar);
        j jVar2 = this.K;
        if (jVar2 != null) {
            jVar2.g(this.L, O6(), this.V, this.Y);
        }
        int i = R.id.mViewPager;
        View childAt = ((ViewPager2) g6(i)).getChildAt(0);
        k.d(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) childAt;
        recyclerView.setClipToPadding(false);
        recyclerView.setClipChildren(false);
        ((ViewPager2) g6(i)).setUserInputEnabled(false);
        ((ViewPager2) g6(i)).setAdapter(this.K);
        ((ViewPager2) g6(i)).setOrientation(1);
        ViewPager2 viewPager2 = (ViewPager2) g6(i);
        k.e(viewPager2, "mViewPager");
        u1.a(viewPager2);
        v2.e.b("i");
        ((ViewPager2) g6(i)).setCurrentItem(0);
        ((AdvertiseLayout) g6(R.id.adLayout)).setColumnUrl(ca.l.a.b(O6().get(0).getTitleStr(), H4()));
        ((ViewPager2) g6(i)).registerOnPageChangeCallback(this.s0);
        ((VerticalGridView) g6(R.id.mGridTab)).post(new f8.d(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:69:0x013a */
    /* JADX WARN: Code duplicated, block: B:80:0x0159 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        if (r6.equals("aaa100082") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r6.equals("aaa100040") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009f, code lost:
    
        if (r6.equals("aaa100019") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a3, code lost:
    
        h7();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
    
        if (r6.equals("aaa100018") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b4, code lost:
    
        if (r6.equals("aaa100017") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bf, code lost:
    
        if (r6.equals("aaa100004") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ca, code lost:
    
        if (r6.equals("portal200001") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d1, code lost:
    
        if (p5() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d3, code lost:
    
        h5().J4();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00de, code lost:
    
        if (r14.h0 != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e0, code lost:
    
        r14.h0 = true;
        r15 = x7.a.a;
        r0 = a4();
        kotlin.jvm.internal.k.e(r0, "supportFragmentManager");
        r15.v(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f7, code lost:
    
        if (r6.equals("portal100054") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fe, code lost:
    
        if (r6.equals("portal100024") == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0105, code lost:
    
        if (kotlin.jvm.internal.k.a(r6, "aaa100017") != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010b, code lost:
    
        if (kotlin.jvm.internal.k.a(r6, "aaa100018") != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0111, code lost:
    
        if (kotlin.jvm.internal.k.a(r6, "portal100024") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0114, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0115, code lost:
    
        if (r1 == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0117, code lost:
    
        r15 = ca.d1.a;
        r0 = a4();
        kotlin.jvm.internal.k.e(r0, "supportFragmentManager");
        r15.c(r0, new com.main.ui.activity.HomeActivity.x(r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012a, code lost:
    
        k7(r14, false, false, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0022, code lost:
    
        if (r6.equals("EA17") == false) goto L67;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i7(com.module.event.ShowErrorMsgEvent r15) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.main.ui.activity.HomeActivity.i7(com.module.event.ShowErrorMsgEvent):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l7() {
        if (!N6().isShowing()) {
            N6().A();
        } else {
            E6();
        }
    }

    private final void o7() {
        boolean z;
        String strD = m2.c.d();
        k.e(strD, "getDeviceToken()");
        if (strD.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        db.f.f.a().z0().subscribe(new h0(this));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (N6().isShowing()) {
            E6();
        } else {
            v5();
        }
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.F = false;
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onResume() {
        lb.a aVar;
        super.onResume();
        re.c.d().m(new MsgUnReadSizeUpdateEvent());
        if (Build.VERSION.SDK_INT >= 28 && (aVar = this.X) != null) {
            aVar.o();
        }
        g7();
        c0.a.t(this);
        n.e(this);
        av.x0.g(this);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.F = true;
    }

    public void z1() {
        v5();
    }
}
