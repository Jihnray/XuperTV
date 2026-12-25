package cb;

import core.request.result.BaseResult;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p2 extends j<va.q1> {
    private Disposable b;

    public static final class a extends ya.a<BaseResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            super.onNext(baseResult);
            p2.this.a().D1();
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            p2.this.a().K3(wa.a.a(th, "EA7", "500", "500"));
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            Disposable disposableB;
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            Disposable disposableB2 = p2.this.b();
            boolean z = false;
            if (disposableB2 != null && !disposableB2.isDisposed()) {
                z = true;
            }
            if (z && (disposableB = p2.this.b()) != null) {
                disposableB.dispose();
            }
            p2.this.d(disposable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(va.q1 q1Var) {
        super(q1Var);
        kotlin.jvm.internal.k.f(q1Var, "view");
    }

    public final Disposable b() {
        return this.b;
    }

    public final void c(String str) {
        kotlin.jvm.internal.k.f(str, "status");
        db.f.f.a().B0(str).compose(a().N3()).subscribe(new a());
    }

    public final void d(Disposable disposable) {
        this.b = disposable;
    }
}
