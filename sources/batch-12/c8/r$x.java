package c8;

import core.request.result.BaseResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r$x extends ya.a<BaseResult> {
    final /* synthetic */ r b;

    @Override // ya.a, io.reactivex.Observer
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public void onNext(BaseResult baseResult) {
        kotlin.jvm.internal.k.f(baseResult, "t");
    }

    r$x(r rVar) {
        this.b = rVar;
    }

    @Override // ya.a, io.reactivex.Observer
    public void onError(Throwable th) {
        kotlin.jvm.internal.k.f(th, "e");
        super.onError(th);
    }
}
