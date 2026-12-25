package df;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a<T> extends Observable<T> {
    private final Observable<Response<T>> a;

    /* JADX INFO: renamed from: df.a$a, reason: collision with other inner class name */
    private static class C0006a<R> implements Observer<Response<R>> {
        private final Observer<? super R> a;
        private boolean b;

        public void onComplete() {
            if (this.b) {
                return;
            }
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            if (!this.b) {
                this.a.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            RxJavaPlugins.onError(assertionError);
        }

        public void onSubscribe(Disposable disposable) {
            this.a.onSubscribe(disposable);
        }

        C0006a(Observer<? super R> observer) {
            this.a = observer;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(Response<R> response) {
            if (response.d()) {
                this.a.onNext(response.a());
                return;
            }
            this.b = true;
            d dVar = new d(response);
            try {
                this.a.onError(dVar);
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                RxJavaPlugins.onError(new CompositeException(new Throwable[]{dVar, th}));
            }
        }
    }

    @Override // io.reactivex.Observable
    protected void subscribeActual(Observer<? super T> observer) {
        this.a.subscribe(new C0006a(observer));
    }

    a(Observable<Response<T>> observable) {
        this.a = observable;
    }
}
