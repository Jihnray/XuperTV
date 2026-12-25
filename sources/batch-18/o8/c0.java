package o8;

import cb.b1;
import core.request.result.SubscribeData;
import core.request.result.SubscribeListData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import va.t0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c0 implements m8.a0, t0, va.r {
    private e9.c a;
    private m8.b0 b;
    private Map<Integer, Boolean> c;
    private final td.f d;
    private final td.f e;

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.u> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.u invoke() {
            return new cb.u(c0.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<b1> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final b1 invoke() {
            return new b1(c0.this);
        }
    }

    public void h2() {
    }

    public c0(e9.c cVar, m8.b0 b0Var) {
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(b0Var, "view");
        this.a = cVar;
        this.b = b0Var;
        this.c = new LinkedHashMap();
        this.d = td.h.a(new b());
        this.e = td.h.a(new a());
    }

    private final cb.u I0() {
        return (cb.u) this.e.getValue();
    }

    private final b1 z3() {
        return (b1) this.d.getValue();
    }

    @Override // va.r
    public void A(SubscribeData subscribeData) {
        this.c.put(Integer.valueOf(subscribeData != null ? subscribeData.getSubscribeId() : -1), Boolean.FALSE);
        this.b.d();
        this.b.A(subscribeData);
    }

    @Override // m8.a0
    public void F0() {
        this.b.c();
        z3().b(null);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.r
    public void O5(String str, int i) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.c.put(Integer.valueOf(i), Boolean.FALSE);
        this.b.d();
        this.b.a0(str);
    }

    @Override // m8.a0
    public void Z2(List<String> list, SubscribeData subscribeData) {
        kotlin.jvm.internal.k.f(list, "ids");
        int subscribeId = subscribeData != null ? subscribeData.getSubscribeId() : -1;
        Boolean bool = this.c.get(Integer.valueOf(subscribeId));
        Boolean bool2 = Boolean.TRUE;
        if (kotlin.jvm.internal.k.a(bool, bool2)) {
            return;
        }
        this.b.c();
        I0().b(list, subscribeData);
        this.c.put(Integer.valueOf(subscribeId), bool2);
    }

    @Override // va.t0
    public void e0(SubscribeListData subscribeListData) {
        kotlin.jvm.internal.k.f(subscribeListData, "bean");
        this.b.d();
        this.b.e0(subscribeListData);
    }

    @Override // va.t0
    public void f0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        this.b.f0(str);
    }

    public void q0() {
        F0();
    }
}
