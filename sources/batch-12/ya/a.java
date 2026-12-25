package ya;

import com.request.bean.UserTokenInvalidEvent;
import eb.e0;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.k;
import re.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a<T> implements Observer<T> {
    private Disposable a;

    @Override // io.reactivex.Observer
    public void onComplete() {
    }

    @Override // io.reactivex.Observer
    public void onNext(T t) {
        k.f(t, "t");
    }

    public final Disposable a() {
        return this.a;
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        k.f(th, "e");
        b(th);
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        k.f(disposable, "d");
        this.a = disposable;
        e0 e0Var = e0.a;
        if (e0Var.q() == 0 || e0Var.q() > System.currentTimeMillis()) {
            return;
        }
        c.d().m(new UserTokenInvalidEvent());
        disposable.dispose();
    }

    private final void b(Throwable th) {
        try {
            th.printStackTrace();
        } catch (Throwable unused) {
        }
    }
}
