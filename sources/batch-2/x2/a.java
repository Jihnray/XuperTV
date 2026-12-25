package x2;

import com.dcs.bean.OwnHttpException;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a<T, R> implements Function<T, R> {
    private int a = 200;

    public abstract R a(T t);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.functions.Function
    public R apply(T t) {
        b((Throwable) t);
        return a(t);
    }

    private void b(Throwable th) {
        if (th == null || !(th instanceof OwnHttpException)) {
            this.a = -1;
        } else {
            this.a = ((OwnHttpException) th).code();
        }
    }
}
