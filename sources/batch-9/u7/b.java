package u7;

import ca.o1;
import cb.l0;
import cb.l1;
import com.module.R;
import com.request.bean.CloseForceChangePwdPageEvent;
import core.request.result.GetDeviceResult;
import core.request.result.LoginResult;
import eb.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import t7.c;
import t7.d;
import td.f;
import td.g;
import va.e0;
import va.y0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements c, y0, e0 {
    private d a;
    private String b;
    private String c;
    private l1 d;
    private final f e;

    static final class a extends l implements ee.a<l0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l0 invoke() {
            return new l0(b.this);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    public b(d dVar) {
        k.f(dVar, "view");
        this.a = dVar;
        this.e = g.a(new a());
    }

    private final l0 z3() {
        return (l0) this.e.getValue();
    }

    public void A3() {
        l1 l1Var;
        h hVar = h.a;
        String strA = hVar.a();
        String strG = hVar.g();
        String strD = hVar.d();
        String strB = hVar.b();
        String strI = hVar.i();
        String strH = hVar.h();
        if (wa.b.f(strA) && wa.b.f(strG)) {
            if ((wa.b.f(strD) || wa.b.f(strI) || wa.b.f(strH)) && (l1Var = this.d) != null) {
                l1Var.g(strA, strG, strD, "1", strB, strH, strI);
            }
        }
    }

    public final void B3() {
        if (k.a(this.b, "3")) {
            String strD = kd.c.d(this.c, k2.a.a.a().o());
            l2.a aVar = l2.a.a;
            d9.b.a aVar2 = d9.b.d;
            aVar.c(aVar2.a(), "user_account_PHONE", strD);
            aVar.c(aVar2.a(), "user_account_EMAIL", "");
        }
        if (k.a(this.b, "2") || k.a(this.b, "1") || k.a(this.b, "6")) {
            String strD2 = kd.c.d(this.c, k2.a.a.a().o());
            l2.a aVar3 = l2.a.a;
            d9.b.a aVar4 = d9.b.d;
            aVar3.c(aVar4.a(), "user_account_EMAIL", strD2);
            aVar3.c(aVar4.a(), "user_account_PHONE", "");
        }
    }

    public void I0() {
        d9.b.a aVar = d9.b.d;
        if (m2.l.b(aVar.a())) {
            l0.c(z3(), h.a.e(), false, 2, null);
            return;
        }
        o1.d(o1.a, aVar.a(), aVar.a().getString(R.string.error_code_net_type) + "1" + aVar.a().getString(R.string.cdn_ee1), 0, 0, 12, null);
    }

    public void K4(String str, boolean z) {
        k.f(str, "errCode");
        this.a.w(z);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void R(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str, "accountType");
        k.f(str2, "userName");
        k.f(str3, "password");
        l1 l1Var = new l1(this, null, 2, null);
        this.d = l1Var;
        this.c = str2;
        this.b = str;
        l1Var.g(str, str2, str3, "1", str4, str5, str6);
    }

    public void d0(boolean z, String str) {
        k.f(str, "errCode");
        this.a.d0(z, str);
    }

    public void o1(GetDeviceResult getDeviceResult, String str, boolean z) {
        k.f(getDeviceResult, "bean");
        k.f(str, "tempToken");
        this.a.l(getDeviceResult.getData().getDeviceList(), str, z);
    }

    public void p6(String str, String str2, String str3, String str4, boolean z, LoginResult loginResult) {
        k.f(str, "accountType");
        k.f(str2, "password");
        k.f(str3, "userName");
        this.a.e();
    }

    public void u5(boolean z, String str, String str2, String str3, String str4, LoginResult loginResult) {
        k.f(str, "accountType");
        k.f(str2, "password");
        k.f(str3, "userName");
        B3();
        this.a.Z4(z, loginResult);
        re.c.d().m(new CloseForceChangePwdPageEvent());
    }

    public void x0() {
        d9.b.a aVar = d9.b.d;
        if (m2.l.b(aVar.a())) {
            z3().b(h.a.e(), true);
            return;
        }
        o1.d(o1.a, aVar.a(), aVar.a().getString(R.string.error_code_net_type) + "1" + aVar.a().getString(R.string.cdn_ee1), 0, 0, 12, null);
    }
}
