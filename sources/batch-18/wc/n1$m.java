package wc;

import android.content.Context;
import ca.s1;
import com.module.view.MFInfoBar;
import com.vod.R;
import core.request.result.TotalMovieListItem;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$m extends kotlin.jvm.internal.l implements ee.l<HashMap<String, TotalMovieListItem>, Boolean> {
    final /* synthetic */ n1 e;
    final /* synthetic */ kotlin.jvm.internal.w<TotalMovieListItem> f;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Context, td.t> {
        final /* synthetic */ kotlin.jvm.internal.w<TotalMovieListItem> e;
        final /* synthetic */ n1 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.internal.w<TotalMovieListItem> wVar, n1 n1Var) {
            super(1);
            this.e = wVar;
            this.f = n1Var;
        }

        public final void b(Context context) {
            kotlin.jvm.internal.k.f(context, "$this$runOnUiThread");
            Object obj = this.e.a;
            if (obj != null) {
                kotlin.jvm.internal.k.c(obj);
                if (((TotalMovieListItem) obj).getMovieList() == null) {
                    n1.eb(this.f, false);
                    ((MFInfoBar) this.f.sa(R.id.mInfoBar)).setStatus(9);
                    n1.Bb(this.f);
                    return;
                }
            }
            n1.eb(this.f, true);
            s1.h(this.f.G6(), context.getString(R.string.vod_play_no_source_available, ca.w.a.F()), new int[0]);
            ((MFInfoBar) this.f.sa(R.id.mInfoBar)).setStatus(-2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Context) obj);
            return td.t.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$m(n1 n1Var, kotlin.jvm.internal.w<TotalMovieListItem> wVar) {
        super(1);
        this.e = n1Var;
        this.f = wVar;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final Boolean invoke(HashMap<String, TotalMovieListItem> map) {
        kotlin.jvm.internal.k.f(map, "map");
        if (map.isEmpty()) {
            Context contextG6 = this.e.G6();
            if (contextG6 != null) {
                ue.a.a(contextG6, new a(this.f, this.e));
            }
            n1.kb(this.e, false);
            n1.mb(this.e, true);
            n1.cb(this.e);
        } else {
            n1.cb(this.e);
            n1.ta(this.e, map);
        }
        n1.lb(this.e, true);
        n1.bb(this.e);
        return Boolean.valueOf(!map.isEmpty());
    }
}
