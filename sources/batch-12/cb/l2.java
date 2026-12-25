package cb;

import core.request.result.StartPlayLiveResult;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l2 extends j<va.m1> {
    private Disposable b;

    public static final class a extends ya.a<StartPlayLiveResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(StartPlayLiveResult startPlayLiveResult) {
            kotlin.jvm.internal.k.f(startPlayLiveResult, "t");
            super.onNext(startPlayLiveResult);
            if (kotlin.jvm.internal.k.a(startPlayLiveResult.getReturnCode(), "0")) {
                l2.this.a().y1(startPlayLiveResult);
            } else {
                l2.this.a().l2("ed3");
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            l2.this.a().l2(wa.a.a(th, "EA7", "500", "ea14"));
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            l2.this.b = disposable;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(va.m1 m1Var) {
        super(m1Var);
        kotlin.jvm.internal.k.f(m1Var, "view");
    }

    public final void c(String str, Integer num, String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "channelCode");
        Disposable disposable = this.b;
        if (disposable != null) {
            wa.b.b(disposable);
        }
        wa.b.a(db.f.f.a().w0(str, num, str2), a().N3()).subscribe(new a());
    }
}
