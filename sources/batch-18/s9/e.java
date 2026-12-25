package s9;

import cb.r2;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.h;
import va.s1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e implements h9.a, s1 {
    private q9.f a;
    private final td.f b = h.a(new a());

    static final class a extends l implements ee.a<r2> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final r2 invoke() {
            return new r2(e.this);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    private final r2 I0() {
        return (r2) this.b.getValue();
    }

    @Override // va.s1
    public void D(String str) {
        k.f(str, "errCode");
        q9.f fVar = this.a;
        if (fVar != null) {
            fVar.D(str);
        }
    }

    public <T> ic.b<T> N3() {
        q9.f fVar = this.a;
        if (fVar != null) {
            return fVar.N3();
        }
        return null;
    }

    @Override // va.s1
    public void z() {
        q9.f fVar = this.a;
        if (fVar != null) {
            fVar.z();
        }
    }

    public void z3(String str, String str2, String str3) {
        k.f(str, "phone");
        k.f(str2, "areaCode");
        k.f(str3, "type");
        I0().b(str, str2, str3);
    }

    public e(q9.f fVar) {
        this.a = fVar;
    }
}
