package cb;

import core.request.result.BaseResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r {
    private final va.o a;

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
            r.this.a().V2(this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            r.this.a().p2(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    public r(va.o oVar) {
        kotlin.jvm.internal.k.f(oVar, "view");
        this.a = oVar;
    }

    public final va.o a() {
        return this.a;
    }

    public final void b(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        kotlin.jvm.internal.k.f(str4, "loginType");
        wa.b.a(db.f.f.a().m(str, str2, str3, str4), this.a.N3()).subscribe(new a(str));
    }
}
