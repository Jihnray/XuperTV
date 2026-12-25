package df;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c<T> extends Observable<Response<T>> {
    private final Call<T> a;

    private static final class a implements Disposable {
        private final Call<?> a;
        private volatile boolean b;

        public void dispose() {
            this.b = true;
            this.a.cancel();
        }

        public boolean isDisposed() {
            return this.b;
        }

        a(Call<?> call) {
            this.a = call;
        }
    }

    @Override // io.reactivex.Observable
    protected void subscribeActual(Observer<? super Response<T>> observer) {
        Throwable th;
        boolean z;
        Call callClone = this.a.clone();
        a aVar = new a(callClone);
        observer.onSubscribe(aVar);
        if (aVar.isDisposed()) {
            return;
        }
        try {
            Object objExecute = callClone.execute();
            if (!aVar.isDisposed()) {
                observer.onNext(objExecute);
            }
            if (aVar.isDisposed()) {
                return;
            }
            try {
                observer.onComplete();
            } catch (Throwable th2) {
                th = th2;
                z = true;
                Exceptions.throwIfFatal(th);
                if (z) {
                    RxJavaPlugins.onError(th);
                    return;
                }
                if (aVar.isDisposed()) {
                    return;
                }
                try {
                    observer.onError(th);
                } catch (Throwable th3) {
                    Exceptions.throwIfFatal(th3);
                    RxJavaPlugins.onError(new CompositeException(new Throwable[]{th, th3}));
                }
            }
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }

    c(Call<T> call) {
        this.a = call;
    }
}
