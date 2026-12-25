package rc;

import cb.z0;
import core.request.result.FavIdDataItem;
import core.request.result.FavoriteList;
import core.request.result.GetShelveResult;
import java.util.List;
import va.r0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r implements pc.i, r0, va.e, va.t {
    private e9.a a;
    private pc.j b;
    private boolean c;
    private final td.f d;
    private final td.f e;
    private final td.f f;

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.b> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.b invoke() {
            return new cb.b(r.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<cb.w> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.w invoke() {
            return new cb.w(r.this);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<z0> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final z0 invoke() {
            return new z0(r.this);
        }
    }

    public void h2() {
    }

    @Override // va.t
    public void o(FavoriteList favoriteList) {
        this.c = false;
        this.b.d();
        this.b.Z0();
    }

    public void q0() {
    }

    public r(e9.a aVar, pc.j jVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(jVar, "view");
        this.a = aVar;
        this.b = jVar;
        this.d = td.h.a(new c());
        this.e = td.h.a(new a());
        this.f = td.h.a(new b());
    }

    private final cb.b I0() {
        return (cb.b) this.e.getValue();
    }

    private final z0 z3() {
        return (z0) this.d.getValue();
    }

    @Override // va.t
    public void B1(String str, int i) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.c = false;
        this.b.d();
        this.b.v(str);
    }

    @Override // pc.i
    public void E2(String str) {
        kotlin.jvm.internal.k.f(str, "columnId");
        this.b.c();
        z3().c(Integer.parseInt(str), "2", 200, 1, null, 0);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void X(GetShelveResult getShelveResult, int i) {
        kotlin.jvm.internal.k.f(getShelveResult, "getShelveDataResult");
        this.b.d();
        this.b.C3(getShelveResult.getData());
    }

    @Override // pc.i
    public void a0(String str) {
        kotlin.jvm.internal.k.f(str, "columnId");
        if (this.c) {
            return;
        }
        this.b.c();
        cb.b.c(I0(), "3", ud.l.i(str), false, 4, null);
        this.c = true;
    }

    @Override // va.e
    public void p(List<FavIdDataItem> list) {
        kotlin.jvm.internal.k.f(list, "favId");
        this.b.d();
        this.c = false;
        this.b.p(list);
    }

    public void s(String str, int i) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        this.b.I3(str);
    }

    @Override // va.e
    public void u(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        this.c = false;
        this.b.u(str);
    }

    @Override // pc.i
    public void z0(int i) {
        if (this.c) {
            return;
        }
        this.b.c();
        ud.l.i(Integer.valueOf(i));
        this.c = true;
    }
}
