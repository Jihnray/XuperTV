package cb;

import core.request.result.FilterByContentResult;
import core.request.result.FilterByContentResultData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a0 extends j<va.w1> {
    private final String b;

    public static final class a extends ya.a<FilterByContentResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(FilterByContentResult filterByContentResult) {
            kotlin.jvm.internal.k.f(filterByContentResult, "t");
            super.onNext(filterByContentResult);
            FilterByContentResultData data = filterByContentResult.getData();
            if (wa.b.g(data != null ? data.getAssetList() : null)) {
                a0.this.a().w4(filterByContentResult.getData());
            } else {
                a0.this.a().Q0();
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            a0.this.a().t4(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(va.w1 w1Var) {
        super(w1Var);
        kotlin.jvm.internal.k.f(w1Var, "view");
        this.b = a0.class.getSimpleName();
    }

    public final void b(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3) {
        wa.b.a(db.f.f.a().v(str, str2, str3, str4, str5, i, i2, i3), a().N3()).subscribe(new a());
    }
}
