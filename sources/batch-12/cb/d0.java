package cb;

import core.request.result.FootballMatchResult;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d0 extends j<va.y> {
    private Disposable b;

    public static final class a extends ya.a<FootballMatchResult> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        a(String str, String str2) {
            this.c = str;
            this.d = str2;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(FootballMatchResult footballMatchResult) {
            kotlin.jvm.internal.k.f(footballMatchResult, "t");
            super.onNext(footballMatchResult);
            d0.this.a().L1(footballMatchResult.getData().getTeamList(), this.c, this.d);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            d0.this.a().S4(wa.a.a(th, "eb2", "500", "500"), this.c, this.d);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            d0.this.b = disposable;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(va.y yVar) {
        super(yVar);
        kotlin.jvm.internal.k.f(yVar, "view");
    }

    public final void c(String str, String str2, String str3, String str4) {
        Disposable disposable;
        kotlin.jvm.internal.k.f(str, "match");
        kotlin.jvm.internal.k.f(str2, "date");
        kotlin.jvm.internal.k.f(str3, "matchId");
        Disposable disposable2 = this.b;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (z && (disposable = this.b) != null) {
            disposable.dispose();
        }
        wa.b.a(db.f.f.a().G(str, str2, str4), a().N3()).subscribe(new a(str2, str3));
    }
}
