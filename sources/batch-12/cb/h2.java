package cb;

import core.request.result.ShelveMatchResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h2 extends j<va.j1> {

    public static final class a extends ya.a<ShelveMatchResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(ShelveMatchResult shelveMatchResult) {
            kotlin.jvm.internal.k.f(shelveMatchResult, "t");
            super.onNext(shelveMatchResult);
            h2.this.a().R5(shelveMatchResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            h2.this.a().M5(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(va.j1 j1Var) {
        super(j1Var);
        kotlin.jvm.internal.k.f(j1Var, "view");
    }

    public final void b() {
        wa.b.a(db.f.f.a().f0(), a().N3()).subscribe(new a());
    }
}
