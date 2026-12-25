package mc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.vod.R;
import core.request.result.PersonDetailInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u2 extends c9.c<PersonDetailInfo> {
    private ca.b e;
    private com.open.leanback.widget.a f;
    private c9.g g;
    private b1 h;

    public u2() {
        super(R.layout.item_vod_search_person_list, null, 2, null);
        this.e = new ca.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(u2 u2Var, c9.g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(u2Var, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        if (!z) {
            ((TextView) gVar.a(R.id.tvVideoState)).setSelected(false);
            ((TextView) gVar.a(R.id.tvVideoName)).setSelected(false);
            ca.b bVar = u2Var.e;
            kotlin.jvm.internal.k.e(view, "v");
            bVar.f(view, 1.1f);
            ((RecyclerView.f0) gVar).itemView.setTag(Boolean.FALSE);
            return;
        }
        u2Var.g = gVar;
        ((TextView) gVar.a(R.id.tvVideoState)).setSelected(true);
        ((TextView) gVar.a(R.id.tvVideoName)).setSelected(true);
        ((RecyclerView.f0) gVar).itemView.setTag(Boolean.TRUE);
        ca.b bVar2 = u2Var.e;
        kotlin.jvm.internal.k.e(view, "v");
        bVar2.c(view, 1.1f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(u2 u2Var, c9.g gVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(u2Var, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        b1 b1Var = u2Var.h;
        if (b1Var == null) {
            return false;
        }
        kotlin.jvm.internal.k.e(view, "v");
        kotlin.jvm.internal.k.e(keyEvent, "event");
        return b1Var.a(view, i, keyEvent, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(u2 u2Var, PersonDetailInfo personDetailInfo, c9.g gVar, View view) {
        kotlin.jvm.internal.k.f(u2Var, "this$0");
        kotlin.jvm.internal.k.f(personDetailInfo, "$bean");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        b1 b1Var = u2Var.h;
        if (b1Var != null) {
            b1Var.b(personDetailInfo, gVar.getAdapterPosition());
        }
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f = (com.open.leanback.widget.a) recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: s, reason: from bridge method before code generation */
    public void e(final c9.g gVar, final PersonDetailInfo personDetailInfo) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(personDetailInfo, "bean");
        int i = R.id.tvVideoName;
        String name = personDetailInfo.getName();
        if (name == null) {
            name = "";
        }
        gVar.c(i, name);
        String strA = ca.m1.a.a(personDetailInfo.getIcon());
        Drawable drawableA = v2.c.a(h(), R.drawable.bg_placehoder);
        ca.q0 q0Var = ca.q0.a;
        ImageView imageView = (ImageView) gVar.a(R.id.ivVideoPoster);
        Context contextH = h();
        kotlin.jvm.internal.k.e(drawableA, "placeholder");
        ca.q0.m(q0Var, strA, imageView, contextH, drawableA, 0, null, 48, null);
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: mc.r2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                u2.t(this.a, gVar, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: mc.s2
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return u2.u(this.a, gVar, view, i2, keyEvent);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: mc.t2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u2.v(this.a, personDetailInfo, gVar, view);
            }
        });
    }

    public final void w(b1 b1Var) {
        this.h = b1Var;
    }
}
