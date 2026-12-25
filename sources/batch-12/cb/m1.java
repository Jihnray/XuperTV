package cb;

import core.request.result.MatchEventResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m1 extends j<va.b1> {

    public static final class a extends ya.a<MatchEventResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(MatchEventResult matchEventResult) {
            kotlin.jvm.internal.k.f(matchEventResult, "t");
            super.onNext(matchEventResult);
            m1.this.a().X1(matchEventResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            m1.this.a().g5(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(va.b1 b1Var) {
        super(b1Var);
        kotlin.jvm.internal.k.f(b1Var, "view");
    }

    public final void b(String str) {
        kotlin.jvm.internal.k.f(str, "gameId");
        wa.b.a(db.f.f.a().S(str), a().N3()).subscribe(new a());
    }
}
