package cb;

import core.request.result.GetFavoritesResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n0 extends j<va.g0> {

    public static final class a extends ya.a<GetFavoritesResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetFavoritesResult getFavoritesResult) {
            kotlin.jvm.internal.k.f(getFavoritesResult, "t");
            super.onNext(getFavoritesResult);
            n0.this.a().g0(getFavoritesResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            n0.this.a().C(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(va.g0 g0Var) {
        super(g0Var);
        kotlin.jvm.internal.k.f(g0Var, "view");
    }

    public static /* synthetic */ void c(n0 n0Var, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        n0Var.b(str, z);
    }

    public final void b(String str, boolean z) {
        kotlin.jvm.internal.k.f(str, "queryType");
        wa.b.a(db.f.f.a().F(str, z), a().N3()).subscribe(new a());
    }
}
