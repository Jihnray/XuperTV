package cb;

import core.request.result.BaseResult;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v extends j<va.s> {

    public static final class a extends ya.a<BaseResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            if (kotlin.jvm.internal.k.a(baseResult.getReturnCode(), "0")) {
                v.this.a().Z();
            } else {
                v.this.a().M3(baseResult.getReturnCode());
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            v.this.a().M3(wa.a.a(th, "EA7", "EA9", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(va.s sVar) {
        super(sVar);
        kotlin.jvm.internal.k.f(sVar, "view");
    }

    public final void b(String str, List<String> list) {
        kotlin.jvm.internal.k.f(str, "temToken");
        kotlin.jvm.internal.k.f(list, "deviceList");
        wa.b.a(db.f.f.a().r(list, str), a().N3()).subscribe(new a());
    }
}
