package cc;

import android.util.Log;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {
    private Disposable a;
    private final String b = "RxTimerUtil";

    static final class b extends l implements ee.l<Long, String> {
        final /* synthetic */ ee.a<String> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ee.a<String> aVar) {
            super(1);
            this.e = aVar;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke(Long l) {
            k.f(l, "it");
            return (String) this.e.invoke();
        }
    }

    public static final class c implements Observer<String> {
        final /* synthetic */ a b;

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            k.f(th, "e");
        }

        c(a aVar) {
            this.b = aVar;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(String str) {
            k.f(str, "programData");
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(str);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Log.d(f.this.b, "onComplete");
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            k.f(disposable, "disposable");
            f.this.a = disposable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    public final void d() {
        Disposable disposable = this.a;
        boolean z = false;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        }
        if (z) {
            Disposable disposable2 = this.a;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Log.d(this.b, "cancel");
        }
        this.a = null;
    }

    public final void e(long j, ee.a<String> aVar, a aVar2) {
        k.f(aVar, "subscribe");
        Observable observableInterval = Observable.interval(j, TimeUnit.SECONDS);
        final b bVar = new b(aVar);
        observableInterval.map(new Function() { // from class: cc.e
            public final Object apply(Object obj) {
                return f.f(bVar, obj);
            }
        }).compose(d.a()).subscribe(new c(aVar2));
    }
}
