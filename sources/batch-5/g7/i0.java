package g7;

import com.live.db.ReservationList;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i0 {
    public static final i0 a;
    private static final String b;
    private static d0 c;
    private static Disposable d;

    static final class a extends kotlin.jvm.internal.l implements ee.l<ArrayList<ReservationList>, ObservableSource<? extends ArrayList<ReservationList>>> {
        public static final a e = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ObservableSource<? extends ArrayList<ReservationList>> invoke(ArrayList<ReservationList> it) {
            kotlin.jvm.internal.k.f(it, "it");
            if (wa.b.d(it)) {
                return Observable.just(new ArrayList());
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(it.get(0));
            long jLongValue = (m2.d.n(it.get(0).getDate() + ' ' + it.get(0).getStartTime(), "yyyy-MM-dd HH:mm").longValue() - System.currentTimeMillis()) / ((long) 1000);
            if (jLongValue <= 0) {
                jLongValue = 0;
            }
            return Observable.just(arrayList).delay(jLongValue, TimeUnit.SECONDS);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<ArrayList<ReservationList>, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }

        public final void b(ArrayList<ReservationList> arrayList) {
            if (wa.b.d(arrayList)) {
                return;
            }
            arrayList.get(0).setNotified(1);
            v vVar = v.a;
            ReservationList reservationList = arrayList.get(0);
            kotlin.jvm.internal.k.e(reservationList, "it[0]");
            vVar.D0(reservationList);
            d0 d0Var = i0.c;
            if (d0Var != null) {
                ReservationList reservationList2 = arrayList.get(0);
                kotlin.jvm.internal.k.e(reservationList2, "it[0]");
                d0Var.a(reservationList2);
            }
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    private i0() {
    }

    public final void f() {
        c = null;
    }

    static {
        i0 i0Var = new i0();
        a = i0Var;
        b = i0Var.getClass().getSimpleName();
    }

    private final void g() {
        Disposable disposable = d;
        if (disposable != null) {
            wa.b.b(disposable);
        }
        d = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ObservableEmitter it) {
        kotlin.jvm.internal.k.f(it, "it");
        it.onNext(v.a.c0());
        it.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource k(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        return (ObservableSource) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(ee.l tmp0, Object obj) {
        kotlin.jvm.internal.k.f(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void h(d0 callback) {
        kotlin.jvm.internal.k.f(callback, "callback");
        c = callback;
        if (f.a.A()) {
            i();
        }
    }

    public final void i() {
        g();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: g7.e0
            public final void subscribe(ObservableEmitter observableEmitter) {
                i0.j(observableEmitter);
            }
        });
        final a aVar = a.e;
        Observable observableCompose = observableCreate.flatMap(new Function() { // from class: g7.f0
            public final Object apply(Object obj) {
                return i0.k(aVar, obj);
            }
        }).compose(v2.f.b());
        final b bVar = b.e;
        Consumer consumer = new Consumer() { // from class: g7.g0
            public final void accept(Object obj) {
                i0.l(bVar, obj);
            }
        };
        final c cVar = c.e;
        d = observableCompose.subscribe(consumer, new Consumer() { // from class: g7.h0
            public final void accept(Object obj) {
                i0.m(cVar, obj);
            }
        });
    }
}
