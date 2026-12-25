package cb;

import core.request.result.UserFeedBackResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q2 extends j<va.r1> {
    private final String b;

    public static final class a extends ya.a<UserFeedBackResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(UserFeedBackResult userFeedBackResult) {
            kotlin.jvm.internal.k.f(userFeedBackResult, "t");
            super.onNext(userFeedBackResult);
            if (kotlin.jvm.internal.k.a(userFeedBackResult.getReturnCode(), "0")) {
                q2.this.a().A0(userFeedBackResult);
                return;
            }
            va.r1 r1VarA = q2.this.a();
            String returnCode = userFeedBackResult.getReturnCode();
            kotlin.jvm.internal.k.c(returnCode);
            r1VarA.E5(returnCode);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            q2.this.a().E5("");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(va.r1 r1Var) {
        super(r1Var);
        kotlin.jvm.internal.k.f(r1Var, "view");
        this.b = q2.class.getSimpleName();
    }

    public final void b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "userSug");
        kotlin.jvm.internal.k.f(str3, "email");
        kotlin.jvm.internal.k.f(str4, "mobile");
        kotlin.jvm.internal.k.f(str5, "appVersion");
        kotlin.jvm.internal.k.f(str6, "pkg");
        kotlin.jvm.internal.k.f(str7, "userName");
        kotlin.jvm.internal.k.f(str8, "sysVersion");
        kotlin.jvm.internal.k.f(str9, "programName");
        kotlin.jvm.internal.k.f(str10, "customer");
        db.f.f.a().C0(str, str2, str3, str4, str5, str6, str7, str8, str9, str10).subscribe(new a());
    }
}
