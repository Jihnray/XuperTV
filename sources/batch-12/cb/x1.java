package cb;

import core.request.result.ApkReceiveCouponResult;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x1 extends j<va.c> {
    private final String b;

    public static final class a extends ya.a<ApkReceiveCouponResult> {
        final /* synthetic */ String c;

        a(String str) {
            this.c = str;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(ApkReceiveCouponResult apkReceiveCouponResult) {
            kotlin.jvm.internal.k.f(apkReceiveCouponResult, "t");
            super.onNext(apkReceiveCouponResult);
            x1.this.a().S1(apkReceiveCouponResult, this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            x1.this.a().K0(wa.a.a(th, "EA7", "EA9", "500"), this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            x1.this.a().h4(this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(va.c cVar) {
        super(cVar);
        kotlin.jvm.internal.k.f(cVar, "view");
        this.b = x1.class.getSimpleName();
    }

    public final void b(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "userId");
        kotlin.jvm.internal.k.f(str2, "userToken");
        db.f.f.a().g(str, str2).compose(a().N3()).subscribe(new a(str));
    }
}
