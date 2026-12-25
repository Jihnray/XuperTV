package cb;

import core.request.result.FreeResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f0 extends j<va.a0> {

    public static final class a extends ya.a<FreeResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(FreeResult freeResult) {
            kotlin.jvm.internal.k.f(freeResult, "t");
            super.onNext(freeResult);
            f0.this.a().U1(freeResult.getData());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            String strA = wa.a.a(th, "eb2", "500", "500");
            th.printStackTrace();
            f0.this.a().c2(strA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(va.a0 a0Var) {
        super(a0Var);
        kotlin.jvm.internal.k.f(a0Var, "view");
    }

    public final void b() {
        wa.b.a(db.f.f.a().H(), a().N3()).subscribe(new a());
    }
}
