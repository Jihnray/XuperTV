package ea;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import ca.l1;
import ca.p1;
import ca.w;
import cb.a1;
import cb.e1;
import cb.g0;
import cb.j2;
import com.module.event.LoginSuccessEvent;
import core.request.result.ActiveResult;
import core.request.result.GetSlbInfoBeanResultData;
import core.request.result.LoginResult;
import core.request.result.SnTokenResult;
import core.request.result.UserInfo;
import eb.e0;
import eb.f0;
import eb.p;
import eb.u;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import m2.n;
import okhttp3.Dns;
import td.t;
import va.b0;
import va.k1;
import va.s0;
import va.u0;
import va.y0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h implements b0, va.d, s0, y0, k1, u0 {
    public static final h a;
    private static final String b;
    private static String c;
    private static Context d;
    private static int e;
    private static ActiveResult f;
    private static LoginResult g;
    private static String h;
    private static int i;
    private static int j;
    private static Disposable k;
    private static String l;
    private static boolean m;
    private static u0 n;
    private static final td.f o;
    private static final td.f p;
    private static final td.f q;
    private static final td.f r;
    private static final td.f s;
    private static final td.f t;
    private static Handler u;
    private static final List<a> v;

    public interface a {
        void a(boolean z, String str, ActiveResult activeResult, LoginResult loginResult, String str2, String str3);
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<String, String> {
        public static final b e = new b();

        b() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            p.a.b(0);
            ab.a.a.k((String) l1.b.c().f("key_device_tag", ""));
            h hVar = h.a;
            hVar.W().k();
            e0 e0Var = e0.a;
            UserInfo userInfoX = e0Var.x();
            String hasPay = userInfoX != null ? userInfoX.getHasPay() : null;
            UserInfo userInfoX2 = e0Var.x();
            j2.i(hVar.W(), "merge", k2.a.a.a().k(), new String[]{k9.d.a.h()}, hasPay, userInfoX2 != null ? userInfoX2.getUserIdentity() : null, true, false, 64, null);
            return str;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<String, t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public final void invoke(String str) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final d e = new d();

        d() {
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

    static final class e extends kotlin.jvm.internal.l implements ee.l<Long, t> {
        public static final e e = new e();

        e() {
            super(1);
        }

        public final void b(Long l) {
            Boolean boolP = w2.a.a.p();
            if (boolP != null) {
                if (boolP.booleanValue() && h.m) {
                    h.m = false;
                    h hVar = h.a;
                    g0 g0VarR = hVar.R();
                    g0VarR.e();
                    g0VarR.c(hVar.O());
                }
                h.a.L();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return t.a;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final f e = new f();

        f() {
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

    static final class g extends kotlin.jvm.internal.l implements ee.a<Dns> {
        public static final g e = new g();

        g() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Dns invoke() {
            return pa.d.e.a();
        }
    }

    /* JADX INFO: renamed from: ea.h$h, reason: collision with other inner class name */
    static final class C0006h extends kotlin.jvm.internal.l implements ee.a<cb.a> {
        public static final C0006h e = new C0006h();

        C0006h() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.a invoke() {
            return new cb.a(h.a, null, 2, null);
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.a<g0> {
        public static final i e = new i();

        i() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final g0 invoke() {
            return new g0(h.a);
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.a<a1> {
        public static final j e = new j();

        j() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final a1 invoke() {
            return new a1(h.a, null, 2, null);
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.a<e1> {
        public static final k e = new k();

        k() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final e1 invoke() {
            return new e1(h.a);
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.a<cb.l1> {
        public static final l e = new l();

        l() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.l1 invoke() {
            return new cb.l1(h.a, null, 2, null);
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.a<j2> {
        public static final m e = new m();

        m() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final j2 invoke() {
            return new j2(h.a);
        }
    }

    private h() {
    }

    @Override // va.u1
    public <T> ic.b<T> N3() {
        return null;
    }

    public void V0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
    }

    public void i1() {
        i = 1;
        if (Build.MODEL.equals("UniTV U20") && k2.a.a.a().W()) {
            e0 e0Var = e0.a;
            m2.h hVar = m2.h.a;
            e0Var.e0(hVar.w("metadata"));
            e0Var.k0(hVar.w("signdata"));
        }
    }

    static {
        h hVar = new h();
        a = hVar;
        b = hVar.getClass().getSimpleName();
        c = "";
        d = ua.c.b.a();
        l = "";
        m = true;
        o = td.g.a(i.e);
        p = td.g.a(C0006h.e);
        q = td.g.a(m.e);
        r = td.g.a(l.e);
        s = td.g.a(j.e);
        t = td.g.a(k.e);
        u = new Handler(Looper.getMainLooper());
        v = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(String str) {
        kotlin.jvm.internal.k.f(str, "$errCode");
        u0 u0Var = n;
        if (u0Var != null) {
            u0Var.c(str);
        }
    }

    private final void D0() {
        n nVar = n.a;
        String str = nVar.c() ? "2" : "1";
        jd.a aVar = jd.a.a;
        k2.a aVar2 = k2.a.a;
        k2.b bVarA = aVar2.a();
        ua.c.a aVar3 = ua.c.b;
        String strJ = bVarA.j(aVar3.a());
        String strValueOf = String.valueOf(m2.c.l(aVar3.a()));
        String strS = u.a.s();
        String strD = f0.d();
        kotlin.jvm.internal.k.e(strD, "getLocalMac()");
        String strD2 = m2.c.d();
        kotlin.jvm.internal.k.e(strD2, "getDeviceToken()");
        String language = Locale.getDefault().getLanguage();
        if (!(true ^ (language == null || language.length() == 0))) {
            language = null;
        }
        if (language == null) {
            language = aVar2.a().k();
        }
        String strK = m2.c.k();
        kotlin.jvm.internal.k.e(strK, "getSystemVersion()");
        e0 e0Var = e0.a;
        String strM = e0Var.m();
        String strE = f0.e();
        kotlin.jvm.internal.k.e(strE, "getSerial()");
        aVar.k(str, strJ, strValueOf, strS, strD, strD2, language, strK, strM, strE);
        if (nVar.c()) {
            if (TextUtils.isEmpty(e0Var.v())) {
                i0();
                return;
            }
            String strY = e0Var.y();
            String strZ = e0Var.z();
            String strA = e0Var.A();
            String strG = e0Var.g();
            p1.a.J(e0Var.v());
            if (wa.b.f(strY) && (wa.b.f(strZ) || wa.b.f(strA))) {
                t0(e0Var.d(), strY, strZ, strG, strA);
                return;
            }
            if (aVar2.a().w()) {
                m2.h hVar = m2.h.a;
                strY = hVar.t(hVar.f());
                strZ = hVar.t(hVar.j());
                strA = hVar.t(hVar.p());
                strG = hVar.t(hVar.h());
            }
            String str2 = strY;
            String str3 = strZ;
            String str4 = strG;
            String str5 = strA;
            if (!wa.b.f(str2) || (!wa.b.f(str3) && !wa.b.f(str5))) {
                G();
                return;
            }
            String strD3 = e0Var.d();
            if (aVar2.a().w()) {
                m2.h hVar2 = m2.h.a;
                strD3 = hVar2.t(hVar2.g());
            }
            t0(strD3, str2, str3, str4, str5);
            return;
        }
        String strA2 = nVar.a();
        p1.a.J(strA2);
        if (!aVar2.a().K(strA2)) {
            c = "EA16";
            l = "apk";
            x0(this, false, null, null, null, 14, null);
            return;
        }
        String strY2 = e0Var.y();
        String strZ2 = e0Var.z();
        String strA3 = e0Var.A();
        String strG2 = e0Var.g();
        if (wa.b.f(strY2) && (wa.b.f(strZ2) || wa.b.f(strA3))) {
            t0(e0Var.d(), strY2, strZ2, strG2, strA3);
            return;
        }
        if (aVar2.a().w()) {
            m2.h hVar3 = m2.h.a;
            strY2 = hVar3.t(hVar3.f());
            strZ2 = hVar3.t(hVar3.j());
            strA3 = hVar3.t(hVar3.p());
            strG2 = hVar3.t(hVar3.h());
        }
        String str6 = strY2;
        String str7 = strZ2;
        String str8 = strG2;
        String str9 = strA3;
        if (!wa.b.f(str6) || (!wa.b.f(str7) && !wa.b.f(str9))) {
            G();
            return;
        }
        String strD4 = e0Var.d();
        if (aVar2.a().w()) {
            m2.h hVar4 = m2.h.a;
            strD4 = hVar4.t(hVar4.g());
        }
        t0(strD4, str6, str7, str8, str9);
    }

    private final void J() {
        l1.f fVar = l1.b;
        l1 l1VarC = fVar.c();
        k9.d dVar = k9.d.a;
        int iIntValue = ((Number) l1VarC.f(dVar.w(), -1)).intValue();
        fVar.c().h(dVar.w(), Integer.valueOf(iIntValue == Integer.MAX_VALUE ? 0 : iIntValue + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L() {
        Disposable disposable = k;
        if (disposable != null) {
            kotlin.jvm.internal.k.c(disposable);
            if (disposable.isDisposed()) {
                return;
            }
            Disposable disposable2 = k;
            kotlin.jvm.internal.k.c(disposable2);
            disposable2.dispose();
            k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O() {
        return ((Number) l1.b.c().f(k9.d.a.w(), -1)).intValue();
    }

    private final cb.a Q() {
        return (cb.a) p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g0 R() {
        return (g0) o.getValue();
    }

    private final a1 S() {
        return (a1) s.getValue();
    }

    private final e1 T() {
        return (e1) t.getValue();
    }

    private final cb.l1 V() {
        return (cb.l1) r.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j2 W() {
        return (j2) q.getValue();
    }

    private final void a0() {
        Observable.just("key_device_tag").map(new ea.b(b.e)).compose(v2.f.b()).subscribe(new ea.c(c.e), new ea.d(d.e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void j0() {
        if (m) {
            L();
            k = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(61L).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new ea.f(e.e), new ea.g(f.e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void w0(boolean z, ActiveResult activeResult, LoginResult loginResult, String str) {
        e = z ? 1 : 2;
        u.post(new ea.a(z, activeResult, loginResult, str));
    }

    static /* synthetic */ void x0(h hVar, boolean z, ActiveResult activeResult, LoginResult loginResult, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            activeResult = null;
        }
        if ((i2 & 4) != 0) {
            loginResult = null;
        }
        if ((i2 & 8) != 0) {
            str = "";
        }
        hVar.w0(z, activeResult, loginResult, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(boolean z, ActiveResult activeResult, LoginResult loginResult, String str) {
        kotlin.jvm.internal.k.f(str, "$accountType");
        int size = v.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                v.get(i2).a(z, c, activeResult, loginResult, l, str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        v.clear();
    }

    public final void E0(a aVar) {
        if (aVar == null) {
            return;
        }
        v.remove(aVar);
    }

    public final void F0(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        c = "";
        e = 0;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.k.e(applicationContext, "context.applicationContext");
        d = applicationContext;
        e0 e0Var = e0.a;
        e0Var.l0(null);
        if (Build.VERSION.SDK_INT >= 29) {
            u.a.r();
        }
        hb.b.c(m2.c.g(context));
        J();
        r0();
        N(context);
        gc.b.a.i(context);
        z0.k.a.d(e0Var.j(), e0Var.v());
        w.O(w.a, false, 1, null);
        m2.c.a();
    }

    public final void G0(u0 u0Var) {
        kotlin.jvm.internal.k.f(u0Var, "heartBeatFailListener");
        n = u0Var;
    }

    public void H5(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        if (kotlin.jvm.internal.k.a(str, "EA19_INTERNAL")) {
            w2.a.a.F(Boolean.TRUE);
        }
        w2.a aVar = w2.a.a;
        if (aVar.p() == null) {
            aVar.F(Boolean.FALSE);
        }
        j = 2;
        l = "/snToken";
        c = str;
        x0(this, false, null, null, null, 14, null);
    }

    public final void I(a aVar) {
        if (aVar == null) {
            return;
        }
        List<a> list = v;
        if (!list.contains(aVar)) {
            list.add(aVar);
        }
        if (e0.a.x() == null) {
            if (e == 2) {
                x0(this, false, null, null, null, 14, null);
            }
        } else {
            ActiveResult activeResult = f;
            LoginResult loginResult = g;
            String str = h;
            if (str == null) {
                str = "";
            }
            w0(true, activeResult, loginResult, str);
        }
    }

    public final void N(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        if (!c3.k.a.h(context)) {
            c = "EE1";
            l = "apk";
            x0(this, false, null, null, null, 14, null);
            return;
        }
        j = 0;
        i = 0;
        R().c(O());
        if (Build.MODEL.equals("UniTV U20") && k2.a.a.a().W()) {
            e0 e0Var = e0.a;
            m2.h hVar = m2.h.a;
            e0Var.e0(hVar.w("metadata"));
            e0Var.k0(hVar.w("signdata"));
        }
        D0();
    }

    public void O4(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        if (kotlin.jvm.internal.k.a(str, "EA19_INTERNAL")) {
            w2.a.a.F(Boolean.TRUE);
        }
        w2.a aVar = w2.a.a;
        if (aVar.p() == null) {
            aVar.F(Boolean.FALSE);
        }
        j = 2;
        l = "/active";
        f = null;
        c = str;
        x0(this, false, null, null, null, 14, null);
    }

    @Override // va.u0
    public void c(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        u.post(new ea.e(str));
    }

    public void d0(boolean z, String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        if (kotlin.jvm.internal.k.a(str, "EA19_INTERNAL")) {
            w2.a.a.F(Boolean.TRUE);
        }
        w2.a aVar = w2.a.a;
        if (aVar.p() == null) {
            aVar.F(Boolean.FALSE);
        }
        j = 2;
        l = "/login";
        g = null;
        c = str;
        x0(this, false, null, null, null, 14, null);
    }

    public void l3(GetSlbInfoBeanResultData getSlbInfoBeanResultData) {
        kotlin.jvm.internal.k.f(getSlbInfoBeanResultData, "data");
        ea.i iVar = ea.i.a;
        iVar.b(d, getSlbInfoBeanResultData.getPlay_params());
        iVar.a(getSlbInfoBeanResultData);
    }

    public void m2(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "errCode");
        kotlin.jvm.internal.k.f(str2, "uri");
        if (kotlin.jvm.internal.k.a(str, "EA19_INTERNAL")) {
            j0();
        }
    }

    public void p1(ActiveResult activeResult) {
        kotlin.jvm.internal.k.f(activeResult, "it");
        j = 1;
        l = "";
        f = activeResult;
        w2.a.a.F(Boolean.FALSE);
        a0();
        q0();
        x0(this, true, activeResult, null, null, 12, null);
        re.c cVarD = re.c.d();
        e0 e0Var = e0.a;
        cVarD.m(new LoginSuccessEvent(e0Var.o(), e0Var.v()));
    }

    public void p6(String str, String str2, String str3, String str4, boolean z, LoginResult loginResult) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "userName");
        g = loginResult;
        h = str;
        w0(true, null, loginResult, str);
    }

    public final void r0() {
        jd.c.a.e(g.e);
    }

    public final void t0(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "username");
        kotlin.jvm.internal.k.f(str3, "password");
        kotlin.jvm.internal.k.f(str4, "areaCode");
        kotlin.jvm.internal.k.f(str5, "verificationToken");
        V().g(str, str2, str3, "1", str4, "", str5);
    }

    public void u3(SnTokenResult snTokenResult) {
        kotlin.jvm.internal.k.f(snTokenResult, "t");
        w2.a.a.F(Boolean.FALSE);
        p1.a.J(e0.a.v());
        G();
    }

    public void u5(boolean z, String str, String str2, String str3, String str4, LoginResult loginResult) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "userName");
        w2.a.a.F(Boolean.FALSE);
        if (k2.a.a.a().w()) {
            m2.h hVar = m2.h.a;
            hVar.x(hVar.f(), "");
            hVar.x(hVar.j(), "");
            hVar.x(hVar.p(), "");
            hVar.x(hVar.g(), "");
            hVar.x(hVar.h(), "");
        }
        j = 1;
        l = "";
        g = loginResult;
        a0();
        q0();
        x0(this, true, null, loginResult, null, 8, null);
        re.c cVarD = re.c.d();
        e0 e0Var = e0.a;
        cVarD.m(new LoginSuccessEvent(e0Var.o(), e0Var.v()));
    }

    public final void G() {
        Q().f(O());
    }

    public final void i0() {
        S().b(d);
    }

    public final void q0() {
        e1.h(T(), false, 0L, 3, null);
    }
}
