package cb;

import core.request.converterFactory.bean.ResultException;
import core.request.result.ExchangeResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z extends j<va.w> {

    public static final class a extends ya.a<ExchangeResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(ExchangeResult exchangeResult) {
            kotlin.jvm.internal.k.f(exchangeResult, "t");
            super.onNext(exchangeResult);
            z.this.a().Y(exchangeResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            if (!wa.a.c(th)) {
                z.this.a().M("EA7");
                return;
            }
            va.w wVarA = z.this.a();
            String returnCode = ((ResultException) th).getReturnCode();
            kotlin.jvm.internal.k.e(returnCode, "e as ResultException).returnCode");
            wVarA.M(returnCode);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(va.w wVar) {
        super(wVar);
        kotlin.jvm.internal.k.f(wVar, "view");
    }

    public final void b(String str) {
        kotlin.jvm.internal.k.f(str, "exchangeCode");
        db.f.f.a().u(str).subscribe(new a());
    }
}
