package o8;

import cb.k0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b0 implements m8.y, va.d0 {
    private e9.c a;
    private m8.z b;
    private final td.f c;

    static final class a extends kotlin.jvm.internal.l implements ee.a<k0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final k0 invoke() {
            return new k0(b0.this);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    public b0(e9.c cVar, m8.z zVar) {
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(zVar, "view");
        this.a = cVar;
        this.b = zVar;
        this.c = td.h.a(new a());
    }

    private final k0 I0() {
        return (k0) this.c.getValue();
    }

    @Override // va.d0
    public void C4(String str) {
        kotlin.jvm.internal.k.f(str, "bean");
        this.b.b0(str);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.d0
    public void d3(int i, String str) {
        this.b.B(i);
    }

    @Override // m8.y
    public void getConfig() {
        I0().d();
    }
}
