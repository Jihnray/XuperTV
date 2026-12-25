package cb;

import core.request.result.BaseResult;
import core.request.result.SubscribeData;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u extends j<va.r> {

    public static final class a extends ya.a<BaseResult> {
        final /* synthetic */ SubscribeData c;

        a(SubscribeData subscribeData) {
            this.c = subscribeData;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(BaseResult baseResult) {
            kotlin.jvm.internal.k.f(baseResult, "t");
            super.onNext(baseResult);
            u.this.a().A(this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            String strA = wa.a.a(th, "EA7", "500", "500");
            SubscribeData subscribeData = this.c;
            u.this.a().O5(strA, subscribeData != null ? subscribeData.getSubscribeId() : -1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(va.r rVar) {
        super(rVar);
        kotlin.jvm.internal.k.f(rVar, "view");
    }

    public final void b(List<String> list, SubscribeData subscribeData) {
        kotlin.jvm.internal.k.f(list, "ids");
        wa.b.a(db.f.f.a().q(list), a().N3()).subscribe(new a(subscribeData));
    }
}
