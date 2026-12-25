package cb;

import core.request.result.ApkQueryCouponResult;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w1 extends j<va.b> {
    private final String b;

    static final class a extends kotlin.jvm.internal.l implements ee.l<ApkQueryCouponResult, Boolean> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(ApkQueryCouponResult apkQueryCouponResult) {
            kotlin.jvm.internal.k.f(apkQueryCouponResult, "it");
            return Boolean.valueOf(apkQueryCouponResult.getData() != null);
        }
    }

    public static final class b extends ya.a<ApkQueryCouponResult> {
        final /* synthetic */ String c;

        b(String str) {
            this.c = str;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(ApkQueryCouponResult apkQueryCouponResult) {
            kotlin.jvm.internal.k.f(apkQueryCouponResult, "apkQueryCouponResult");
            super.onNext(apkQueryCouponResult);
            w1.this.a().F2(apkQueryCouponResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            w1.this.a().X2(wa.a.a(th, "EA7", "EA9", "500"), this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(va.b bVar) {
        super(bVar);
        kotlin.jvm.internal.k.f(bVar, "view");
        this.b = w1.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    public final void c(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.k.f(str, "userId");
        kotlin.jvm.internal.k.f(str2, "userToken");
        Observable observableCompose = db.f.f.a().f(str, str2, str3, str4).compose(a().N3());
        final a aVar = a.e;
        observableCompose.filter(new Predicate() { // from class: cb.v1
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return w1.d(aVar, obj);
            }
        }).subscribe(new b(str4));
    }
}
