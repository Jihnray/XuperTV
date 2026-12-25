package wc;

import android.widget.TextView;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$s extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
    final /* synthetic */ n1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$s(n1 n1Var) {
        super(1);
        this.e = n1Var;
    }

    public final void b(Integer num) {
        n1 n1Var = this.e;
        int i = R.id.mTvSubtitle;
        TextView textView = (TextView) n1Var.sa(i);
        if (textView != null) {
            textView.setShadowLayer(1.0f, 2.0f, 2.0f, -16777216);
        }
        if (num != null && num.intValue() == 1) {
            TextView textView2 = (TextView) this.e.sa(i);
            if (textView2 != null) {
                textView2.setBackgroundColor(this.e.K8().getResources().getColor(R.color.color_00ffffff));
            }
            TextView textView3 = (TextView) this.e.sa(i);
            if (textView3 != null) {
                textView3.setTextColor(this.e.K8().getResources().getColor(R.color.color_ffaa00));
                return;
            }
            return;
        }
        if (num != null && num.intValue() == 3) {
            TextView textView4 = (TextView) this.e.sa(i);
            if (textView4 != null) {
                textView4.setBackgroundColor(this.e.K8().getResources().getColor(R.color.black));
            }
            TextView textView5 = (TextView) this.e.sa(i);
            if (textView5 != null) {
                textView5.setTextColor(this.e.K8().getResources().getColor(R.color.color_ffffff));
                return;
            }
            return;
        }
        if (num != null && num.intValue() == 2) {
            TextView textView6 = (TextView) this.e.sa(i);
            if (textView6 != null) {
                textView6.setBackgroundColor(this.e.K8().getResources().getColor(R.color.color_00ffffff));
            }
            TextView textView7 = (TextView) this.e.sa(i);
            if (textView7 != null) {
                textView7.setTextColor(this.e.K8().getResources().getColor(R.color.color_ffffff));
            }
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Integer) obj);
        return td.t.a;
    }
}
