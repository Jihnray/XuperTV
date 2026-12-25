package cb;

import core.request.result.AddSubscribeResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends j<va.f> {

    public static final class a extends ya.a<AddSubscribeResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(AddSubscribeResult addSubscribeResult) {
            kotlin.jvm.internal.k.f(addSubscribeResult, "t");
            super.onNext(addSubscribeResult);
            d.this.a().g3(addSubscribeResult);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            d.this.a().E(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(va.f fVar) {
        super(fVar);
        kotlin.jvm.internal.k.f(fVar, "view");
    }

    public final void b(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "contentId");
        wa.b.a(db.f.f.a().d(str, str2), a().N3()).subscribe(new a());
    }
}
