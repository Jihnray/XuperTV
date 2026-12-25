package mc;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R$layout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y1 extends c9.d<String> {
    private final int e;
    private int f;
    private a g;

    public interface a {
        void m3(int i, int i2);
    }

    public y1(int i) {
        super(R$layout.layout_item_filter_list, null, 2, null);
        this.e = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(y1 y1Var, int i, View view) {
        kotlin.jvm.internal.k.f(y1Var, "this$0");
        if (y1Var.f == i) {
            return;
        }
        y1Var.u(i);
        a aVar = y1Var.g;
        if (aVar != null) {
            aVar.m3(y1Var.e, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public void e(c9.g gVar, String str) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(str, "bean");
        int adapterPosition = gVar.getAdapterPosition();
        View view = ((RecyclerView.f0) gVar).itemView;
        kotlin.jvm.internal.k.d(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        textView.setText(str);
        textView.setSelected(this.f == adapterPosition);
        textView.setOnClickListener(new x1(this, adapterPosition));
    }

    public final int s() {
        return this.f;
    }

    public final void t(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.g = aVar;
    }

    public final void u(int i) {
        this.f = i;
        notifyDataSetChanged();
    }
}
