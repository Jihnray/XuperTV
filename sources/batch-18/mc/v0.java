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
public class v0 extends t0 {
    private final PosterView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mRecommend05);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mRecommend05)");
        this.e = (PosterView) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(o0 o0Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(o0Var, "$homeVodAdapter");
        if (keyEvent.getAction() != 0 || i != 19) {
            return false;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        o0Var.d().invoke();
        return true;
    }

    @Override // mc.t0, mc.y0
    public void a(final o0 o0Var, Context context, nc.d dVar, int i, RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(o0Var, "homeVodAdapter");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(dVar, "data");
        super.a(o0Var, context, dVar, i, recyclerView);
        h().setOnKeyListener(new View.OnKeyListener() { // from class: mc.u0
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return v0.i(o0Var, view, i2, keyEvent);
            }
        });
        if (dVar.f()) {
            this.e.h();
        }
    }

    @Override // mc.t0
    public void f(o0 o0Var, nc.d dVar, List<RecommendList> list) {
        kotlin.jvm.internal.k.f(o0Var, "adappter");
        kotlin.jvm.internal.k.f(dVar, "extra");
        super.f(o0Var, dVar, list);
        if ((list != null ? list.size() : 0) < 5) {
            this.e.h();
            return;
        }
        PosterView posterView = this.e;
        kotlin.jvm.internal.k.c(list);
        posterView.setRcmbData(list.get(4));
        k(o0Var, 5, this.e, dVar, list.get(4));
    }
}
