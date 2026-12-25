package wc;

import android.widget.TextView;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$u extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
    final /* synthetic */ n1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$u(n1 n1Var) {
        super(1);
        this.e = n1Var;
    }

    public final void b(Integer num) {
        if (num != null && num.intValue() == 2) {
            TextView textView = (TextView) this.e.sa(R.id.mTvSubtitle);
            if (textView != null) {
                textView.setTextSize(0, bd.b.g(n1.Ga(this.e) ? 66 : 48));
                return;
            }
            return;
        }
        if (num != null && num.intValue() == 3) {
            TextView textView2 = (TextView) this.e.sa(R.id.mTvSubtitle);
            if (textView2 != null) {
                textView2.setTextSize(0, bd.b.g(n1.Ga(this.e) ? 40 : 26));
                return;
            }
            return;
        }
        TextView textView3 = (TextView) this.e.sa(R.id.mTvSubtitle);
        if (textView3 != null) {
            textView3.setTextSize(0, bd.b.g(n1.Ga(this.e) ? 50 : 34));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Integer) obj);
        return td.t.a;
    }
}
