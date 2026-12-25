package cb;

import core.request.result.BaseResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends j<va.h> {
    private final String b;

    public static final class a extends ya.a<BaseResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            super.onNext(baseResult);
            g.this.a().j1(baseResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            g.this.a().t1(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(va.h hVar) {
        super(hVar);
        kotlin.jvm.internal.k.f(hVar, "view");
        this.b = "AllowLoginMode";
    }

    public static /* synthetic */ void c(g gVar, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "1";
        }
        gVar.b(str, str2, str3);
    }

    public final void b(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "isAllow");
        kotlin.jvm.internal.k.f(str2, "qrToken");
        kotlin.jvm.internal.k.f(str3, "type");
        wa.b.a(db.f.f.a().e(str3, str, str2), a().N3()).subscribe(new a());
    }
}
