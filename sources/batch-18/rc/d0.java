package rc;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import ca.l1;
import ca.n1;
import ca.s1;
import ca.w1;
import cb.j2;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.event.ShowErrorMsgEvent;
import core.request.result.ActiveResult;
import core.request.result.AuthInfoList;
import core.request.result.ChildColumn;
import core.request.result.FreeDataBean;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.GetColumnContentsResult;
import core.request.result.GetColumnContentsResultData;
import core.request.result.GetSlbInfoBeanResultData;
import core.request.result.LoginResult;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.List;
import va.s0;
import va.u0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d0 implements h9.a, va.c0, va.a, s0, va.a0 {
    private e9.a a;
    private pc.p b;
    private final String c;
    private final td.f d;
    private final td.f e;
    private cb.i f;
    private cb.h0 g;
    private n1 h;
    private final td.f i;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        final /* synthetic */ kotlin.jvm.internal.w<GetColumnContentsResult> f;
        final /* synthetic */ int g;
        final /* synthetic */ Integer h;
        final /* synthetic */ String i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.internal.w<GetColumnContentsResult> wVar, int i, Integer num, String str) {
            super(1);
            this.f = wVar;
            this.g = i;
            this.h = num;
            this.i = str;
        }

        public final void b(Boolean bool) {
            cb.h0 h0Var;
            kotlin.jvm.internal.k.e(bool, "it");
            if (bool.booleanValue()) {
                d0 d0Var = d0.this;
                Object obj = this.f.a;
                kotlin.jvm.internal.k.c(obj);
                d0Var.v0((GetColumnContentsResult) obj, this.g);
                return;
            }
            d0 d0Var2 = d0.this;
            d0Var2.g = new cb.h0(d0Var2, null, 2, null);
            cb.h0 h0Var2 = d0.this.g;
            if (h0Var2 == null) {
                kotlin.jvm.internal.k.u("mGetColumnContentsModel");
                h0Var = null;
            } else {
                h0Var = h0Var2;
            }
            h0Var.b(this.h, this.i, 1, 1000, null, this.g, d0.this.d4());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<String, String> {
        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            eb.p.a.b(0);
            ab.a.a.k((String) l1.b.c().f("key_device_tag", ""));
            d0.this.f4().k();
            eb.e0 e0Var = eb.e0.a;
            UserInfo userInfoX = e0Var.x();
            String hasPay = userInfoX != null ? userInfoX.getHasPay() : null;
            UserInfo userInfoX2 = e0Var.x();
            j2.i(d0.this.f4(), "merge", k2.a.a.a().k(), new String[]{k9.d.a.h()}, hasPay, userInfoX2 != null ? userInfoX2.getUserIdentity() : null, false, false, 96, null);
            return str;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public final void invoke(String str) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final e e = new e();

        e() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.a<cb.f0> {
        f() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.f0 invoke() {
            return new cb.f0(d0.this);
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.a<String> {
        public static final g e = new g();

        g() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return k2.a.a.a().I() ? "1" : "0";
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.a<j2> {
        h() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final j2 invoke() {
            return new j2(d0.this);
        }
    }

    public static final class i implements ea.h.a {
        i() {
        }

        public void a(boolean z, String str, ActiveResult activeResult, LoginResult loginResult, String str2, String str3) {
            kotlin.jvm.internal.k.f(str, "errorCode");
            kotlin.jvm.internal.k.f(str2, "uri");
            kotlin.jvm.internal.k.f(str3, "accountType");
            e9.a aVarQ3 = d0.this.Q3();
            boolean z2 = false;
            if (aVarQ3 != null && aVarQ3.isFinishing()) {
                z2 = true;
            }
            if (z2) {
                return;
            }
            if (!z) {
                if (wa.b.f(str)) {
                    eb.q.a.a(str);
                    re.c.d().m(new ShowErrorMsgEvent(str, str2));
                    return;
                }
                return;
            }
            d0.this.W3(null, null, 10001);
            if (activeResult != null) {
                d0.this.S3(activeResult);
            } else if (loginResult != null) {
                d0.this.U3(loginResult);
            } else {
                d0.this.g2();
            }
        }
    }

    public static final class j implements u0 {
        j() {
        }

        public void c(String str) {
            kotlin.jvm.internal.k.f(str, "errCode");
            d0.this.o4().R0(str);
        }
    }

    @Override // va.c0
    public void K5(String str, int i2, boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    public void V0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    @Override // va.a0
    public void c2(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    public d0(e9.a aVar, pc.p pVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(pVar, "view");
        this.a = aVar;
        this.b = pVar;
        this.c = d0.class.getSimpleName();
        this.d = td.h.a(new h());
        this.e = td.h.a(new f());
        this.i = td.h.a(g.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S3(ActiveResult activeResult) {
        String invalidTime;
        activeResult.getData().setShowFlag(k2.a.a.a().a(activeResult.getData().getShowFlag()));
        GetAuthInfoResult getAuthInfoResult = new GetAuthInfoResult("", "", new GetAuthInfoResultData(activeResult.getData().getAuthInfoList(), activeResult.getData().getBindMail(), activeResult.getData().getBindMobile(), activeResult.getData().getHasPay(), activeResult.getData().getRestrictedStatus(), activeResult.getData().getChildLockPwd(), activeResult.getData().getHasPwd(), activeResult.getData().getNowTime(), activeResult.getData().getTips(), activeResult.getData().getType(), activeResult.getData().getRemainingDays(), activeResult.getData().getQrcodeMessage(), activeResult.getData().getQrcodeDisplay(), activeResult.getData().getPayCoreAddress(), activeResult.getData().getUserType(), activeResult.getData().getUserIdentity(), activeResult.getData().getGetFreeAuthFlag(), activeResult.getData().getGetFreeAuthDays(), activeResult.getData().getHasFreeAuth(), activeResult.getData().getShowFlag(), activeResult.getData().getShowType(), activeResult.getData().getRenewFlag(), activeResult.getData().getPlaylistUrl(), activeResult.getData().getAreaFlag(), activeResult.getData().getChargeFlag()));
        ab.a aVar = ab.a.a;
        aVar.o(getAuthInfoResult);
        if (wa.b.f(activeResult.getData().getPayCoreAddress())) {
            String payCoreAddress = activeResult.getData().getPayCoreAddress();
            aVar.p(payCoreAddress != null ? payCoreAddress : "");
        }
        if (!wa.b.c(activeResult.getData().getTips())) {
            n(getAuthInfoResult);
            return;
        }
        if (wa.b.d(activeResult.getData().getAuthInfoList())) {
            r("aaa100048");
            return;
        }
        List authInfoList = activeResult.getData().getAuthInfoList();
        kotlin.jvm.internal.k.c(authInfoList);
        int size = authInfoList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                invalidTime = null;
                break;
            }
            List authInfoList2 = activeResult.getData().getAuthInfoList();
            kotlin.jvm.internal.k.c(authInfoList2);
            if (((AuthInfoList) authInfoList2.get(i2)).getServiceType() == null) {
                List authInfoList3 = activeResult.getData().getAuthInfoList();
                kotlin.jvm.internal.k.c(authInfoList3);
                invalidTime = ((AuthInfoList) authInfoList3.get(i2)).getInvalidTime();
                break;
            }
            i2++;
        }
        if (invalidTime == null) {
            r("aaa100048");
            return;
        }
        String nowTime = activeResult.getData().getNowTime();
        kotlin.jvm.internal.k.c(nowTime);
        if (invalidTime.compareTo(nowTime) < 0) {
            r("portal100042");
        } else {
            n(getAuthInfoResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U3(LoginResult loginResult) {
        String invalidTime;
        loginResult.getData().setShowFlag(k2.a.a.a().a(loginResult.getData().getShowFlag()));
        GetAuthInfoResult getAuthInfoResult = new GetAuthInfoResult("", "", new GetAuthInfoResultData(loginResult.getData().getAuthInfoList(), loginResult.getData().getBindMail(), loginResult.getData().getBindMobile(), loginResult.getData().getHasPay(), loginResult.getData().getRestrictedStatus(), loginResult.getData().getChildLockPwd(), loginResult.getData().getHasPwd(), loginResult.getData().getNowTime(), loginResult.getData().getTips(), loginResult.getData().getType(), loginResult.getData().getRemainingDays(), loginResult.getData().getQrcodeMessage(), loginResult.getData().getQrcodeDisplay(), loginResult.getData().getPayCoreAddress(), loginResult.getData().getUserType(), loginResult.getData().getUserIdentity(), loginResult.getData().getGetFreeAuthFlag(), loginResult.getData().getGetFreeAuthDays(), loginResult.getData().getHasFreeAuth(), loginResult.getData().getShowFlag(), loginResult.getData().getShowType(), loginResult.getData().getRenewFlag(), loginResult.getData().getPlaylistUrl(), loginResult.getData().getAreaFlag(), loginResult.getData().getChargeFlag()));
        ab.a aVar = ab.a.a;
        aVar.o(getAuthInfoResult);
        if (wa.b.f(loginResult.getData().getPayCoreAddress())) {
            String payCoreAddress = loginResult.getData().getPayCoreAddress();
            aVar.p(payCoreAddress != null ? payCoreAddress : "");
        }
        if (!wa.b.c(loginResult.getData().getTips())) {
            n(getAuthInfoResult);
            return;
        }
        if (wa.b.d(loginResult.getData().getAuthInfoList())) {
            r("aaa100048");
            return;
        }
        List authInfoList = loginResult.getData().getAuthInfoList();
        kotlin.jvm.internal.k.c(authInfoList);
        int size = authInfoList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                invalidTime = null;
                break;
            }
            List authInfoList2 = loginResult.getData().getAuthInfoList();
            kotlin.jvm.internal.k.c(authInfoList2);
            if (((AuthInfoList) authInfoList2.get(i2)).getServiceType() == null) {
                List authInfoList3 = loginResult.getData().getAuthInfoList();
                kotlin.jvm.internal.k.c(authInfoList3);
                invalidTime = ((AuthInfoList) authInfoList3.get(i2)).getInvalidTime();
                break;
            }
            i2++;
        }
        if (wa.b.c(invalidTime)) {
            r("aaa100048");
            return;
        }
        kotlin.jvm.internal.k.c(invalidTime);
        String nowTime = loginResult.getData().getNowTime();
        kotlin.jvm.internal.k.c(nowTime);
        if (invalidTime.compareTo(nowTime) < 0) {
            r("portal100042");
        } else {
            n(getAuthInfoResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y3(kotlin.jvm.internal.w wVar, int i2, kotlin.jvm.internal.w wVar2, d0 d0Var, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(wVar, "$readDocumentFile");
        kotlin.jvm.internal.k.f(wVar2, "$readDocument");
        kotlin.jvm.internal.k.f(d0Var, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        String strF = ca.k.a.f("column_data_" + i2);
        wVar.a = strF;
        if (strF != null) {
            wVar2.a = v2.d.a().fromJson((String) wVar.a, GetColumnContentsResult.class);
        }
        if (wVar2.a == null) {
            observableEmitter.onNext(Boolean.FALSE);
            return;
        }
        l2.a aVar = l2.a.a;
        ua.c.a aVar2 = ua.c.b;
        long jLongValue = ((Number) aVar.a(aVar2.a(), "service_time_column_new_" + i2, 0L)).longValue();
        long jLongValue2 = ((Number) aVar.a(aVar2.a(), "dcs_realtime", 0L)).longValue();
        int iIntValue = ((Number) aVar.a(aVar2.a(), "column_cache_time", 0)).intValue();
        long jA = (g1.h.a.a() + SystemClock.elapsedRealtime()) - jLongValue2;
        String str = d0Var.c;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getColumns: _");
        sb2.append(i2);
        sb2.append(", nowTime: ");
        sb2.append(jA);
        sb2.append(", dataCacheTime: ");
        sb2.append(jLongValue);
        sb2.append(", cacheTime: ");
        sb2.append(iIntValue);
        sb2.append(", needRequest: ");
        sb2.append(jA > ((long) (60000 * iIntValue)) + jLongValue);
        i2.b.d(str, sb2.toString(), new Object[0]);
        if (jLongValue == 0 || iIntValue == 0 || jA >= jLongValue + (((long) (iIntValue * 60)) * 1000)) {
            observableEmitter.onNext(Boolean.FALSE);
        } else {
            observableEmitter.onNext(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final cb.f0 c4() {
        return (cb.f0) this.e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d4() {
        return (String) this.i.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j2 f4() {
        return (j2) this.d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void u4() {
        n1 n1Var = new n1();
        this.h = n1Var;
        n1Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v4(d0 d0Var) {
        kotlin.jvm.internal.k.f(d0Var, "this$0");
        d0Var.u4();
        d0Var.q4();
        if (k2.a.a.a().U()) {
            w1 w1Var = w1.a;
            Application application = d0Var.a.getApplication();
            kotlin.jvm.internal.k.e(application, "activity.application");
            w1Var.h(application);
        }
        s1.a();
        ea.h hVar = ea.h.a;
        hVar.I(d0Var.new i());
        hVar.G0(d0Var.new j());
    }

    private final void z4() {
        n1 n1Var = this.h;
        if (n1Var != null) {
            if (n1Var != null) {
                n1Var.b();
            }
            this.h = null;
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.G4(jc.a.DESTROY);
    }

    public final e9.a Q3() {
        return this.a;
    }

    @SuppressLint({"CheckResult"})
    public void W3(Integer num, String str, final int i2) {
        final kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        final kotlin.jvm.internal.w wVar2 = new kotlin.jvm.internal.w();
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: rc.a0
            public final void subscribe(ObservableEmitter observableEmitter) {
                d0.Y3(wVar, i2, wVar2, this, observableEmitter);
            }
        }).compose(v2.f.b());
        final a aVar = new a(wVar2, i2, num, str);
        Consumer consumer = new Consumer() { // from class: rc.b0
            public final void accept(Object obj) {
                d0.Z3(aVar, obj);
            }
        };
        final b bVar = b.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: rc.c0
            public final void accept(Object obj) {
                d0.a4(bVar, obj);
            }
        });
    }

    public void g2() {
        cb.i iVar = new cb.i(this);
        this.f = iVar;
        iVar.c("1");
    }

    @SuppressLint({"CheckResult"})
    public void j4() {
        Observable observableJust = Observable.just("key_device_tag");
        final c cVar = new c();
        Observable observableCompose = observableJust.map(new Function() { // from class: rc.w
            public final Object apply(Object obj) {
                return d0.k4(cVar, obj);
            }
        }).compose(v2.f.b());
        final d dVar = d.e;
        Consumer consumer = new Consumer() { // from class: rc.x
            public final void accept(Object obj) {
                d0.l4(dVar, obj);
            }
        };
        final e eVar = e.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: rc.y
            public final void accept(Object obj) {
                d0.n4(eVar, obj);
            }
        });
    }

    public void l3(GetSlbInfoBeanResultData getSlbInfoBeanResultData) {
        kotlin.jvm.internal.k.f(getSlbInfoBeanResultData, "data");
        ea.i iVar = ea.i.a;
        iVar.b(ua.c.b.a(), getSlbInfoBeanResultData.getPlay_params());
        iVar.a(getSlbInfoBeanResultData);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0041, code lost:
    
        if (wa.b.c(((core.request.result.AuthInfoList) r0.get(0)).getInvalidTime()) != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(core.request.result.GetAuthInfoResult r6) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rc.d0.n(core.request.result.GetAuthInfoResult):void");
    }

    public final pc.p o4() {
        return this.b;
    }

    public void p4() {
        String strH = eb.e0.a.h();
        if (k2.a.a.a().J()) {
            this.b.f(strH);
        }
    }

    public void q0() {
        v2.g.c("home launch", new Runnable() { // from class: rc.z
            @Override // java.lang.Runnable
            public final void run() {
                d0.v4(this.a);
            }
        }, false);
    }

    @Override // va.c0
    public void v0(GetColumnContentsResult getColumnContentsResult, int i2) {
        List<ChildColumn> childColumnList;
        kotlin.jvm.internal.k.f(getColumnContentsResult, "result");
        if (i2 != 10001) {
            return;
        }
        GetColumnContentsResultData data = getColumnContentsResult.getData();
        if (data != null && (childColumnList = data.getChildColumnList()) != null) {
            for (ChildColumn childColumn : childColumnList) {
                String code = childColumn.getCode();
                k9.d dVar = k9.d.a;
                if (!kotlin.jvm.internal.k.a(code, dVar.h())) {
                    if (kotlin.jvm.internal.k.a(code, dVar.d()) ? true : kotlin.jvm.internal.k.a(code, dVar.c()) ? true : kotlin.jvm.internal.k.a(code, dVar.m()) ? true : kotlin.jvm.internal.k.a(code, dVar.g()) ? true : kotlin.jvm.internal.k.a(code, dVar.j()) ? true : kotlin.jvm.internal.k.a(code, dVar.k()) ? true : kotlin.jvm.internal.k.a(code, dVar.b())) {
                        o9.a.a.e(childColumn.getCode(), childColumn);
                        ca.l.a.g(childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.l())) {
                        o9.a.a.e("Special_root", childColumn);
                    } else if (kotlin.jvm.internal.k.a(code, dVar.f())) {
                        o9.a.a.e(dVar.f(), childColumn);
                    } else if (!kotlin.jvm.internal.k.a(code, dVar.e()) && kotlin.jvm.internal.k.a(code, dVar.i())) {
                        ca.l.a.g(childColumn);
                    }
                }
            }
        }
        o9.a.a.d();
        ca.l.a.f();
    }

    private final void q4() {
        if (!re.c.d().k(this)) {
            re.c.d().r(this);
        }
    }

    @Override // va.a0
    public void U1(FreeDataBean freeDataBean) {
        re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
    }

    public void b4() {
        c4().b();
    }

    public void h2() {
        z4();
        if (re.c.d().k(this)) {
            re.c.d().v(this);
        }
        w1 w1Var = w1.a;
        Application application = this.a.getApplication();
        kotlin.jvm.internal.k.e(application, "activity.application");
        w1Var.j(application);
    }

    public void r(String str) {
        p4();
        if (!TextUtils.isEmpty(str)) {
            this.b.r(str);
        }
        re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
    }
}
