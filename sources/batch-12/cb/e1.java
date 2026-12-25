package cb;

import core.request.result.HearBeatResultData;
import core.request.result.HeartBeatResult;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e1 extends j<va.u0> {
    private final String b;
    private long c;
    private Disposable d;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Long, Boolean> {
        final /* synthetic */ boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z) {
            super(1);
            this.e = z;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(Long l) {
            kotlin.jvm.internal.k.f(l, "it");
            return Boolean.valueOf(l.longValue() == 0 && this.e);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Long, ObservableSource<? extends HeartBeatResult>> {
        public static final b e = new b();

        b() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ObservableSource<? extends HeartBeatResult> invoke(Long l) {
            kotlin.jvm.internal.k.f(l, "it");
            return db.f.f.a().k0();
        }
    }

    public static final class c extends ya.a<HeartBeatResult> {
        c() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(HeartBeatResult heartBeatResult) {
            String userToken;
            kotlin.jvm.internal.k.f(heartBeatResult, "t");
            super.onNext(heartBeatResult);
            eb.e0 e0Var = eb.e0.a;
            e0Var.Y(false);
            HearBeatResultData data = heartBeatResult.getData();
            if ((data == null || (userToken = data.getUserToken()) == null || wa.b.c(userToken)) ? false : true) {
                HearBeatResultData data2 = heartBeatResult.getData();
                kotlin.jvm.internal.k.c(data2);
                String userToken2 = data2.getUserToken();
                kotlin.jvm.internal.k.c(userToken2);
                e0Var.c0(userToken2);
                HearBeatResultData data3 = heartBeatResult.getData();
                if ((data3 != null ? data3.getAvailableTime() : 0) > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    HearBeatResultData data4 = heartBeatResult.getData();
                    kotlin.jvm.internal.k.c(data4);
                    e0Var.d0(jCurrentTimeMillis + ((long) (data4.getAvailableTime() * 1000)));
                }
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            e1.this.c /= (long) 2;
            if (e1.this.c < 3600) {
                e1.this.c = 3600L;
            }
            e1 e1Var = e1.this;
            e1Var.g(false, e1Var.c);
            e1.this.a().c("");
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            e1.this.d = a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(va.u0 u0Var) {
        super(u0Var);
        kotlin.jvm.internal.k.f(u0Var, "view");
        this.b = e1.class.getSimpleName();
        this.c = 7200L;
    }

    public static /* synthetic */ void h(e1 e1Var, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        e1Var.g(z, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource j(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ObservableSource) lVar.invoke(obj);
    }

    public final void g(boolean z, long j) {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        int iIntValue = ((Number) l2.a.a.a(ua.c.b.a(), "heartbeat_cache_time", 0)).intValue();
        if (iIntValue != 0) {
            this.c = ((long) iIntValue) * ((long) 60);
        }
        if (j != 0) {
            this.c = j;
        }
        Observable observableInterval = Observable.interval(z ? 0L : this.c, this.c, TimeUnit.SECONDS);
        final a aVar = new a(z);
        Observable observableTakeUntil = observableInterval.takeUntil(new Predicate() { // from class: cb.c1
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return e1.i(aVar, obj);
            }
        });
        final b bVar = b.e;
        observableTakeUntil.flatMap(new Function() { // from class: cb.d1
            public final Object apply(Object obj) {
                return e1.j(bVar, obj);
            }
        }).subscribe(new c());
    }
}
