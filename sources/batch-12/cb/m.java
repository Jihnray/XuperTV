package cb;

import core.request.result.BindPhoneResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m extends j<va.l> {

    public static final class a extends ya.a<BindPhoneResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BindPhoneResult bindPhoneResult) {
            kotlin.jvm.internal.k.f(bindPhoneResult, "t");
            super.onNext(bindPhoneResult);
            if (kotlin.jvm.internal.k.a(bindPhoneResult.getReturnCode(), "0")) {
                m.this.a().j6();
                return;
            }
            va.l lVarA = m.this.a();
            String returnCode = bindPhoneResult.getReturnCode();
            if (returnCode == null) {
                returnCode = "";
            }
            lVarA.x2(returnCode);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            m.this.a().x2(wa.a.a(th, "EA7", "EA9", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(va.l lVar) {
        super(lVar);
        kotlin.jvm.internal.k.f(lVar, "view");
    }

    public final void b(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "verificationCode");
        wa.b.a(db.f.f.a().j(str, str2, str3, str4), a().N3()).subscribe(new a());
    }
}
