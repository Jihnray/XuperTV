package s8;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class b0$b extends kotlin.jvm.internal.l implements ee.a<td.t> {
    final /* synthetic */ b0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b0$b(b0 b0Var) {
        super(0);
        this.e = b0Var;
    }

    public final void b() {
        View childAt;
        RecyclerView recyclerView = (RecyclerView) this.e.S9(R.id.recyclerView);
        if (recyclerView == null || (childAt = recyclerView.getChildAt(b0.U9(this.e))) == null) {
            return;
        }
        childAt.requestFocus();
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return td.t.a;
    }
}
