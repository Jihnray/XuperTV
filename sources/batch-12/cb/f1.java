package cb;

import core.request.result.LineupResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f1 extends j<va.v0> {

    public static final class a extends ya.a<LineupResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(LineupResult lineupResult) {
            kotlin.jvm.internal.k.f(lineupResult, "t");
            super.onNext(lineupResult);
            f1.this.a().S0(lineupResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            f1.this.a().H1(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(va.v0 v0Var) {
        super(v0Var);
        kotlin.jvm.internal.k.f(v0Var, "view");
    }

    public final void b(String str) {
        kotlin.jvm.internal.k.f(str, "gameId");
        wa.b.a(db.f.f.a().L(str), a().N3()).subscribe(new a());
    }
}
