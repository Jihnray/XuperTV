package cb;

import core.request.result.BaseResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f2 {
    private final va.h1 a;

    public static final class a extends ya.a<BaseResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            super.onNext(baseResult);
            f2.this.a().m5();
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            f2.this.a().C0(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    public f2(va.h1 h1Var) {
        kotlin.jvm.internal.k.f(h1Var, "view");
        this.a = h1Var;
    }

    public final va.h1 a() {
        return this.a;
    }

    public final void b(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "type");
        wa.b.a(db.f.f.a().t0(str, str2), this.a.N3()).subscribe(new a());
    }
}
