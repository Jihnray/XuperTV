package cb;

import core.request.result.GetLiveDataResult;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d2 extends j<va.f1> {
    private Disposable b;

    public static final class a extends ya.a<GetLiveDataResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetLiveDataResult getLiveDataResult) {
            kotlin.jvm.internal.k.f(getLiveDataResult, "t");
            super.onNext(getLiveDataResult);
            d2.this.a().M0(getLiveDataResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            d2.this.a().e2(wa.a.a(th, "eb2", "500", "500"));
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            d2.this.d();
            d2.this.b = disposable;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(va.f1 f1Var) {
        super(f1Var);
        kotlin.jvm.internal.k.f(f1Var, "view");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        Disposable disposable = this.b;
        if (disposable != null) {
            wa.b.b(disposable);
        }
        this.b = null;
    }

    public final void e(String str, int i) {
        kotlin.jvm.internal.k.f(str, "value");
        wa.b.a(db.f.f.a().r0(str, i), a().N3()).subscribe(new a());
    }
}
