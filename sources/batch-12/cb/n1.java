package cb;

import core.request.result.MatchScoreBoardResult;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n1 extends j<va.z0> {
    private Disposable b;

    public static final class a extends ya.a<MatchScoreBoardResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(MatchScoreBoardResult matchScoreBoardResult) {
            kotlin.jvm.internal.k.f(matchScoreBoardResult, "t");
            super.onNext(matchScoreBoardResult);
            n1.this.a().e5(matchScoreBoardResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            n1.this.a().C5(wa.a.a(th, "eb2", "500", "500"));
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            n1.this.b = disposable;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(va.z0 z0Var) {
        super(z0Var);
        kotlin.jvm.internal.k.f(z0Var, "view");
    }

    public final void c(String str, String str2, String str3) {
        Disposable disposable;
        kotlin.jvm.internal.k.f(str, "matchName");
        kotlin.jvm.internal.k.f(str2, "visitTeamName");
        kotlin.jvm.internal.k.f(str3, "homeTeamName");
        Disposable disposable2 = this.b;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (z && (disposable = this.b) != null) {
            disposable.dispose();
        }
        wa.b.a(db.f.f.a().T(str, str2, str3), a().N3()).subscribe(new a());
    }
}
