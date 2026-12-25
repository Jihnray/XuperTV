package cb;

import core.request.result.GetExchangeOrderInfoResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m0 extends j<va.f0> {

    public static final class a extends ya.a<GetExchangeOrderInfoResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetExchangeOrderInfoResult getExchangeOrderInfoResult) {
            kotlin.jvm.internal.k.f(getExchangeOrderInfoResult, "t");
            super.onNext(getExchangeOrderInfoResult);
            m0.this.a().H(getExchangeOrderInfoResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            m0.this.a().k0(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(va.f0 f0Var) {
        super(f0Var);
        kotlin.jvm.internal.k.f(f0Var, "view");
    }

    public final void b() {
        wa.b.a(db.f.f.a().E(), a().N3()).subscribe(new a());
    }
}
