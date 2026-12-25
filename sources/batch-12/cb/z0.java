package cb;

import core.request.result.GetShelveResult;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z0 extends j<va.r0> {
    private String b;
    private Disposable c;

    public static final class a extends ya.a<GetShelveResult> {
        final /* synthetic */ int c;

        a(int i) {
            this.c = i;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetShelveResult getShelveResult) {
            kotlin.jvm.internal.k.f(getShelveResult, "t");
            super.onNext(getShelveResult);
            av.x0.n(getShelveResult);
            z0.this.a().X(getShelveResult, this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            z0.this.a().s(wa.a.a(th, "eb2", "500", "500"), this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            Disposable disposableB;
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            Disposable disposableB2 = z0.this.b();
            boolean z = false;
            if (disposableB2 != null && !disposableB2.isDisposed()) {
                z = true;
            }
            if (z && (disposableB = z0.this.b()) != null) {
                disposableB.dispose();
            }
            z0.this.d(disposable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(va.r0 r0Var) {
        super(r0Var);
        kotlin.jvm.internal.k.f(r0Var, "view");
        this.b = z0.class.getSimpleName();
    }

    public final Disposable b() {
        return this.c;
    }

    public final void c(int i, String str, int i2, int i3, Integer num, int i4) {
        kotlin.jvm.internal.k.f(str, "columnType");
        wa.b.a(db.f.f.a().e0(i, str, i2, i3, num, i4), a().N3()).subscribe(new a(i));
    }

    public final void d(Disposable disposable) {
        this.c = disposable;
    }
}
