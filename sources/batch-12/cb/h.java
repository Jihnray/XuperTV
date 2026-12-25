package cb;

import core.request.result.GetAreaCodeResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends j<va.i> {

    public static final class a extends ya.a<GetAreaCodeResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(GetAreaCodeResult getAreaCodeResult) {
            kotlin.jvm.internal.k.f(getAreaCodeResult, "t");
            super.onNext(getAreaCodeResult);
            if (kotlin.jvm.internal.k.a(getAreaCodeResult.getReturnCode(), "0")) {
                h.this.a().T5(getAreaCodeResult);
            } else {
                h.this.a().z2(getAreaCodeResult.getReturnCode());
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            h.this.a().z2(wa.a.a(th, "EA7", "EA9", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(va.i iVar) {
        super(iVar);
        kotlin.jvm.internal.k.f(iVar, "view");
    }

    public final void b() {
        wa.b.a(db.f.f.a().y(), a().N3()).subscribe(new a());
    }
}
