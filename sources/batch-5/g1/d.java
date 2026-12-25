package g1;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    public static final b c = new b(null);
    private static final td.f<d> d = td.g.a(a.e);
    private Disposable a;
    private final String b;

    static final class a extends l implements ee.a<d> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final d invoke() {
            return new d(null);
        }
    }

    public interface c {
        void a();
    }

    /* JADX INFO: renamed from: g1.d$d, reason: collision with other inner class name */
    public static final class C0003d implements Observer<String> {
        final /* synthetic */ c b;

        public void onComplete() {
        }

        public void onError(Throwable e) {
            k.f(e, "e");
        }

        C0003d(c cVar) {
            this.b = cVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(String s) {
            c cVar;
            k.f(s, "s");
            Disposable disposable = d.this.a;
            boolean z = false;
            if (disposable != null && !disposable.isDisposed()) {
                z = true;
            }
            if (!z || (cVar = this.b) == null) {
                return;
            }
            cVar.a();
        }

        public void onSubscribe(Disposable d) {
            k.f(d, "d");
            d.this.a = d;
        }
    }

    public /* synthetic */ d(kotlin.jvm.internal.g gVar) {
        this();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final d a() {
            return (d) d.d.getValue();
        }
    }

    private d() {
        this.b = d.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(ObservableEmitter emitter) {
        k.f(emitter, "emitter");
        emitter.onNext("insert");
        emitter.onComplete();
    }

    public final void e() {
        Disposable disposable;
        Disposable disposable2 = this.a;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (!z || (disposable = this.a) == null) {
            return;
        }
        disposable.dispose();
    }

    public final void f(c cVar) {
        Observable.create(new ObservableOnSubscribe() { // from class: g1.c
            public final void subscribe(ObservableEmitter observableEmitter) {
                d.g(observableEmitter);
            }
        }).compose(v2.f.c()).subscribe(new C0003d(cVar));
    }
}
