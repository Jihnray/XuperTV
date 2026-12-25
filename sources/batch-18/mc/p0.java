package mc;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.open.leanback.widget.VerticalGridView;
import com.vod.R;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class p0 extends y0 {
    private final VerticalGridView a;

    static final class a extends kotlin.jvm.internal.l implements ee.l<KeyEvent, Boolean> {
        final /* synthetic */ o0 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o0 o0Var) {
            super(1);
            this.f = o0Var;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(KeyEvent keyEvent) {
            kotlin.jvm.internal.k.f(keyEvent, "it");
            if (p0.this.getAdapterPosition() != 0) {
                return Boolean.FALSE;
            }
            if (keyEvent.getRepeatCount() == 0) {
                this.f.d().invoke();
            }
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mPersonRoot);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mPersonRoot)");
        this.a = (VerticalGridView) viewFindViewById;
    }

    @Override // mc.y0
    public void a(o0 o0Var, Context context, nc.d dVar, int i, RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(o0Var, "homeVodAdapter");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(dVar, "data");
        ca.c0.p(this.a, true, false, null, 6, null);
        RecyclerView.h adapter = this.a.getAdapter();
        x xVar = adapter instanceof x ? (x) adapter : null;
        if (xVar == null) {
            xVar = new x(context, new a(o0Var));
        }
        xVar.k(o0Var.b());
        List<nc.c> listB = dVar.b();
        kotlin.jvm.internal.k.c(listB);
        xVar.l(listB);
        this.a.setAdapter(xVar);
    }
}
