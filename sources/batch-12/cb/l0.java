package cb;

import core.request.result.GetDeviceResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l0 extends j<va.e0> {

    public static final class a extends ya.a<GetDeviceResult> {
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;

        a(String str, boolean z) {
            this.c = str;
            this.d = z;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetDeviceResult getDeviceResult) {
            kotlin.jvm.internal.k.f(getDeviceResult, "t");
            if (kotlin.jvm.internal.k.a(getDeviceResult.getReturnCode(), "0")) {
                l0.this.a().o1(getDeviceResult, this.c, this.d);
            } else {
                l0.this.a().K4(getDeviceResult.getReturnCode(), this.d);
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            l0.this.a().K4(wa.a.a(th, "EA7", "EA9", "500"), this.d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(va.e0 e0Var) {
        super(e0Var);
        kotlin.jvm.internal.k.f(e0Var, "view");
    }

    public static /* synthetic */ void c(l0 l0Var, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        l0Var.b(str, z);
    }

    public final void b(String str, boolean z) {
        kotlin.jvm.internal.k.f(str, "temToken");
        wa.b.a(db.f.f.a().C(str), a().N3()).subscribe(new a(str, z));
    }
}
