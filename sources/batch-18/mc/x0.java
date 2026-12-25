package mc;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import com.vod.view.PosterView;
import core.request.result.RecommendList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x0 extends v0 {
    private final PosterView f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(View view, int i, KeyEvent keyEvent) {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mRecommend06);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mRecommend06)");
        this.f = (PosterView) viewFindViewById;
    }

    @Override // mc.v0, mc.t0, mc.y0
    public void a(o0 o0Var, Context context, nc.d dVar, int i, RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(o0Var, "homeVodAdapter");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(dVar, "data");
        super.a(o0Var, context, dVar, i, recyclerView);
        h().setOnKeyListener(new View.OnKeyListener() { // from class: mc.w0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return x0.t(view, i2, keyEvent);
            }
        });
        if (dVar.f()) {
            this.f.h();
        }
    }

    @Override // mc.v0, mc.t0
    public void f(o0 o0Var, nc.d dVar, List<RecommendList> list) {
        kotlin.jvm.internal.k.f(o0Var, "adappter");
        kotlin.jvm.internal.k.f(dVar, "extra");
        super.f(o0Var, dVar, list);
        if ((list != null ? list.size() : 0) < 6) {
            this.f.h();
            return;
        }
        PosterView posterView = this.f;
        kotlin.jvm.internal.k.c(list);
        posterView.setRcmbData(list.get(5));
        k(o0Var, 6, this.f, dVar, list.get(5));
    }
}
