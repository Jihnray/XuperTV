package rc;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import cb.z0;
import core.request.result.AssetList;
import core.request.result.ChildColumn;
import core.request.result.GetColumnContentsResult;
import core.request.result.GetColumnContentsResultData;
import core.request.result.GetShelveResult;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;
import va.r0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h0 implements pc.q, r0, va.c0 {
    private e9.a a;
    private pc.r b;
    private final String c;
    private final int d;
    private final int e;
    private int f;
    private List<AssetList> g;
    private final td.f h;
    private final td.f i;
    private final td.f j;

    static final class a extends kotlin.jvm.internal.l implements ee.l<String, Bitmap> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Bitmap invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            return m2.m.c(str, bd.b.j(320), bd.b.j(320));
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Bitmap, td.t> {
        b() {
            super(1);
        }

        public final void b(Bitmap bitmap) {
            h0.this.J3().k(bitmap);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Bitmap) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
            h0.this.J3().k(null);
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<z0> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final z0 invoke() {
            return new z0(h0.this);
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<cb.h0> {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.h0 invoke() {
            return new cb.h0(h0.this, null, 2, null);
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.a<String> {
        public static final f e = new f();

        f() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return k2.a.a.a().I() ? "1" : "0";
        }
    }

    public void h2() {
    }

    public h0(e9.a aVar, pc.r rVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(rVar, "view");
        this.a = aVar;
        this.b = rVar;
        this.c = "VodSearchPresenter";
        this.d = 30;
        this.e = 10;
        this.h = td.h.a(new e());
        this.i = td.h.a(f.e);
        this.j = td.h.a(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap B3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Bitmap) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z0 G3() {
        return (z0) this.j.getValue();
    }

    private final cb.h0 H3() {
        return (cb.h0) this.h.getValue();
    }

    private final String I3() {
        return (String) this.i.getValue();
    }

    private final void L3() {
        if (wa.b.d(this.g)) {
            return;
        }
        int i = this.f * this.e;
        List<AssetList> list = this.g;
        if (i >= (list != null ? list.size() : 0)) {
            this.f = 0;
            i = 0;
        }
        int size = this.e + i;
        List<AssetList> list2 = this.g;
        if (size > (list2 != null ? list2.size() : 0)) {
            List<AssetList> list3 = this.g;
            size = list3 != null ? list3.size() : 0;
        }
        ArrayList arrayList = new ArrayList();
        while (i < size) {
            List<AssetList> list4 = this.g;
            kotlin.jvm.internal.k.c(list4);
            arrayList.add(list4.get(i));
            i++;
        }
        this.b.v3(arrayList);
        this.f++;
    }

    public final pc.r J3() {
        return this.b;
    }

    @Override // va.c0
    public void K5(String str, int i, boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        if (kotlin.jvm.internal.k.a(str, "aaa100027") || kotlin.jvm.internal.k.a(str, "aaa100028")) {
            this.b.h0(str);
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.G4(jc.a.DESTROY);
    }

    public void X(GetShelveResult getShelveResult, int i) {
        kotlin.jvm.internal.k.f(getShelveResult, "getShelveDataResult");
        List<AssetList> assetList = getShelveResult.getData().getAssetList();
        if (!kotlin.jvm.internal.a0.j(assetList)) {
            assetList = null;
        }
        this.g = assetList;
        this.b.d();
        L3();
    }

    @Override // pc.q
    @SuppressLint({"CheckResult"})
    public void m(String str) {
        kotlin.jvm.internal.k.f(str, "url");
        Observable observableJust = Observable.just(str);
        final a aVar = a.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: rc.e0
            public final Object apply(Object obj) {
                return h0.B3(aVar, obj);
            }
        }).compose(this.a.N3()).compose(v2.f.b());
        final b bVar = new b();
        Consumer consumer = new Consumer() { // from class: rc.f0
            public final void accept(Object obj) {
                h0.C3(bVar, obj);
            }
        };
        final c cVar = new c();
        observableCompose.subscribe(consumer, new Consumer() { // from class: rc.g0
            public final void accept(Object obj) {
                h0.F3(cVar, obj);
            }
        });
    }

    @Override // pc.q
    public void r0() {
        Object objA = o9.a.a.a(k9.d.a.f());
        ChildColumn childColumn = objA instanceof ChildColumn ? (ChildColumn) objA : null;
        if ((childColumn != null ? childColumn.getId() : 0) > 0) {
            if (!wa.b.d(this.g)) {
                L3();
            } else {
                this.b.c();
                H3().b(childColumn != null ? Integer.valueOf(childColumn.getId()) : null, "0", 1, 10, null, 0, I3());
            }
        }
    }

    public void s(String str, int i) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        this.b.s(str, i);
    }

    @Override // va.c0
    public void v0(GetColumnContentsResult getColumnContentsResult, int i) {
        List childColumnList;
        kotlin.jvm.internal.k.f(getColumnContentsResult, "result");
        GetColumnContentsResultData data = getColumnContentsResult.getData();
        ChildColumn childColumn = (data == null || (childColumnList = data.getChildColumnList()) == null) ? null : (ChildColumn) ud.t.C(childColumnList, 0);
        if ((childColumn != null ? childColumn.getId() : 0) > 0) {
            z0 z0VarG3 = G3();
            kotlin.jvm.internal.k.c(childColumn);
            z0VarG3.c(childColumn.getId(), "2", this.d, 1, null, 0);
        }
    }

    public void q0() {
        r0();
    }
}
