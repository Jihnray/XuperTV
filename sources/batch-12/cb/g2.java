package cb;

import core.request.result.BaseResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g2 extends j<va.i1> {

    public static final class a extends ya.a<BaseResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            super.onNext(baseResult);
            g2.this.a().w5(baseResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            g2.this.a().S5(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(va.i1 i1Var) {
        super(i1Var);
        kotlin.jvm.internal.k.f(i1Var, "view");
    }

    public final void b(String str) {
        kotlin.jvm.internal.k.f(str, "passwrod");
        wa.b.a(db.f.f.a().u0(str), a().N3()).subscribe(new a());
    }
}
