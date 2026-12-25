package t9;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R;
import core.request.bean.SubTitleItemData;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n extends c9.c<SubTitleItemData> {
    public static final a f = new a(null);
    private static int g;
    private ee.l<? super Integer, t> e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(int i) {
            n.g = i;
        }
    }

    public n() {
        super(R.layout.layout_type_adapter_subtitle, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(n nVar, c9.g gVar, View view) {
        kotlin.jvm.internal.k.f(nVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        ee.l<? super Integer, t> lVar = nVar.e;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(gVar.getPosition()));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(final c9.g gVar, SubTitleItemData subTitleItemData) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(subTitleItemData, "bean");
        TextView textView = (TextView) gVar.a(R.id.mTvTitle);
        ImageView imageView = (ImageView) gVar.a(R.id.mIvChoose);
        textView.setText(subTitleItemData.getTransLanguage());
        ((RecyclerView.f0) gVar).itemView.setSelected(g == gVar.getPosition());
        imageView.setVisibility(g != gVar.getPosition() ? 8 : 0);
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: t9.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.s(this.a, gVar, view);
            }
        });
    }

    public final void t(ee.l<? super Integer, t> lVar) {
        kotlin.jvm.internal.k.f(lVar, "listener");
        this.e = lVar;
    }

    public final void u(int i) {
        g = i;
        notifyDataSetChanged();
    }
}
