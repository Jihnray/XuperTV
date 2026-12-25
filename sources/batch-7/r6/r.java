package r6;

import android.annotation.SuppressLint;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import ca.d1;
import ca.h1;
import ca.l1;
import ca.t1;
import ca.v0;
import ca.y;
import cb.h0;
import com.advertlib.bean.AdInfo;
import com.dcs.bean.DomainInfo;
import com.fczx.xuper.R;
import com.interactive.brasiliptv.ui.activity.GuidePageActivity;
import com.module.event.AdLoadCompleteEvent;
import com.module.event.FreeColumnGetDataEvent;
import com.module.event.RequestLiveColumnSuccessEvent;
import com.module.event.ShowErrorMsgEvent;
import com.titan.ranger.bean.report.AppApi;
import core.request.result.ActiveResult;
import core.request.result.ChildColumn;
import core.request.result.GetColumnContentsResult;
import core.request.result.GetColumnContentsResultData;
import core.request.result.LoginResult;
import eb.e0;
import eb.f0;
import eb.u;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.w;
import org.model.notice.NoteService;
import td.t;
import va.c0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r implements q6.b, c0 {
    private e9.a a;
    private q6.c b;
    private final String c;
    private final Handler d;
    private final td.f e;
    private final td.f f;
    private h0 g;

    static final class a extends kotlin.jvm.internal.l implements ee.a<DomainInfo> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final DomainInfo invoke() {
            return w2.a.a.b(na.a.a().first.toString(), na.a.a().second.toString(), "key_ads");
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<String, Boolean> {
        final /* synthetic */ boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z) {
            super(1);
            this.e = z;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(String str) {
            return Boolean.TRUE;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Boolean, Boolean> {
        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Boolean bool) {
            kotlin.jvm.internal.k.f(bool, "alreadyShowGuide");
            boolean zBooleanValue = bool.booleanValue();
            int iP = av.n.p();
            if (zBooleanValue || !k2.a.a.a().A()) {
                t1.b(iP);
                v2.c.b(r.this.f4(), R.color.color_0b0b0b, false);
            } else {
                t1.c(iP, iP);
                v2.c.b(r.this.f4(), R.mipmap.guide_page_01, false);
                v2.c.b(r.this.f4(), R.mipmap.guide_page_02, false);
            }
            return bool;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Boolean, t> {
        d() {
            super(1);
        }

        public final void b(Boolean bool) {
            kotlin.jvm.internal.k.e(bool, "alreadyShowGuide");
            v2.e.b(bool.booleanValue() ? "c" : "d");
            if (bool.booleanValue() || !k2.a.a.a().A()) {
                sb.c.q(ob.i.d("http://module_main/HomeActivity").u("formPageKey", 1).t(67108864), r.this.f4(), null, 2, null);
            } else {
                y.a.b(r.this.f4(), GuidePageActivity.class);
            }
            r.this.f4().finish();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return t.a;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final e e = new e();

        e() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    public static final class g implements o0.o.a {
        g() {
        }

        public String a() {
            return r.this.d4().getSecond();
        }

        public String b() {
            return r.this.d4().getFirst();
        }

        public void onBusinessFailure() {
            w2.a.a.v(r.this.d4(), "key_ads");
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.a<String> {
        public static final h e = new h();

        h() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return k2.a.a.a().I() ? "1" : "0";
        }
    }

    public static final class i implements ec.b {
        i() {
        }

        public void a(String str, int i, int i2) {
            kotlin.jvm.internal.k.f(str, "path");
            eb.f.a.b(r.this.f4(), str, i2, i);
        }

        public void b(String str, Object obj, String str2) {
            kotlin.jvm.internal.k.f(str, "event");
            kotlin.jvm.internal.k.f(obj, "data");
            kotlin.jvm.internal.k.f(str2, "app_ctx");
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (kotlin.jvm.internal.k.a(str, "app_api") && (obj instanceof AppApi)) {
                AppApi appApi = (AppApi) v2.d.a().fromJson(v2.d.a().toJson(obj), AppApi.class);
                z0.e eVar = z0.e.a;
                kotlin.jvm.internal.k.e(appApi, "appApi");
                eVar.a(appApi, jElapsedRealtime, jElapsedRealtime);
            }
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<r6.e, t> {
        j() {
            super(1);
        }

        public final void b(r6.e eVar) {
            q6.c cVarN4 = r.this.n4();
            kotlin.jvm.internal.k.e(eVar, "it");
            cVarN4.K2(eVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((r6.e) obj);
            return t.a;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final k e = new k();

        k() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    public static final class l implements ea.h.a {
        l() {
        }

        public void a(boolean z, String str, ActiveResult activeResult, LoginResult loginResult, String str2, String str3) {
            kotlin.jvm.internal.k.f(str, "errorCode");
            kotlin.jvm.internal.k.f(str2, "uri");
            kotlin.jvm.internal.k.f(str3, "accountType");
            if (z) {
                v0.a.h(d9.b.d.a());
                r.this.j4(null, null, 10001);
                r.this.v4();
                av.q.c(r.this);
            }
        }
    }

    private final void Q3() {
    }

    public <T> ic.b<T> N3() {
        return null;
    }

    public void W3(long j2) {
        av.q.d(this, j2);
    }

    public void h2() {
    }

    public void q0() {
    }

    public static final class f implements r0.b {
        f() {
        }

        @Override // r0.b
        public void a(String str, boolean z) {
            kotlin.jvm.internal.k.f(str, "adType");
        }

        @Override // r0.b
        public void b(boolean z) {
            re.c.d().m(new AdLoadCompleteEvent());
        }
    }

    public r(e9.a aVar, q6.c cVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(cVar, "view");
        this.a = aVar;
        this.b = cVar;
        this.c = r.class.getSimpleName();
        this.d = new Handler();
        this.e = td.g.a(h.e);
        this.f = td.g.a(a.e);
    }

    private final void D4() {
        ec.l.a.i(new i());
    }

    private final void E4() {
        e0.a.d0(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r6.e G4(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        long duration = 0;
        if (!k2.a.a.a().V()) {
            return new r6.e(false, null, 0L);
        }
        Drawable drawable = rVar.a.getResources().getDrawable(R.drawable.anim_welcome_loading);
        kotlin.jvm.internal.k.d(drawable, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
        AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        for (int i2 = 0; i2 < numberOfFrames; i2++) {
            duration += (long) animationDrawable.getDuration(i2);
        }
        return new r6.e(true, animationDrawable, duration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P4(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        o0.o oVar = o0.o.a;
        oVar.m0(pa.d.e.a());
        oVar.n0(new eb.b());
        b9.a aVar = b9.a.a;
        b9.a.e(aVar, null, 1, null);
        Schedulers.computation();
        Flowable.bufferSize();
        rVar.u4();
        f0.e();
        rVar.Q3();
        rVar.S3();
        rVar.U3();
        rVar.E4();
        rVar.D4();
        ea.h hVar = ea.h.a;
        hVar.F0(rVar.a);
        rVar.o4();
        n2.b bVar = (n2.b) ob.i.e(n2.b.class, new Object[0]);
        if (bVar != null) {
            bVar.b(rVar.a);
        }
        rVar.z4();
        rVar.p4();
        n2.b bVar2 = (n2.b) ob.i.e(n2.b.class, new Object[0]);
        if (bVar2 != null) {
            bVar2.f();
        }
        b9.a.c(aVar, null, 1, null);
        hVar.I(rVar.new l());
    }

    private final void Q4(final AdInfo adInfo) {
        this.d.post(new Runnable() { // from class: r6.h
            @Override // java.lang.Runnable
            public final void run() {
                r.U4(this.a, adInfo);
            }
        });
    }

    private final void S3() {
        l2.a.a aVarB = l2.a.a.b(this.a);
        k9.d dVar = k9.d.a;
        aVarB.c(dVar.h(), "").c(dVar.l(), "").c(dVar.f(), "").c(dVar.e(), "").c("Special_root", "").e("home_hot_search").a();
    }

    private final void U3() {
        try {
            m2.h hVar = m2.h.a;
            StringBuilder sb = new StringBuilder();
            File externalCacheDir = ua.c.b.a().getExternalCacheDir();
            sb.append(externalCacheDir != null ? externalCacheDir.getAbsolutePath() : null);
            sb.append("/sub");
            hVar.c(new File(sb.toString()));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U4(r rVar, AdInfo adInfo) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        kotlin.jvm.internal.k.f(adInfo, "$adInfo");
        rVar.b.D2(adInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a4(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        q6.b.a.a(rVar, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean b4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean c4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k4(w wVar, int i2, r rVar, Integer num, String str, w wVar2) {
        kotlin.jvm.internal.k.f(wVar, "$readDocumentFile");
        kotlin.jvm.internal.k.f(rVar, "this$0");
        kotlin.jvm.internal.k.f(wVar2, "$readDocument");
        String strF = ca.k.a.f("column_data_" + i2);
        wVar.a = strF;
        if (i2 == 10001 || i2 == 10002 || i2 == 10006) {
            if ((strF == null || me.l.t(strF, e0.a.s(), false, 2, null)) ? false : true) {
                h0 h0Var = new h0(rVar, "syncIoSchedulers");
                rVar.g = h0Var;
                h0Var.b(num, str, 1, 1000, null, i2, rVar.l4());
                return;
            }
        }
        if (wVar.a != null) {
            wVar2.a = v2.d.a().fromJson((String) wVar.a, GetColumnContentsResult.class);
        }
        if (wVar2.a == null) {
            h0 h0Var2 = new h0(rVar, "syncIoSchedulers");
            rVar.g = h0Var2;
            h0Var2.b(num, str, 1, 1000, null, i2, rVar.l4());
            return;
        }
        l2.a aVar = l2.a.a;
        ua.c.a aVar2 = ua.c.b;
        long jLongValue = ((Number) aVar.a(aVar2.a(), "service_time_column_new_" + i2, 0L)).longValue();
        long jLongValue2 = ((Number) aVar.a(aVar2.a(), "dcs_realtime", 0L)).longValue();
        int iIntValue = ((Number) aVar.a(aVar2.a(), "column_cache_time", 0)).intValue();
        long jA = (g1.h.a.a() + SystemClock.elapsedRealtime()) - jLongValue2;
        String str2 = rVar.c;
        StringBuilder sb = new StringBuilder();
        sb.append("getColumns: _");
        sb.append(i2);
        sb.append(", nowTime: ");
        sb.append(jA);
        sb.append(", dataCacheTime: ");
        sb.append(jLongValue);
        sb.append(", cacheTime: ");
        sb.append(iIntValue);
        sb.append(", needRequest: ");
        sb.append(jA > ((long) (60000 * iIntValue)) + jLongValue);
        i2.b.d(str2, sb.toString(), new Object[0]);
        if (jLongValue == 0 || iIntValue == 0 || jA >= jLongValue + (((long) (iIntValue * 60)) * 1000)) {
            h0 h0Var3 = new h0(rVar, "syncIoSchedulers");
            rVar.g = h0Var3;
            h0Var3.b(num, str, 1, 1000, null, i2, rVar.l4());
        } else {
            Object obj = wVar2.a;
            kotlin.jvm.internal.k.c(obj);
            rVar.v0((GetColumnContentsResult) obj, i2);
        }
    }

    private final String l4() {
        return (String) this.e.getValue();
    }

    private final void p4() {
        final DomainInfo domainInfoB = w2.a.a.b(na.a.h().first.toString(), na.a.h().second.toString(), "key_notice");
        NoteService.initNotService(pa.d.e.a(), domainInfoB.getFirst(), domainInfoB.getSecond(), new eb.d(".notice"), new NoteService.OnBusinessFailureCallback() { // from class: r6.o
            public final void onBusinessFailure() {
                r.q4(domainInfoB);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q4(DomainInfo domainInfo) {
        kotlin.jvm.internal.k.f(domainInfo, "$NOTICE");
        w2.a.a.v(domainInfo, "key_notice");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v4() {
        e0 e0Var = e0.a;
        String strF = e0Var.f();
        if (wa.b.c(strF)) {
            strF = (String) e0Var.k("KEY_APP_CHANNEL", "");
        }
        if (wa.b.c(strF) && (strF = h8.g.b(ua.c.b.a())) == null) {
            strF = "default";
        }
        String str = strF;
        e0Var.R("KEY_APP_CHANNEL", str);
        e0Var.T(str);
        e0Var.l();
        String strJ = (String) l2.a.a.a(ua.c.b.a(), m2.h.a.n(), "");
        if (wa.b.c(strJ)) {
            strJ = e0Var.j();
        }
        o0.o.g0(o0.o.a, this.a, e0Var.v(), e0Var.j(), str, "", strJ, pa.d.e.a(), new f(), null, false, null, new g(), 1792, null);
    }

    private final void z4() {
        l1.b.d().f("isShowFreeOverDialog", Boolean.FALSE);
        b9.a.e(b9.a.a, null, 1, null);
        List<AdInfo> listP = o0.o.a.P(this.a, "picture");
        com.bumptech.glide.c.w(this.a);
        if (listP == null) {
            F4();
        } else {
            ArrayList arrayList = new ArrayList();
            String str = (String) l2.a.a.a(d9.b.d.a(), m2.h.a.l(), "");
            if (kotlin.jvm.internal.k.a(str, "2")) {
                for (AdInfo adInfo : listP) {
                    if (kotlin.jvm.internal.k.a("no", adInfo.is_dealer()) || kotlin.jvm.internal.k.a("default", adInfo.is_dealer())) {
                        arrayList.add(adInfo);
                    }
                }
            } else if (kotlin.jvm.internal.k.a(str, "0")) {
                for (AdInfo adInfo2 : listP) {
                    if (kotlin.jvm.internal.k.a("yes", adInfo2.is_dealer()) || kotlin.jvm.internal.k.a("default", adInfo2.is_dealer())) {
                        arrayList.add(adInfo2);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                AdInfo adInfo3 = (AdInfo) arrayList.get(new Random().nextInt(arrayList.size()));
                Q4(adInfo3);
                o0.o.a.Z(adInfo3);
            } else {
                F4();
            }
        }
        b9.a.c(b9.a.a, null, 1, null);
    }

    @SuppressLint({"CheckResult"})
    public void F4() {
        Observable observableCompose = Observable.fromCallable(new Callable() { // from class: r6.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return r.G4(this.a);
            }
        }).compose(v2.f.b());
        final j jVar = new j();
        Consumer consumer = new Consumer() { // from class: r6.q
            public final void accept(Object obj) {
                r.H4(jVar, obj);
            }
        };
        final k kVar = k.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: r6.g
            public final void accept(Object obj) {
                r.J4(kVar, obj);
            }
        });
    }

    public void K5(String str, int i2, boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
        B4(str, "/getColumnContents");
    }

    public void N4() {
        v2.g.b("load launch data", new Runnable() { // from class: r6.n
            @Override // java.lang.Runnable
            public final void run() {
                r.P4(this.a);
            }
        }, false);
    }

    public final DomainInfo d4() {
        return (DomainInfo) this.f.getValue();
    }

    public final e9.a f4() {
        return this.a;
    }

    public void j4(final Integer num, final String str, final int i2) {
        final w wVar = new w();
        final w wVar2 = new w();
        v2.g.c("loadCacheColumnsInfo", new Runnable() { // from class: r6.i
            @Override // java.lang.Runnable
            public final void run() {
                r.k4(wVar, i2, this, num, str, wVar2);
            }
        }, false);
    }

    @Override // q6.b
    @SuppressLint({"CheckResult"})
    public void n3(boolean z) {
        if (k2.a.a.a().q() && d1.a.b()) {
            return;
        }
        Observable observableJust = Observable.just("1.0.1");
        final b bVar = new b(z);
        Observable map = observableJust.map(new Function() { // from class: r6.j
            public final Object apply(Object obj) {
                return r.b4(bVar, obj);
            }
        });
        final c cVar = new c();
        Observable observableCompose = map.map(new Function() { // from class: r6.k
            public final Object apply(Object obj) {
                return r.c4(cVar, obj);
            }
        }).compose(v2.f.b());
        final d dVar = new d();
        Consumer consumer = new Consumer() { // from class: r6.l
            public final void accept(Object obj) {
                r.Y3(dVar, obj);
            }
        };
        final e eVar = e.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: r6.m
            public final void accept(Object obj) {
                r.Z3(eVar, obj);
            }
        });
    }

    public final q6.c n4() {
        return this.b;
    }

    public void u4() {
        if (k2.a.a.a().J()) {
            b9.a aVar = b9.a.a;
            b9.a.e(aVar, null, 1, null);
            this.b.f(e0.a.h());
            b9.a.c(aVar, null, 1, null);
        }
    }

    public void v0(GetColumnContentsResult getColumnContentsResult, int i2) {
        List<ChildColumn> childColumnList;
        List childColumnList2;
        n2.b bVar;
        n2.b bVar2;
        kotlin.jvm.internal.k.f(getColumnContentsResult, "result");
        b9.a.e(b9.a.a, null, 1, null);
        if (i2 == 10001) {
            GetColumnContentsResultData data = getColumnContentsResult.getData();
            if (data != null && (childColumnList = data.getChildColumnList()) != null) {
                for (ChildColumn childColumn : childColumnList) {
                    String code = childColumn.getCode();
                    k9.d dVar = k9.d.a;
                    if (kotlin.jvm.internal.k.a(code, dVar.h())) {
                        j4(Integer.valueOf(childColumn.getId()), "0", 10002);
                        ca.l.a.g(childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.d()) ? true : kotlin.jvm.internal.k.a(code, dVar.c()) ? true : kotlin.jvm.internal.k.a(code, dVar.m()) ? true : kotlin.jvm.internal.k.a(code, dVar.g()) ? true : kotlin.jvm.internal.k.a(code, dVar.j()) ? true : kotlin.jvm.internal.k.a(code, dVar.k()) ? true : kotlin.jvm.internal.k.a(code, dVar.b())) {
                        o9.a.a.e(childColumn.getCode(), childColumn);
                        ca.l.a.g(childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.l())) {
                        o9.a.a.e("Special_root", childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.f())) {
                        o9.a.a.e(dVar.f(), childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.e())) {
                        j4(Integer.valueOf(childColumn.getId()), "0", 10006);
                        ca.l.a.g(childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.i())) {
                        ca.l.a.g(childColumn);
                    }
                }
            }
            o9.a.a.d();
            ca.l.a.f();
        } else if (i2 == 10002) {
            GetColumnContentsResultData data2 = getColumnContentsResult.getData();
            if (data2 != null && (childColumnList2 = data2.getChildColumnList()) != null) {
                int size = childColumnList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (kotlin.jvm.internal.k.a(((ChildColumn) childColumnList2.get(i3)).getRestricted(), "1") && (bVar2 = (n2.b) ob.i.e(n2.b.class, new Object[0])) != null) {
                        bVar2.d((ChildColumn) childColumnList2.get(i3), i3);
                    }
                    if (kotlin.jvm.internal.k.a(((ChildColumn) childColumnList2.get(i3)).isAv1(), "1") && (bVar = (n2.b) ob.i.e(n2.b.class, new Object[0])) != null) {
                        bVar.e((ChildColumn) childColumnList2.get(i3), i3);
                    }
                }
            }
            v2.e.b("e");
            o9.a.a.e(k9.d.a.h(), getColumnContentsResult.getData());
            re.c.d().p(new RequestLiveColumnSuccessEvent());
            n2.b bVar3 = (n2.b) ob.i.e(n2.b.class, new Object[0]);
            if (bVar3 != null) {
                bVar3.a();
            }
        } else if (i2 == 10006) {
            o9.a.a.e(k9.d.a.e(), getColumnContentsResult.getData());
            re.c.d().m(new FreeColumnGetDataEvent());
        }
        b9.a.c(b9.a.a, null, 1, null);
    }

    private final void B4(String str, String str2) {
        if (wa.b.f(str)) {
            eb.q.a.a(str);
            re.c.d().p(new ShowErrorMsgEvent(str, str2));
        }
    }

    private final void o4() {
        String string;
        String string2;
        Object obj;
        Object obj2;
        Pair pairB = na.a.b();
        if (pairB == null || (obj2 = pairB.first) == null || (string = obj2.toString()) == null) {
            string = y0.a.g;
        }
        if (pairB == null || (obj = pairB.second) == null || (string2 = obj.toString()) == null) {
            string2 = y0.a.g;
        }
        w2.a aVar = w2.a.a;
        kotlin.jvm.internal.k.e(string, "bbMainDomain");
        kotlin.jvm.internal.k.e(string2, "bbSecondDomain");
        DomainInfo domainInfoB = aVar.b(string, string2, "key_tdc");
        z0.h.b bVar = z0.h.q;
        z0.h.l(bVar.a(), aVar.a(), true, null, null, new h1(aVar.a()), new eb.c(aVar.a()), 12, null);
        bVar.a().t();
        z0.h hVarA = bVar.a();
        String strH = m2.c.h(aVar.a());
        kotlin.jvm.internal.k.e(strH, "getPackageName(applicationContext)");
        int iL = m2.c.l(aVar.a());
        String strK = m2.c.k();
        kotlin.jvm.internal.k.e(strK, "getSystemVersion()");
        String strH2 = m2.k.h(aVar.a());
        kotlin.jvm.internal.k.e(strH2, "getMacAddr(applicationContext)");
        String strJ = m2.k.j();
        kotlin.jvm.internal.k.e(strJ, "getReserve1()");
        z0.h.z(hVarA, false, domainInfoB, strH, iL, strK, strH2, strJ, u.a.s(), "", e0.a.y(), false, 1024, null);
    }
}
