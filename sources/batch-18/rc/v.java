package rc;

import cb.q0;
import cb.y1;
import cb.z1;
import core.request.result.AddSubscribeResult;
import core.request.result.AssetData;
import core.request.result.FavIdDataItem;
import core.request.result.FavoriteList;
import core.request.result.GetItemDataResult;
import core.request.result.SearchByContentResultData;
import core.request.result.SubscribeData;
import java.util.List;
import va.i0;
import va.v1;
import va.x1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v implements pc.n, i0, x1, va.e, va.t, va.f, va.r, v1 {
    private e9.a a;
    private pc.o b;
    private final String c;
    private q0 d;
    private z1 e;
    private y1 f;
    private boolean g;
    private boolean h;
    private final td.f i;
    private final td.f j;
    private final td.f k;
    private final td.f l;

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.b> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.b invoke() {
            return new cb.b(v.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<cb.d> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.d invoke() {
            return new cb.d(v.this);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<cb.w> {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.w invoke() {
            return new cb.w(v.this);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<cb.u> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.u invoke() {
            return new cb.u(v.this);
        }
    }

    @Override // va.r
    public void A(SubscribeData subscribeData) {
        this.h = false;
        this.b.d();
        this.b.i3();
    }

    public void h2() {
    }

    @Override // va.t
    public void o(FavoriteList favoriteList) {
        this.g = false;
        this.b.d();
        this.b.o(favoriteList);
    }

    public v(e9.a aVar, pc.o oVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(oVar, "view");
        this.a = aVar;
        this.b = oVar;
        this.c = v.class.getSimpleName();
        this.i = td.h.a(new a());
        this.j = td.h.a(new c());
        this.k = td.h.a(new b());
        this.l = td.h.a(new d());
    }

    private final cb.w A3() {
        return (cb.w) this.j.getValue();
    }

    private final cb.u B3() {
        return (cb.u) this.l.getValue();
    }

    private final cb.b I0() {
        return (cb.b) this.i.getValue();
    }

    private final cb.d z3() {
        return (cb.d) this.k.getValue();
    }

    @Override // va.t
    public void B1(String str, int i) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.g = false;
        this.b.d();
        this.b.v(str);
    }

    @Override // va.f
    public void E(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.h = false;
        this.b.d();
        this.b.E(str);
    }

    @Override // pc.n
    public void G2(String str) {
        kotlin.jvm.internal.k.f(str, "favoriteId");
        if (this.g) {
            return;
        }
        this.g = true;
        this.b.c();
        A3().b("1", ud.l.i(str), null);
    }

    @Override // pc.n
    public void M1(String str, String str2, int i, int i2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "contentId");
        z1 z1Var = new z1(this);
        this.e = z1Var;
        z1Var.b(str, str2, i, 50, i2);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // pc.n
    public void O(String str, String str2, String str3, boolean z) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "name");
        kotlin.jvm.internal.k.f(str3, "contentId");
        if (this.g) {
            return;
        }
        this.g = true;
        this.b.c();
        I0().b(str, ud.l.i(str3), z);
    }

    @Override // va.v1
    public void O2(SearchByContentResultData searchByContentResultData) {
        kotlin.jvm.internal.k.f(searchByContentResultData, "result");
        this.b.C2(searchByContentResultData);
    }

    @Override // va.r
    public void O5(String str, int i) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.h = false;
        this.b.d();
        this.b.a0(str);
    }

    @Override // va.v1
    public void R3(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.r1(str);
    }

    @Override // pc.n
    public void T2(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "rows");
        y1 y1Var = new y1(this);
        this.f = y1Var;
        y1Var.b(str, str2);
    }

    @Override // va.x1
    public void V5(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.r1(str);
    }

    @Override // pc.n
    public void Z1(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "mType");
        kotlin.jvm.internal.k.f(str2, "contentId");
        if (this.h) {
            return;
        }
        this.h = true;
        this.b.c();
        z3().b(str, str2);
    }

    @Override // va.x1
    public void a6(SearchByContentResultData searchByContentResultData) {
        kotlin.jvm.internal.k.f(searchByContentResultData, "result");
        this.b.C2(searchByContentResultData);
    }

    @Override // pc.n
    public void f(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str2, "type");
        q0 q0Var = new q0(this, null, 2, null);
        this.d = q0Var;
        q0Var.e(str, str2, str3);
        this.b.c();
    }

    @Override // va.f
    public void g3(AddSubscribeResult addSubscribeResult) {
        kotlin.jvm.internal.k.f(addSubscribeResult, "bean");
        this.h = false;
        this.b.d();
        this.b.O0(addSubscribeResult.getData());
    }

    @Override // va.e
    public void p(List<FavIdDataItem> list) {
        kotlin.jvm.internal.k.f(list, "favId");
        this.g = false;
        this.b.d();
        this.b.p(list);
    }

    public void q0() {
        this.b.g();
    }

    @Override // va.i0
    public void q2(GetItemDataResult getItemDataResult) {
        kotlin.jvm.internal.k.f(getItemDataResult, "itemDataResult");
        this.b.d();
        pc.o oVar = this.b;
        AssetData assetData = getItemDataResult.getData().getAssetData();
        kotlin.jvm.internal.k.c(assetData);
        oVar.I2(assetData);
    }

    @Override // pc.n
    public void r1(String str) {
        kotlin.jvm.internal.k.f(str, "subscribeId");
        if (this.h) {
            return;
        }
        this.h = true;
        this.b.c();
        B3().b(ud.l.i(str.toString()), null);
    }

    @Override // va.e
    public void u(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.g = false;
        this.b.d();
        this.b.u(str);
    }

    @Override // va.i0
    public void v1(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        this.b.b1(str);
    }
}
