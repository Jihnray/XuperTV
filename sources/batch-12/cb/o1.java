package cb;

import core.request.result.MatchStatResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o1 extends j<va.a1> {

    public static final class a extends ya.a<MatchStatResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(MatchStatResult matchStatResult) {
            kotlin.jvm.internal.k.f(matchStatResult, "t");
            super.onNext(matchStatResult);
            o1.this.a().t5(matchStatResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            o1.this.a().V4(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(va.a1 a1Var) {
        super(a1Var);
        kotlin.jvm.internal.k.f(a1Var, "view");
    }

    public final void b(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "gameId");
        kotlin.jvm.internal.k.f(str2, "visitTeamName");
        kotlin.jvm.internal.k.f(str3, "homeTeamName");
        wa.b.a(db.f.f.a().U(str, str2, str3), a().N3()).subscribe(new a());
    }
}
