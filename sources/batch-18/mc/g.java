package mc;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import core.request.result.FilterInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends c9.d<FilterInfo> {
    private final int e;
    private int f;
    private y1.a g;

    public g(int i) {
        super(R.layout.layout_item_filter_list, null, 2, null);
        this.e = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(g gVar, int i, View view) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        if (gVar.f == i) {
            return;
        }
        gVar.u(i);
        y1.a aVar = gVar.g;
        if (aVar != null) {
            aVar.m3(gVar.e, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public void e(c9.g gVar, FilterInfo filterInfo) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(filterInfo, "bean");
        final int adapterPosition = gVar.getAdapterPosition();
        View view = ((RecyclerView.f0) gVar).itemView;
        kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        textView.setText(filterInfo.getValue());
        textView.setSelected(this.f == adapterPosition);
        textView.setOnClickListener(new View.OnClickListener() { // from class: mc.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                g.r(this.a, adapterPosition, view2);
            }
        });
    }

    public final int s() {
        return this.f;
    }

    public final void t(y1.a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.g = aVar;
    }

    public final void u(int i) {
        this.f = i;
        notifyDataSetChanged();
    }
}
