package s9;

import cb.f2;
import cb.l1;
import cb.s2;
import cb.x;
import com.module.event.LoginSuccessRequestDataEvent;
import core.request.result.LoginResult;
import eb.e0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.h;
import va.h1;
import va.t1;
import va.u;
import va.y0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements h9.a, h1, t1, u, y0 {
    private q9.d a;
    private final td.f b = h.a(new a());
    private final td.f c = h.a(new C0022c());
    private final td.f d = h.a(new d());
    private final td.f e = h.a(new b());
    private String f = "";

    static final class a extends l implements ee.a<x> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final x invoke() {
            return new x(c.this);
        }
    }

    static final class b extends l implements ee.a<l1> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final l1 invoke() {
            return new l1(c.this, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: s9.c$c, reason: collision with other inner class name */
    static final class C0022c extends l implements ee.a<f2> {
        C0022c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final f2 invoke() {
            return new f2(c.this);
        }
    }

    static final class d extends l implements ee.a<s2> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s2 invoke() {
            return new s2(c.this);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    private final f2 A3() {
        return (f2) this.c.getValue();
    }

    private final s2 B3() {
        return (s2) this.d.getValue();
    }

    private final void F3() {
        String strD = kd.c.d(this.f, k2.a.a.a().o());
        l2.a aVar = l2.a.a;
        d9.b.a aVar2 = d9.b.d;
        aVar.c(aVar2.a(), "user_account_EMAIL", strD);
        aVar.c(aVar2.a(), "user_account_PHONE", "");
    }

    private final x I0() {
        return (x) this.b.getValue();
    }

    private final l1 z3() {
        return (l1) this.e.getValue();
    }

    @Override // va.h1
    public void C0(String str) {
        k.f(str, "errCode");
        q9.d dVar = this.a;
        if (dVar != null) {
            dVar.b();
        }
        q9.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.j(str);
        }
    }

    public void C3(String str, String str2, String str3) {
        k.f(str, "email");
        k.f(str2, "password");
        k.f(str3, "verifyCode");
        this.f = str;
        I0().b(str, str2, str3);
    }

    public void G(String str, String str2) {
        k.f(str, "email");
        k.f(str2, "verifyCode");
        q9.d dVar = this.a;
        if (dVar != null) {
            dVar.a();
        }
        B3().b(str, "3", str2);
    }

    public <T> ic.b<T> N3() {
        q9.d dVar = this.a;
        if (dVar != null) {
            return dVar.N3();
        }
        return null;
    }

    @Override // va.t1
    public void Q2(String str) {
        k.f(str, "errCode");
        q9.d dVar = this.a;
        if (dVar != null) {
            dVar.b();
        }
        q9.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.j(str);
        }
    }

    public void T(String str) {
        k.f(str, "email");
        q9.d dVar = this.a;
        if (dVar != null) {
            dVar.a();
        }
        A3().b(str, "3");
    }

    public void d0(boolean z, String str) {
        k.f(str, "errCode");
        q9.d dVar = this.a;
        if (dVar != null) {
            dVar.b();
        }
        q9.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.N1("isNotLogin");
        }
    }

    @Override // va.u
    public void k5(String str) {
        k.f(str, "errCode");
        q9.d dVar = this.a;
        if (dVar != null) {
            dVar.b();
        }
        q9.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.j(str);
        }
    }

    @Override // va.h1
    public void m5() {
        q9.d dVar = this.a;
        if (dVar != null) {
            dVar.b();
        }
        q9.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.h();
        }
    }

    public void p6(String str, String str2, String str3, String str4, boolean z, LoginResult loginResult) {
        k.f(str, "accountType");
        k.f(str2, "password");
        k.f(str3, "userName");
        q9.d dVar = this.a;
        if (dVar != null) {
            dVar.b();
        }
        q9.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.Y4();
        }
    }

    @Override // va.t1
    public void u0(String str, String str2) {
        k.f(str, "email");
        k.f(str2, "verifyCode");
        q9.d dVar = this.a;
        if (dVar != null) {
            dVar.b();
        }
        q9.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.s0();
        }
    }

    public void u5(boolean z, String str, String str2, String str3, String str4, LoginResult loginResult) {
        k.f(str, "accountType");
        k.f(str2, "password");
        k.f(str3, "userName");
        q9.d dVar = this.a;
        if (dVar != null) {
            dVar.b();
        }
        F3();
        re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
        q9.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.N1("isLogin");
        }
    }

    public c(q9.d dVar) {
        this.a = dVar;
    }

    @Override // va.u
    public void s6() {
        l1.h(z3(), "2", this.f, e0.a.z(), "1", null, null, null, 112, null);
    }
}
