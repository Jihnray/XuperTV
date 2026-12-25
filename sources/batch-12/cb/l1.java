package cb;

import android.content.Context;
import core.request.result.LoginResult;
import core.request.result.LoginResultData;
import core.request.result.PortalCodeList;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l1 extends j<va.y0> {
    private String b;
    private final String c;

    public static final class a extends ya.a<LoginResult> {
        final /* synthetic */ boolean c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        /* JADX WARN: Code duplicated, block: B:63:0x02af */
        /* JADX WARN: Code duplicated, block: B:65:0x02b3 */
        /* JADX WARN: Code duplicated, block: B:67:0x02e2 */
        /* JADX WARN: Code duplicated, block: B:68:0x02f2 */
        /* JADX WARN: Code duplicated, block: B:73:0x030b */
        /* JADX WARN: Code duplicated, block: B:76:0x0316 */
        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(LoginResult loginResult) {
            boolean z;
            String returnCode;
            k2.c cVarB;
            k2.c cVarB2;
            kotlin.jvm.internal.k.f(loginResult, "t");
            super.onNext(loginResult);
            if (kotlin.jvm.internal.k.a(loginResult.getReturnCode(), "aaa100094")) {
                eb.h hVar = eb.h.a;
                hVar.j(loginResult.getData().getToken());
                hVar.k(loginResult.getData().getUserId());
                l1.this.a().d0(true, "aaa100094");
            } else if (!kotlin.jvm.internal.k.a(loginResult.getReturnCode(), "0")) {
                k2.c cVarB3 = k2.a.a.b();
                if (cVarB3 != null) {
                    cVarB3.d(ud.z.e(new td.l[]{td.q.a("state", "0")}));
                }
                l1.this.a().d0(this.c, loginResult.getReturnCode());
            } else if (!this.c || wa.b.d(loginResult.getData().getPortalCodeList()) || wa.b.c(loginResult.getData().getUserId()) || wa.b.c(loginResult.getData().getUserToken())) {
                z = this.c;
                if (z) {
                    if (!kotlin.jvm.internal.k.a(loginResult.getReturnCode(), "0") || wa.b.c(loginResult.getReturnCode())) {
                        returnCode = "ed2";
                    } else {
                        returnCode = loginResult.getReturnCode();
                    }
                    cVarB = k2.a.a.b();
                    if (cVarB != null) {
                        cVarB.d(ud.z.e(new td.l[]{td.q.a("state", "0")}));
                    }
                    l1.this.a().d0(this.c, returnCode);
                } else {
                    l1.this.o(z, loginResult.getData(), null, this.f);
                    va.y0.a.a(l1.this.a(), this.c, this.f, this.e, this.d, this.g, null, 32, null);
                    cVarB2 = k2.a.a.b();
                    if (cVarB2 != null) {
                        cVarB2.d(ud.z.e(new td.l[]{td.q.a("state", "1")}));
                    }
                }
            } else {
                List portalCodeList = loginResult.getData().getPortalCodeList();
                kotlin.jvm.internal.k.c(portalCodeList);
                if (wa.b.c(((PortalCodeList) portalCodeList.get(0)).getPortalCode())) {
                    z = this.c;
                    if (z) {
                        l1.this.o(z, loginResult.getData(), null, this.f);
                        va.y0.a.a(l1.this.a(), this.c, this.f, this.e, this.d, this.g, null, 32, null);
                        cVarB2 = k2.a.a.b();
                        if (cVarB2 != null) {
                            cVarB2.d(ud.z.e(new td.l[]{td.q.a("state", "1")}));
                        }
                    } else {
                        if (kotlin.jvm.internal.k.a(loginResult.getReturnCode(), "0")) {
                            returnCode = "ed2";
                        } else {
                            returnCode = "ed2";
                        }
                        cVarB = k2.a.a.b();
                        if (cVarB != null) {
                            cVarB.d(ud.z.e(new td.l[]{td.q.a("state", "0")}));
                        }
                        l1.this.a().d0(this.c, returnCode);
                    }
                } else {
                    l1.this.o(this.c, loginResult.getData(), new td.l(this.d, this.e), this.f);
                    if (!wa.b.c(loginResult.getData().getRecommCacheTime()) && !kotlin.jvm.internal.k.a(loginResult.getData().getRecommCacheTime(), "0")) {
                        String recommCacheTime = loginResult.getData().getRecommCacheTime();
                        kotlin.jvm.internal.k.c(recommCacheTime);
                        List listT = me.l.T(recommCacheTime, new String[]{","}, false, 0, 6, null);
                        if (listT.isEmpty()) {
                            l2.a aVar = l2.a.a;
                            Context contextA = ua.c.b.a();
                            String recommCacheTime2 = loginResult.getData().getRecommCacheTime();
                            kotlin.jvm.internal.k.c(recommCacheTime2);
                            aVar.c(contextA, "recommends_cache_time", Integer.valueOf(Integer.parseInt(recommCacheTime2)));
                        } else if (listT.size() == 2) {
                            l2.a.a.c(ua.c.b.a(), "recommends_cache_time", Integer.valueOf(Integer.parseInt((String) listT.get(0)) + Integer.parseInt((String) listT.get(1))));
                        }
                    }
                    if (!wa.b.c(loginResult.getData().getCacheTime()) && !kotlin.jvm.internal.k.a(loginResult.getData().getCacheTime(), "0")) {
                        String cacheTime = loginResult.getData().getCacheTime();
                        kotlin.jvm.internal.k.c(cacheTime);
                        List listT2 = me.l.T(cacheTime, new String[]{","}, false, 0, 6, null);
                        if (listT2.isEmpty()) {
                            l2.a aVar2 = l2.a.a;
                            Context contextA2 = ua.c.b.a();
                            String cacheTime2 = loginResult.getData().getCacheTime();
                            kotlin.jvm.internal.k.c(cacheTime2);
                            aVar2.c(contextA2, "column_cache_time", Integer.valueOf(Integer.parseInt(cacheTime2)));
                        } else if (listT2.size() == 2) {
                            l2.a.a.c(ua.c.b.a(), "column_cache_time", Integer.valueOf(Integer.parseInt((String) listT2.get(0)) + Integer.parseInt((String) listT2.get(1))));
                        }
                    }
                    if (!wa.b.c(loginResult.getData().getHeartBeatTime()) && !kotlin.jvm.internal.k.a(loginResult.getData().getHeartBeatTime(), "0")) {
                        l2.a.a.c(ua.c.b.a(), "heartbeat_cache_time", Integer.valueOf(Integer.parseInt(loginResult.getData().getHeartBeatTime())));
                        if (loginResult.getData().getAvailableTime() > 0) {
                            eb.e0.a.d0(System.currentTimeMillis() + ((long) (loginResult.getData().getAvailableTime() * 1000)));
                        }
                    }
                    k2.a aVar3 = k2.a.a;
                    k2.c cVarB4 = aVar3.b();
                    if (cVarB4 != null) {
                        cVarB4.d(ud.z.e(new td.l[]{td.q.a("state", "1")}));
                    }
                    if ((kotlin.jvm.internal.k.a(this.f, "1") || kotlin.jvm.internal.k.a(this.f, "2") || kotlin.jvm.internal.k.a(this.f, "3") || kotlin.jvm.internal.k.a(this.f, "6")) && wa.b.f(this.e) && kotlin.jvm.internal.k.a(loginResult.getData().getPwdTip(), "yes") && aVar3.a().M()) {
                        l1.this.a().p6(this.f, this.e, this.d, this.g, this.c, loginResult);
                    } else {
                        l1.this.a().u5(this.c, this.f, this.e, this.d, this.g, loginResult);
                    }
                }
            }
            l1.this.p(loginResult);
        }

        a(boolean z, String str, String str2, String str3, String str4) {
            this.c = z;
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.g = str4;
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            String strA = wa.a.a(th, "EA7", "EA9", "500");
            k2.c cVarB = k2.a.a.b();
            if (cVarB != null) {
                cVarB.d(ud.z.e(new td.l[]{td.q.a("state", "0")}));
            }
            l1.this.a().d0(this.c, strA);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public final void b(LoginResult loginResult) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((LoginResult) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final c e = new c();

        c() {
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

    static final class d extends kotlin.jvm.internal.l implements ee.l<Disposable, td.t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public final void b(Disposable disposable) {
            eb.e0 e0Var = eb.e0.a;
            if (e0Var.q() == 0 || e0Var.q() > System.currentTimeMillis()) {
                return;
            }
            disposable.dispose();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Disposable) obj);
            return td.t.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(va.y0 y0Var, String str) {
        super(y0Var);
        kotlin.jvm.internal.k.f(y0Var, "view");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        this.b = str;
        this.c = l1.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(boolean z, LoginResultData loginResultData, td.l<String, String> lVar, String str) {
        String portalCode;
        String str2;
        String str3;
        String str4;
        PortalCodeList portalCodeList;
        if (z) {
            eb.e0 e0Var = eb.e0.a;
            String userId = loginResultData.getUserId();
            String userToken = loginResultData.getUserToken();
            List portalCodeList2 = loginResultData.getPortalCodeList();
            if (portalCodeList2 == null || (portalCodeList = (PortalCodeList) ud.j.C(portalCodeList2, 0)) == null || (portalCode = portalCodeList.getPortalCode()) == null) {
                portalCode = "";
            }
            e0Var.m0(userId, userToken, portalCode);
            if (lVar == null || (str2 = (String) lVar.c()) == null) {
                str2 = "";
            }
            e0Var.n0(str2);
            if (lVar == null || (str3 = (String) lVar.c()) == null) {
                str3 = "";
            }
            e0Var.a0(str3);
            if (lVar == null || (str4 = (String) lVar.d()) == null) {
                str4 = "";
            }
            e0Var.o0(str4);
            e0Var.l0(new UserInfo(loginResultData.getUserId(), loginResultData.getUserToken(), loginResultData.getCustomer(), loginResultData.getBindMail(), loginResultData.getEmail(), loginResultData.getHasPay(), loginResultData.getRestrictedStatus(), loginResultData.getHasPwd(), loginResultData.getChildLockPwd(), loginResultData.getUserIdentity(), loginResultData.getAppModel(), loginResultData.getPortalCodeList(), loginResultData.getAccountType(), loginResultData.getActiveTime(), loginResultData.getAreaCode(), loginResultData.getMobile(), loginResultData.getBindMobile(), loginResultData.getPlaylistUrl()));
            e0Var.S(str);
            String verificationToken = loginResultData.getVerificationToken();
            if (verificationToken == null) {
                verificationToken = "";
            }
            e0Var.p0(verificationToken);
            String areaCode = loginResultData.getAreaCode();
            if (areaCode == null) {
                areaCode = "";
            }
            e0Var.U(areaCode);
            z0.k.a.d(loginResultData.getUserId(), e0Var.v());
            l2.a aVar = l2.a.a;
            ua.c.a aVar2 = ua.c.b;
            Context contextA = aVar2.a();
            m2.h hVar = m2.h.a;
            aVar.c(contextA, hVar.n(), loginResultData.getUserId());
            aVar.c(aVar2.a(), hVar.o(), loginResultData.getUserIdentity());
            k2.a aVar3 = k2.a.a;
            if (!aVar3.a().S()) {
                Context contextA2 = aVar2.a();
                String strL = hVar.l();
                String renewFlag = loginResultData.getRenewFlag();
                if (renewFlag == null) {
                    renewFlag = "0";
                }
                aVar.c(contextA2, strL, renewFlag);
            } else if (aVar3.a().u()) {
                Context contextA3 = aVar2.a();
                String strL2 = hVar.l();
                String renewFlag2 = loginResultData.getRenewFlag();
                if (renewFlag2 == null) {
                    renewFlag2 = "2";
                }
                aVar.c(contextA3, strL2, renewFlag2);
            } else {
                Context contextA4 = aVar2.a();
                String strL3 = hVar.l();
                String renewFlag3 = loginResultData.getRenewFlag();
                if (renewFlag3 == null) {
                    renewFlag3 = "1";
                }
                aVar.c(contextA4, strL3, renewFlag3);
            }
            if (aVar3.a().x()) {
                kotlin.jvm.internal.k.c(lVar);
                if (wa.b.f((String) lVar.c())) {
                    String strY = e0Var.y();
                    String strZ = e0Var.z();
                    hVar.x(hVar.f(), strY);
                    hVar.x(hVar.j(), strZ);
                }
                if (wa.b.f(loginResultData.getVerificationToken())) {
                    String strP = hVar.p();
                    String verificationToken2 = loginResultData.getVerificationToken();
                    if (verificationToken2 == null) {
                        verificationToken2 = "";
                    }
                    hVar.x(strP, verificationToken2);
                }
                if (wa.b.f(str)) {
                    hVar.x(hVar.g(), e0Var.d());
                }
                if (wa.b.f(loginResultData.getAreaCode())) {
                    String strH = hVar.h();
                    String areaCode2 = loginResultData.getAreaCode();
                    hVar.x(strH, areaCode2 != null ? areaCode2 : "");
                }
            }
        } else {
            eb.e0 e0Var2 = eb.e0.a;
            e0Var2.l0(null);
            e0Var2.m0("", "", "");
            e0Var2.a();
            if (k2.a.a.a().x()) {
                m2.h hVar2 = m2.h.a;
                hVar2.x(hVar2.f(), "");
                hVar2.x(hVar2.j(), "");
                hVar2.x(hVar2.p(), "");
                hVar2.x(hVar2.g(), "");
                hVar2.x(hVar2.h(), "");
            }
        }
        av.l0.s(z, loginResultData);
        eb.z.a.h();
    }

    public static /* synthetic */ void j(l1 l1Var, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        l1Var.i(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void g(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "userName");
        kotlin.jvm.internal.k.f(str3, "password");
        kotlin.jvm.internal.k.f(str4, "type");
        wa.b.a(db.f.f.a().l0(str, str2, str3, str4, str5, str6, str7, this.b), a().N3()).subscribe(new a(!kotlin.jvm.internal.k.a(str4, "0"), str2, str3, str, str7));
    }

    public final void i(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "oldUserId");
        kotlin.jvm.internal.k.f(str2, "oldUserToken");
        if (wa.b.c(str)) {
            str = eb.e0.a.o();
        }
        if (wa.b.c(str2)) {
            str2 = eb.e0.a.p();
        }
        if (wa.b.c(str) || wa.b.c(str2)) {
            return;
        }
        Observable observableM0 = db.f.f.a().m0(str, str2, this.b);
        final b bVar = b.e;
        Consumer consumer = new Consumer() { // from class: cb.h1
            public final void accept(Object obj) {
                l1.k(bVar, obj);
            }
        };
        final c cVar = c.e;
        Consumer consumer2 = new Consumer() { // from class: cb.i1
            public final void accept(Object obj) {
                l1.l(cVar, obj);
            }
        };
        Action action = new Action() { // from class: cb.j1
            @Override // io.reactivex.functions.Action
            public final void run() {
                l1.m();
            }
        };
        final d dVar = d.e;
        observableM0.subscribe(consumer, consumer2, action, new Consumer() { // from class: cb.k1
            public final void accept(Object obj) {
                l1.n(dVar, obj);
            }
        });
    }

    public final void p(LoginResult loginResult) {
        kotlin.jvm.internal.k.f(loginResult, "t");
        if (w2.a.a.k() != null || loginResult.getData() == null || loginResult.getData().getNowTime() == null) {
            return;
        }
        eb.d0 d0Var = eb.d0.a;
        String nowTime = loginResult.getData().getNowTime();
        kotlin.jvm.internal.k.c(nowTime);
        Long lB = d0Var.b(nowTime);
        if (lB != null) {
            z0.h.q.a().i(lB.toString());
        }
    }

    public /* synthetic */ l1(va.y0 y0Var, String str, int i, kotlin.jvm.internal.g gVar) {
        this(y0Var, (i & 2) != 0 ? "io2main" : str);
    }
}
