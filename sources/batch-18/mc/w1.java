package mc;

import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.view.FixGifImageView;
import com.vod.R;
import core.request.result.ChildColumn;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w1 extends c9.c<ChildColumn> {
    private HashMap<Integer, ia.f> e;
    private ee.p<? super Integer, ? super Boolean, td.t> f;
    private ee.l<? super Integer, td.t> g;

    public w1() {
        super(R.layout.layout_item_vod_category, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(c9.g gVar, w1 w1Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "$holder");
        kotlin.jvm.internal.k.f(w1Var, "this$0");
        ((RecyclerView.f0) gVar).itemView.setSelected(z);
        ee.p<? super Integer, ? super Boolean, td.t> pVar = w1Var.f;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(gVar.getAdapterPosition()), Boolean.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(w1 w1Var, c9.g gVar, View view, MotionEvent motionEvent) {
        ee.l<? super Integer, td.t> lVar;
        kotlin.jvm.internal.k.f(w1Var, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (motionEvent.getAction() == 1 && (lVar = w1Var.g) != null) {
            lVar.invoke(Integer.valueOf(gVar.getAdapterPosition()));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:7:0x0021 */
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(final c9.g gVar, ChildColumn childColumn) {
        boolean z;
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(childColumn, "bean");
        HashMap<Integer, ia.f> map = this.e;
        if (map != null) {
            z = map.containsKey(Integer.valueOf(childColumn.getId()));
        }
        if (z) {
            ((TextView) gVar.a(R.id.mTextName)).setVisibility(8);
            int i = R.id.mIvDrawable;
            ((FixGifImageView) gVar.a(i)).setVisibility(0);
            FixGifImageView fixGifImageView = (FixGifImageView) gVar.a(i);
            HashMap<Integer, ia.f> map2 = this.e;
            kotlin.jvm.internal.k.c(map2);
            fixGifImageView.setImageDrawable(map2.get(Integer.valueOf(childColumn.getId())));
        } else {
            int i2 = R.id.mTextName;
            ((TextView) gVar.a(i2)).setVisibility(0);
            ((FixGifImageView) gVar.a(R.id.mIvDrawable)).setVisibility(8);
            ((TextView) gVar.a(i2)).setText(m2.i.c(childColumn.getName(), childColumn.getAlias()));
        }
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.u1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                w1.s(gVar, this, view, z2);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnTouchListener(new View.OnTouchListener() { // from class: mc.v1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return w1.t(this.a, gVar, view, motionEvent);
            }
        });
    }

    public final void u(HashMap<Integer, ia.f> map) {
        kotlin.jvm.internal.k.f(map, "map");
        this.e = map;
        notifyDataSetChanged();
    }

    public final void v(ee.l<? super Integer, td.t> lVar) {
        this.g = lVar;
    }
}
