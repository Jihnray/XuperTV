package cb;

import core.request.result.CheckVerifiCodeResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s extends j<va.p> {

    public static final class a extends ya.a<CheckVerifiCodeResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(CheckVerifiCodeResult checkVerifiCodeResult) {
            kotlin.jvm.internal.k.f(checkVerifiCodeResult, "t");
            super.onNext(checkVerifiCodeResult);
            if (kotlin.jvm.internal.k.a(checkVerifiCodeResult.getReturnCode(), "0")) {
                s.this.a().K1();
            } else {
                s.this.a().L4(checkVerifiCodeResult.getReturnCode());
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            s.this.a().L4(wa.a.a(th, "EA7", "EA9", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(va.p pVar) {
        super(pVar);
        kotlin.jvm.internal.k.f(pVar, "view");
    }

    public final void b(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "verificationCode");
        kotlin.jvm.internal.k.f(str4, "type");
        wa.b.a(db.f.f.a().o(str, str2, str3, str4, str5), a().N3()).subscribe(new a());
    }
}
