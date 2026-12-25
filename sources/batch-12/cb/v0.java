package cb;

import core.request.result.GetQrResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v0 extends j<va.n0> {
    private final String b;

    public static final class a extends ya.a<GetQrResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetQrResult getQrResult) {
            kotlin.jvm.internal.k.f(getQrResult, "t");
            super.onNext(getQrResult);
            if (kotlin.jvm.internal.k.a(getQrResult.getReturnCode(), "aaa100094")) {
                v0.this.a().x1(getQrResult.getReturnCode());
            } else {
                v0.this.a().L0(getQrResult);
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            v0.this.a().x1(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(va.n0 n0Var) {
        super(n0Var);
        kotlin.jvm.internal.k.f(n0Var, "view");
        this.b = "GetQrResultMode";
    }

    public static /* synthetic */ void c(v0 v0Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "1";
        }
        v0Var.b(str, str2);
    }

    public final void b(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "qrToken");
        kotlin.jvm.internal.k.f(str2, "type");
        wa.b.a(db.f.f.a().a0(str2, str), a().N3()).subscribe(new a());
    }
}
