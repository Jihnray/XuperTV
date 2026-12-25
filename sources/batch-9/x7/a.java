package x7;

import androidx.fragment.app.o;
import e9.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import m9.f1;
import m9.z0;
import td.t;
import w7.b1;
import w7.g;
import w7.k1;
import w7.l1;
import w7.m1;
import w7.q;
import w7.s;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static e b;
    private static e c;
    public static final a a = new a();
    private static Map<String, Long> d = new LinkedHashMap();

    private a() {
    }

    public final f1 v(o oVar) {
        return new f1();
    }

    public static final void a() {
        d.clear();
    }

    public static final void h(String str, long j) {
        k.f(str, "key");
        d.put(str, Long.valueOf(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k(a aVar, o oVar, boolean z, ee.a aVar2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            aVar2 = null;
        }
        aVar.j(oVar, z, aVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m(a aVar, o oVar, String str, ee.a aVar2, int i, Object obj) {
        if ((i & 4) != 0) {
            aVar2 = null;
        }
        aVar.l(oVar, str, aVar2);
    }

    public static /* synthetic */ void q(a aVar, o oVar, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        aVar.p(oVar, str);
    }

    public static /* synthetic */ void t(a aVar, o oVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        aVar.s(oVar, z);
    }

    public final e b() {
        return c;
    }

    public final e c() {
        return b;
    }

    public final Map<String, Long> d() {
        return d;
    }

    public final long e(String str) {
        k.f(str, "key");
        Long l = d.get(str);
        if (l == null) {
            l = 0L;
        }
        return l.longValue();
    }

    public final void f(e eVar) {
        c = eVar;
    }

    public final void g(e eVar) {
        b = eVar;
    }

    public final void i(o oVar, ee.a<t> aVar, boolean z) {
        k.f(oVar, "fragmentManager");
        k.f(aVar, "callback");
        g gVar = new g();
        gVar.V9(aVar);
        gVar.ba(z);
        gVar.B9(oVar, "BindEmailDialog");
    }

    public final void j(o oVar, boolean z, ee.a<t> aVar) {
        k.f(oVar, "fragmentManager");
        q qVar = new q();
        qVar.ga(z);
        qVar.X9(aVar);
        qVar.B9(oVar, "BindPhoneDialog");
    }

    public final void l(o oVar, String str, ee.a<t> aVar) {
        k.f(oVar, "fragmentManager");
        k.f(str, "mobile");
        s sVar = new s();
        sVar.J9(str);
        sVar.I9(aVar);
        sVar.B9(oVar, "BindPhoneSuccessDialog");
    }

    public final void n(o oVar, boolean z) {
        k.f(oVar, "fragmentManager");
        b1 b1Var = new b1();
        b1Var.T9(z);
        b1Var.B9(oVar, "PhoneRetrievePwdDialog");
    }

    public final void o(o oVar) {
        k.f(oVar, "fragmentManager");
        new z0().B9(oVar, "PrivacyPolicyDialog");
    }

    public final void p(o oVar, String str) {
        k.f(oVar, "fragmentManager");
        k.f(str, "errorCode");
        w7.f1 f1Var = new w7.f1();
        f1Var.I9(str);
        f1Var.B9(oVar, "ResetPasswordSuccessDialog");
    }

    public final void r(o oVar, boolean z) {
        k.f(oVar, "fragmentManager");
        k1 k1Var = new k1();
        k1Var.P9(z);
        k1Var.B9(oVar, "RetrievePasswordDialog");
    }

    public final void s(o oVar, boolean z) {
        k.f(oVar, "fragmentManager");
        if (k2.a.a.a().P()) {
            l1 l1Var = new l1();
            l1Var.F9(z);
            l1Var.B9(oVar, "SelectRetrieveMethodDialog");
        } else {
            k1 k1Var = new k1();
            k1Var.P9(z);
            k1Var.B9(oVar, "RetrievePasswordDialog");
        }
    }

    public final void u(o oVar, String str, String str2, String str3) {
        k.f(oVar, "fragmentManager");
        k.f(str, "mobile");
        k.f(str2, "areaCode");
        k.f(str3, "verificationCode");
        m1 m1Var = new m1();
        m1Var.O9(str, str2, str3);
        m1Var.B9(oVar, "SetLoginPwdOnRetrieveDialog");
    }
}
