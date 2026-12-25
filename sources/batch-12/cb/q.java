package cb;

import core.request.result.BaseResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q {
    private final va.n a;

    public static final class a extends ya.a<BaseResult> {
        final /* synthetic */ String c;

        a(String str) {
            this.c = str;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            super.onNext(baseResult);
            q.this.a().b5(this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            q.this.a().T0(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    public q(va.n nVar) {
        kotlin.jvm.internal.k.f(nVar, "view");
        this.a = nVar;
    }

    public final va.n a() {
        return this.a;
    }

    public final void b(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        wa.b.a(db.f.f.a().l(str, str2, str3), this.a.N3()).subscribe(new a(str));
    }
}
