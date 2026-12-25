package df;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class f<T> extends Observable<e<T>> {
    private final Observable<Response<T>> a;

    private static class a<R> implements Observer<Response<R>> {
        private final Observer<? super e<R>> a;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(Response<R> response) {
            this.a.onNext(e.b(response));
        }

        public void onComplete() {
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            try {
                this.a.onNext(e.a(th));
                this.a.onComplete();
            } catch (Throwable th2) {
                try {
                    this.a.onError(th2);
                } catch (Throwable th3) {
                    Exceptions.throwIfFatal(th3);
                    RxJavaPlugins.onError(new CompositeException(new Throwable[]{th2, th3}));
                }
            }
        }

        public void onSubscribe(Disposable disposable) {
            this.a.onSubscribe(disposable);
        }

        a(Observer<? super e<R>> observer) {
            this.a = observer;
        }
    }

    @Override // io.reactivex.Observable
    protected void subscribeActual(Observer<? super e<T>> observer) {
        this.a.subscribe(new a(observer));
    }

    f(Observable<Response<T>> observable) {
        this.a = observable;
    }
}
