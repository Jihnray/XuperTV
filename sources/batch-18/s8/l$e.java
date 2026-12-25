package s8;

import core.request.result.FavoriteList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class l$e extends kotlin.jvm.internal.l implements ee.p<Boolean, FavoriteList, td.t> {
    final /* synthetic */ l e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l$e(l lVar) {
        super(2);
        this.e = lVar;
    }

    public final void b(boolean z, FavoriteList favoriteList) {
        kotlin.jvm.internal.k.f(favoriteList, "bean");
        if (!z) {
            this.e.Z9(favoriteList);
        } else {
            if (ca.j.a.a()) {
                return;
            }
            this.e.Y9(favoriteList);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        b(((Boolean) obj).booleanValue(), (FavoriteList) obj2);
        return td.t.a;
    }
}
