package g1;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j {
    public static final b c = new b(null);
    private static final td.f<j> d = td.g.a(a.e);
    private Disposable a;
    private final String b;

    static final class a extends l implements ee.a<j> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final j invoke() {
            return new j(null);
        }
    }

    public interface c {
        void a();
    }

    public static final class d implements Observer<Long> {
        final /* synthetic */ c b;

        public void onComplete() {
        }

        public void onError(Throwable e) {
            k.f(e, "e");
        }

        d(c cVar) {
            this.b = cVar;
        }

        public void a(long j2) {
            c cVar = this.b;
            if (cVar != null) {
                cVar.a();
            }
        }

        public /* bridge */ /* synthetic */ void onNext(Object obj) {
            a(((Number) obj).longValue());
        }

        public void onSubscribe(Disposable disposable) {
            k.f(disposable, "disposable");
            j.this.a = disposable;
        }
    }

    public /* synthetic */ j(kotlin.jvm.internal.g gVar) {
        this();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final j a() {
            return (j) j.d.getValue();
        }
    }

    private j() {
        this.b = j.class.getSimpleName();
    }

    public final void c() {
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

    public final void d(long j2, long j8, c cVar) {
        Observable.interval(j2, j8, TimeUnit.SECONDS).compose(v2.f.c()).safeSubscribe(new d(cVar));
    }
}
