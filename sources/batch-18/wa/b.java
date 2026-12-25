package wa;

import android.text.TextUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    public static final int h(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static final <R> Observable<R> a(Observable<R> observable, ic.b<R> bVar) {
        k.f(observable, "<this>");
        if (bVar == null) {
            return observable;
        }
        Observable<R> observableCompose = observable.compose(bVar);
        k.e(observableCompose, "{\n        this.compose(life)\n    }");
        return observableCompose;
    }

    public static final void b(Disposable disposable) {
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        disposable.dispose();
    }

    public static final <T> boolean d(List<? extends T> list) {
        return list == null || list.isEmpty();
    }

    public static final <S, T> boolean e(Map<S, ? extends T> map) {
        return map == null || map.isEmpty();
    }

    public static final <T> boolean g(List<? extends T> list) {
        return list != null && (list.isEmpty() ^ true);
    }

    public static final long i(String str) {
        if (str == null) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static final boolean c(String str) {
        return TextUtils.isEmpty(str);
    }

    public static final boolean f(String str) {
        return !TextUtils.isEmpty(str);
    }
}
