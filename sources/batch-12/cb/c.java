package cb;

import core.request.result.AddFavoriteResult;
import core.request.result.Channel;
import core.request.result.FavIdData;
import io.reactivex.disposables.Disposable;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c extends j<va.w0> {

    public static final class a extends ya.a<AddFavoriteResult> {
        final /* synthetic */ Channel c;
        final /* synthetic */ int d;

        a(Channel channel, int i) {
            this.c = channel;
            this.d = i;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(AddFavoriteResult addFavoriteResult) {
            List favoriteList;
            kotlin.jvm.internal.k.f(addFavoriteResult, "t");
            super.onNext(addFavoriteResult);
            FavIdData data = addFavoriteResult.getData();
            if (!((data == null || (favoriteList = data.getFavoriteList()) == null) ? false : wa.b.g(favoriteList))) {
                c.this.a().I4("error code", this.c.getChannelCode());
                return;
            }
            va.w0 w0VarA = c.this.a();
            FavIdData data2 = addFavoriteResult.getData();
            kotlin.jvm.internal.k.c(data2);
            List favoriteList2 = data2.getFavoriteList();
            kotlin.jvm.internal.k.c(favoriteList2);
            w0VarA.m1(favoriteList2, this.c, this.d);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            c.this.a().I4(wa.a.a(th, "EA7", "500", "500"), this.c.getChannelCode());
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            c.this.a().i2(this.c.getChannelCode());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(va.w0 w0Var) {
        super(w0Var);
        kotlin.jvm.internal.k.f(w0Var, "view");
    }

    public final void b(String str, Channel channel, int i) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(channel, "channel");
        wa.b.a(db.f.f.a().c(str, ud.j.i(new String[]{channel.getChannelCode()}), false), a().N3()).subscribe(new a(channel, i));
    }
}
