package mc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import core.request.result.ChildColumn;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s1 extends c9.c<ChildColumn> {
    private ca.b e;
    private ee.p<? super Integer, ? super Boolean, td.t> f;
    private ee.l<? super ChildColumn, td.t> g;

    public s1() {
        super(R.layout.item_vod_more_topic, null, 2, null);
        this.e = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(s1 s1Var, c9.g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(s1Var, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (z) {
            ca.b bVar = s1Var.e;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.c(view, 1.1f);
            ((TextView) gVar.a(R.id.tvTopicVideoName)).setSelected(true);
            ((RecyclerView.f0) gVar).itemView.setBackgroundResource(R.drawable.poster_focus_nohalo);
        } else {
            ((RecyclerView.f0) gVar).itemView.setBackgroundColor(0);
            ((TextView) gVar.a(R.id.tvTopicVideoName)).setSelected(false);
            ca.b bVar2 = s1Var.e;
            kotlin.jvm.internal.k.e(view, "v");
            bVar2.f(view, 1.1f);
        }
        ee.p<? super Integer, ? super Boolean, td.t> pVar = s1Var.f;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(gVar.getAdapterPosition()), Boolean.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(s1 s1Var, ChildColumn childColumn, View view) {
        kotlin.jvm.internal.k.f(s1Var, "this$0");
        kotlin.jvm.internal.k.f(childColumn, "$bean");
        ee.l<? super ChildColumn, td.t> lVar = s1Var.g;
        if (lVar != null) {
            lVar.invoke(childColumn);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final ChildColumn childColumn) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(childColumn, "bean");
        Drawable drawableA = v2.c.a(h(), R.drawable.bg_placehoder);
        ca.q0 q0Var = ca.q0.a;
        List posterList = childColumn.getPosterList();
        ca.q0.a aVar = ca.q0.a.i;
        ImageView imageView = (ImageView) gVar.a(R.id.ivTopicVideoPoster);
        Context contextH = h();
        kotlin.jvm.internal.k.e(drawableA, "placeholder");
        ca.q0.q(q0Var, posterList, aVar, imageView, contextH, drawableA, 0, 32, null);
        gVar.c(R.id.tvTopicVideoName, m2.i.c(childColumn.getName(), childColumn.getAlias()));
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.q1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                s1.s(this.a, gVar, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s1.t(this.a, childColumn, view);
            }
        });
    }

    public final void u(ee.p<? super Integer, ? super Boolean, td.t> pVar) {
        this.f = pVar;
    }

    public final void v(ee.l<? super ChildColumn, td.t> lVar) {
        this.g = lVar;
    }
}
