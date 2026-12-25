package cb;

import core.request.result.BaseResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o2 extends j<va.p1> {

    public static final class a extends ya.a<BaseResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            super.onNext(baseResult);
            o2.this.a().p3(baseResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            o2.this.a().y0(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(va.p1 p1Var) {
        super(p1Var);
        kotlin.jvm.internal.k.f(p1Var, "view");
    }

    public final void b(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "password");
        kotlin.jvm.internal.k.f(str2, "newPwd");
        wa.b.a(db.f.f.a().A0(str, str2), a().N3()).subscribe(new a());
    }
}
