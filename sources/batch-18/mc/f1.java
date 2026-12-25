package mc;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.bean.AudioInfoBean;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f1 extends c9.c<AudioInfoBean> {
    private ee.l<? super Integer, td.t> e;
    private int f;
    private boolean g;
    private String h;

    public long getItemId(int i) {
        return i;
    }

    public f1() {
        super(R.layout.layout_item_vod_subtitle_and_audio, null, 2, null);
        this.f = -1;
        this.h = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(c9.g gVar, f1 f1Var, View view) {
        ee.l<? super Integer, td.t> lVar;
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(f1Var, "this$0");
        if ((gVar.getAdapterPosition() == f1Var.f && f1Var.g) || (lVar = f1Var.e) == null) {
            return;
        }
        lVar.invoke(Integer.valueOf(gVar.getAdapterPosition()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: q, reason: from bridge method before code generation */
    public void e(final c9.g gVar, AudioInfoBean audioInfoBean) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(audioInfoBean, "bean");
        TextView textView = (TextView) gVar.a(R.id.mSubTitleText);
        ImageView imageView = (ImageView) gVar.a(R.id.mChooseImg);
        ((RecyclerView.f0) gVar).itemView.setSelected(gVar.getAdapterPosition() == this.f && this.g);
        if (((RecyclerView.f0) gVar).itemView.isSelected()) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        textView.setText(audioInfoBean.getTransLanguage());
        textView.setSelected(((RecyclerView.f0) gVar).itemView.hasFocus());
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f1.r(gVar, this, view);
            }
        });
    }

    public final void s(ee.l<? super Integer, td.t> lVar) {
        this.e = lVar;
    }

    public final void t(int i) {
        this.f = i;
    }

    public final void u(boolean z) {
        this.g = z;
    }
}
