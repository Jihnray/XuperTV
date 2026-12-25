package cb;

import core.request.result.VerifyEmailCodeResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s2 {
    private final va.t1 a;

    public static final class a extends ya.a<VerifyEmailCodeResult> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        a(String str, String str2) {
            this.c = str;
            this.d = str2;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(VerifyEmailCodeResult verifyEmailCodeResult) {
            kotlin.jvm.internal.k.f(verifyEmailCodeResult, "t");
            super.onNext(verifyEmailCodeResult);
            s2.this.a().u0(this.c, this.d);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            s2.this.a().Q2(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    public s2(va.t1 t1Var) {
        kotlin.jvm.internal.k.f(t1Var, "view");
        this.a = t1Var;
    }

    public final va.t1 a() {
        return this.a;
    }

    public final void b(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        wa.b.a(db.f.f.a().D0(str, str2, str3), this.a.N3()).subscribe(new a(str, str3));
    }
}
