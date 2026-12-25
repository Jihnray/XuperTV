package cb;

import core.request.result.DelFavoriteResult;
import core.request.result.FavoriteList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w extends j<va.t> {

    public static final class a extends ya.a<DelFavoriteResult> {
        final /* synthetic */ FavoriteList c;

        a(FavoriteList favoriteList) {
            this.c = favoriteList;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(DelFavoriteResult delFavoriteResult) {
            kotlin.jvm.internal.k.f(delFavoriteResult, "t");
            super.onNext(delFavoriteResult);
            w.this.a().o(this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            String strA = wa.a.a(th, "EA7", "500", "500");
            FavoriteList favoriteList = this.c;
            w.this.a().B1(strA, favoriteList != null ? favoriteList.getId() : -1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(va.t tVar) {
        super(tVar);
        kotlin.jvm.internal.k.f(tVar, "view");
    }

    public final void b(String str, List<String> list, FavoriteList favoriteList) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(list, "ids");
        db.f.f.a().p(str, list).compose(a().N3()).subscribe(new a(favoriteList));
    }
}
