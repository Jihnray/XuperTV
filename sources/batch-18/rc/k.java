package rc;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import ca.l1;
import com.module.R;
import core.request.result.FilterByContentResultData;
import core.request.result.FilterGenreResult;
import core.request.result.FilterGenreResultData;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.List;
import va.w1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k implements pc.d, va.x, w1 {
    private e9.a a;
    private pc.e b;
    private final String c;
    private int d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private int j;
    private final int k;
    private boolean l;
    private int m;
    private pc.c n;
    private pc.c o;
    private final td.f p;
    private final td.f q;

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.c0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.c0 invoke() {
            return new cb.c0(k.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<cb.a0> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.a0 invoke() {
            return new cb.a0(k.this);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<String, Boolean> {
        public static final c e = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(String str) {
            kotlin.jvm.internal.k.f(str, "key");
            return Boolean.valueOf(TextUtils.equals(m2.d.f("yyyy-MM-dd"), (String) l1.b.c().f(str, "")));
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        d() {
            super(1);
        }

        public final void b(Boolean bool) {
            k kVar = k.this;
            kotlin.jvm.internal.k.e(bool, "it");
            kVar.l = bool.booleanValue();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final e e = new e();

        e() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<String, Boolean> {
        public static final f e = new f();

        f() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(String str) {
            kotlin.jvm.internal.k.f(str, "key");
            l1.b.c().h(str, m2.d.f("yyyy-MM-dd"));
            return Boolean.TRUE;
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
        g() {
            super(1);
        }

        public final void b(Boolean bool) {
            k kVar = k.this;
            kotlin.jvm.internal.k.e(bool, "it");
            kVar.l = bool.booleanValue();
            k.this.I3();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return td.t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final h e = new h();

        h() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I3() {
        this.n = null;
        this.o = null;
        this.m = 0;
    }

    @SuppressLint({"CheckResult"})
    private final void U3() {
        this.l = true;
        I3();
        Observable observableJust = Observable.just("filter_toast_date");
        final f fVar = f.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: rc.h
            public final Object apply(Object obj) {
                return k.W3(fVar, obj);
            }
        }).compose(v2.f.b());
        final g gVar = new g();
        Consumer consumer = new Consumer() { // from class: rc.i
            public final void accept(Object obj) {
                k.Y3(gVar, obj);
            }
        };
        final h hVar = h.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: rc.j
            public final void accept(Object obj) {
                k.Z3(hVar, obj);
            }
        });
    }

    @Override // pc.d
    public void O0(int i, String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "genre");
        kotlin.jvm.internal.k.f(str2, "year");
        kotlin.jvm.internal.k.f(str3, "country");
        kotlin.jvm.internal.k.f(str4, "audio");
        kotlin.jvm.internal.k.f(str5, "score");
        this.d = i;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = 1;
        this.b.a();
        L3().b(str3, str, str2, str4, str5, i, this.k, this.j);
    }

    public void h2() {
    }

    public k(e9.a aVar, pc.e eVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(eVar, "view");
        this.a = aVar;
        this.b = eVar;
        this.c = k.class.getSimpleName();
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.k = 48;
        this.l = true;
        this.p = td.h.a(new a());
        this.q = td.h.a(new b());
    }

    private final cb.c0 J3() {
        return (cb.c0) this.p.getValue();
    }

    private final cb.a0 L3() {
        return (cb.a0) this.q.getValue();
    }

    @SuppressLint({"CheckResult"})
    private final void O3() {
        Observable observableJust = Observable.just("filter_toast_date");
        final c cVar = c.e;
        Observable observableCompose = observableJust.map(new Function() { // from class: rc.e
            public final Object apply(Object obj) {
                return k.P3(cVar, obj);
            }
        }).compose(v2.f.b());
        final d dVar = new d();
        Consumer consumer = new Consumer() { // from class: rc.f
            public final void accept(Object obj) {
                k.Q3(dVar, obj);
            }
        };
        final e eVar = e.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: rc.g
            public final void accept(Object obj) {
                k.S3(eVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean P3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean W3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @Override // pc.d
    public void E1() {
        this.j++;
        this.b.a();
        L3().b(this.g, this.e, this.f, this.h, this.i, this.d, this.k, this.j);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.x
    public void P0(FilterGenreResult filterGenreResult) {
        kotlin.jvm.internal.k.f(filterGenreResult, "filterGenreResult");
        this.b.b();
        FilterGenreResultData data = filterGenreResult.getData();
        this.b.b3(data != null ? data.getTags() : null, data != null ? data.getFixYear() : null, data != null ? data.getOriginalCountry() : null, data != null ? data.getAudio() : null);
    }

    @Override // va.w1
    public void Q0() {
        this.j--;
        this.b.b();
        this.b.a1(this.j <= 1);
    }

    @Override // va.x
    public void m4(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        this.b.b();
        this.b.q1(str);
    }

    public void q0() {
        this.b.a();
        O3();
        cb.c0 c0VarJ3 = J3();
        String string = this.a.getString(R.string.filter_earlier_year);
        kotlin.jvm.internal.k.e(string, "activity.getString(R.string.filter_earlier_year)");
        c0VarJ3.c(string);
    }

    @Override // pc.d
    public void t2(int i, int i2) {
        if (this.l) {
            return;
        }
        if (i != 19) {
            I3();
            return;
        }
        if (this.n == null) {
            if (i2 < 54) {
                I3();
                return;
            }
            pc.c cVar = new pc.c();
            this.n = cVar;
            this.o = cVar;
            this.m++;
            return;
        }
        if (this.m >= 2) {
            U3();
            this.b.x3();
            return;
        }
        pc.c cVar2 = new pc.c();
        pc.c cVar3 = this.o;
        kotlin.jvm.internal.k.c(cVar3);
        cVar3.a(cVar2);
        this.o = cVar2;
        this.m++;
    }

    @Override // va.w1
    public void t4(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.j--;
        this.b.b();
        this.b.W1("portal100022");
    }

    @Override // va.w1
    public void w4(FilterByContentResultData filterByContentResultData) {
        kotlin.jvm.internal.k.f(filterByContentResultData, "result");
        this.b.b();
        if (this.j > 1) {
            if (wa.b.d(filterByContentResultData.getAssetList())) {
                this.j--;
                this.b.a1(true);
                return;
            } else {
                pc.e eVar = this.b;
                List assetList = filterByContentResultData.getAssetList();
                kotlin.jvm.internal.k.d(assetList, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.AssetList>");
                eVar.f3(kotlin.jvm.internal.a0.b(assetList));
                return;
            }
        }
        Integer totalSize = filterByContentResultData.getTotalSize();
        int iIntValue = totalSize != null ? totalSize.intValue() : 0;
        if (iIntValue <= 0 || wa.b.d(filterByContentResultData.getAssetList())) {
            this.j--;
            this.b.a1(true);
        } else {
            pc.e eVar2 = this.b;
            List assetList2 = filterByContentResultData.getAssetList();
            kotlin.jvm.internal.k.d(assetList2, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.AssetList>");
            eVar2.G2(kotlin.jvm.internal.a0.b(assetList2), iIntValue);
        }
    }
}
