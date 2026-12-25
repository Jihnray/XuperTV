package s8;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class e0$c extends kotlin.jvm.internal.l implements ee.p<Integer, Boolean, td.t> {
    final /* synthetic */ e0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e0$c(e0 e0Var) {
        super(2);
        this.e = e0Var;
    }

    public final void b(int i, boolean z) {
        i8.v vVarT9 = e0.T9(this.e);
        if (vVarT9 != null) {
            vVarT9.x(z);
        }
        e0.W9(this.e, i);
        List listY9 = this.e.Y9();
        if (me.l.i(listY9 != null ? (String) listY9.get(i) : null, this.e.a7().getString(R.string.personal_order_history), false, 2, null)) {
            ((m8.s) this.e.u9()).F1();
        } else {
            ((m8.s) this.e.u9()).k2();
        }
        if (eb.e0.a.Q()) {
            e0 e0Var = this.e;
            int i2 = R.id.mTextNoRecords;
            TextView textView = (TextView) e0Var.S9(i2);
            if (textView != null) {
                textView.setText("0".equals(this.e.F1()) ? this.e.g7(R.string.personal_no_order_recordes) : this.e.g7(R.string.personal_no_conversion_recordes));
            }
            ImageView imageView = (ImageView) this.e.S9(R.id.mIvNoRecords);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            TextView textView2 = (TextView) this.e.S9(i2);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            RecyclerView recyclerView = (RecyclerView) this.e.S9(R.id.mListView);
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(8);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        b(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
        return td.t.a;
    }
}
