package cb;

import core.request.result.BaseResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x {
    private final va.u a;

    public static final class a extends ya.a<BaseResult> {
        final /* synthetic */ String b;
        final /* synthetic */ x c;

        a(String str, x xVar) {
            this.b = str;
            this.c = xVar;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            super.onNext(baseResult);
            eb.e0 e0Var = eb.e0.a;
            e0Var.o0(this.b);
            if (k2.a.a.a().x()) {
                m2.h hVar = m2.h.a;
                hVar.x(hVar.j(), e0Var.z());
            }
            this.c.a().s6();
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            this.c.a().k5(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    public x(va.u uVar) {
        kotlin.jvm.internal.k.f(uVar, "view");
        this.a = uVar;
    }

    public final va.u a() {
        return this.a;
    }

    public final void b(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        wa.b.a(db.f.f.a().t(str, str2, str3), this.a.N3()).subscribe(new a(str2, this));
    }
}
