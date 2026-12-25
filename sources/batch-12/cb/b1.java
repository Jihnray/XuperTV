package cb;

import core.request.result.GetSubscribeResult;
import core.request.result.SubscribeListData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b1 extends j<va.t0> {

    public static final class a extends ya.a<GetSubscribeResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetSubscribeResult getSubscribeResult) {
            kotlin.jvm.internal.k.f(getSubscribeResult, "t");
            super.onNext(getSubscribeResult);
            if (getSubscribeResult.getData() == null) {
                b1.this.a().f0("");
                return;
            }
            va.t0 t0VarA = b1.this.a();
            SubscribeListData data = getSubscribeResult.getData();
            kotlin.jvm.internal.k.c(data);
            t0VarA.e0(data);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            b1.this.a().f0(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(va.t0 t0Var) {
        super(t0Var);
        kotlin.jvm.internal.k.f(t0Var, "view");
    }

    public final void b(String str) {
        wa.b.a(db.f.f.a().i0(str), a().N3()).subscribe(new a());
    }
}
