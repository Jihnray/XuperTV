package mc;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import core.request.result.ChildColumn;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e2 extends c9.c<ChildColumn> {
    private ee.q<? super Integer, ? super ChildColumn, ? super Boolean, td.t> e;
    private ee.l<? super ChildColumn, td.t> f;
    private RecyclerView g;
    private boolean h;
    private View i;

    public final void r() {
        this.i = null;
    }

    public e2() {
        super(R.layout.layout_item_vod_kids_category, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(e2 e2Var, c9.g gVar, ChildColumn childColumn, TextView textView, ImageView imageView, View view, boolean z) {
        kotlin.jvm.internal.k.f(e2Var, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(childColumn, "$bean");
        kotlin.jvm.internal.k.f(textView, "$tvName");
        kotlin.jvm.internal.k.f(imageView, "$ivIcon");
        ee.q<? super Integer, ? super ChildColumn, ? super Boolean, td.t> qVar = e2Var.e;
        if (qVar != null) {
            qVar.a(Integer.valueOf(gVar.getAdapterPosition()), childColumn, Boolean.valueOf(z));
        }
        ((LinearLayout) gVar.a(R.id.llCentreItem)).setSelected(z);
        if (z) {
            e2Var.h = false;
            textView.setTextColor(e2Var.h().getResources().getColor(R.color.color_8d5429));
            ca.q0 q0Var = ca.q0.a;
            Context contextH = e2Var.h();
            List posterList = childColumn.getPosterList();
            ca.q0.a aVar = ca.q0.a.d;
            m1.j jVar = m1.j.c;
            kotlin.jvm.internal.k.e(jVar, "DATA");
            ca.q0.D(q0Var, contextH, posterList, aVar, imageView, null, null, jVar, 1, 48, null);
            return;
        }
        ca.q0 q0Var2 = ca.q0.a;
        Context contextH2 = e2Var.h();
        List posterList2 = childColumn.getPosterList();
        ca.q0.a aVar2 = ca.q0.a.b;
        m1.j jVar2 = m1.j.c;
        kotlin.jvm.internal.k.e(jVar2, "DATA");
        ca.q0.D(q0Var2, contextH2, posterList2, aVar2, imageView, null, null, jVar2, 1, 48, null);
        if (!e2Var.h) {
            textView.setTextColor(e2Var.h().getResources().getColor(R.color.color_0a6638));
        } else {
            e2Var.i = view;
            textView.setTextColor(e2Var.h().getResources().getColor(R.color.color_kids_item_text_f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(e2 e2Var, ChildColumn childColumn, View view, MotionEvent motionEvent) {
        ee.l<? super ChildColumn, td.t> lVar;
        kotlin.jvm.internal.k.f(e2Var, "this$0");
        kotlin.jvm.internal.k.f(childColumn, "$bean");
        if (motionEvent.getAction() == 1 && (lVar = e2Var.f) != null) {
            lVar.invoke(childColumn);
        }
        return true;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.g = recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final ChildColumn childColumn) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(childColumn, "bean");
        final TextView textView = (TextView) gVar.a(R.id.tvName);
        textView.setText(m2.i.c(childColumn.getName(), childColumn.getAlias()));
        textView.setTypeface(Typeface.createFromAsset(h().getAssets(), "amazingkids.otf"));
        final ImageView imageView = (ImageView) gVar.a(R.id.ivIcon);
        ca.q0 q0Var = ca.q0.a;
        Context contextH = h();
        List posterList = childColumn.getPosterList();
        ca.q0.a aVar = ca.q0.a.b;
        m1.j jVar = m1.j.c;
        kotlin.jvm.internal.k.e(jVar, "DATA");
        ca.q0.D(q0Var, contextH, posterList, aVar, imageView, null, null, jVar, 1, 48, null);
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.c2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                e2.t(this.a, gVar, childColumn, textView, imageView, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnTouchListener(new View.OnTouchListener() { // from class: mc.d2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return e2.u(this.a, childColumn, view, motionEvent);
            }
        });
    }

    public final boolean v() {
        return this.i != null;
    }

    public final void w() {
        View view = this.i;
        if (view != null) {
            view.requestFocus();
        }
    }

    public final void x(ee.q<? super Integer, ? super ChildColumn, ? super Boolean, td.t> qVar) {
        this.e = qVar;
    }

    public final void y(ee.l<? super ChildColumn, td.t> lVar) {
        this.f = lVar;
    }

    public final void z(boolean z) {
        this.h = z;
    }
}
