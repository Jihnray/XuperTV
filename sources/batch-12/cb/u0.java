package cb;

import core.request.result.GetPackageResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u0 extends j<va.m0> {

    public static final class a extends ya.a<GetPackageResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetPackageResult getPackageResult) {
            kotlin.jvm.internal.k.f(getPackageResult, "t");
            super.onNext(getPackageResult);
            u0.this.a().E3(getPackageResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            u0.this.a().n0(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(va.m0 m0Var) {
        super(m0Var);
        kotlin.jvm.internal.k.f(m0Var, "view");
    }

    public final void b(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "packageType");
        kotlin.jvm.internal.k.f(str2, "appVersion");
        wa.b.a(db.f.f.a().X(str, str2), a().N3()).subscribe(new a());
    }
}
