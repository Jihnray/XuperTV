package s9;

import cb.f2;
import cb.p1;
import cb.q;
import cb.s2;
import com.module.event.RefreshUerInfoDisplayEvent;
import core.request.result.BaseResult;
import core.request.result.UserInfo;
import eb.e0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.h;
import va.c1;
import va.h1;
import va.n;
import va.t1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements h9.a, h1, n, t1, c1 {
    private q9.c a;
    private final td.f b = h.a(new a());
    private final td.f c = h.a(new c());
    private final td.f d = h.a(new d());
    private final td.f e = h.a(new C0021b());
    private String f = "";
    private String g = "";

    static final class a extends l implements ee.a<q> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final q invoke() {
            return new q(b.this);
        }
    }

    /* JADX INFO: renamed from: s9.b$b, reason: collision with other inner class name */
    static final class C0021b extends l implements ee.a<p1> {
        C0021b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final p1 invoke() {
            return new p1(b.this);
        }
    }

    static final class c extends l implements ee.a<f2> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final f2 invoke() {
            return new f2(b.this);
        }
    }

    static final class d extends l implements ee.a<s2> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s2 invoke() {
            return new s2(b.this);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    private final p1 A3() {
        return (p1) this.e.getValue();
    }

    private final f2 B3() {
        return (f2) this.c.getValue();
    }

    private final s2 C3() {
        return (s2) this.d.getValue();
    }

    private final q z3() {
        return (q) this.b.getValue();
    }

    @Override // va.h1
    public void C0(String str) {
        k.f(str, "errCode");
        q9.c cVar = this.a;
        if (cVar != null) {
            cVar.b();
        }
        q9.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.j(str);
        }
    }

    public void I0(String str, String str2, String str3) {
        k.f(str, "pwd");
        k.f(str2, "email");
        k.f(str3, "verifyCode");
        q9.c cVar = this.a;
        if (cVar != null) {
            cVar.a();
        }
        this.f = str2;
        this.g = str3;
        A3().b(str);
    }

    public <T> ic.b<T> N3() {
        q9.c cVar = this.a;
        if (cVar != null) {
            return cVar.N3();
        }
        return null;
    }

    @Override // va.t1
    public void Q2(String str) {
        k.f(str, "errCode");
        q9.c cVar = this.a;
        if (cVar != null) {
            cVar.b();
        }
        q9.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.j(str);
        }
    }

    public void T(String str) {
        k.f(str, "email");
        q9.c cVar = this.a;
        if (cVar != null) {
            cVar.a();
        }
        B3().b(str, "2");
    }

    @Override // va.n
    public void T0(String str) {
        k.f(str, "errCode");
        q9.c cVar = this.a;
        if (cVar != null) {
            cVar.b();
        }
        q9.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.j(str);
        }
    }

    @Override // va.c1
    public void U0(String str) {
        k.f(str, "errCode");
        q9.c cVar = this.a;
        if (cVar != null) {
            cVar.b();
        }
        q9.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.j(str);
        }
    }

    @Override // va.n
    public void b5(String str) {
        k.f(str, "email");
        q9.c cVar = this.a;
        if (cVar != null) {
            cVar.b();
        }
        q9.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.j3();
        }
        e0 e0Var = e0.a;
        UserInfo userInfoX = e0Var.x();
        if (userInfoX != null) {
            userInfoX.setEmail(str);
        }
        re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
        if (k.a(e0Var.d(), "2") && k2.a.a.a().x()) {
            m2.h hVar = m2.h.a;
            hVar.x(hVar.f(), str);
        }
    }

    @Override // va.h1
    public void m5() {
        q9.c cVar = this.a;
        if (cVar != null) {
            cVar.b();
        }
        q9.c cVar2 = this.a;
        if (cVar2 != null) {
            cVar2.h();
        }
    }

    @Override // va.c1
    public void r3(BaseResult baseResult) {
        k.f(baseResult, "bean");
        C3().b(this.f, "2", this.g);
    }

    @Override // va.t1
    public void u0(String str, String str2) {
        k.f(str, "email");
        k.f(str2, "verifyCode");
        z3().b(str, "2", str2);
    }

    public b(q9.c cVar) {
        this.a = cVar;
    }
}
