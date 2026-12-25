package wc;

import core.request.result.StartPlayVODResultData;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n1$b0 implements Observer<Long> {
    final /* synthetic */ n1 a;
    final /* synthetic */ StartPlayVODResultData b;
    final /* synthetic */ int c;

    public void onError(Throwable th) {
        kotlin.jvm.internal.k.f(th, "e");
    }

    n1$b0(n1 n1Var, StartPlayVODResultData startPlayVODResultData, int i) {
        this.a = n1Var;
        this.b = startPlayVODResultData;
        this.c = i;
    }

    public void a(long j) {
        Disposable disposableWa = n1.wa(this.a);
        if (disposableWa != null) {
            disposableWa.dispose();
        }
        this.a.f3(this.b, this.c);
    }

    public void onComplete() {
        eb.p.a.b(32600);
        eb.z.a.p(true);
        this.a.f3(this.b, this.c);
    }

    public /* bridge */ /* synthetic */ void onNext(Object obj) {
        a(((Number) obj).longValue());
    }

    public void onSubscribe(Disposable disposable) {
        kotlin.jvm.internal.k.f(disposable, "d");
        n1.db(this.a, disposable);
    }
}
