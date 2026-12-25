package kd;

import android.os.Looper;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class g {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class f<T> implements ObservableTransformer<T, T> {
        f() {
        }

        public ObservableSource<T> apply(Observable<T> observable) {
            return observable;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements ObservableTransformer<T, T> {
        a() {
        }

        public ObservableSource<T> apply(Observable<T> observable) {
            return observable.subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> implements ObservableTransformer<T, T> {
        b() {
        }

        public ObservableSource<T> apply(Observable<T> observable) {
            return observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> implements ObservableTransformer<T, T> {
        c() {
        }

        public ObservableSource<T> apply(Observable<T> observable) {
            return observable.subscribeOn(Schedulers.io());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> implements ObservableTransformer<T, T> {
        d() {
        }

        public ObservableSource<T> apply(Observable<T> observable) {
            return observable.observeOn(Schedulers.io());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class e<T> implements ObservableTransformer<T, T> {
        e() {
        }

        public ObservableSource<T> apply(Observable<T> observable) {
            return observable.observeOn(AndroidSchedulers.mainThread());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: kd.g$g, reason: collision with other inner class name */
    class C0004g<T> implements ObservableTransformer<T, T> {
        C0004g() {
        }

        public ObservableSource<T> apply(Observable<T> observable) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                return observable.subscribeOn(Schedulers.io());
            }
            return observable;
        }
    }

    public static <T> ObservableTransformer<T, T> a() {
        return new a();
    }

    public static <T> ObservableTransformer<T, T> b() {
        return new b();
    }

    public static <T> ObservableTransformer<T, T> c() {
        return new c();
    }

    public static <T> ObservableTransformer<T, T> d() {
        return new f();
    }

    public static <T> ObservableTransformer<T, T> e() {
        return new d();
    }

    public static <T> ObservableTransformer<T, T> f() {
        return new e();
    }

    public static <T> ObservableTransformer<T, T> g() {
        return new C0004g();
    }
}
