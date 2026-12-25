package cb;

import core.request.result.GetQrTokenResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w0 extends j<va.o0> {
    private final String b;

    public static final class a extends ya.a<GetQrTokenResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetQrTokenResult getQrTokenResult) {
            kotlin.jvm.internal.k.f(getQrTokenResult, "t");
            super.onNext(getQrTokenResult);
            w0.this.a().s1(getQrTokenResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            w0.this.a().p0(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(va.o0 o0Var) {
        super(o0Var);
        kotlin.jvm.internal.k.f(o0Var, "view");
        this.b = "GetQrTokenMode";
    }

    public static /* synthetic */ void c(w0 w0Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "1";
        }
        w0Var.b(str);
    }

    public final void b(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        wa.b.a(db.f.f.a().b0(str), a().N3()).subscribe(new a());
    }
}
