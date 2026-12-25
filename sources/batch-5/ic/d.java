package ic;

import io.reactivex.Observable;
import io.reactivex.functions.Function;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {
    @Nonnull
    @CheckReturnValue
    public static <T, R> b<T> a(@Nonnull Observable<R> observable) {
        return new b<>(observable);
    }

    @Nonnull
    @CheckReturnValue
    public static <T, R> b<T> b(@Nonnull Observable<R> observable, @Nonnull Function<R, R> function) {
        lc.a.a(observable, "lifecycle == null");
        lc.a.a(function, "correspondingEvents == null");
        return a(d(observable.share(), function));
    }

    @Nonnull
    @CheckReturnValue
    public static <T, R> b<T> c(@Nonnull Observable<R> observable, @Nonnull R r) {
        lc.a.a(observable, "lifecycle == null");
        lc.a.a(r, "event == null");
        return a(e(observable, r));
    }

    private static <R> Observable<Boolean> d(Observable<R> observable, Function<R, R> function) {
        return Observable.combineLatest(observable.take(1L).map(function), observable.skip(1L), new b()).onErrorReturn(a.a).filter(a.b);
    }

    private static <R> Observable<R> e(Observable<R> observable, R r) {
        return observable.filter(new a(r));
    }
}
