package o8;

import cb.m0;
import cb.t0;
import core.request.result.GetExchangeOrderInfoResult;
import core.request.result.GetOrderInfoResult;
import va.f0;
import va.l0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v implements m8.s, l0, f0 {
    private e9.c a;
    private m8.t b;
    private GetOrderInfoResult c;
    private GetExchangeOrderInfoResult d;
    private final td.f e;
    private final td.f f;

    static final class a extends kotlin.jvm.internal.l implements ee.a<m0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final m0 invoke() {
            return new m0(v.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<t0> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final t0 invoke() {
            return new t0(v.this);
        }
    }

    @Override // m8.s
    public void F() {
        this.c = null;
        this.d = null;
    }

    public void h2() {
    }

    public void q0() {
    }

    public v(e9.c cVar, m8.t tVar) {
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(tVar, "view");
        this.a = cVar;
        this.b = tVar;
        this.e = td.h.a(new b());
        this.f = td.h.a(new a());
    }

    private final m0 I0() {
        return (m0) this.f.getValue();
    }

    private final t0 z3() {
        return (t0) this.e.getValue();
    }

    @Override // m8.s
    public void F1() {
        this.b.c();
        if (this.c == null) {
            z3().b();
            return;
        }
        this.b.d();
        m8.t tVar = this.b;
        GetOrderInfoResult getOrderInfoResult = this.c;
        kotlin.jvm.internal.k.c(getOrderInfoResult);
        tVar.o0(getOrderInfoResult);
    }

    @Override // va.f0
    public void H(GetExchangeOrderInfoResult getExchangeOrderInfoResult) {
        kotlin.jvm.internal.k.f(getExchangeOrderInfoResult, "data");
        this.d = getExchangeOrderInfoResult;
        this.b.d();
        this.b.H(getExchangeOrderInfoResult);
    }

    @Override // va.l0
    public void K(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        this.b.K(str);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // m8.s
    public void getRequest() {
        if ("0".equals(this.b.F1())) {
            F1();
        } else if ("1".equals(this.b.F1())) {
            k2();
        }
    }

    @Override // va.f0
    public void k0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        this.b.k0(str);
    }

    @Override // m8.s
    public void k2() {
        this.b.c();
        if (this.d == null) {
            I0().b();
            return;
        }
        this.b.d();
        m8.t tVar = this.b;
        GetExchangeOrderInfoResult getExchangeOrderInfoResult = this.d;
        kotlin.jvm.internal.k.c(getExchangeOrderInfoResult);
        tVar.H(getExchangeOrderInfoResult);
    }

    @Override // va.l0
    public void o0(GetOrderInfoResult getOrderInfoResult) {
        kotlin.jvm.internal.k.f(getOrderInfoResult, "data");
        this.c = getOrderInfoResult;
        this.b.d();
        this.b.o0(getOrderInfoResult);
    }
}
