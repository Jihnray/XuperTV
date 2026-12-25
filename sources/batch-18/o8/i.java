package o8;

import cb.p2;
import va.q1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i implements m8.g, q1 {
    private e9.c a;
    private m8.h b;
    private final td.f c;

    static final class a extends kotlin.jvm.internal.l implements ee.a<p2> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final p2 invoke() {
            return new p2(i.this);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    public i(e9.c cVar, m8.h hVar) {
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(hVar, "view");
        this.a = cVar;
        this.b = hVar;
        this.c = td.h.a(new a());
    }

    private final p2 I0() {
        return (p2) this.c.getValue();
    }

    public void D1() {
        this.b.T1();
    }

    public void K3(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.E1();
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // m8.g
    public void W2(String str) {
        kotlin.jvm.internal.k.f(str, "status");
        I0().c(str);
    }
}
