package ca;

import android.app.Activity;
import android.content.Context;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h {
    public static final b j = new b(null);
    private static final td.f<h> k = td.g.b(td.j.a, a.e);
    private final String a;
    private final long b;
    private ia.a c;
    private boolean d;
    private Activity e;
    private final long f;
    private Disposable g;
    private Disposable h;
    private long i;

    static final class a extends kotlin.jvm.internal.l implements ee.a<h> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final h invoke() {
            return new h(null);
        }
    }

    public static final class c implements ia.a.InterfaceC0007a {
        c() {
        }

        @Override // ia.a.InterfaceC0007a
        public void a() {
            Disposable disposable;
            boolean z = false;
            h.this.d = false;
            Disposable disposable2 = h.this.h;
            if (disposable2 != null && !disposable2.isDisposed()) {
                z = true;
            }
            if (z && (disposable = h.this.h) != null) {
                disposable.dispose();
            }
            h.this.h = null;
            ia.a aVar = h.this.c;
            if (aVar != null) {
                aVar.dismiss();
            }
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Long, Long> {
        d() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Long invoke(Long l) {
            kotlin.jvm.internal.k.f(l, "aLong");
            return Long.valueOf(h.this.f - l.longValue());
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Disposable, td.t> {
        e() {
            super(1);
        }

        public final void b(Disposable disposable) {
            h.this.h = disposable;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Disposable) obj);
            return td.t.a;
        }
    }

    public static final class f implements Observer<Long> {
        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
        }

        f() {
        }

        public void a(long j) {
            ia.a aVar;
            h.this.i = j;
            ia.a aVar2 = h.this.c;
            boolean z = false;
            if (aVar2 != null && aVar2.isShowing()) {
                z = true;
            }
            if (!z || (aVar = h.this.c) == null) {
                return;
            }
            aVar.a(String.valueOf(h.this.i));
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (h.this.d) {
                try {
                    ia.a aVar = h.this.c;
                    if (aVar != null) {
                        aVar.dismiss();
                    }
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                }
                h.this.w();
                v2.e.a("at");
                l9.e eVar = l9.e.a;
                ua.c.a aVar2 = ua.c.b;
                Context contextA = aVar2.a();
                String strH = m2.c.h(aVar2.a());
                kotlin.jvm.internal.k.e(strH, "getPackageName(\n        …         BaseApp.context)");
                l9.e.f(eVar, contextA, strH, false, false, 12, null);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            th.printStackTrace();
        }

        @Override // io.reactivex.Observer
        public /* bridge */ /* synthetic */ void onNext(Long l) {
            a(l.longValue());
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        g() {
            super(1);
        }

        public final void b(Long l) {
            Activity activity = h.this.e;
            boolean z = false;
            if (activity != null && activity.isFinishing()) {
                z = true;
            }
            if (z) {
                return;
            }
            h.this.p();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return td.t.a;
        }
    }

    /* JADX INFO: renamed from: ca.h$h, reason: collision with other inner class name */
    static final class C0000h extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final C0000h e = new C0000h();

        C0000h() {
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

    public /* synthetic */ h(kotlin.jvm.internal.g gVar) {
        this();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final h a() {
            return (h) h.k.getValue();
        }
    }

    private h() {
        this.a = h.class.getSimpleName();
        this.b = 14400L;
        this.d = true;
        this.f = 60L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        ia.a aVar = this.c;
        if (aVar != null || this.e == null) {
            boolean z = false;
            if (aVar != null && aVar.isShowing()) {
                z = true;
            }
            if (z) {
                return;
            }
        } else {
            Activity activity = this.e;
            kotlin.jvm.internal.k.c(activity);
            this.c = new ia.a(activity);
        }
        this.d = true;
        ia.a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.b(new c());
        }
        ia.a aVar3 = this.c;
        if (aVar3 != null) {
            aVar3.show();
        }
        q();
    }

    private final void q() {
        Observable observableSubscribeOn = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(this.f).subscribeOn(Schedulers.computation());
        final d dVar = new d();
        Observable observableObserveOn = observableSubscribeOn.map(new Function() { // from class: ca.f
            public final Object apply(Object obj) {
                return h.r(dVar, obj);
            }
        }).observeOn(AndroidSchedulers.mainThread());
        final e eVar = new e();
        observableObserveOn.doOnSubscribe(new Consumer() { // from class: ca.g
            public final void accept(Object obj) {
                h.s(eVar, obj);
            }
        }).subscribe(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long r(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Long) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f */
    public final void t(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "activity");
        b9.a aVar = b9.a.a;
        b9.a.e(aVar, null, 1, null);
        this.e = activity;
        Disposable disposable = this.g;
        if (disposable != null) {
            boolean z = false;
            if (disposable != null && disposable.isDisposed()) {
                z = true;
            }
            if (z) {
                long j2 = this.b;
                Observable observableObserveOn = Observable.interval(j2, j2, TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
                final g gVar = new g();
                Consumer consumer = new Consumer() { // from class: ca.d
                    public final void accept(Object obj) {
                        h.u(gVar, obj);
                    }
                };
                final C0000h c0000h = C0000h.e;
                this.g = observableObserveOn.subscribe(consumer, new Consumer() { // from class: ca.e
                    public final void accept(Object obj) {
                        h.v(c0000h, obj);
                    }
                });
            }
        } else {
            long j3 = this.b;
            Observable observableObserveOn2 = Observable.interval(j3, j3, TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
            final ee.l gVar2 = new g();
            Consumer consumer2 = new Consumer() { // from class: ca.d
                public final void accept(Object obj) {
                    h.u(gVar2, obj);
                }
            };
            final ee.l c0000h2 = C0000h.e;
            this.g = observableObserveOn2.subscribe(consumer2, new Consumer() { // from class: ca.e
                public final void accept(Object obj) {
                    h.v(c0000h2, obj);
                }
            });
        }
        b9.a.c(aVar, null, 1, null);
    }

    public final void w() {
        Disposable disposable;
        Disposable disposable2;
        Disposable disposable3 = this.g;
        if (((disposable3 == null || disposable3.isDisposed()) ? false : true) && (disposable2 = this.g) != null) {
            disposable2.dispose();
        }
        this.g = null;
        Disposable disposable4 = this.h;
        if (((disposable4 == null || disposable4.isDisposed()) ? false : true) && (disposable = this.h) != null) {
            disposable.dispose();
        }
        this.h = null;
    }
}
