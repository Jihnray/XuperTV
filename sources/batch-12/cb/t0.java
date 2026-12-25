package cb;

import core.request.result.GetOrderInfoResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t0 extends j<va.l0> {

    public static final class a extends ya.a<GetOrderInfoResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetOrderInfoResult getOrderInfoResult) {
            kotlin.jvm.internal.k.f(getOrderInfoResult, "t");
            super.onNext(getOrderInfoResult);
            t0.this.a().o0(getOrderInfoResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            t0.this.a().K(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(va.l0 l0Var) {
        super(l0Var);
        kotlin.jvm.internal.k.f(l0Var, "view");
    }

    public final void b() {
        wa.b.a(db.f.f.a().W(), a().N3()).subscribe(new a());
    }
}
