package jd;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Function;
import kd.g;
import kotlin.jvm.internal.k;
import okhttp3.Dns;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c {
    public static final c a = new c();
    private static Dns b;
    private static ee.a<? extends Dns> c;

    private c() {
    }

    public final <T, R> Observable<R> a(T t, Function<? super T, ? extends ObservableSource<? extends R>> function, String str) {
        k.f(function, "func");
        k.f(str, "schedulerType");
        Observable<R> observableCompose = Observable.just(t).flatMap(function).compose(d(str));
        k.e(observableCompose, "just(bean)\n            .…tSchedule(schedulerType))");
        return observableCompose;
    }

    public final <T, R> Observable<R> b(T t, Function<? super T, ? extends ObservableSource<? extends R>> function) {
        k.f(function, "func");
        Observable<R> observableCompose = Observable.just(t).flatMap(function).compose(g.b());
        k.e(observableCompose, "just(bean)\n            .…chedulerHelper.io2main())");
        return observableCompose;
    }

    public final Dns c() {
        if (b == null) {
            ee.a<? extends Dns> aVar = c;
            b = aVar != null ? (Dns) aVar.invoke() : null;
        }
        Dns dns = b;
        if (dns != null) {
            return dns;
        }
        Dns dns2 = Dns.SYSTEM;
        k.e(dns2, "SYSTEM");
        return dns2;
    }

    public final void e(ee.a<? extends Dns> aVar) {
        k.f(aVar, "callback");
        c = aVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final <T> ObservableTransformer<T, T> d(String str) {
        switch (str.hashCode()) {
            case -1160964220:
                if (str.equals("computation2main")) {
                    ObservableTransformer<T, T> observableTransformerA = g.a();
                    k.e(observableTransformerA, "{\n                RxSche…tion2main()\n            }");
                    return observableTransformerA;
                }
                break;
            case -190711692:
                if (str.equals("observeOnMain")) {
                    ObservableTransformer<T, T> observableTransformerF = g.f();
                    k.e(observableTransformerF, "{\n                RxSche…rveOnMain()\n            }");
                    return observableTransformerF;
                }
                break;
            case 82086110:
                if (str.equals("ioSchedulers")) {
                    ObservableTransformer<T, T> observableTransformerC = g.c();
                    k.e(observableTransformerC, "{\n                RxSche…chedulers()\n            }");
                    return observableTransformerC;
                }
                break;
            case 124940961:
                if (str.equals("observeOnIo")) {
                    ObservableTransformer<T, T> observableTransformerE = g.e();
                    k.e(observableTransformerE, "{\n                RxSche…serveOnIo()\n            }");
                    return observableTransformerE;
                }
                break;
            case 635692825:
                if (str.equals("syncIoSchedulers")) {
                    ObservableTransformer<T, T> observableTransformerG = g.g();
                    k.e(observableTransformerG, "{\n                RxSche…chedulers()\n            }");
                    return observableTransformerG;
                }
                break;
            case 1925961605:
                if (str.equals("io2main")) {
                    ObservableTransformer<T, T> observableTransformerB = g.b();
                    k.e(observableTransformerB, "{\n                RxSche…r.io2main()\n            }");
                    return observableTransformerB;
                }
                break;
        }
        ObservableTransformer<T, T> observableTransformerD = g.d();
        k.e(observableTransformerD, "{\n                RxSche…r.nothing()\n            }");
        return observableTransformerD;
    }
}
