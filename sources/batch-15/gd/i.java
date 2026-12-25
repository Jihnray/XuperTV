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
public final class i<T> extends gd.a implements zb.a {
    private final ObservableEmitter<T> b;
    private final Class<T> c;
    private final Scheduler d;
    private Disposable e;

    static final class a extends l implements ee.l<T, t> {
        final /* synthetic */ i<T> e;
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i<T> iVar, String str) {
            super(1);
            this.e = iVar;
            this.f = str;
        }

        public final void b(T t) {
            if (((i) this.e).b.isDisposed()) {
                return;
            }
            ((i) this.e).b.onNext(t);
            ((i) this.e).b.onComplete();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(obj);
            return t.a;
        }
    }

    static final class b extends l implements ee.l<Throwable, t> {
        final /* synthetic */ i<T> e;
        final /* synthetic */ String f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i<T> iVar, String str) {
            super(1);
            this.e = iVar;
            this.f = str;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            if (!((i) this.e).b.isDisposed()) {
                ((i) this.e).b.onError(th);
            }
            th.printStackTrace();
        }
    }

    public void a(String str, Object obj, String str2) {
        k.f(str, "event");
        k.f(obj, "data");
        k.f(str2, "app_ctx");
    }

    public void b(String str, int i, int i2, String str2, ByteBuffer byteBuffer, String str3) {
        k.f(str, "session");
        k.f(str2, "headers");
        k.f(str3, "data");
    }

    public i(ObservableEmitter<T> observableEmitter, Class<T> cls, Scheduler scheduler) {
        k.f(observableEmitter, "emitterParame");
        k.f(cls, "responseClass");
        k.f(scheduler, "originalScheduler");
        this.b = observableEmitter;
        this.c = cls;
        this.d = scheduler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ByteBuffer byteBuffer, i iVar, String str, ObservableEmitter observableEmitter) {
        k.f(iVar, "this$0");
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
                Object objD = iVar.d(strB, true, "unencrypted", iVar.c);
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

    public void c(final String str, int i, int i2, String str2, final ByteBuffer byteBuffer, String str3) {
        k.f(str, "session");
        k.f(str2, "headers");
        k.f(str3, "data");
        if (this.b.isDisposed()) {
            return;
        }
        if (i == 0 && i2 == 200) {
            if (byteBuffer == null) {
                this.b.onError(new IllegalArgumentException("body is null"));
                return;
            }
            Disposable disposable = this.e;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: gd.f
                public final void subscribe(ObservableEmitter observableEmitter) {
                    i.j(byteBuffer, this, str, observableEmitter);
                }
            }).subscribeOn(Schedulers.io()).observeOn(this.d);
            final a aVar = new a(this, str);
            Consumer consumer = new Consumer() { // from class: gd.g
                public final void accept(Object obj) {
                    i.k(aVar, obj);
                }
            };
            final b bVar = new b(this, str);
            this.e = observableObserveOn.subscribe(consumer, new Consumer() { // from class: gd.h
                public final void accept(Object obj) {
                    i.l(bVar, obj);
                }
            });
            return;
        }
        if (i2 != 200 && i == 0) {
            this.b.onError(new OwnHttpException(i2, "exception"));
            return;
        }
        gc.b bVar2 = gc.b.a;
        if (bVar2.j(i)) {
            this.b.onError(new PBException(i, "PB"));
            return;
        }
        if (bVar2.k(i)) {
            this.b.onError(new ConnectException());
        } else if (bVar2.l(i)) {
            this.b.onError(new SSLJniException(i, "SLL"));
        } else {
            this.b.onError(new OtherJniException(i, "exception"));
        }
    }

    public final void m() {
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
    }
}
