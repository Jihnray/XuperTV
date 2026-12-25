package wc;

import android.content.Context;
import ca.s1;
import com.module.view.MFInfoBar;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$j extends kotlin.jvm.internal.l implements ee.l<Context, td.t> {
    final /* synthetic */ n1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$j(n1 n1Var) {
        super(1);
        this.e = n1Var;
    }

    public final void b(Context context) {
        kotlin.jvm.internal.k.f(context, "$this$runOnUiThread");
        n1.eb(this.e, true);
        s1.h(this.e.G6(), context.getString(R.string.vod_play_no_source_available, ca.w.a.F()), new int[0]);
        ((MFInfoBar) this.e.sa(R.id.mInfoBar)).setStatus(-2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Context) obj);
        return td.t.a;
    }
}
