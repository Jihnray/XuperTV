package cb;

import core.request.result.BaseResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p1 extends j<va.c1> {

    public static final class a extends ya.a<BaseResult> {
        final /* synthetic */ String b;
        final /* synthetic */ p1 c;

        a(String str, p1 p1Var) {
            this.b = str;
            this.c = p1Var;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            super.onNext(baseResult);
            eb.e0.a.o0(this.b);
            this.c.a().r3(baseResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            this.c.a().U0(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(va.c1 c1Var) {
        super(c1Var);
        kotlin.jvm.internal.k.f(c1Var, "view");
    }

    public final void b(String str) {
        kotlin.jvm.internal.k.f(str, "pwd");
        wa.b.a(db.f.f.a().n0(str), a().N3()).subscribe(new a(str, this));
    }
}
