package f7;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.R;
import com.live.bean.MatchEventBean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c extends RecyclerView.f0 {
    private TextView a;
    private RecyclerView b;
    private RecyclerView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View itemView) {
        super(itemView);
        kotlin.jvm.internal.k.f(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.tvTime);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.tvTime)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.rlTeamA);
        kotlin.jvm.internal.k.e(viewFindViewById2, "itemView.findViewById(R.id.rlTeamA)");
        this.b = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.rlTeamB);
        kotlin.jvm.internal.k.e(viewFindViewById3, "itemView.findViewById(R.id.rlTeamB)");
        this.c = (RecyclerView) viewFindViewById3;
    }

    public final void a(MatchEventBean item) {
        kotlin.jvm.internal.k.f(item, "item");
        this.a.setText(item.getEventTime() + '\'');
        if (item.getATeamEventList().size() > 0) {
            this.b.setVisibility(0);
            if (this.b.getLayoutManager() == null) {
                this.b.setLayoutManager(new LinearLayoutManager(((RecyclerView.f0) this).itemView.getContext()));
            }
            RecyclerView.h adapter = this.b.getAdapter();
            if (adapter == null) {
                adapter = new t();
                this.b.setAdapter(adapter);
            }
            t tVar = adapter instanceof t ? (t) adapter : null;
            if (tVar != null) {
                tVar.l(item.getATeamEventList());
            }
        } else {
            this.b.setVisibility(8);
        }
        if (item.getBTeamEventList().size() <= 0) {
            this.c.setVisibility(8);
            return;
        }
        this.c.setVisibility(0);
        if (this.c.getLayoutManager() == null) {
            this.c.setLayoutManager(new LinearLayoutManager(((RecyclerView.f0) this).itemView.getContext()));
        }
        RecyclerView.h adapter2 = this.c.getAdapter();
        if (adapter2 == null) {
            adapter2 = new t();
            this.c.setAdapter(adapter2);
        }
        t tVar2 = adapter2 instanceof t ? (t) adapter2 : null;
        if (tVar2 != null) {
            tVar2.l(item.getBTeamEventList());
        }
    }
}
