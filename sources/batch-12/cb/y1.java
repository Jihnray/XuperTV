package cb;

import core.request.result.SearchByContentResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y1 extends j<va.v1> {
    private final String b;

    public static final class a extends ya.a<SearchByContentResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(SearchByContentResult searchByContentResult) {
            kotlin.jvm.internal.k.f(searchByContentResult, "t");
            super.onNext(searchByContentResult);
            if (wa.b.d(searchByContentResult.getData().getAssetList())) {
                y1.this.a().R3("portal100022");
            } else {
                y1.this.a().O2(searchByContentResult.getData());
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            y1.this.a().R3(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(va.v1 v1Var) {
        super(v1Var);
        kotlin.jvm.internal.k.f(v1Var, "view");
        this.b = y1.class.getSimpleName();
    }

    public final void b(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str2, "rows");
        wa.b.a(db.f.f.a().p0(str, str2), a().N3()).subscribe(new a());
    }
}
