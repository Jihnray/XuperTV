package cb;

import core.request.result.SearchByContentResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z1 extends j<va.x1> {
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
                z1.this.a().V5("portal100022");
            } else {
                z1.this.a().a6(searchByContentResult.getData());
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            z1.this.a().V5(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(va.x1 x1Var) {
        super(x1Var);
        kotlin.jvm.internal.k.f(x1Var, "view");
        this.b = z1.class.getSimpleName();
    }

    public final void b(String str, String str2, int i, int i2, int i3) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "contentId");
        wa.b.a(db.f.f.a().o0(str, str2, i, i2, i3), a().N3()).subscribe(new a());
    }
}
