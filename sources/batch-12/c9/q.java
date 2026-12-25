package c9;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R$drawable;
import com.module.R$id;
import com.module.R$layout;
import com.module.R$string;
import core.request.result.SameSeasonSeriesBean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q extends c<SameSeasonSeriesBean> {
    private int e;
    private ee.p<? super SameSeasonSeriesBean, ? super Boolean, td.t> f;

    public q() {
        super(R$layout.item_select_season, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(q qVar, SameSeasonSeriesBean sameSeasonSeriesBean, g gVar, View view) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        kotlin.jvm.internal.k.f(sameSeasonSeriesBean, "$bean");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        ee.p<? super SameSeasonSeriesBean, ? super Boolean, td.t> pVar = qVar.f;
        if (pVar != null) {
            pVar.invoke(sameSeasonSeriesBean, Boolean.valueOf(gVar.getAdapterPosition() == qVar.e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        ((TextView) gVar.a(R$id.tvSeanson)).setSelected(z);
        if (z) {
            ((ImageView) gVar.a(R$id.ivSelected)).setImageResource(R$drawable.icon_nation_selected_focus);
        } else {
            ((ImageView) gVar.a(R$id.ivSelected)).setImageResource(R$drawable.icon_nation_selected);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // c9.c
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(final g gVar, final SameSeasonSeriesBean sameSeasonSeriesBean) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(sameSeasonSeriesBean, "bean");
        gVar.c(R$id.tvSeanson, h().getString(R$string.detail_season, Integer.valueOf(sameSeasonSeriesBean.getSeasonNumber()))).e(R$id.ivSelected, gVar.getAdapterPosition() == this.e);
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: c9.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.s(this.a, sameSeasonSeriesBean, gVar, view);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: c9.p
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                q.t(gVar, view, z);
            }
        });
    }

    public final void u(ee.p<? super SameSeasonSeriesBean, ? super Boolean, td.t> pVar) {
        this.f = pVar;
    }

    public final void v(int i) {
        this.e = i;
    }
}
