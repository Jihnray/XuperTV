package b3;

import com.dcs.bean.N1Data;
import com.dcs.bean.OwnHttpException;
import com.dcs.bean.V1Data;
import com.dcs.bean.V1Result;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f312c = new b(null);
    private static final td.f<e> d = td.g.a(a.e);
    private final String a = e.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final td.f f313b = td.g.a(c.e);

    static final class a extends l implements ee.a<e> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final e invoke() {
            return new e();
        }
    }

    static final class c extends l implements ee.a<z2.a> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final z2.a invoke() {
            return new z2.a("dcs");
        }
    }

    static final class d extends l implements ee.l<V1Result, t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public final void b(V1Result v1Result) {
            w2.a aVar = w2.a.a;
            k.e(v1Result, "it");
            aVar.x(v1Result);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((V1Result) obj);
            return t.a;
        }
    }

    /* JADX INFO: renamed from: b3.e$e, reason: collision with other inner class name */
    static final class C0014e extends l implements ee.l<V1Result, String> {
        public static final C0014e e = new C0014e();

        C0014e() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke(V1Result v1Result) {
            k.f(v1Result, "it");
            String strH = w2.a.a.h();
            return strH == null ? "" : strH;
        }
    }

    public static final class f extends x2.a<Throwable, Observable<String>> {
        f() {
        }

        @Override // x2.a
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public Observable<String> a(Throwable th) {
            k.f(th, "it");
            if ((th instanceof OwnHttpException) && ((OwnHttpException) th).code() == 304) {
                String strH = w2.a.a.h();
                if (strH == null) {
                    strH = "";
                }
                Observable<String> observableJust = Observable.just(strH);
                k.e(observableJust, "{\n                      …\"\")\n                    }");
                return observableJust;
            }
            if (c3.k.a.j(th)) {
                w2.a aVar = w2.a.a;
                String strA = e.this.g().a();
                k.e(strA, "mApiModel.serviceName");
                aVar.y(strA);
            }
            Observable<String> observableError = Observable.error(th);
            k.e(observableError, "{\n                      …it)\n                    }");
            return observableError;
        }
    }

    static final class g extends l implements ee.l<V1Result, t> {
        public static final g e = new g();

        g() {
            super(1);
        }

        public final void b(V1Result v1Result) {
            w2.a aVar = w2.a.a;
            k.e(v1Result, "it");
            aVar.A(v1Result);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((V1Result) obj);
            return t.a;
        }
    }

    static final class h extends l implements ee.l<V1Result, String> {
        public static final h e = new h();

        h() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke(V1Result v1Result) {
            k.f(v1Result, "it");
            String strK = w2.a.a.k();
            return strK == null ? "" : strK;
        }
    }

    public static final class i extends x2.a<Throwable, Observable<String>> {
        i() {
        }

        @Override // x2.a
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public Observable<String> a(Throwable th) {
            k.f(th, "it");
            if ((th instanceof OwnHttpException) && ((OwnHttpException) th).code() == 304) {
                String strK = w2.a.a.k();
                if (strK == null) {
                    strK = "";
                }
                Observable<String> observableJust = Observable.just(strK);
                k.e(observableJust, "{\n                      … ?: \"\")\n                }");
                return observableJust;
            }
            if (c3.k.a.j(th)) {
                w2.a aVar = w2.a.a;
                String strA = e.this.g().a();
                k.e(strA, "mApiModel.serviceName");
                aVar.y(strA);
            }
            Observable<String> observableError = Observable.error(th);
            k.e(observableError, "{\n                    if…ror(it)\n                }");
            return observableError;
        }
    }

    public final Observable<String> m(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, String str9, String str10) {
        k.f(str, "sn");
        k.f(str2, "authCode");
        k.f(str3, "authVersion");
        k.f(str6, "appId");
        k.f(str7, "spkgVer");
        k.f(str8, "reserve1");
        Observable observableD = g().d(new V1Data("all", str, str2, str3, str4, str5, str6, String.valueOf(c3.k.a.a()), str7, str8, i2, str9, str10));
        final g gVar = g.e;
        Observable observableDoOnNext = observableD.doOnNext(new Consumer() { // from class: b3.a
            public final void accept(Object obj) {
                e.n(gVar, obj);
            }
        });
        final h hVar = h.e;
        Observable<String> observableObserveOn = observableDoOnNext.map(new Function() { // from class: b3.b
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return e.o(hVar, obj);
            }
        }).onErrorResumeNext(new i()).observeOn(AndroidSchedulers.mainThread());
        k.e(observableObserveOn, "fun v1(sn: String, authC…lers.mainThread())\n\n    }");
        return observableObserveOn;
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        private final e b() {
            return (e) e.d.getValue();
        }

        public final e a() {
            return b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z2.a g() {
        return (z2.a) this.f313b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    public final Observable<String> i(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        k.f(str, "sn");
        k.f(str3, "authVersion");
        k.f(str4, "appId");
        k.f(str6, "reserve1");
        Observable observableB = g().b(new N1Data(str, str2, str3, str4, String.valueOf(c3.k.a.a()), str5, "", str6, str7, str8));
        final d dVar = d.e;
        Observable observableDoOnNext = observableB.doOnNext(new Consumer() { // from class: b3.c
            public final void accept(Object obj) {
                e.j(dVar, obj);
            }
        });
        final C0014e c0014e = C0014e.e;
        Observable<String> observableObserveOn = observableDoOnNext.map(new Function() { // from class: b3.d
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return e.k(c0014e, obj);
            }
        }).onErrorResumeNext(new f()).observeOn(AndroidSchedulers.mainThread());
        k.e(observableObserveOn, "fun n1(sn: String, pre_c…lers.mainThread())\n\n    }");
        return observableObserveOn;
    }

    public final boolean h() {
        return g().a().equals("dcs_internal");
    }

    public final void l() {
        g().c("dcs_internal");
    }
}
