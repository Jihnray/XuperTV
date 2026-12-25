package a1;

import c3.k;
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
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d<T> implements zb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ObservableEmitter<T> f10a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Scheduler f11b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final td.f f12c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Disposable f13d;

    static final class a extends l implements ee.a<String> {
        public static final a e = new a();

        a() {
            super(0);
        }

        @Override // ee.a
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return k.a.f();
        }
    }

    static final class b extends l implements ee.l<T, t> {
        final /* synthetic */ d<T> e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f14f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d<T> dVar, String str) {
            super(1);
            this.e = dVar;
            this.f14f = str;
        }

        public final void b(T t2) {
            if (((d) this.e).f10a.isDisposed()) {
                return;
            }
            ((d) this.e).f10a.onNext(t2);
            ((d) this.e).f10a.onComplete();
        }

        @Override // ee.l
        public /* bridge */ /* synthetic */ t invoke(Object obj) {
            b(obj);
            return t.a;
        }
    }

    static final class c extends l implements ee.l<Throwable, t> {
        final /* synthetic */ d<T> e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f15f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f16g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f17h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(d<T> dVar, String str, int i, int i2) {
            super(1);
            this.e = dVar;
            this.f15f = str;
            this.f16g = i;
            this.f17h = i2;
        }

        @Override // ee.l
        public /* bridge */ /* synthetic */ t invoke(Throwable th) {
            invoke2(th);
            return t.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            th.printStackTrace();
            if (this.f16g != 200 || this.f17h != 0) {
                try {
                    ec.b bVarE = ec.l.a.e();
                    if (bVarE != null) {
                        bVarE.a(y0.a.c + y0.a.a, this.f16g, this.f17h);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (((d) this.e).f10a.isDisposed()) {
                return;
            }
            ((d) this.e).f10a.onError(th);
        }
    }

    @Override // zb.a
    public void a(String str, Object obj, String str2) {
        kotlin.jvm.internal.k.f(str, "event");
        kotlin.jvm.internal.k.f(obj, "data");
        kotlin.jvm.internal.k.f(str2, "app_ctx");
    }

    @Override // zb.a
    public void c(String str, int i, int i2, String str2, ByteBuffer byteBuffer, String str3) {
        kotlin.jvm.internal.k.f(str, "session");
        kotlin.jvm.internal.k.f(str2, "headers");
        kotlin.jvm.internal.k.f(str3, "data");
    }

    public d(ObservableEmitter<T> observableEmitter, Scheduler scheduler) {
        kotlin.jvm.internal.k.f(observableEmitter, "emitterParame");
        kotlin.jvm.internal.k.f(scheduler, "originalScheduler");
        this.f10a = observableEmitter;
        this.f11b = scheduler;
        this.f12c = td.g.a(a.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(int i, int i2, d dVar, String str, ByteBuffer byteBuffer, String str2, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(dVar, "this$0");
        kotlin.jvm.internal.k.f(str, "$session");
        kotlin.jvm.internal.k.f(str2, "$headers");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        if (i == 0 && i2 == 200) {
            try {
                e1.a aVar = new e1.a();
                String strK = dVar.k(str2, "reportClock");
                if (strK == null) {
                    strK = "10";
                }
                aVar.e(byteBuffer != null ? c3.c.a.b(byteBuffer) : null);
                aVar.d(strK.length() == 0 ? g1.a.a.c() : Long.parseLong(strK));
                if (observableEmitter.isDisposed()) {
                    return;
                }
                observableEmitter.onNext(aVar);
                observableEmitter.onComplete();
                return;
            } catch (Exception e) {
                if (!observableEmitter.isDisposed()) {
                    observableEmitter.onError(e);
                }
                e.printStackTrace();
                return;
            }
        }
        gc.b bVar = gc.b.a;
        if (bVar.j(i)) {
            if (observableEmitter.isDisposed()) {
                return;
            }
            observableEmitter.onError(new PBException(i, "PB"));
            return;
        }
        if (bVar.k(i)) {
            if (observableEmitter.isDisposed()) {
                return;
            }
            observableEmitter.onError(new ConnectException());
        } else if (bVar.l(i)) {
            if (observableEmitter.isDisposed()) {
                return;
            }
            observableEmitter.onError(new SSLJniException(i, "SSLJniException"));
        } else if (i != 0) {
            if (observableEmitter.isDisposed()) {
                return;
            }
            observableEmitter.onError(new OtherJniException(i, "OtherJniException"));
        } else {
            if (observableEmitter.isDisposed()) {
                return;
            }
            observableEmitter.onError(new OwnHttpException(i2, "OwnHttpException"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @Override // zb.a
    public void b(final String str, final int i, final int i2, final String str2, final ByteBuffer byteBuffer, String str3) {
        kotlin.jvm.internal.k.f(str, "session");
        kotlin.jvm.internal.k.f(str2, "headers");
        kotlin.jvm.internal.k.f(str3, "data");
        if (this.f10a.isDisposed()) {
            return;
        }
        Disposable disposable = this.f13d;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: a1.a
            public final void subscribe(ObservableEmitter observableEmitter) {
                d.h(i, i2, this, str, byteBuffer, str2, observableEmitter);
            }
        }).subscribeOn(Schedulers.io()).observeOn(this.f11b);
        final b bVar = new b(this, str);
        Consumer consumer = new Consumer() { // from class: a1.b
            public final void accept(Object obj) {
                d.i(bVar, obj);
            }
        };
        final c cVar = new c(this, str, i2, i);
        this.f13d = observableObserveOn.subscribe(consumer, new Consumer() { // from class: a1.c
            public final void accept(Object obj) {
                d.j(cVar, obj);
            }
        });
    }

    public final void l() {
        Disposable disposable = this.f13d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f13d = null;
    }

    private final String k(String str, String str2) {
        boolean z2;
        int i;
        int length = str2.length();
        int length2 = str.length();
        int i2 = 0;
        while (i2 < length2) {
            while (i2 < length2 && me.a.c(str.charAt(i2))) {
                i2++;
            }
            if (i2 < length2) {
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        int i4 = i2 + i3;
                        if (i4 < length2 && Character.toLowerCase(str.charAt(i4)) == Character.toLowerCase(str2.charAt(i3))) {
                            i3++;
                        } else {
                            z2 = false;
                            break;
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                }
                if (z2 && (i = i2 + length) < length2 && str.charAt(i) == ':') {
                    int i5 = i + 1;
                    while (i5 < length2 && me.a.c(str.charAt(i5))) {
                        i5++;
                    }
                    int i6 = i5;
                    while (i6 < length2 && str.charAt(i6) != '\n' && str.charAt(i6) != '\r') {
                        i6++;
                    }
                    String strSubstring = str.substring(i5, i6);
                    kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return strSubstring;
                }
                while (i2 < length2 && str.charAt(i2) != '\n' && str.charAt(i2) != '\r') {
                    i2++;
                }
                while (i2 < length2 && (str.charAt(i2) == '\n' || str.charAt(i2) == '\r')) {
                    i2++;
                }
            } else {
                return "";
            }
        }
        return "";
    }
}
