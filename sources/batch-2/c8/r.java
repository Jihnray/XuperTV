package c8;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import antlr.TokenStreamRewriteEngine;
import antlr.Version;
import ca.n1;
import ca.o1;
import ca.q1;
import ca.s1;
import ca.v0;
import cb.f0;
import cb.h0;
import cb.j2;
import cb.l0;
import cb.l1;
import cb.w1;
import cb.x1;
import com.advertlib.bean.AdInfo;
import com.dcs.bean.DomainInfo;
import com.mobile.bean.UpdateBean;
import com.module.R;
import com.module.event.AuthAndSlbRefreshSource;
import com.module.event.ChangeUserAccountSuccessEvent;
import com.module.event.ClosePersonalEvent;
import com.module.event.FreeColumnGetDataEvent;
import com.module.event.LoginSuccessEvent;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.event.LogoutEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.event.RequestLiveColumnSuccessEvent;
import com.module.event.ShowErrorMsgEvent;
import com.module.event.UpdateLiveNoticeEvent;
import core.request.result.ActiveData;
import core.request.result.ActiveResult;
import core.request.result.ApkQueryCouponResult;
import core.request.result.ApkReceiveCouponResult;
import core.request.result.AvailableCouponCodeList;
import core.request.result.ChildColumn;
import core.request.result.CouponCodeList;
import core.request.result.ForceBindData;
import core.request.result.FreeDataBean;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.GetColumnContentsResult;
import core.request.result.GetColumnContentsResultData;
import core.request.result.GetDeviceResult;
import core.request.result.GetSlbInfoBeanResultData;
import core.request.result.GiftDaysData;
import core.request.result.LoginResult;
import core.request.result.QueryCouponData;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.w;
import va.a0;
import va.c0;
import va.e0;
import va.s0;
import va.y0;
import va.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r implements a8.a, va.d, c0, va.a, va.j, s0, a0, z, y0, e0, va.b, va.c {
    private final long A;
    private final int B;
    private final td.f C;
    private final td.f D;
    private int E;
    private boolean F;
    private int G;
    private List<String> H;
    private e9.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a8.b f378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f379c;
    private cb.a d;
    private final td.f e;
    private final td.f f;
    private final td.f g;
    private final td.f h;
    private final td.f i;
    private final td.f j;
    private Map<String, Boolean> k;
    private boolean l;
    private w1 m;
    private cb.i n;
    private cb.i o;
    private cb.l p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h0 f380q;
    private Dialog r;
    private n1 s;
    private final Handler t;
    private final List<Long> u;
    private final Runnable v;
    private boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AuthAndSlbRefreshSource f381x;
    private long y;
    private final long z;

    /* JADX INFO: Access modifiers changed from: private */
    public final void v4(ActiveData activeData) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w6(UpdateBean updateBean) {
    }

    public void K5(String str, int i, boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    public void V0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    public void c2(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    public void d2(GiftDaysData giftDaysData) {
        kotlin.jvm.internal.k.f(giftDaysData, "giftDaysData");
    }

    public void s4(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    public void u1(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
    }

    @SuppressLint({"CheckResult"})
    public void z4() {
        Observable.just(1).map(new c(new b(this))).map(new d(new c(this))).compose(v2.f.b()).subscribe(new e(new d(this)), new f(e.e));
    }

    public r(e9.a aVar, a8.b bVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(bVar, "view");
        this.a = aVar;
        this.f378b = bVar;
        this.f379c = r.class.getSimpleName();
        this.e = td.g.a(new s(this));
        this.f = td.g.a(new n(this));
        this.g = td.g.a(new m(this));
        this.h = td.g.a(new q(this));
        this.i = td.g.a(new o(this));
        this.j = td.g.a(new r(this));
        this.k = new LinkedHashMap();
        this.t = new Handler(Looper.getMainLooper());
        this.u = new ArrayList();
        this.v = new n(this);
        this.z = 20000L;
        this.A = 60000L;
        this.B = 3;
        this.C = td.g.a(p.e);
        this.D = td.g.a(t.e);
        this.E = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String A5() {
        return (String) this.C.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A6(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        rVar.n6();
        rVar.m6();
        rVar.G4();
        k2.a aVar = k2.a.a;
        if (aVar.a().U()) {
            ca.w1 w1Var = ca.w1.a;
            Application application = rVar.a.getApplication();
            kotlin.jvm.internal.k.e(application, "activity.application");
            w1Var.h(application);
        }
        s1.a();
        String strE = m2.c.e();
        kotlin.jvm.internal.k.e(strE, "getEnglishAppName()");
        String strM = me.l.m(strE, " ", "", false, 4, null);
        Locale locale = Locale.US;
        kotlin.jvm.internal.k.e(locale, "US");
        String lowerCase = strM.toLowerCase(locale);
        kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db_" + lowerCase;
        d9.b.a aVar2 = d9.b.d;
        String path = aVar2.a().getDatabasePath("user_vod.db").getPath();
        String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-shm_" + lowerCase;
        String path2 = aVar2.a().getDatabasePath("user_vod.db-shm").getPath();
        String str3 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/user_vod.db-wal_" + lowerCase;
        String path3 = aVar2.a().getDatabasePath("user_vod.db-wal").getPath();
        if (aVar.a().x()) {
            rVar.G5().c(path, str);
            if (new File(path2).exists()) {
                rVar.G5().c(path2, str2);
            }
            if (new File(path3).exists()) {
                rVar.G5().c(path3, str3);
            }
        }
        if (aVar.a().w() && new File(str).exists() && !new File(path).exists()) {
            rVar.G5().c(str, path);
            rVar.G5().d(str);
            if (new File(str2).exists()) {
                rVar.G5().c(str2, path2);
                rVar.G5().d(str2);
            }
            if (new File(str3).exists()) {
                rVar.G5().c(str3, path3);
                rVar.G5().d(str3);
            }
        }
        ea.h.a.I(new w(rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean B4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    private final l1 B5() {
        return (l1) this.h.getValue();
    }

    private final void B6() {
        n1 n1Var = this.s;
        if (n1Var != null) {
            if (n1Var != null) {
                n1Var.b();
            }
            this.s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean D4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    private final x1 D5() {
        return (x1) this.j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j2 F5() {
        return (j2) this.e.getValue();
    }

    private final k8.a G5() {
        return (k8.a) this.D.getValue();
    }

    private final void H4() {
        this.t.removeCallbacks(this.v);
        this.f381x = null;
        this.y = 0L;
        this.w = false;
    }

    @SuppressLint({"SimpleDateFormat"})
    private final long J5(String str) throws ParseException {
        Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str);
        if (date != null) {
            return date.getTime();
        }
        return 0L;
    }

    private final void M2() throws ParseException {
        String str;
        this.m = new w1(this);
        eb.e0 e0Var = eb.e0.a;
        String str2 = e0Var.o() + "isHasCouponQualification";
        String str3 = e0Var.o() + "couponQualificationTime";
        String str4 = e0Var.o() + "couponQualificationInvalidTime";
        l2.a aVar = l2.a.a;
        d9.b.a aVar2 = d9.b.d;
        long j = Long.parseLong((String) aVar.a(aVar2.a(), str3, "0"));
        long j2 = Long.parseLong((String) aVar.a(aVar2.a(), str4, "0"));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        kotlin.jvm.internal.k.c(data);
        Date date = simpleDateFormat.parse(data.getNowTime());
        if ((date != null ? date.getTime() : 0L) - j < j2) {
            e0Var.Z(((Boolean) aVar.a(aVar2.a(), str2, Boolean.FALSE)).booleanValue());
            str = null;
        } else {
            str = "1";
        }
        w1 w1Var = this.m;
        if (w1Var == null) {
            kotlin.jvm.internal.k.u("mQueryCouponModel");
            w1Var = null;
        }
        w1Var.c(e0Var.o(), e0Var.p(), null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String N5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P4() {
        if (this.w) {
            this.w = false;
            t6();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U4(ActiveResult activeResult) throws ParseException {
        GetAuthInfoResult getAuthInfoResult = new GetAuthInfoResult("", "", new GetAuthInfoResultData(activeResult.getData().getAuthInfoList(), activeResult.getData().getBindMail(), activeResult.getData().getBindMobile(), activeResult.getData().getHasPay(), activeResult.getData().getRestrictedStatus(), activeResult.getData().getChildLockPwd(), activeResult.getData().getHasPwd(), activeResult.getData().getNowTime(), activeResult.getData().getTips(), activeResult.getData().getType(), activeResult.getData().getRemainingDays(), activeResult.getData().getQrcodeMessage(), activeResult.getData().getQrcodeDisplay(), activeResult.getData().getPayCoreAddress(), activeResult.getData().getUserType(), activeResult.getData().getUserIdentity(), activeResult.getData().getGetFreeAuthFlag(), activeResult.getData().getGetFreeAuthDays(), activeResult.getData().getHasFreeAuth(), activeResult.getData().getShowFlag(), activeResult.getData().getShowType(), activeResult.getData().getRenewFlag(), activeResult.getData().getPlaylistUrl(), activeResult.getData().getAreaFlag(), activeResult.getData().getChargeFlag()));
        ab.a aVar = ab.a.a;
        aVar.o(getAuthInfoResult);
        if (wa.b.f(activeResult.getData().getPayCoreAddress())) {
            String payCoreAddress = activeResult.getData().getPayCoreAddress();
            aVar.p(payCoreAddress != null ? payCoreAddress : "");
        }
        n(getAuthInfoResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X4(LoginResult loginResult) throws ParseException {
        GetAuthInfoResult getAuthInfoResult = new GetAuthInfoResult("", "", new GetAuthInfoResultData(loginResult.getData().getAuthInfoList(), loginResult.getData().getBindMail(), loginResult.getData().getBindMobile(), loginResult.getData().getHasPay(), loginResult.getData().getRestrictedStatus(), loginResult.getData().getChildLockPwd(), loginResult.getData().getHasPwd(), loginResult.getData().getNowTime(), loginResult.getData().getTips(), loginResult.getData().getType(), loginResult.getData().getRemainingDays(), loginResult.getData().getQrcodeMessage(), loginResult.getData().getQrcodeDisplay(), loginResult.getData().getPayCoreAddress(), loginResult.getData().getUserType(), loginResult.getData().getUserIdentity(), loginResult.getData().getGetFreeAuthFlag(), loginResult.getData().getGetFreeAuthDays(), loginResult.getData().getHasFreeAuth(), loginResult.getData().getShowFlag(), loginResult.getData().getShowType(), loginResult.getData().getRenewFlag(), loginResult.getData().getPlaylistUrl(), loginResult.getData().getAreaFlag(), loginResult.getData().getChargeFlag()));
        ab.a aVar = ab.a.a;
        aVar.o(getAuthInfoResult);
        if (wa.b.f(loginResult.getData().getPayCoreAddress())) {
            String payCoreAddress = loginResult.getData().getPayCoreAddress();
            aVar.p(payCoreAddress != null ? payCoreAddress : "");
        }
        n(getAuthInfoResult);
    }

    private final long a5(AuthAndSlbRefreshSource authAndSlbRefreshSource) {
        int i = a.a[authAndSlbRefreshSource.ordinal()];
        if (i == 1) {
            return 0L;
        }
        if (i == 2 || i == 3) {
            return this.z;
        }
        throw new td.k();
    }

    private final int c5(AuthAndSlbRefreshSource authAndSlbRefreshSource) {
        int i = a.a[authAndSlbRefreshSource.ordinal()];
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 1;
        }
        throw new td.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d6(r rVar, ActiveResult activeResult) throws ParseException {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        kotlin.jvm.internal.k.f(activeResult, "$it");
        rVar.U4(activeResult);
    }

    private final void e6(long j) {
        Iterator<Long> it = this.u.iterator();
        while (it.hasNext()) {
            if (j - it.next().longValue() >= this.A) {
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h6(r rVar, AuthAndSlbRefreshSource authAndSlbRefreshSource) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        kotlin.jvm.internal.k.f(authAndSlbRefreshSource, "$source");
        rVar.N4(authAndSlbRefreshSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i5(w wVar, int i, r rVar, w wVar2, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(wVar, "$readDocumentFile");
        kotlin.jvm.internal.k.f(rVar, "this$0");
        kotlin.jvm.internal.k.f(wVar2, "$readDocument");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        String strF = ca.k.a.f("column_data_" + i);
        wVar.a = strF;
        if (i == 10001 || i == 10002 || i == 10006) {
            if ((strF == null || me.l.t(strF, eb.e0.a.s(), false, 2, null)) ? false : true) {
                observableEmitter.onNext(Boolean.FALSE);
                return;
            }
        }
        if (wVar.a != null) {
            wVar2.a = v2.d.a().fromJson((String) wVar.a, GetColumnContentsResult.class);
        }
        if (wVar2.a == null) {
            observableEmitter.onNext(Boolean.FALSE);
            return;
        }
        l2.a aVar = l2.a.a;
        ua.c.a aVar2 = ua.c.b;
        long jLongValue = ((Number) aVar.a(aVar2.a(), "service_time_column_new_" + i, 0L)).longValue();
        long jLongValue2 = ((Number) aVar.a(aVar2.a(), "dcs_realtime", 0L)).longValue();
        int iIntValue = ((Number) aVar.a(aVar2.a(), "column_cache_time", 0)).intValue();
        long jA = (g1.h.a.a() + SystemClock.elapsedRealtime()) - jLongValue2;
        i2.b.d(rVar.f379c, "getColumns: _" + i + ", nowTime: " + jA + ", dataCacheTime: " + jLongValue + ", cacheTime: " + iIntValue + ", needRequest: " + (jA > ((long) (60000 * iIntValue)) + jLongValue), new Object[0]);
        if (jLongValue == 0 || iIntValue == 0 || jA >= jLongValue + (((long) (iIntValue * 60)) * 1000)) {
            observableEmitter.onNext(Boolean.FALSE);
        } else {
            observableEmitter.onNext(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l6(r rVar, LoginSuccessRequestDataEvent loginSuccessRequestDataEvent) throws ParseException {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        kotlin.jvm.internal.k.f(loginSuccessRequestDataEvent, "$event");
        LoginResult loginResult = loginSuccessRequestDataEvent.getLoginResult();
        kotlin.jvm.internal.k.c(loginResult);
        rVar.X4(loginResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n4(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        rVar.q6();
    }

    private final void n6() {
        n1 n1Var = new n1();
        this.s = n1Var;
        n1Var.a();
    }

    private final void o4(int i, boolean z) {
        ca.l1.f fVar = ca.l1.b;
        long days = ((long) i) - TimeUnit.MILLISECONDS.toDays(Math.abs(new Date(wa.b.i(ab.a.a.c())).getTime() - new Date(wa.b.i((String) fVar.c().f("first_active_time", "0"))).getTime()));
        if (days <= 0) {
            u4(this, true, 0, 2, null);
            return;
        }
        q4(false, (int) days);
        if (z) {
            return;
        }
        fVar.c().h("force_bind_days", Integer.valueOf(i));
    }

    private final void o6() {
        ec.l.a.i(new u(this));
    }

    static /* synthetic */ void p4(r rVar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        rVar.o4(i, z);
    }

    private final void q4(boolean z, int i) {
        if (z) {
            this.f378b.o3();
        }
        int i2 = this.E;
        if (i2 == -1) {
            if (z) {
                this.f378b.l0();
                return;
            } else {
                this.f378b.y2(i);
                return;
            }
        }
        if (i2 == 0) {
            this.F = true;
            this.G = i;
        }
    }

    private final void q6() {
        if (this.w) {
            t6();
            return;
        }
        AuthAndSlbRefreshSource authAndSlbRefreshSource = this.f381x;
        if (authAndSlbRefreshSource == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jI5 = I5(jElapsedRealtime);
        long j = this.y;
        if (jElapsedRealtime < j || jElapsedRealtime < jI5) {
            this.y = Math.max(j, jI5);
            t6();
        } else {
            this.f381x = null;
            this.y = 0L;
            z6(authAndSlbRefreshSource);
        }
    }

    private final int r5() {
        return ((Number) ca.l1.b.c().f(k9.d.a.w(), -1)).intValue();
    }

    private final cb.e0 s5() {
        return (cb.e0) this.g.getValue();
    }

    private final void t6() {
        this.t.removeCallbacks(this.v);
        if (this.f381x == null || this.w) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(this.y, I5(jElapsedRealtime));
        this.y = jMax;
        this.t.postDelayed(this.v, je.d.b(jMax - jElapsedRealtime, 0L));
    }

    static /* synthetic */ void u4(r rVar, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        rVar.q4(z, i);
    }

    private final f0 v5() {
        return (f0) this.f.getValue();
    }

    private final l0 x5() {
        return (l0) this.i.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x6(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        rVar.f378b.z1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y6(r rVar, DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        if (rVar.F) {
            rVar.F = false;
            int i = rVar.G;
            if (i > 0) {
                rVar.f378b.y2(i);
            } else {
                rVar.f378b.l0();
            }
        }
    }

    public final void C6(List<CouponCodeList> list, long j, Context context) {
        kotlin.jvm.internal.k.f(list, "list");
        kotlin.jvm.internal.k.f(context, "context");
        String strF = m2.d.f("yyyy-MM-dd");
        Iterator<CouponCodeList> it = list.iterator();
        String str = "";
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CouponCodeList next = it.next();
            if (kotlin.jvm.internal.k.a(next.getStatus(), "0")) {
                if (next.getInvalidTime().length() > 0) {
                    long j2 = m2.d.j(next.getInvalidTime(), "yyyy-MM-dd HH:mm:ss") / ((long) 1000);
                    String strSubstring = next.getInvalidTime().substring(0, 11);
                    kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    if (!(str.length() > 0) || strSubstring.compareTo(str) <= 0) {
                        long j3 = j2 - j;
                        if (j3 > 0 && j3 < 259200) {
                            if ((str.length() == 0) || str.compareTo(strSubstring) > 0) {
                                str = strSubstring;
                            }
                            if (kotlin.jvm.internal.k.a(str, strF)) {
                                break;
                            }
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        if (str.length() == 0) {
            return;
        }
        l2.a aVar = l2.a.a;
        eb.e0 e0Var = eb.e0.a;
        String str2 = (String) aVar.a(context, e0Var.o() + "coupon_date_key", "");
        if (kotlin.jvm.internal.k.a(str2, str) || str2.compareTo(str) >= 0) {
            return;
        }
        aVar.c(context, e0Var.o() + "coupon_date_key", str);
    }

    public void F2(ApkQueryCouponResult apkQueryCouponResult) throws ParseException {
        List<AvailableCouponCodeList> receiveCouponCodeList;
        kotlin.jvm.internal.k.f(apkQueryCouponResult, "apkQueryCouponResult");
        eb.e0 e0Var = eb.e0.a;
        String str = e0Var.o() + "isHasCouponQualification";
        String str2 = e0Var.o() + "couponQualificationTime";
        String str3 = e0Var.o() + "couponQualificationInvalidTime";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        kotlin.jvm.internal.k.c(data);
        Date date = simpleDateFormat.parse(data.getNowTime());
        Long lValueOf = date != null ? Long.valueOf(date.getTime()) : null;
        k9.a aVar = k9.a.a;
        QueryCouponData data2 = apkQueryCouponResult.getData();
        kotlin.jvm.internal.k.c(data2);
        aVar.d(data2.getCouponCodeList());
        QueryCouponData data3 = apkQueryCouponResult.getData();
        if (wa.b.g(data3 != null ? data3.getCouponCodeList() : null)) {
            a8.b bVar = this.f378b;
            QueryCouponData data4 = apkQueryCouponResult.getData();
            bVar.h2(data4 != null ? data4.getCouponCodeList() : null);
            QueryCouponData data5 = apkQueryCouponResult.getData();
            kotlin.jvm.internal.k.c(data5);
            List couponCodeList = data5.getCouponCodeList();
            kotlin.jvm.internal.k.c(couponCodeList);
            C6(couponCodeList, lValueOf != null ? lValueOf.longValue() / ((long) 1000) : 0L, d9.b.d.a());
        }
        QueryCouponData data6 = apkQueryCouponResult.getData();
        String receiveFlag = data6 != null ? data6.getReceiveFlag() : null;
        if (!(receiveFlag == null || receiveFlag.length() == 0)) {
            QueryCouponData data7 = apkQueryCouponResult.getData();
            if (wa.b.g(data7 != null ? data7.getReceiveCouponCodeList() : null)) {
                this.H = new ArrayList();
                QueryCouponData data8 = apkQueryCouponResult.getData();
                if (data8 != null && (receiveCouponCodeList = data8.getReceiveCouponCodeList()) != null) {
                    for (AvailableCouponCodeList availableCouponCodeList : receiveCouponCodeList) {
                        List<String> list = this.H;
                        if (list != null) {
                            list.add(availableCouponCodeList.getCouponCode());
                        }
                    }
                }
            }
            QueryCouponData data9 = apkQueryCouponResult.getData();
            kotlin.jvm.internal.k.c(data9);
            boolean zA = kotlin.jvm.internal.k.a(data9.getReceiveFlag(), "1");
            eb.e0.a.Z(zA);
            l2.a aVar2 = l2.a.a;
            d9.b.a aVar3 = d9.b.d;
            aVar2.c(aVar3.a(), str, Boolean.valueOf(zA));
            aVar2.c(aVar3.a(), str2, String.valueOf(lValueOf));
            Context contextA = aVar3.a();
            QueryCouponData data10 = apkQueryCouponResult.getData();
            kotlin.jvm.internal.k.c(data10);
            aVar2.c(contextA, str3, String.valueOf(((long) (data10.getDataCacheTime() * 60)) * 1000));
        }
        re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
        this.f378b.N0();
    }

    public void G4() {
        y8.a.f(new q1());
        DomainInfo domainInfoB = w2.a.a.b(na.a.k().first.toString(), na.a.k().second.toString(), "key_update");
        u8.a aVar = new u8.a(this.a, pa.d.e.a(), new eb.d(".update"), domainInfoB.getFirst(), domainInfoB.getSecond(), new g(domainInfoB));
        eb.e0 e0Var = eb.e0.a;
        aVar.f(e0Var.v(), e0Var.j(), new f(this));
    }

    public void J4() {
        Dialog dialog = this.r;
        boolean z = false;
        if (dialog != null && dialog.isShowing()) {
            z = true;
        }
        if (z) {
            Dialog dialog2 = this.r;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
            this.r = null;
        }
    }

    public void K0(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "errCode");
        kotlin.jvm.internal.k.f(str2, "userid");
        eb.e0 e0Var = eb.e0.a;
        e0Var.h0(e0Var.t() + 1);
        if (kotlin.jvm.internal.k.a(str, "aaa7000")) {
            a8.b.a.a(this.f378b, "noQualification", null, 2, null);
        } else {
            a8.b.a.a(this.f378b, "failed", null, 2, null);
        }
        this.k.put(str2, Boolean.FALSE);
    }

    public void K4(String str, boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.f378b.w(z);
    }

    @SuppressLint({"CheckResult"})
    public void L2(boolean z) {
        Observable.just("key_device_tag").map(new o(new j(this, z))).compose(v2.f.b()).subscribe(new p(k.e), new q(l.e));
    }

    public <T> ic.b<T> N3() {
        return this.a.G4(jc.a.f);
    }

    public void O4(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        l2.a.a.c(ua.c.b.a(), m2.h.a.l(), "");
        eb.q.a.a(str);
        re.c.d().m(new ShowErrorMsgEvent(str, null, 2, null));
        re.c.d().m(new ClosePersonalEvent());
    }

    public final e9.a Q4() {
        return this.a;
    }

    public void S1(ApkReceiveCouponResult apkReceiveCouponResult, String str) {
        kotlin.jvm.internal.k.f(apkReceiveCouponResult, "t");
        kotlin.jvm.internal.k.f(str, "userid");
        this.f378b.x0("success", this.H);
        this.k.put(str, Boolean.FALSE);
    }

    public void U1(FreeDataBean freeDataBean) {
        Integer authDays;
        int i = 0;
        if (freeDataBean != null && (authDays = freeDataBean.getAuthDays()) != null && authDays.intValue() > 0) {
            a8.b bVar = this.f378b;
            Integer authDays2 = freeDataBean.getAuthDays();
            kotlin.jvm.internal.k.c(authDays2);
            int iIntValue = authDays2.intValue();
            i = iIntValue;
            bVar.B2(iIntValue);
        }
        av.q.b(this, i);
    }

    public final a8.b W5() {
        return this.f378b;
    }

    public void X2(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "errCode");
        k9.a.a.d(null);
        if (str2 != null) {
            eb.e0.a.Z(false);
        }
    }

    public void X5() {
        ea.h.a.q0();
    }

    public final boolean Y5() {
        return this.l;
    }

    public void Z5() {
        String strH = eb.e0.a.h();
        if (k2.a.a.a().J()) {
            this.f378b.f(strH);
        }
    }

    public void b6() {
        String userIdentity;
        String hasPay;
        o0.o oVar = o0.o.a;
        e9.a aVar = this.a;
        String strD = m0.a.a.d();
        eb.e0 e0Var = eb.e0.a;
        UserInfo userInfoX = e0Var.x();
        if (userInfoX == null || (userIdentity = userInfoX.getUserIdentity()) == null) {
            userIdentity = "1";
        }
        UserInfo userInfoX2 = e0Var.x();
        ArrayList<AdInfo> arrayListM = o0.o.M(oVar, aVar, strD, userIdentity, null, false, (userInfoX2 == null || (hasPay = userInfoX2.getHasPay()) == null) ? "" : hasPay, 24, null);
        String str = (String) l2.a.a.a(d9.b.d.a(), m2.h.a.l(), "");
        if (!wa.b.g(arrayListM)) {
            c6(str);
            return;
        }
        if (kotlin.jvm.internal.k.a(str, Version.version)) {
            kotlin.jvm.internal.k.c(arrayListM);
            for (AdInfo adInfo : arrayListM) {
                if (kotlin.jvm.internal.k.a("no", adInfo.is_dealer()) || kotlin.jvm.internal.k.a(TokenStreamRewriteEngine.DEFAULT_PROGRAM_NAME, adInfo.is_dealer())) {
                    a8.b bVar = this.f378b;
                    kotlin.jvm.internal.k.e(adInfo, "adInfo");
                    bVar.a2(adInfo);
                    return;
                }
            }
            return;
        }
        if (kotlin.jvm.internal.k.a(str, "0")) {
            kotlin.jvm.internal.k.c(arrayListM);
            for (AdInfo adInfo2 : arrayListM) {
                if (kotlin.jvm.internal.k.a("yes", adInfo2.is_dealer()) || kotlin.jvm.internal.k.a(TokenStreamRewriteEngine.DEFAULT_PROGRAM_NAME, adInfo2.is_dealer())) {
                    a8.b bVar2 = this.f378b;
                    kotlin.jvm.internal.k.e(adInfo2, "adInfo");
                    bVar2.a2(adInfo2);
                    return;
                }
            }
        }
    }

    public void c6(String str) {
        String userIdentity;
        String hasPay;
        kotlin.jvm.internal.k.f(str, "renewFlag");
        o0.o oVar = o0.o.a;
        e9.a aVar = this.a;
        String strB = m0.a.a.b();
        eb.e0 e0Var = eb.e0.a;
        UserInfo userInfoX = e0Var.x();
        if (userInfoX == null || (userIdentity = userInfoX.getUserIdentity()) == null) {
            userIdentity = "1";
        }
        UserInfo userInfoX2 = e0Var.x();
        if (userInfoX2 == null || (hasPay = userInfoX2.getHasPay()) == null) {
            hasPay = "";
        }
        ArrayList<AdInfo> arrayListM = o0.o.M(oVar, aVar, strB, userIdentity, null, false, hasPay, 24, null);
        if (wa.b.g(arrayListM)) {
            if (kotlin.jvm.internal.k.a(str, Version.version)) {
                kotlin.jvm.internal.k.c(arrayListM);
                for (AdInfo adInfo : arrayListM) {
                    if (kotlin.jvm.internal.k.a("no", adInfo.is_dealer()) || kotlin.jvm.internal.k.a(TokenStreamRewriteEngine.DEFAULT_PROGRAM_NAME, adInfo.is_dealer())) {
                        a8.b bVar = this.f378b;
                        kotlin.jvm.internal.k.e(adInfo, "adInfo");
                        bVar.k3(adInfo);
                        return;
                    }
                }
                return;
            }
            if (kotlin.jvm.internal.k.a(str, "0")) {
                kotlin.jvm.internal.k.c(arrayListM);
                for (AdInfo adInfo2 : arrayListM) {
                    if (kotlin.jvm.internal.k.a("yes", adInfo2.is_dealer()) || kotlin.jvm.internal.k.a(TokenStreamRewriteEngine.DEFAULT_PROGRAM_NAME, adInfo2.is_dealer())) {
                        a8.b bVar2 = this.f378b;
                        kotlin.jvm.internal.k.e(adInfo2, "adInfo");
                        bVar2.k3(adInfo2);
                        return;
                    }
                }
            }
        }
    }

    public void d0(boolean z, String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        eb.q.a.a(str);
        re.c.d().m(new ShowErrorMsgEvent(str, ""));
    }

    public void g2() {
        cb.i iVar = new cb.i(this);
        this.n = iVar;
        iVar.c("1");
    }

    public void g6(AuthAndSlbRefreshSource authAndSlbRefreshSource) {
        kotlin.jvm.internal.k.f(authAndSlbRefreshSource, "source");
        if (kotlin.jvm.internal.k.a(Looper.myLooper(), Looper.getMainLooper())) {
            N4(authAndSlbRefreshSource);
        } else {
            this.t.post(new i(this, authAndSlbRefreshSource));
        }
    }

    public void h1() {
        Map<String, Boolean> map = this.k;
        eb.e0 e0Var = eb.e0.a;
        if (kotlin.jvm.internal.k.a(map.get(e0Var.o()), Boolean.TRUE)) {
            return;
        }
        D5().b(e0Var.o(), e0Var.p());
    }

    public void h4(String str) {
        kotlin.jvm.internal.k.f(str, "userid");
        this.k.put(str, Boolean.TRUE);
    }

    @SuppressLint({"CheckResult"})
    public void h5(Integer num, String str, int i) {
        w wVar = new w();
        w wVar2 = new w();
        Observable.create(new k(wVar, i, this, wVar2)).compose(v2.f.f()).subscribe(new l(new h(this, wVar2, i, num, str)), new m(i.e));
    }

    public void k() {
        eb.h hVar = eb.h.a;
        String strA = hVar.a();
        String strG = hVar.g();
        String strD = hVar.d();
        String strB = hVar.b();
        String strI = hVar.i();
        if (wa.b.f(strA) && wa.b.f(strG) && (wa.b.f(strD) || wa.b.f(strI))) {
            B5().g(strA, strG, strD, "1", strB, "", strI);
        } else {
            this.f378b.P();
        }
    }

    public void l3(GetSlbInfoBeanResultData getSlbInfoBeanResultData) {
        kotlin.jvm.internal.k.f(getSlbInfoBeanResultData, "data");
        ea.i iVar = ea.i.a;
        iVar.b(ua.c.b.a(), getSlbInfoBeanResultData.getPlay_params());
        iVar.a(getSlbInfoBeanResultData);
    }

    public void l4() {
        cb.a aVar = new cb.a(this, null, 2, null);
        this.d = aVar;
        aVar.f(r5());
    }

    @re.m
    public final void logoutMessage(LogoutEvent logoutEvent) {
        kotlin.jvm.internal.k.f(logoutEvent, "event");
        l4();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x008b */
    public void n(GetAuthInfoResult getAuthInfoResult) throws ParseException {
        boolean z;
        String areaFlag;
        kotlin.jvm.internal.k.f(getAuthInfoResult, "result");
        av.l0.t(this, getAuthInfoResult);
        GetAuthInfoResultData data = getAuthInfoResult.getData();
        if ((data != null ? data.getHasPay() : null) != null) {
            UserInfo userInfoX = eb.e0.a.x();
            if (userInfoX != null) {
                GetAuthInfoResultData data2 = getAuthInfoResult.getData();
                userInfoX.setHasPay(data2 != null ? data2.getHasPay() : null);
            }
        } else {
            UserInfo userInfoX2 = eb.e0.a.x();
            if (userInfoX2 != null) {
                userInfoX2.setHasPay("0");
            }
        }
        GetAuthInfoResultData data3 = getAuthInfoResult.getData();
        if (wa.b.f(data3 != null ? data3.getUserIdentity() : null)) {
            GetAuthInfoResultData data4 = getAuthInfoResult.getData();
            String userIdentity = data4 != null ? data4.getUserIdentity() : null;
            eb.e0 e0Var = eb.e0.a;
            UserInfo userInfoX3 = e0Var.x();
            if (kotlin.jvm.internal.k.a(userIdentity, userInfoX3 != null ? userInfoX3.getUserIdentity() : null)) {
                z = false;
            } else {
                UserInfo userInfoX4 = e0Var.x();
                if (userInfoX4 != null) {
                    GetAuthInfoResultData data5 = getAuthInfoResult.getData();
                    String userIdentity2 = data5 != null ? data5.getUserIdentity() : null;
                    kotlin.jvm.internal.k.c(userIdentity2);
                    userInfoX4.setUserIdentity(userIdentity2);
                }
                z = true;
            }
        } else {
            z = false;
        }
        this.f378b.n(getAuthInfoResult);
        eb.e0 e0Var2 = eb.e0.a;
        GetAuthInfoResultData data6 = getAuthInfoResult.getData();
        if (data6 == null || (areaFlag = data6.getAreaFlag()) == null) {
            areaFlag = "";
        }
        e0Var2.V(areaFlag);
        Z5();
        if (e0Var2.M()) {
            M2();
        }
        re.c.d().m(new RefreshUerInfoDisplayEvent(z));
    }

    public void n5() {
        d9.b.a aVar = d9.b.d;
        if (m2.l.b(aVar.a())) {
            l0.c(x5(), eb.h.a.e(), false, 2, null);
            return;
        }
        o1.d(o1.a, aVar.a(), aVar.a().getString(R.string.error_code_net_type) + "1" + aVar.a().getString(R.string.cdn_ee1), 0, 0, 12, null);
    }

    public void o1(GetDeviceResult getDeviceResult, String str, boolean z) {
        kotlin.jvm.internal.k.f(getDeviceResult, "bean");
        kotlin.jvm.internal.k.f(str, "tempToken");
        this.f378b.l(getDeviceResult.getData().getDeviceList(), str, z);
    }

    public void p1(ActiveResult activeResult) {
        kotlin.jvm.internal.k.f(activeResult, "it");
        a8.a.a.a(this, false, 1, null);
        X5();
        this.a.runOnUiThread(new j(this, activeResult));
        v0.a.h(d9.b.d.a());
        h5(null, null, 10001);
        q5();
        g7.w.a.h();
        re.c cVarD = re.c.d();
        eb.e0 e0Var = eb.e0.a;
        cVarD.m(new LoginSuccessEvent(e0Var.o(), e0Var.v()));
        re.c.d().m(new ChangeUserAccountSuccessEvent());
    }

    public void p6(String str, String str2, String str3, String str4, boolean z, LoginResult loginResult) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "userName");
        this.f378b.e();
    }

    public void q0() {
        v2.g.c("home launch", new a(this), false);
        o6();
    }

    public void q5() {
        eb.e0 e0Var = eb.e0.a;
        if (e0Var.L() && e0Var.C()) {
            cb.l lVar = new cb.l(this);
            this.p = lVar;
            lVar.b();
        }
    }

    @re.m
    public final void refreshUserInfoMessage(LoginSuccessRequestDataEvent loginSuccessRequestDataEvent) {
        kotlin.jvm.internal.k.f(loginSuccessRequestDataEvent, "event");
        a8.a.a.a(this, false, 1, null);
        if (loginSuccessRequestDataEvent.isSwitchAccount()) {
            re.c.d().m(new ChangeUserAccountSuccessEvent());
            z0.h.E(z0.h.q.a(), eb.e0.a.y(), null, 2, null);
            g7.w.a.h();
        } else {
            v0.a.h(d9.b.d.a());
            h5(null, null, 10001);
        }
        x7.a.a();
        X5();
        if (!loginSuccessRequestDataEvent.getGetAuthInfoFromCache()) {
            g2();
        } else if (loginSuccessRequestDataEvent.getLoginResult() != null) {
            this.a.runOnUiThread(new b(this, loginSuccessRequestDataEvent));
        }
        q5();
        re.c cVarD = re.c.d();
        eb.e0 e0Var = eb.e0.a;
        cVarD.m(new LoginSuccessEvent(e0Var.o(), e0Var.v()));
    }

    public void u5(boolean z, String str, String str2, String str3, String str4, LoginResult loginResult) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "userName");
        re.c.d().m(new LoginSuccessRequestDataEvent(false, false, null, 6, null));
    }

    public final void u6(boolean z) {
        this.l = z;
    }

    @re.m
    public final void updateNoticeService(LoginSuccessEvent loginSuccessEvent) {
        kotlin.jvm.internal.k.f(loginSuccessEvent, "event");
        this.f378b.w0();
        re.c.d().m(new UpdateLiveNoticeEvent());
        D6();
    }

    public void v0(GetColumnContentsResult getColumnContentsResult, int i) {
        List<ChildColumn> childColumnList;
        List childColumnList2;
        kotlin.jvm.internal.k.f(getColumnContentsResult, "result");
        if (i == 10001) {
            GetColumnContentsResultData data = getColumnContentsResult.getData();
            if (data != null && (childColumnList = data.getChildColumnList()) != null) {
                for (ChildColumn childColumn : childColumnList) {
                    String code = childColumn.getCode();
                    k9.d dVar = k9.d.a;
                    if (kotlin.jvm.internal.k.a(code, dVar.h())) {
                        h5(Integer.valueOf(childColumn.getId()), "0", 10002);
                        ca.l.a.g(childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.d()) ? true : kotlin.jvm.internal.k.a(code, dVar.c()) ? true : kotlin.jvm.internal.k.a(code, dVar.m()) ? true : kotlin.jvm.internal.k.a(code, dVar.g()) ? true : kotlin.jvm.internal.k.a(code, dVar.j()) ? true : kotlin.jvm.internal.k.a(code, dVar.k()) ? true : kotlin.jvm.internal.k.a(code, dVar.b())) {
                        o9.a.a.e(childColumn.getCode(), childColumn);
                        ca.l.a.g(childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.l())) {
                        o9.a.a.e("Special_root", childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.f())) {
                        o9.a.a.e(dVar.f(), childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.e())) {
                        h5(Integer.valueOf(childColumn.getId()), "0", 10006);
                        ca.l.a.g(childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.i())) {
                        ca.l.a.g(childColumn);
                    }
                }
            }
            o9.a.a.d();
            ca.l.a.f();
            return;
        }
        if (i != 10002) {
            if (i != 10006) {
                return;
            }
            o9.a.a.e(k9.d.a.e(), getColumnContentsResult.getData());
            re.c.d().m(new FreeColumnGetDataEvent());
            return;
        }
        GetColumnContentsResultData data2 = getColumnContentsResult.getData();
        if (data2 != null && (childColumnList2 = data2.getChildColumnList()) != null) {
            int size = childColumnList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (kotlin.jvm.internal.k.a(((ChildColumn) childColumnList2.get(i2)).getFree(), "1")) {
                    g7.f fVar = g7.f.a;
                    fVar.U(((ChildColumn) childColumnList2.get(i2)).getId());
                    fVar.T((ChildColumn) childColumnList2.get(i2));
                    fVar.V(i2);
                }
                if (kotlin.jvm.internal.k.a(((ChildColumn) childColumnList2.get(i2)).getRestricted(), "1")) {
                    g7.f fVar2 = g7.f.a;
                    fVar2.O((ChildColumn) childColumnList2.get(i2));
                    fVar2.P(i2);
                }
                if (kotlin.jvm.internal.k.a(((ChildColumn) childColumnList2.get(i2)).isAv1(), "1")) {
                    g7.f fVar3 = g7.f.a;
                    fVar3.R((ChildColumn) childColumnList2.get(i2));
                    fVar3.S(i2);
                }
            }
        }
        v2.e.b("l");
        o9.a.a.e(k9.d.a.h(), getColumnContentsResult.getData());
        re.c.d().p(new RequestLiveColumnSuccessEvent());
    }

    public void x0() {
        d9.b.a aVar = d9.b.d;
        if (m2.l.b(aVar.a())) {
            x5().b(eb.h.a.e(), true);
            return;
        }
        o1.d(o1.a, aVar.a(), aVar.a().getString(R.string.error_code_net_type) + "1" + aVar.a().getString(R.string.cdn_ee1), 0, 0, 12, null);
    }

    public void y3(ForceBindData forceBindData) {
        kotlin.jvm.internal.k.f(forceBindData, "t");
        if (!kotlin.jvm.internal.k.a("email", forceBindData.getBindMethod())) {
            ca.l1.b.c().h("force_bind_not_email", Boolean.TRUE);
            return;
        }
        if (forceBindData.getFreeBindTime() != null) {
            Integer freeBindTime = forceBindData.getFreeBindTime();
            kotlin.jvm.internal.k.c(freeBindTime);
            if (freeBindTime.intValue() > 0) {
                Integer freeBindTime2 = forceBindData.getFreeBindTime();
                kotlin.jvm.internal.k.c(freeBindTime2);
                p4(this, freeBindTime2.intValue(), false, 2, null);
                return;
            }
        }
        u4(this, true, 0, 2, null);
    }

    private final void D6() {
        boolean z;
        String strD = m2.c.d();
        kotlin.jvm.internal.k.e(strD, "getDeviceToken()");
        if (strD.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        db.f.f.a().z0().subscribe(new x(this));
    }

    private final long I5(long j) {
        e6(j);
        if (this.u.size() < this.B) {
            return j;
        }
        Long l = (Long) ud.j.I(this.u);
        if (l != null) {
            j = l.longValue();
        }
        return j + this.A;
    }

    private final void N4(AuthAndSlbRefreshSource authAndSlbRefreshSource) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + a5(authAndSlbRefreshSource);
        AuthAndSlbRefreshSource authAndSlbRefreshSource2 = this.f381x;
        if (authAndSlbRefreshSource2 != null && !v6(authAndSlbRefreshSource, jElapsedRealtime, authAndSlbRefreshSource2)) {
            return;
        }
        this.f381x = authAndSlbRefreshSource;
        if (authAndSlbRefreshSource2 != null) {
            jElapsedRealtime = Math.min(this.y, jElapsedRealtime);
        }
        this.y = jElapsedRealtime;
        t6();
    }

    private final void m6() {
        if (!re.c.d().k(this)) {
            re.c.d().r(this);
        }
    }

    private final boolean v6(AuthAndSlbRefreshSource authAndSlbRefreshSource, long j, AuthAndSlbRefreshSource authAndSlbRefreshSource2) {
        int iC5 = c5(authAndSlbRefreshSource);
        int iC6 = c5(authAndSlbRefreshSource2);
        if (iC5 <= iC6 && (iC5 != iC6 || j >= this.y)) {
            return false;
        }
        return true;
    }

    private final void z6(AuthAndSlbRefreshSource authAndSlbRefreshSource) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jI5 = I5(jElapsedRealtime);
        if (jElapsedRealtime < jI5) {
            this.f381x = authAndSlbRefreshSource;
            this.y = jI5;
            t6();
            return;
        }
        e6(jElapsedRealtime);
        this.u.add(Long.valueOf(jElapsedRealtime));
        this.w = true;
        cb.i iVar = new cb.i(new v(this));
        this.o = iVar;
        try {
            iVar.c("1");
        } catch (Exception e) {
            e.printStackTrace();
            P4();
        }
    }

    public void h2() {
        B6();
        H4();
        if (re.c.d().k(this)) {
            re.c.d().v(this);
        }
        ca.w1 w1Var = ca.w1.a;
        Application application = this.a.getApplication();
        kotlin.jvm.internal.k.e(application, "activity.application");
        w1Var.j(application);
        ec.l.a.i(null);
    }

    public void p5() {
        v5().b();
    }

    public void r(String str) {
        Z5();
        if (!TextUtils.isEmpty(str)) {
            this.f378b.r(str);
        }
        re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
    }
}
