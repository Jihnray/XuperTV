package gd;

import com.dcs.bean.OtherJniException;
import com.dcs.bean.OwnHttpException;
import com.dcs.bean.PBException;
import com.dcs.bean.SSLJniException;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.net.ConnectException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e<T> extends gd.a implements zb.a {
    private final ObservableEmitter<T> b;
    private final boolean c;
    private final String d;
    private final Class<T> e;
    private final Scheduler f;
    private Disposable g;

    static final class a extends l implements ee.l<T, t> {
        final /* synthetic */ e<T> e;
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e<T> eVar, String str) {
            super(1);
            this.e = eVar;
            this.f = str;
        }

        public final void b(T t) {
            if (((e) this.e).b.isDisposed()) {
                return;
            }
            ((e) this.e).b.onNext(t);
            ((e) this.e).b.onComplete();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(obj);
            return t.a;
        }
    }

    static final class b extends l implements ee.l<Throwable, t> {
        final /* synthetic */ e<T> e;
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e<T> eVar, String str) {
            super(1);
            this.e = eVar;
            this.f = str;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            if (!((e) this.e).b.isDisposed()) {
                ((e) this.e).b.onError(th);
            }
            th.printStackTrace();
        }
    }

    public void a(String str, Object obj, String str2) {
        k.f(str, "event");
        k.f(obj, "data");
        k.f(str2, "app_ctx");
    }

    public e(ObservableEmitter<T> observableEmitter, boolean z, String str, Class<T> cls, Scheduler scheduler) {
        k.f(observableEmitter, "emitterParame");
        k.f(str, "decryptType");
        k.f(cls, "responseClass");
        k.f(scheduler, "originalScheduler");
        this.b = observableEmitter;
        this.c = z;
        this.d = str;
        this.e = cls;
        this.f = scheduler;
    }

    private final void i(final String str, int i, int i2, final ByteBuffer byteBuffer) {
        if (i == 0 && i2 == 200) {
            if (byteBuffer == null) {
                this.b.onError(new IllegalArgumentException("body is null"));
                return;
            }
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: gd.b
                public final void subscribe(ObservableEmitter observableEmitter) {
                    e.j(byteBuffer, this, str, observableEmitter);
                }
            }).subscribeOn(Schedulers.io()).observeOn(this.f);
            final a aVar = new a(this, str);
            Consumer consumer = new Consumer() { // from class: gd.c
                public final void accept(Object obj) {
                    e.k(aVar, obj);
                }
            };
            final b bVar = new b(this, str);
            this.g = observableObserveOn.subscribe(consumer, new Consumer() { // from class: gd.d
                public final void accept(Object obj) {
                    e.l(bVar, obj);
                }
            });
            return;
        }
        gc.b bVar2 = gc.b.a;
        if (bVar2.j(i)) {
            this.b.onError(new PBException(i, "PB"));
            return;
        }
        if (bVar2.k(i)) {
            this.b.onError(new ConnectException());
            return;
        }
        if (bVar2.l(i)) {
            this.b.onError(new SSLJniException(i, "SLL"));
        } else if (i != 0) {
            this.b.onError(new OtherJniException(i, "exception"));
        } else {
            this.b.onError(new OwnHttpException(i2, "exception"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ByteBuffer byteBuffer, e eVar, String str, ObservableEmitter observableEmitter) {
        k.f(eVar, "this$0");
        k.f(str, "$session");
        k.f(observableEmitter, "emitter");
        try {
            String strB = c3.c.a.b(byteBuffer);
            if (strB == null || strB.length() == 0) {
                if (observableEmitter.isDisposed()) {
                    return;
                }
                observableEmitter.onError(new IllegalArgumentException("ByteBufferToString is null"));
            } else {
                Object objD = eVar.d(strB, eVar.c, eVar.d, eVar.e);
                if (observableEmitter.isDisposed()) {
                    return;
                }
                observableEmitter.onNext(objD);
                observableEmitter.onComplete();
            }
        } catch (Exception e) {
            if (!observableEmitter.isDisposed()) {
                observableEmitter.onError(e);
            }
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public void b(String str, int i, int i2, String str2, ByteBuffer byteBuffer, String str3) {
        k.f(str, "session");
        k.f(str2, "headers");
        k.f(str3, "data");
        if (this.b.isDisposed()) {
            return;
        }
        i(str, i, i2, byteBuffer);
    }

    public void c(String str, int i, int i2, String str2, ByteBuffer byteBuffer, String str3) {
        k.f(str, "session");
        k.f(str2, "headers");
        k.f(str3, "data");
        if (this.b.isDisposed()) {
            return;
        }
        i(str, i, i2, byteBuffer);
    }

    public final void n() {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = null;
    }
}
