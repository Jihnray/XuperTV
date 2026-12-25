package rc;

import ca.s1;
import cb.x0;
import cb.z0;
import com.vod.R;
import core.request.result.GetShelveResult;
import core.request.result.RecommendColumnContentDataBean;
import io.reactivex.disposables.Disposable;
import va.p0;
import va.r0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l implements h9.a, r0, p0 {
    private e9.a a;
    private pc.f b;
    private final String c;
    private final td.f d;
    private final td.f e;
    private final td.f f;

    static final class a extends kotlin.jvm.internal.l implements ee.a<x0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final x0 invoke() {
            return new x0(l.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<z0> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final z0 invoke() {
            return new z0(l.this);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<String> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return k2.a.a.a().I() ? "1" : "0";
        }
    }

    public void h2() {
    }

    public l(e9.a aVar, pc.f fVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(fVar, "view");
        this.a = aVar;
        this.b = fVar;
        this.c = l.class.getSimpleName();
        this.d = td.h.a(new b());
        this.e = td.h.a(new a());
        this.f = td.h.a(c.e);
    }

    private final x0 A3() {
        return (x0) this.e.getValue();
    }

    private final z0 B3() {
        return (z0) this.d.getValue();
    }

    private final String C3() {
        return (String) this.f.getValue();
    }

    @Override // va.p0
    public void D3(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.V(str, false);
        this.b.F();
    }

    public void F3(int i, int i2, int i3, Integer num) {
        if (mb.b.b(this.a)) {
            this.b.B();
            B3().c(i, "2", i2, i3, num, 0);
        } else {
            e9.a aVar = this.a;
            s1.h(aVar, aVar.getString(R.string.net_state_tip_new), new int[]{0});
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.G4(jc.a.DESTROY);
    }

    public void X(GetShelveResult getShelveResult, int i) {
        kotlin.jvm.internal.k.f(getShelveResult, "getShelveDataResult");
        this.b.Q(getShelveResult, i);
        this.b.F();
    }

    @Override // va.p0
    public void n2(RecommendColumnContentDataBean recommendColumnContentDataBean) {
        kotlin.jvm.internal.k.f(recommendColumnContentDataBean, "data");
        this.b.b0(recommendColumnContentDataBean);
    }

    public void q0() {
        this.b.g();
    }

    public void s(String str, int i) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.O(str, i);
        this.b.F();
    }

    public void z3(Integer num, String str, int i) {
        if (mb.b.b(this.a)) {
            this.b.B();
            A3().b(num, str, 1, 100, null, C3());
        } else {
            e9.a aVar = this.a;
            s1.h(aVar, aVar.getString(R.string.net_state_tip_new), new int[]{0});
        }
    }

    public void I0() {
        Disposable disposableB = B3().b();
        boolean z = false;
        if (disposableB != null && !disposableB.isDisposed()) {
            z = true;
        }
        if (z) {
            Disposable disposableB2 = B3().b();
            if (disposableB2 != null) {
                disposableB2.dispose();
            }
            B3().d(null);
        }
    }
}
