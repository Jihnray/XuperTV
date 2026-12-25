package cb;

import android.os.SystemClock;
import core.request.result.GetRecommendsResult;
import core.request.result.GetRecommendsResultData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y0 extends j<va.q0> {
    private String b;
    private final String c;

    public static final class a extends ya.a<GetRecommendsResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetRecommendsResult getRecommendsResult) {
            kotlin.jvm.internal.k.f(getRecommendsResult, "t");
            super.onNext(getRecommendsResult);
            av.x0.m(getRecommendsResult);
            if (getRecommendsResult.getData() != null) {
                GetRecommendsResultData data = getRecommendsResult.getData();
                kotlin.jvm.internal.k.c(data);
                if (!wa.b.d(data.getRecommendList())) {
                    y0.this.a().o5(getRecommendsResult);
                    l2.a aVar = l2.a.a;
                    ua.c.a aVar2 = ua.c.b;
                    aVar.c(aVar2.a(), "service_time_recommends", Long.valueOf((g1.h.a.a() + SystemClock.elapsedRealtime()) - ((Number) aVar.a(aVar2.a(), "dcs_realtime", 0L)).longValue()));
                    return;
                }
            }
            y0.this.a().M4("portal100022");
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            y0.this.a().M4(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(va.q0 q0Var, String str) {
        super(q0Var);
        kotlin.jvm.internal.k.f(q0Var, "view");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        this.b = str;
        this.c = "GetRecommendsModel";
    }

    public final void b(String[] strArr) {
        kotlin.jvm.internal.k.f(strArr, "recommendCodeArr");
        wa.b.a(db.f.f.a().d0(strArr, this.b), a().N3()).subscribe(new a());
    }

    public /* synthetic */ y0(va.q0 q0Var, String str, int i, kotlin.jvm.internal.g gVar) {
        this(q0Var, (i & 2) != 0 ? "ioSchedulers" : str);
    }
}
