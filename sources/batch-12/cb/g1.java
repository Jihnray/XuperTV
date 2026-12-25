package cb;

import core.request.result.Channel;
import core.request.result.DelFavoriteResult;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g1 extends j<va.x0> {

    public static final class a extends ya.a<DelFavoriteResult> {
        final /* synthetic */ Channel c;
        final /* synthetic */ int d;

        a(Channel channel, int i) {
            this.c = channel;
            this.d = i;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(DelFavoriteResult delFavoriteResult) {
            kotlin.jvm.internal.k.f(delFavoriteResult, "t");
            super.onNext(delFavoriteResult);
            g1.this.a().f6(this.c, this.d);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            g1.this.a().P1(wa.a.a(th, "EA7", "500", "500"), this.c.getChannelCode());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            g1.this.a().k6(this.c.getChannelCode());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(va.x0 x0Var) {
        super(x0Var);
        kotlin.jvm.internal.k.f(x0Var, "view");
    }

    public final void b(String str, String str2, Channel channel, int i) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "favId");
        kotlin.jvm.internal.k.f(channel, "channel");
        db.f.f.a().p(str, ud.j.i(new String[]{str2.toString()})).compose(a().N3()).subscribe(new a(channel, i));
    }
}
