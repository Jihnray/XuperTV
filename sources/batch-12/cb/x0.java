package cb;

import core.request.result.RecommendColumnContentDataBean;
import core.request.result.RecommendColumnContentResult;
import io.reactivex.Observable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x0 extends j<va.p0> {

    public static final class a extends ya.a<RecommendColumnContentResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(RecommendColumnContentResult recommendColumnContentResult) {
            kotlin.jvm.internal.k.f(recommendColumnContentResult, "t");
            super.onNext(recommendColumnContentResult);
            RecommendColumnContentDataBean data = recommendColumnContentResult.getData();
            if (!wa.b.g(data != null ? data.getColumnList() : null)) {
                x0.this.a().D3("portal100022");
                return;
            }
            va.p0 p0VarA = x0.this.a();
            RecommendColumnContentDataBean data2 = recommendColumnContentResult.getData();
            kotlin.jvm.internal.k.c(data2);
            p0VarA.n2(data2);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            x0.this.a().D3(wa.a.a(th, "EA7", "EA9", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(va.p0 p0Var) {
        super(p0Var);
        kotlin.jvm.internal.k.f(p0Var, "view");
    }

    public final void b(Integer num, String str, int i, Integer num2, Integer num3, String str2) {
        Observable observableCompose = db.f.f.a().c0(num, str, i, num2, num3, str2).compose(v2.f.b());
        kotlin.jvm.internal.k.e(observableCompose, "PortalHelper.get().getRe…chedulerHelper.io2main())");
        wa.b.a(observableCompose, a().N3()).subscribe(new a());
    }
}
