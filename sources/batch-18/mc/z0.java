package mc;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.open.leanback.widget.HorizontalGridView;
import com.vod.R;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z0 extends y0 {
    private final TextView a;
    private final HorizontalGridView b;

    static final class a extends kotlin.jvm.internal.l implements ee.l<KeyEvent, Boolean> {
        final /* synthetic */ o0 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o0 o0Var) {
            super(1);
            this.f = o0Var;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(KeyEvent keyEvent) {
            kotlin.jvm.internal.k.f(keyEvent, "it");
            if (z0.this.getAdapterPosition() != 0) {
                return Boolean.FALSE;
            }
            if (keyEvent.getRepeatCount() == 0) {
                this.f.d().invoke();
            }
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mHorizonTitle);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mHorizonTitle)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.mHorizonList);
        kotlin.jvm.internal.k.e(viewFindViewById2, "itemView.findViewById(R.id.mHorizonList)");
        this.b = (HorizontalGridView) viewFindViewById2;
    }

    @Override // mc.y0
    public void a(o0 o0Var, Context context, nc.d dVar, int i, RecyclerView recyclerView) {
        kotlin.jvm.internal.k.f(o0Var, "homeVodAdapter");
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(dVar, "data");
        super.a(o0Var, context, dVar, i, recyclerView);
        List<nc.c> listB = dVar.b();
        kotlin.jvm.internal.k.c(listB);
        nc.c cVar = listB.get(0);
        this.a.setText(m2.i.c(cVar.d(), cVar.a()));
        ca.c0.p(this.b, false, true, null, 5, null);
        RecyclerView.h adapter = this.b.getAdapter();
        i iVar = adapter instanceof i ? (i) adapter : null;
        if (iVar == null) {
            iVar = new i(context, new a(o0Var));
        }
        iVar.p(dVar.f());
        List<nc.c> listB2 = dVar.b();
        kotlin.jvm.internal.k.c(listB2);
        String strA = listB2.get(0).a();
        if (strA == null) {
            strA = "";
        }
        iVar.k(strA);
        List<nc.c> listB3 = dVar.b();
        kotlin.jvm.internal.k.c(listB3);
        Integer numC = listB3.get(0).c();
        iVar.m(numC != null ? numC.intValue() : 0);
        List<nc.c> listB4 = dVar.b();
        kotlin.jvm.internal.k.c(listB4);
        String strB = listB4.get(0).b();
        iVar.l(strB != null ? strB : "");
        List<nc.c> listB5 = dVar.b();
        kotlin.jvm.internal.k.c(listB5);
        Integer numE = listB5.get(0).e();
        iVar.o(numE != null ? numE.intValue() : -1);
        iVar.n(o0Var.b());
        iVar.q(dVar.a());
        this.b.setAdapter(iVar);
    }
}
