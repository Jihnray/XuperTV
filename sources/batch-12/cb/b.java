package cb;

import core.request.result.AddFavoriteResult;
import core.request.result.FavIdData;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends j<va.e> {

    public static final class a extends ya.a<AddFavoriteResult> {
        a() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(AddFavoriteResult addFavoriteResult) {
            List favoriteList;
            kotlin.jvm.internal.k.f(addFavoriteResult, "t");
            super.onNext(addFavoriteResult);
            FavIdData data = addFavoriteResult.getData();
            if (!((data == null || (favoriteList = data.getFavoriteList()) == null) ? false : wa.b.g(favoriteList))) {
                b.this.a().u("error code");
                return;
            }
            va.e eVarA = b.this.a();
            FavIdData data2 = addFavoriteResult.getData();
            kotlin.jvm.internal.k.c(data2);
            List favoriteList2 = data2.getFavoriteList();
            kotlin.jvm.internal.k.c(favoriteList2);
            eVarA.p(favoriteList2);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            b.this.a().u(wa.a.a(th, "EA7", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(va.e eVar) {
        super(eVar);
        kotlin.jvm.internal.k.f(eVar, "view");
    }

    public static /* synthetic */ void c(b bVar, String str, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        bVar.b(str, list, z);
    }

    public final void b(String str, List<String> list, boolean z) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(list, "contentId");
        wa.b.a(db.f.f.a().c(str, list, z), a().N3()).subscribe(new a());
    }
}
