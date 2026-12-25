package s9;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import ca.o1;
import cb.f2;
import cb.l0;
import cb.l1;
import cb.s2;
import com.module.R;
import com.module.event.CloseForceBindEvent;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.GetDeviceResult;
import core.request.result.LoginResult;
import core.request.result.UserInfo;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;
import m2.n;
import td.h;
import va.e0;
import va.h1;
import va.k;
import va.t1;
import va.y0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements q9.a, k, h1, t1, y0, e0 {
    private q9.b a;
    private final td.f b = h.a(new b());
    private String c = "";
    private final td.f d = h.a(new C0020a());
    private final td.f e = h.a(new d());
    private final td.f f = h.a(new e());
    private final td.f g = h.a(new c());

    /* JADX INFO: renamed from: s9.a$a, reason: collision with other inner class name */
    static final class C0020a extends l implements ee.a<cb.k> {
        C0020a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.k invoke() {
            return new cb.k(a.this);
        }
    }

    static final class b extends l implements ee.a<l0> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l0 invoke() {
            return new l0(a.this);
        }
    }

    static final class c extends l implements ee.a<l1> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l1 invoke() {
            return new l1(a.this, null, 2, null);
        }
    }

    static final class d extends l implements ee.a<f2> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final f2 invoke() {
            return new f2(a.this);
        }
    }

    static final class e extends l implements ee.a<s2> {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s2 invoke() {
            return new s2(a.this);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    private final l1 A3() {
        return (l1) this.g.getValue();
    }

    private final f2 B3() {
        return (f2) this.e.getValue();
    }

    private final s2 C3() {
        return (s2) this.f.getValue();
    }

    private final cb.k I0() {
        return (cb.k) this.d.getValue();
    }

    private final l0 z3() {
        return (l0) this.b.getValue();
    }

    @Override // va.k
    public void A1(String str, String str2) {
        UserInfo userInfoX;
        kotlin.jvm.internal.k.f(str, "password");
        kotlin.jvm.internal.k.f(str2, "email");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.b();
        }
        q9.b bVar2 = this.a;
        if (bVar2 != null) {
            bVar2.y4();
        }
        if (wa.b.f(str)) {
            eb.e0.a.o0(str);
        }
        re.c.d().m(new CloseForceBindEvent());
        eb.e0 e0Var = eb.e0.a;
        if (e0Var.L()) {
            ab.a aVar = ab.a.a;
            if (aVar.d() > 0 && e0Var.D()) {
                o1 o1Var = o1.a;
                d9.b.a aVar2 = d9.b.d;
                Context contextA = aVar2.a();
                z zVar = z.a;
                String string = aVar2.a().getString(R.string.get_bind_gift_days_tips);
                if (string == null) {
                    string = "";
                }
                String str3 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(aVar.d())}, 1));
                kotlin.jvm.internal.k.e(str3, "format(format, *args)");
                Spanned spannedFromHtml = Html.fromHtml(str3);
                kotlin.jvm.internal.k.e(spannedFromHtml, "fromHtml(String.format(A…    SPConstant.giftDays))");
                o1.c(o1Var, contextA, spannedFromHtml, 1, 0, 8, null);
            }
        }
        if (n.a.c()) {
            UserInfo userInfoX2 = e0Var.x();
            if (!kotlin.jvm.internal.k.a(userInfoX2 != null ? userInfoX2.getHasPwd() : null, "1")) {
                if (e0Var.Q() && (userInfoX = e0Var.x()) != null) {
                    userInfoX.setUserIdentity("2");
                }
                GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
                GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
                if (data != null) {
                    data.setBindMail("1");
                }
                UserInfo userInfoX3 = e0Var.x();
                if (userInfoX3 != null) {
                    userInfoX3.setBindMail("1");
                }
                UserInfo userInfoX4 = e0Var.x();
                if (userInfoX4 != null) {
                    userInfoX4.setEmail(str2);
                }
                UserInfo userInfoX5 = e0Var.x();
                if (userInfoX5 != null) {
                    userInfoX5.setHasPwd("1");
                }
                re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
                if (wa.b.f(str)) {
                    this.c = e0Var.z();
                }
                k();
                String strD = kd.c.d(str2, k2.a.a.a().o());
                l2.a aVar3 = l2.a.a;
                d9.b.a aVar4 = d9.b.d;
                aVar3.c(aVar4.a(), "user_account_EMAIL", strD);
                aVar3.c(aVar4.a(), "user_account_PHONE", "");
                return;
            }
        }
        GetAuthInfoResult getAuthInfoResultG2 = ab.a.a.g();
        GetAuthInfoResultData data2 = getAuthInfoResultG2 != null ? getAuthInfoResultG2.getData() : null;
        if (data2 != null) {
            data2.setBindMail("1");
        }
        UserInfo userInfoX6 = e0Var.x();
        if (userInfoX6 != null) {
            userInfoX6.setBindMail("1");
        }
        UserInfo userInfoX7 = e0Var.x();
        if (userInfoX7 != null) {
            userInfoX7.setEmail(str2);
        }
        re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
    }

    @Override // va.h1
    public void C0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.b();
        }
        q9.b bVar2 = this.a;
        if (bVar2 != null) {
            bVar2.j(str);
        }
    }

    @Override // q9.a
    public void G(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "verifyCode");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.a();
        }
        C3().b(str, "1", str2);
    }

    @Override // va.e0
    public void K4(String str, boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.w(z);
        }
    }

    public <T> ic.b<T> N3() {
        q9.b bVar = this.a;
        if (bVar != null) {
            return bVar.N3();
        }
        return null;
    }

    @Override // va.t1
    public void Q2(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.b();
        }
        q9.b bVar2 = this.a;
        if (bVar2 != null) {
            bVar2.j(str);
        }
    }

    @Override // q9.a
    public void T(String str) {
        kotlin.jvm.internal.k.f(str, "email");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.a();
        }
        B3().b(str, "1");
    }

    @Override // va.k
    public void Y0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.b();
        }
        q9.b bVar2 = this.a;
        if (bVar2 != null) {
            bVar2.j(str);
        }
    }

    public void d0(boolean z, String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        if (!kotlin.jvm.internal.k.a(str, "aaa100094")) {
            q9.b bVar = this.a;
            if (bVar != null) {
                bVar.b();
            }
            q9.b bVar2 = this.a;
            if (bVar2 != null) {
                bVar2.P();
                return;
            }
            return;
        }
        d9.b.a aVar = d9.b.d;
        if (m2.l.b(aVar.a())) {
            l0.c(z3(), eb.h.a.e(), false, 2, null);
            return;
        }
        o1.d(o1.a, aVar.a(), aVar.a().getString(R.string.error_code_net_type) + '1' + aVar.a().getString(R.string.cdn_ee1), 0, 0, 12, null);
    }

    @Override // q9.a
    public void k() {
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.a();
        }
        l1.h(A3(), "1", eb.e0.a.o(), this.c, "1", null, null, null, 112, null);
    }

    @Override // q9.a
    public void k1(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "pwd");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.a();
        }
        I0().b(str, "1", str2);
    }

    @Override // va.h1
    public void m5() {
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.b();
        }
        q9.b bVar2 = this.a;
        if (bVar2 != null) {
            bVar2.h();
        }
    }

    @Override // va.e0
    public void o1(GetDeviceResult getDeviceResult, String str, boolean z) {
        kotlin.jvm.internal.k.f(getDeviceResult, "bean");
        kotlin.jvm.internal.k.f(str, "tempToken");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.l(getDeviceResult.getData().getDeviceList(), str, z);
        }
    }

    public void p6(String str, String str2, String str3, String str4, boolean z, LoginResult loginResult) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "userName");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // va.t1
    public void u0(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "verifyCode");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.b();
        }
        if (n.a.c()) {
            UserInfo userInfoX = eb.e0.a.x();
            if (!kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getHasPwd() : null, "1")) {
                q9.b bVar2 = this.a;
                if (bVar2 != null) {
                    bVar2.s0();
                    return;
                }
                return;
            }
        }
        k1(str, "");
    }

    public void u5(boolean z, String str, String str2, String str3, String str4, LoginResult loginResult) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "userName");
        q9.b bVar = this.a;
        if (bVar != null) {
            bVar.b();
        }
        re.c.d().m(new LoginSuccessRequestDataEvent(true, true, loginResult));
        re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
    }

    @Override // q9.a
    public void x0() {
        d9.b.a aVar = d9.b.d;
        if (m2.l.b(aVar.a())) {
            z3().b(eb.h.a.e(), true);
            return;
        }
        o1.d(o1.a, aVar.a(), aVar.a().getString(R.string.error_code_net_type) + '1' + aVar.a().getString(R.string.cdn_ee1), 0, 0, 12, null);
    }

    public a(q9.b bVar) {
        this.a = bVar;
    }
}
