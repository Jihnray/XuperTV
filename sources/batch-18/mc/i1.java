package mc;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.module.bean.VodQualityBean;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i1 extends c9.c<VodQualityBean> {
    private int e;
    private ee.l<? super Integer, td.t> f;

    public long getItemId(int i) {
        return i;
    }

    public i1() {
        super(R.layout.layout_item_select_quality, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(i1 i1Var, int i, View view) {
        kotlin.jvm.internal.k.f(i1Var, "this$0");
        ee.l<? super Integer, td.t> lVar = i1Var.f;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public void e(c9.g gVar, VodQualityBean vodQualityBean) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(vodQualityBean, "bean");
        TextView textView = (TextView) gVar.a(R.id.tvName);
        ImageView imageView = (ImageView) gVar.a(R.id.ivIcon);
        textView.setText(vodQualityBean.getDisplayQuality());
        final int adapterPosition = gVar.getAdapterPosition();
        if (adapterPosition == this.e) {
            textView.setTextColor(h().getResources().getColor(R.color.color_bnt_focused));
            imageView.setSelected(true);
        } else {
            textView.setTextColor(h().getResources().getColor(R.color.color_c4c4c4));
            imageView.setSelected(false);
        }
        gVar.b(R.id.mLayoutQualityItem, new View.OnClickListener() { // from class: mc.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i1.r(this.a, adapterPosition, view);
            }
        });
    }

    public final int s() {
        return this.e;
    }

    public final void t(ee.l<? super Integer, td.t> lVar) {
        kotlin.jvm.internal.k.f(lVar, "clickListener");
        this.f = lVar;
    }

    public final void u(int i) {
        this.e = i;
        notifyDataSetChanged();
    }
}
