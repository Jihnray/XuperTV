package uc;

import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.bean.TabBean;
import com.module.db.UmengPushDao;
import com.module.event.ChangeUserAccountSuccessEvent;
import com.module.event.MsgUnReadSizeUpdateEvent;
import com.module.event.RefreshTableTitleEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.event.ShowErrorMsgEvent;
import com.module.event.TimeChangedEvent;
import com.module.event.UsbChangedEvent;
import com.module.view.AdvertiseLayout;
import com.open.leanback.widget.HorizontalGridView;
import com.vod.R;
import com.vod.view.NotificationBar;
import com.widget.custom.CustomViewPager;
import com.zhy.autolayout.AutoFrameLayout;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import org.model.notice.NoticeManagerNew;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v1 extends com.module.basemvp.a<rc.d0> implements pc.p, w8.c {
    private c9.y H;
    private mc.n0 I;
    private int K;
    private lb.a L;
    private GetAuthInfoResultData V;
    private m9.i X;
    private int Y;
    public Map<Integer, View> f0 = new LinkedHashMap();
    private final td.f F = td.g.a(new j(this));
    private final String G = "HomeActivity";
    private ArrayList<f9.b> J = new ArrayList<>();
    private final td.f W = td.g.a(a.e);
    private final i Z = new i(this);
    private final h d0 = new h(this);
    private e e0 = new e(this);

    /* JADX INFO: Access modifiers changed from: private */
    public final void E6(boolean z) {
        aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            androidx.fragment.app.o oVarA4 = a4();
            kotlin.jvm.internal.k.e(oVarA4, "supportFragmentManager");
            aa.a.a.a(aVar, oVarA4, z, null, o.e, 4, null);
        }
    }

    public View Z5(int i) {
        Map<Integer, View> map = this.f0;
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

    protected boolean n5() {
        return true;
    }

    private final void A6() {
        m2.e eVar = m2.e.a;
        if (eVar.c(1)) {
            int i = R.id.mIvLogoCover;
            ((ImageView) Z5(i)).setImageResource(R.mipmap.icon_cover_halloween);
            ((ImageView) Z5(i)).setVisibility(0);
        } else if (eVar.c(2)) {
            int i2 = R.id.mIvLogoCover;
            ((ImageView) Z5(i2)).setImageResource(R.mipmap.icon_cover_christmas);
            ((ImageView) Z5(i2)).setVisibility(0);
        } else {
            if (!eVar.c(3)) {
                ((ImageView) Z5(R.id.mIvLogoCover)).setVisibility(8);
                return;
            }
            int i3 = R.id.mIvLogoCover;
            ((ImageView) Z5(i3)).setImageResource(R.mipmap.icon_cover_newyear);
            ((ImageView) Z5(i3)).setVisibility(0);
        }
    }

    private final void D6(String str, boolean z, String str2) {
        ca.d1 d1Var = ca.d1.a;
        androidx.fragment.app.o oVarA4 = a4();
        kotlin.jvm.internal.k.e(oVarA4, "supportFragmentManager");
        String string = getString(R.string.tip_handle_later);
        kotlin.jvm.internal.k.e(string, "getString(R.string.tip_handle_later)");
        this.X = ca.d1.e(d1Var, oVarA4, str, str2, string, z, new n(), false, null, false, 192, null);
    }

    private final void F6(boolean z) {
        ca.d1 d1Var = ca.d1.a;
        androidx.fragment.app.o oVarA4 = a4();
        kotlin.jvm.internal.k.e(oVarA4, "supportFragmentManager");
        String string = H4().getString(R.string.play_not_link_email);
        kotlin.jvm.internal.k.e(string, "context.getString(R.string.play_not_link_email)");
        String string2 = H4().getString(R.string.account_binding);
        kotlin.jvm.internal.k.e(string2, "context.getString(R.string.account_binding)");
        String string3 = H4().getString(R.string.account_login);
        kotlin.jvm.internal.k.e(string3, "context.getString(R.string.account_login)");
        m9.i iVarE = ca.d1.e(d1Var, oVarA4, string, string2, string3, false, new p(this), false, null, false, 192, null);
        this.X = iVarE;
        if (z) {
            if (iVarE != null) {
                androidx.fragment.app.o oVarA5 = a4();
                kotlin.jvm.internal.k.e(oVarA5, "supportFragmentManager");
                iVarE.B9(oVarA5, "CommonTipDialog");
            }
            this.X = null;
        }
    }

    static /* synthetic */ void G6(v1 v1Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        v1Var.F6(z);
    }

    private final void H6() {
        String string = getString(R.string.auth_tip_no_access_play);
        kotlin.jvm.internal.k.e(string, "getString(R.string.auth_tip_no_access_play)");
        ca.d1 d1Var = ca.d1.a;
        androidx.fragment.app.o oVarA4 = a4();
        kotlin.jvm.internal.k.e(oVarA4, "supportFragmentManager");
        String string2 = getString(R.string.tip_handle_later);
        kotlin.jvm.internal.k.e(string2, "getString(R.string.tip_handle_later)");
        ca.d1.e(d1Var, oVarA4, string, "", string2, true, new q(), false, null, false, 448, null);
    }

    private final int l6() {
        return ((Number) this.W.getValue()).intValue();
    }

    private final boolean m6(int i) {
        View viewFindViewByPosition;
        RecyclerView.p layoutManager = ((HorizontalGridView) Z5(R.id.mGridTab)).getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(i)) == null) {
            return false;
        }
        return viewFindViewByPosition.hasFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<TabBean> n6() {
        return (ArrayList) this.F.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer q6() {
        return Integer.valueOf(new UmengPushDao().queryMessageUnReadSize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void v6() {
        NotificationBar notificationBar = (NotificationBar) Z5(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.setOnGuideCallback(f.e);
        }
    }

    private final void w6() {
        if (k2.a.a.a().I()) {
            ArrayList<TabBean> arrayListN6 = n6();
            int iL6 = l6();
            String string = getResources().getString(R.string.home_category_uhd);
            kotlin.jvm.internal.k.e(string, "resources.getString(R.string.home_category_uhd)");
            arrayListN6.add(iL6, new TabBean(string, R.mipmap.icon_navigation_title_uhd));
        }
        c9.y yVar = new c9.y(H4());
        this.H = yVar;
        yVar.k(n6());
        ((HorizontalGridView) Z5(R.id.mGridTab)).setAdapter(this.H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y6(v1 v1Var) {
        kotlin.jvm.internal.k.f(v1Var, "this$0");
        ((HorizontalGridView) v1Var.Z5(R.id.mGridTab)).requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z6(v1 v1Var) {
        kotlin.jvm.internal.k.f(v1Var, "this$0");
        v1Var.r5();
        return false;
    }

    public void P2() {
        AdvertiseLayout advertiseLayout;
        int i = R.id.adLayout;
        AdvertiseLayout advertiseLayout2 = (AdvertiseLayout) Z5(i);
        Object tag = advertiseLayout2 != null ? advertiseLayout2.getTag() : null;
        TextView textView = tag instanceof TextView ? (TextView) tag : null;
        if (textView != null && (advertiseLayout = (AdvertiseLayout) Z5(i)) != null) {
            advertiseLayout.removeView(textView);
        }
        AdvertiseLayout advertiseLayout3 = (AdvertiseLayout) Z5(i);
        if (advertiseLayout3 != null) {
            advertiseLayout3.setTag(null);
        }
        z8.c.b(H4(), z8.c.d(H4(), d9.b.d.b()), false);
    }

    public void R0(String str) {
        kotlin.jvm.internal.k.f(str, "error");
        com.module.basemvp.a.F5(this, str, false, "/heartbeat", null, null, null, null, 122, null);
    }

    public void S() {
        int i = R.id.adLayout;
        if (((AdvertiseLayout) Z5(i)) == null) {
            return;
        }
        TextView textView = new TextView(this);
        textView.setTextColor(getResources().getColor(R.color.color_main));
        textView.setTextSize(0, bd.b.g(30));
        AutoFrameLayout.a aVar = new AutoFrameLayout.a(-2, -2);
        ((FrameLayout.LayoutParams) aVar).gravity = 85;
        ((FrameLayout.LayoutParams) aVar).rightMargin = bd.b.j(60);
        ((FrameLayout.LayoutParams) aVar).bottomMargin = bd.b.j(60);
        ((AdvertiseLayout) Z5(i)).setTag(textView);
        ((AdvertiseLayout) Z5(i)).addView(textView, aVar);
    }

    protected void U4() {
        c9.y yVar = this.H;
        if (yVar != null) {
            yVar.m(this.Z);
        }
        x6();
        NotificationBar notificationBar = (NotificationBar) Z5(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.setOnIconClickListener(new b(this));
        }
        t8.a.f().i(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (keyEvent.isLongPress()) {
            this.Y = keyEvent.getKeyCode();
        }
        if (keyEvent.getKeyCode() != this.Y && keyEvent.getAction() == 0) {
            this.Y = keyEvent.getKeyCode();
            gc.d.c(String.valueOf(keyEvent.getKeyCode()), "start");
        } else if (keyEvent.getAction() == 1) {
            this.Y = 0;
            gc.d.c(String.valueOf(keyEvent.getKeyCode()), "stop");
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void f(String str) {
        kotlin.jvm.internal.k.f(str, "areaFlag");
        if (!(str.length() > 0)) {
            ((TextView) Z5(R.id.mTextAreaFlag)).setVisibility(8);
            return;
        }
        int i = R.id.mTextAreaFlag;
        ((TextView) Z5(i)).setVisibility(0);
        ((TextView) Z5(i)).setText(str);
    }

    public void h1(long j, long j2) {
        AdvertiseLayout advertiseLayout = (AdvertiseLayout) Z5(R.id.adLayout);
        Object tag = advertiseLayout != null ? advertiseLayout.getTag() : null;
        TextView textView = tag instanceof TextView ? (TextView) tag : null;
        long j3 = (((long) 100) * j) / j2;
        String string = H4().getString(com.mobile.autoupdate.R.string.download_ing_notify);
        kotlin.jvm.internal.k.e(string, "context.getString(com.mo…ring.download_ing_notify)");
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String str = String.format("%s%d%%", Arrays.copyOf(new Object[]{string, Long.valueOf(j3)}, 2));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        if (textView == null) {
            return;
        }
        textView.setText(Html.fromHtml(str));
    }

    @re.m
    public final void handleExchangeSuccess(h2.b bVar) {
        kotlin.jvm.internal.k.f(bVar, "event");
        if (eb.e0.a.x() != null) {
            ((rc.d0) h5()).g2();
            ((rc.d0) h5()).j4();
        }
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void handleMessageUpdateEvent(MsgUnReadSizeUpdateEvent msgUnReadSizeUpdateEvent) {
        kotlin.jvm.internal.k.f(msgUnReadSizeUpdateEvent, "event");
        Observable.fromCallable(new r1()).compose(v2.f.b()).subscribe(new s1(new c(this)), new t1(d.e));
    }

    protected int l5() {
        return R.layout.activity_vod_home;
    }

    public void n(GetAuthInfoResult getAuthInfoResult) {
        kotlin.jvm.internal.k.f(getAuthInfoResult, "result");
        v2.e.b("k");
        GetAuthInfoResultData data = getAuthInfoResult.getData();
        kotlin.jvm.internal.k.c(data);
        this.V = data;
        if (data == null) {
            kotlin.jvm.internal.k.u("freeData");
            data = null;
        }
        if (kotlin.jvm.internal.k.a(data.getGetFreeAuthFlag(), "yes")) {
            GetAuthInfoResultData getAuthInfoResultData = this.V;
            if (getAuthInfoResultData == null) {
                kotlin.jvm.internal.k.u("freeData");
                getAuthInfoResultData = null;
            }
            if (kotlin.jvm.internal.k.a(getAuthInfoResultData.getUserIdentity(), "1")) {
                GetAuthInfoResultData getAuthInfoResultData2 = this.V;
                if (getAuthInfoResultData2 == null) {
                    kotlin.jvm.internal.k.u("freeData");
                    getAuthInfoResultData2 = null;
                }
                if (kotlin.jvm.internal.k.a(getAuthInfoResultData2.getHasPay(), "0")) {
                    GetAuthInfoResultData getAuthInfoResultData3 = this.V;
                    if (getAuthInfoResultData3 == null) {
                        kotlin.jvm.internal.k.u("freeData");
                        getAuthInfoResultData3 = null;
                    }
                    if (kotlin.jvm.internal.k.a(getAuthInfoResultData3.getHasFreeAuth(), "0")) {
                        if (!k2.a.a.a().E()) {
                            ((rc.d0) h5()).b4();
                            return;
                        }
                        m9.x0 x0Var = new m9.x0();
                        androidx.fragment.app.o oVarA4 = a4();
                        kotlin.jvm.internal.k.e(oVarA4, "supportFragmentManager");
                        x0Var.B9(oVarA4, "NewUserFirstDialog");
                        return;
                    }
                }
            }
        }
        if (k2.a.a.a().H()) {
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarA5 = a4();
            kotlin.jvm.internal.k.e(oVarA5, "supportFragmentManager");
            d1Var.a(oVarA5, "CommonTipDialog");
            NotificationBar notificationBar = (NotificationBar) Z5(R.id.mNotificationBar);
            if (notificationBar != null) {
                notificationBar.H();
            }
            getAuthInfoResult.getData();
            if (eb.e0.a.Q()) {
                G6(this, false, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: o6, reason: from bridge method before code generation */
    public rc.d0 i5() {
        return new rc.d0(this, this);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        fa.d.a.h();
        t8.a.f().m(this);
        NoticeManagerNew.getInstance().closeNotice();
        lb.a aVar = this.L;
        if (aVar != null) {
            aVar.q();
        }
        ca.z0.a.x(true);
        ca.e0.b(this);
        super.onDestroy();
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onEventShowErrorMsg(ShowErrorMsgEvent showErrorMsgEvent) {
        kotlin.jvm.internal.k.f(showErrorMsgEvent, "event");
        re.c.d().t(showErrorMsgEvent);
        ca.w.w(ca.w.a, new k(this, showErrorMsgEvent), null, null, 6, null);
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void onEventTimeChanged(TimeChangedEvent timeChangedEvent) {
        kotlin.jvm.internal.k.f(timeChangedEvent, "event");
        NotificationBar notificationBar = (NotificationBar) Z5(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.setTime(timeChangedEvent.getTimeInfo());
        }
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void onEventUsbChanged(UsbChangedEvent usbChangedEvent) {
        kotlin.jvm.internal.k.f(usbChangedEvent, "event");
        NotificationBar notificationBar = (NotificationBar) Z5(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.G();
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f0 */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean zU;
        kotlin.jvm.internal.k.f(keyEvent, "event");
        StringBuilder sb = new StringBuilder();
        sb.append('c');
        sb.append(i);
        v2.e.d(2, sb.toString());
        boolean zOnKeyDown = true;
        if (i == 82 && keyEvent.getAction() == 0) {
            lb.a aVar = this.L;
            zU = aVar != null ? aVar.u() : false;
            if (zU) {
                return true;
            }
        } else {
            zU = false;
        }
        if (i != 19) {
            if (i != 20) {
                zOnKeyDown = zU;
            } else if (((NotificationBar) Z5(R.id.mNotificationBar)).getFocusedChild() != null) {
                c9.y yVar = this.H;
                if (yVar != null) {
                    yVar.n(false);
                }
                ((HorizontalGridView) Z5(R.id.mGridTab)).requestFocus();
            } else if (((HorizontalGridView) Z5(R.id.mGridTab)).getFocusedChild() != null) {
                c9.y yVar2 = this.H;
                if (yVar2 != null) {
                    yVar2.n(true);
                }
                ((CustomViewPager) Z5(R.id.mViewPager)).requestFocus();
            } else {
                zOnKeyDown = zU;
            }
        } else if (((HorizontalGridView) Z5(R.id.mGridTab)).getFocusedChild() != null) {
            c9.y yVar3 = this.H;
            if (yVar3 != null) {
                yVar3.n(true);
            }
            if (eb.e0.a.K()) {
                if (m6(0) || m6(1) || m6(2)) {
                    ((NotificationBar) Z5(R.id.mNotificationBar)).o();
                } else {
                    ((NotificationBar) Z5(R.id.mNotificationBar)).v();
                }
            } else if (m6(0) || m6(1)) {
                ((NotificationBar) Z5(R.id.mNotificationBar)).o();
            } else {
                ((NotificationBar) Z5(R.id.mNotificationBar)).v();
            }
        } else {
            zOnKeyDown = zU;
        }
        if (!zOnKeyDown) {
            int i2 = R.id.mViewPager;
            if (((CustomViewPager) Z5(i2)).getCurrentItem() < this.J.size() && this.J.get(((CustomViewPager) Z5(i2)).getCurrentItem()).U4()) {
                zOnKeyDown = this.J.get(((CustomViewPager) Z5(i2)).getCurrentItem()).onKeyDown(i, keyEvent);
            }
        }
        return zOnKeyDown ? zOnKeyDown : super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        return super.onKeyUp(i, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x011d */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void r(String str) {
        boolean z;
        GetAuthInfoResultData data;
        GetAuthInfoResultData data2;
        ab.a aVar = ab.a.a;
        if (aVar.g() != null) {
            GetAuthInfoResult getAuthInfoResultG = aVar.g();
            GetAuthInfoResultData data3 = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
            kotlin.jvm.internal.k.c(data3);
            this.V = data3;
        }
        GetAuthInfoResultData getAuthInfoResultData = this.V;
        if (getAuthInfoResultData == null) {
            kotlin.jvm.internal.k.u("freeData");
            getAuthInfoResultData = null;
        }
        if (kotlin.jvm.internal.k.a(getAuthInfoResultData.getGetFreeAuthFlag(), "yes")) {
            GetAuthInfoResultData getAuthInfoResultData2 = this.V;
            if (getAuthInfoResultData2 == null) {
                kotlin.jvm.internal.k.u("freeData");
                getAuthInfoResultData2 = null;
            }
            if (kotlin.jvm.internal.k.a(getAuthInfoResultData2.getUserIdentity(), "1")) {
                GetAuthInfoResultData getAuthInfoResultData3 = this.V;
                if (getAuthInfoResultData3 == null) {
                    kotlin.jvm.internal.k.u("freeData");
                    getAuthInfoResultData3 = null;
                }
                if (kotlin.jvm.internal.k.a(getAuthInfoResultData3.getHasPay(), "0")) {
                    GetAuthInfoResultData getAuthInfoResultData4 = this.V;
                    if (getAuthInfoResultData4 == null) {
                        kotlin.jvm.internal.k.u("freeData");
                        getAuthInfoResultData4 = null;
                    }
                    if (kotlin.jvm.internal.k.a(getAuthInfoResultData4.getHasFreeAuth(), "0")) {
                        if (!k2.a.a.a().E()) {
                            ((rc.d0) h5()).b4();
                            return;
                        }
                        m9.x0 x0Var = new m9.x0();
                        androidx.fragment.app.o oVarA4 = a4();
                        kotlin.jvm.internal.k.e(oVarA4, "supportFragmentManager");
                        x0Var.B9(oVarA4, "NewUserFirstDialog");
                        return;
                    }
                }
            }
        }
        k2.a aVar2 = k2.a.a;
        if (!aVar2.a().H()) {
            UserInfo userInfoX = eb.e0.a.x();
            if (userInfoX != null) {
                userInfoX.setHasPay("0");
            }
            if (str == null) {
                str = "";
            }
            com.module.basemvp.a.F5(this, str, false, "apk", null, null, null, null, 122, null);
            return;
        }
        ca.d1 d1Var = ca.d1.a;
        androidx.fragment.app.o oVarA5 = a4();
        kotlin.jvm.internal.k.e(oVarA5, "supportFragmentManager");
        d1Var.a(oVarA5, "CommonTipDialog");
        this.X = null;
        NotificationBar notificationBar = (NotificationBar) Z5(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.H();
        }
        eb.e0 e0Var = eb.e0.a;
        UserInfo userInfoX2 = e0Var.x();
        if (kotlin.jvm.internal.k.a(userInfoX2 != null ? userInfoX2.getAccountType() : null, "2") && !aVar2.a().v()) {
            H6();
            return;
        }
        GetAuthInfoResult getAuthInfoResultG2 = aVar.g();
        if (kotlin.jvm.internal.k.a((getAuthInfoResultG2 == null || (data2 = getAuthInfoResultG2.getData()) == null) ? null : data2.getShowFlag(), "1")) {
            GetAuthInfoResult getAuthInfoResultG3 = aVar.g();
            if (kotlin.jvm.internal.k.a((getAuthInfoResultG3 == null || (data = getAuthInfoResultG3.getData()) == null) ? null : data.getRenewFlag(), "2")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        boolean z7 = !z;
        if (str != null) {
            switch (str.hashCode()) {
                case -396103032:
                    if (!str.equals("portal100041")) {
                        return;
                    }
                    break;
                case -396103031:
                    if (str.equals("portal100042")) {
                        UserInfo userInfoX3 = e0Var.x();
                        if (userInfoX3 != null) {
                            userInfoX3.setHasPay("1");
                        }
                        String string = z ? getString(R.string.auth_tip_vip_over_due) : getString(R.string.auth_tip_vip_over_due_local);
                        kotlin.jvm.internal.k.e(string, "if (isShowPurchase) {\n  …al)\n                    }");
                        String string2 = getString(R.string.personal_renewal_now);
                        kotlin.jvm.internal.k.e(string2, "getString(R.string.personal_renewal_now)");
                        D6(string, z7, string2);
                        return;
                    }
                    return;
                case -338366812:
                    if (!str.equals("aaa100048")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            UserInfo userInfoX4 = e0Var.x();
            if (userInfoX4 != null) {
                userInfoX4.setHasPay("0");
            }
            String string3 = z ? getString(R.string.auth_tip_not_vip) : getString(R.string.auth_tip_not_vip_local);
            kotlin.jvm.internal.k.e(string3, "if (isShowPurchase) {\n  …al)\n                    }");
            if (e0Var.Q()) {
                G6(this, false, 1, null);
                return;
            }
            String string4 = getString(R.string.personal_join_membership);
            kotlin.jvm.internal.k.e(string4, "getString(R.string.personal_join_membership)");
            D6(string3, z7, string4);
        }
    }

    public void r0(Exception exc) {
        AdvertiseLayout advertiseLayout;
        int i = R.id.adLayout;
        AdvertiseLayout advertiseLayout2 = (AdvertiseLayout) Z5(i);
        Object tag = advertiseLayout2 != null ? advertiseLayout2.getTag() : null;
        TextView textView = tag instanceof TextView ? (TextView) tag : null;
        if (textView != null && (advertiseLayout = (AdvertiseLayout) Z5(i)) != null) {
            advertiseLayout.removeView(textView);
        }
        AdvertiseLayout advertiseLayout3 = (AdvertiseLayout) Z5(i);
        if (advertiseLayout3 == null) {
            return;
        }
        advertiseLayout3.setTag(null);
    }

    @re.m(sticky = true, threadMode = ThreadMode.MAIN)
    public final void refreshTableMessage(RefreshTableTitleEvent refreshTableTitleEvent) {
        c9.y yVar;
        kotlin.jvm.internal.k.f(refreshTableTitleEvent, "event");
        c9.y yVar2 = this.H;
        boolean z = false;
        if (yVar2 != null && !yVar2.d()) {
            z = true;
        }
        if (z && (yVar = this.H) != null) {
            yVar.notifyDataSetChanged();
        }
        re.c.d().t(refreshTableTitleEvent);
    }

    @re.m
    public final void refreshUerInfoDisplayMessage(RefreshUerInfoDisplayEvent refreshUerInfoDisplayEvent) {
        kotlin.jvm.internal.k.f(refreshUerInfoDisplayEvent, "event");
        NotificationBar notificationBar = (NotificationBar) Z5(R.id.mNotificationBar);
        if (notificationBar != null) {
            notificationBar.H();
        }
        if (refreshUerInfoDisplayEvent.getUserIdentityChanged()) {
            re.c.d().m(new ChangeUserAccountSuccessEvent());
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarA4 = a4();
            kotlin.jvm.internal.k.e(oVarA4, "supportFragmentManager");
            d1Var.a(oVarA4, "CommonTipDialog");
        }
    }

    private final void B6() {
        if (isFinishing()) {
            return;
        }
        m9.a aVar = new m9.a();
        String string = getString(R.string.login_failed);
        kotlin.jvm.internal.k.e(string, "getString(R.string.login_failed)");
        String string2 = getString(R.string.account_disenable, ca.w.a.E());
        kotlin.jvm.internal.k.e(string2, "getString(R.string.accou…EmailUtil.getSyncEmail())");
        aVar.F9(string, string2);
        androidx.fragment.app.o oVarA4 = a4();
        kotlin.jvm.internal.k.e(oVarA4, "supportFragmentManager");
        aVar.B9(oVarA4, "AccountDisenableDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:61:0x0100 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (r6.equals("aaa100082") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r6.equals("aaa100040") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0088, code lost:
    
        if (r6.equals("aaa100019") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008c, code lost:
    
        B6();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
    
        if (r6.equals("aaa100018") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009c, code lost:
    
        if (r6.equals("aaa100017") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a6, code lost:
    
        if (r6.equals("aaa100004") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b0, code lost:
    
        if (r6.equals("portal200001") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b3, code lost:
    
        p5();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bf, code lost:
    
        if (r6.equals("portal100054") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r6.equals("portal100024") == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cd, code lost:
    
        if (kotlin.jvm.internal.k.a(r6, "aaa100017") != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d3, code lost:
    
        if (kotlin.jvm.internal.k.a(r6, "aaa100018") != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d9, code lost:
    
        if (kotlin.jvm.internal.k.a(r6, "portal100024") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00dc, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00de, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
    
        if (r15 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e1, code lost:
    
        r15 = ca.d1.a;
        r0 = a4();
        kotlin.jvm.internal.k.e(r0, "supportFragmentManager");
        r15.c(r0, new uc.v1.m(r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f3, code lost:
    
        E6(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (r6.equals("EA17") == false) goto L59;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C6(com.module.event.ShowErrorMsgEvent r15) {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uc.v1.C6(com.module.event.ShowErrorMsgEvent):void");
    }

    private final void x6() {
        Iterator<TabBean> it = n6().iterator();
        while (it.hasNext()) {
            String titleStr = it.next().getTitleStr();
            if (kotlin.jvm.internal.k.a(titleStr, getResources().getString(R.string.home_category_featured))) {
                this.J.add(wc.k.F0.a(k9.d.a.G()));
            } else if (kotlin.jvm.internal.k.a(titleStr, getResources().getString(R.string.home_category_movies))) {
                this.J.add(wc.k.F0.a(k9.d.a.K()));
            } else if (kotlin.jvm.internal.k.a(titleStr, getResources().getString(R.string.home_category_series))) {
                this.J.add(wc.k.F0.a(k9.d.a.L()));
            } else if (kotlin.jvm.internal.k.a(titleStr, getResources().getString(R.string.home_category_kids))) {
                this.J.add(wc.k.F0.a(k9.d.a.I()));
            } else if (kotlin.jvm.internal.k.a(titleStr, getResources().getString(R.string.home_category_anime))) {
                this.J.add(wc.k.F0.a(k9.d.a.E()));
            } else if (kotlin.jvm.internal.k.a(titleStr, getResources().getString(R.string.home_category_showtime))) {
                this.J.add(wc.k.F0.a(k9.d.a.F()));
            }
        }
        androidx.fragment.app.o oVarA4 = a4();
        kotlin.jvm.internal.k.e(oVarA4, "supportFragmentManager");
        mc.n0 n0Var = new mc.n0(oVarA4, this);
        this.I = n0Var;
        n0Var.d(this.J, n6());
        int i = R.id.mViewPager;
        ((CustomViewPager) Z5(i)).setAdapter(this.I);
        v2.e.b("i");
        ((CustomViewPager) Z5(i)).setCurrentItem(0);
        ((AdvertiseLayout) Z5(R.id.adLayout)).setColumnUrl(ca.l.a.b(n6().get(0).getTitleStr(), H4()));
        ((CustomViewPager) Z5(i)).addOnPageChangeListener(this.d0);
        Iterator<f9.b> it2 = this.J.iterator();
        while (it2.hasNext()) {
            it2.next().c5(new g(this));
        }
        ((HorizontalGridView) Z5(R.id.mGridTab)).post(new u1(this));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        v5();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        fa.d.a.j(this);
        w6();
        v6();
        Looper.myQueue().addIdleHandler(new q1(this));
    }

    @Override // android.app.Activity
    protected void onResume() {
        lb.a aVar;
        super.onResume();
        re.c.d().m(new MsgUnReadSizeUpdateEvent());
        if (Build.VERSION.SDK_INT >= 28 && (aVar = this.L) != null) {
            aVar.o();
        }
        A6();
    }
}
