package cb;

import android.content.Context;
import android.util.Pair;
import core.request.result.ActiveData;
import core.request.result.ActiveResult;
import core.request.result.PortalCodeList;
import core.request.result.UserInfo;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends j<va.d> {
    private String b;
    private int c;
    private final String d;
    private final b e;

    /* JADX INFO: renamed from: cb.a$a, reason: collision with other inner class name */
    public static final class C0002a extends ya.a<ActiveResult> {
        final /* synthetic */ String c;

        C0002a(String str) {
            this.c = str;
        }

        /* JADX WARN: Code duplicated, block: B:52:0x021b */
        /* JADX WARN: Code duplicated, block: B:57:0x0234 */
        /* JADX WARN: Code duplicated, block: B:60:0x023f */
        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(ActiveResult activeResult) {
            String returnCode;
            k2.c cVarB;
            kotlin.jvm.internal.k.f(activeResult, "t");
            super.onNext(activeResult);
            if (av.n.j0(a.this, activeResult)) {
                return;
            }
            eb.e0 e0Var = eb.e0.a;
            if ((e0Var.i().length() > 0) && kotlin.jvm.internal.k.a(e0Var.i(), this.c)) {
                eb.o.a.i(ua.c.b.a());
            }
            if (wa.b.d(activeResult.getData().getPortalCodeList()) || wa.b.c(activeResult.getData().getUserId()) || wa.b.c(activeResult.getData().getUserToken())) {
                if (!kotlin.jvm.internal.k.a(activeResult.getReturnCode(), "0") || wa.b.c(activeResult.getReturnCode())) {
                    returnCode = "ed2";
                } else {
                    returnCode = activeResult.getReturnCode();
                }
                cVarB = k2.a.a.b();
                if (cVarB != null) {
                    cVarB.d(ud.z.e(new td.l[]{td.q.a("state", "0")}));
                }
                a.this.a().O4(returnCode);
            } else {
                List portalCodeList = activeResult.getData().getPortalCodeList();
                kotlin.jvm.internal.k.c(portalCodeList);
                if (wa.b.c(((PortalCodeList) portalCodeList.get(0)).getPortalCode())) {
                    if (kotlin.jvm.internal.k.a(activeResult.getReturnCode(), "0")) {
                        returnCode = "ed2";
                    } else {
                        returnCode = "ed2";
                    }
                    cVarB = k2.a.a.b();
                    if (cVarB != null) {
                        cVarB.d(ud.z.e(new td.l[]{td.q.a("state", "0")}));
                    }
                    a.this.a().O4(returnCode);
                } else {
                    a.this.g(activeResult.getData());
                    if (!wa.b.c(activeResult.getData().getRecommCacheTime()) && !kotlin.jvm.internal.k.a(activeResult.getData().getRecommCacheTime(), "0")) {
                        String recommCacheTime = activeResult.getData().getRecommCacheTime();
                        kotlin.jvm.internal.k.c(recommCacheTime);
                        List listT = me.l.T(recommCacheTime, new String[]{","}, false, 0, 6, null);
                        if (listT.isEmpty()) {
                            l2.a aVar = l2.a.a;
                            Context contextA = ua.c.b.a();
                            String recommCacheTime2 = activeResult.getData().getRecommCacheTime();
                            kotlin.jvm.internal.k.c(recommCacheTime2);
                            aVar.c(contextA, "recommends_cache_time", Integer.valueOf(Integer.parseInt(recommCacheTime2)));
                        } else if (listT.size() == 2) {
                            l2.a.a.c(ua.c.b.a(), "recommends_cache_time", Integer.valueOf(Integer.parseInt((String) listT.get(0)) + Integer.parseInt((String) listT.get(1))));
                        }
                    }
                    if (!wa.b.c(activeResult.getData().getCacheTime()) && !kotlin.jvm.internal.k.a(activeResult.getData().getCacheTime(), "0")) {
                        String cacheTime = activeResult.getData().getCacheTime();
                        kotlin.jvm.internal.k.c(cacheTime);
                        List listT2 = me.l.T(cacheTime, new String[]{","}, false, 0, 6, null);
                        if (listT2.isEmpty()) {
                            l2.a aVar2 = l2.a.a;
                            Context contextA2 = ua.c.b.a();
                            String cacheTime2 = activeResult.getData().getCacheTime();
                            kotlin.jvm.internal.k.c(cacheTime2);
                            aVar2.c(contextA2, "column_cache_time", Integer.valueOf(Integer.parseInt(cacheTime2)));
                        } else if (listT2.size() == 2) {
                            l2.a.a.c(ua.c.b.a(), "column_cache_time", Integer.valueOf(Integer.parseInt((String) listT2.get(0)) + Integer.parseInt((String) listT2.get(1))));
                        }
                    }
                    if (!wa.b.c(activeResult.getData().getHeartBeatTime()) && !kotlin.jvm.internal.k.a(activeResult.getData().getHeartBeatTime(), "0")) {
                        l2.a.a.c(ua.c.b.a(), "heartbeat_cache_time", Integer.valueOf(Integer.parseInt(activeResult.getData().getHeartBeatTime())));
                        if (activeResult.getData().getAvailableTime() > 0) {
                            e0Var.d0(System.currentTimeMillis() + ((long) (activeResult.getData().getAvailableTime() * 1000)));
                        }
                    }
                    k2.c cVarB2 = k2.a.a.b();
                    if (cVarB2 != null) {
                        cVarB2.d(ud.z.e(new td.l[]{td.q.a("state", "1")}));
                    }
                    a.this.a().p1(activeResult);
                }
            }
            a.this.h(activeResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            try {
                String strA = wa.a.a(th, "EA7", "EA9", "500");
                if (kotlin.jvm.internal.k.a(strA, "aaa100080") && m2.n.a.c()) {
                    eb.u uVar = eb.u.a;
                    uVar.h();
                    uVar.J(ua.c.b.a());
                }
                a.this.a().O4(strA);
                k2.c cVarB = k2.a.a.b();
                if (cVarB != null) {
                    cVarB.d(ud.z.e(new td.l[]{td.q.a("state", "0")}));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static final class b implements va.o1 {
        final /* synthetic */ va.d a;
        final /* synthetic */ a b;

        b(va.d dVar, a aVar) {
            this.a = dVar;
            this.b = aVar;
        }

        @Override // va.o1
        public void A4(String str) {
            kotlin.jvm.internal.k.f(str, "errCode");
            this.a.O4(str);
            k2.c cVarB = k2.a.a.b();
            if (cVarB != null) {
                cVarB.d(ud.z.e(new td.l[]{td.q.a("state", "0")}));
            }
        }

        @Override // va.u1
        public <T> ic.b<T> N3() {
            return this.a.N3();
        }

        @Override // va.o1
        public void T3(String str, String str2, String str3) {
            kotlin.jvm.internal.k.f(str, "authVersion");
            kotlin.jvm.internal.k.f(str2, "authCode");
            a aVar = this.b;
            aVar.e(str, str2, str3, aVar.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(va.d dVar, String str) {
        super(dVar);
        kotlin.jvm.internal.k.f(dVar, "view");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        this.b = str;
        this.d = a.class.getSimpleName();
        this.e = new b(dVar, this);
    }

    public va.d getActiveViewForRotation() {
        return a();
    }

    public void restartActiveAfterRotation() {
        f(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(String str, String str2, String str3, int i) {
        wa.b.a(db.f.f.a().b(str, str2, str3, i, "ioSchedulers"), a().N3()).subscribe(new C0002a(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(ActiveData activeData) {
        String portalCode;
        PortalCodeList portalCodeList;
        eb.e0 e0Var = eb.e0.a;
        String userId = activeData.getUserId();
        String userToken = activeData.getUserToken();
        List portalCodeList2 = activeData.getPortalCodeList();
        if (portalCodeList2 == null || (portalCodeList = (PortalCodeList) ud.j.C(portalCodeList2, 0)) == null || (portalCode = portalCodeList.getPortalCode()) == null) {
            portalCode = "";
        }
        e0Var.m0(userId, userToken, portalCode);
        e0Var.X(activeData.getUserId());
        z0.k.a.d(activeData.getUserId(), e0Var.v());
        if (m2.n.a.c()) {
            eb.u.a.J(ua.c.b.a());
        }
        l2.a aVar = l2.a.a;
        ua.c.a aVar2 = ua.c.b;
        Context contextA = aVar2.a();
        m2.h hVar = m2.h.a;
        aVar.c(contextA, hVar.i(), activeData.getUserId());
        aVar.c(aVar2.a(), hVar.n(), activeData.getUserId());
        aVar.c(aVar2.a(), hVar.o(), activeData.getUserIdentity());
        k2.a aVar3 = k2.a.a;
        if (!aVar3.a().S()) {
            Context contextA2 = aVar2.a();
            String strL = hVar.l();
            String renewFlag = activeData.getRenewFlag();
            if (renewFlag == null) {
                renewFlag = "0";
            }
            aVar.c(contextA2, strL, renewFlag);
        } else if (aVar3.a().u()) {
            Context contextA3 = aVar2.a();
            String strL2 = hVar.l();
            String renewFlag2 = activeData.getRenewFlag();
            if (renewFlag2 == null) {
                renewFlag2 = "2";
            }
            aVar.c(contextA3, strL2, renewFlag2);
        } else {
            Context contextA4 = aVar2.a();
            String strL3 = hVar.l();
            String renewFlag3 = activeData.getRenewFlag();
            if (renewFlag3 == null) {
                renewFlag3 = "1";
            }
            aVar.c(contextA4, strL3, renewFlag3);
        }
        e0Var.l0(new UserInfo(activeData.getUserId(), activeData.getUserToken(), activeData.getCustomer(), activeData.getBindMail(), activeData.getEmail(), activeData.getHasPay(), activeData.getRestrictedStatus(), activeData.getHasPwd(), activeData.getChildLockPwd(), activeData.getUserIdentity(), activeData.getAppModel(), activeData.getPortalCodeList(), activeData.getAccountType(), activeData.getActiveTime(), activeData.getAreaCode(), activeData.getMobile(), activeData.getBindMobile(), activeData.getPlaylistUrl()));
        eb.z.a.h();
    }

    public final void f(int i) {
        String strI;
        String str;
        this.c = i;
        n2 n2Var = new n2(this.e);
        if (m2.n.a.b()) {
            Pair pairD = eb.c0.a.d();
            Object obj = pairD.first;
            kotlin.jvm.internal.k.e(obj, "authInfo.first");
            str = (String) obj;
            Object obj2 = pairD.second;
            kotlin.jvm.internal.k.e(obj2, "authInfo.second");
            strI = (String) obj2;
        } else {
            strI = eb.e0.a.i();
            str = "";
        }
        eb.e0.a.m0("", "", "");
        if (eb.c0.a.f()) {
            n2Var.b(str, strI, this.c, this.b);
        } else {
            e(str, strI, null, this.c);
        }
    }

    public final void h(ActiveResult activeResult) {
        kotlin.jvm.internal.k.f(activeResult, "t");
        if (w2.a.a.k() != null || activeResult.getData() == null || activeResult.getData().getNowTime() == null) {
            return;
        }
        eb.d0 d0Var = eb.d0.a;
        String nowTime = activeResult.getData().getNowTime();
        kotlin.jvm.internal.k.c(nowTime);
        Long lB = d0Var.b(nowTime);
        if (lB != null) {
            z0.h.q.a().i(lB.toString());
        }
    }

    public /* synthetic */ a(va.d dVar, String str, int i, kotlin.jvm.internal.g gVar) {
        this(dVar, (i & 2) != 0 ? "syncIoSchedulers" : str);
    }
}
