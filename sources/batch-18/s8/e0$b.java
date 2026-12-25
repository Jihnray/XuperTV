package s8;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class e0$b extends kotlin.jvm.internal.l implements ee.a<td.t> {
    final /* synthetic */ e0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e0$b(e0 e0Var) {
        super(0);
        this.e = e0Var;
    }

    public final void b() {
        View childAt;
        Log.d("OrderHistory", "mCurIndex:" + e0.U9(this.e));
        RecyclerView recyclerView = (RecyclerView) this.e.S9(R.id.recyclerView);
        if (recyclerView != null && (childAt = recyclerView.getChildAt(e0.U9(this.e))) != null) {
            childAt.requestFocus();
        }
        e0.V9(this.e, false);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return td.t.a;
    }
}
