package cb;

import core.request.result.BaseResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k {
    private final va.k a;

    public static final class a extends ya.a<BaseResult> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        a(String str, String str2) {
            this.c = str;
            this.d = str2;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            super.onNext(baseResult);
            k.this.a().A1(this.c, this.d);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            k.this.a().Y0(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    public k(va.k kVar) {
        kotlin.jvm.internal.k.f(kVar, "view");
        this.a = kVar;
    }

    public final va.k a() {
        return this.a;
    }

    public final void b(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str3, "pwd");
        wa.b.a(db.f.f.a().h(str, str2, str3), this.a.N3()).subscribe(new a(str3, str));
    }
}
