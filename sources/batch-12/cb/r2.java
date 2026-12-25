package cb;

import core.request.result.GetVerifiCodeResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r2 extends j<va.s1> {

    public static final class a extends ya.a<GetVerifiCodeResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetVerifiCodeResult getVerifiCodeResult) {
            kotlin.jvm.internal.k.f(getVerifiCodeResult, "t");
            super.onNext(getVerifiCodeResult);
            if (kotlin.jvm.internal.k.a(getVerifiCodeResult.getReturnCode(), "0")) {
                r2.this.a().z();
            } else {
                r2.this.a().D(getVerifiCodeResult.getReturnCode());
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            r2.this.a().D(wa.a.a(th, "EA7", "EA9", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(va.s1 s1Var) {
        super(s1Var);
        kotlin.jvm.internal.k.f(s1Var, "view");
    }

    public final void b(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "type");
        wa.b.a(db.f.f.a().j0(str, str2, str3), a().N3()).subscribe(new a());
    }
}
