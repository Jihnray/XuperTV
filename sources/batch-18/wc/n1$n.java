package wc;

import core.request.result.StartPlayVODResultData;
import core.request.result.TotalMovieListItem;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$n extends kotlin.jvm.internal.l implements ee.l<HashMap<String, TotalMovieListItem>, td.t> {
    final /* synthetic */ n1 e;
    final /* synthetic */ StartPlayVODResultData f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$n(n1 n1Var, StartPlayVODResultData startPlayVODResultData) {
        super(1);
        this.e = n1Var;
        this.f = startPlayVODResultData;
    }

    public final void b(HashMap<String, TotalMovieListItem> map) {
        i2.b.b(n1.Ua(this.e), "totalMovieList:" + map, new Object[0]);
        n1 n1Var = this.e;
        kotlin.jvm.internal.k.e(map, "totalMovieList");
        n1.Eb(n1Var, map);
        this.e.lc(map, this.f.getName());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((HashMap) obj);
        return td.t.a;
    }
}
