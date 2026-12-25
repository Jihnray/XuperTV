package mc;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.bean.AudioInfoBean;
import com.vod.R;
import com.widget.recyclerView.LinearLayoutManagerTV;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g1 extends c9.c<nc.a> {
    private int e;
    private ee.p<? super Integer, ? super AudioInfoBean, td.t> f;

    static final class a extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
        final /* synthetic */ nc.a e;
        final /* synthetic */ g1 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(nc.a aVar, g1 g1Var) {
            super(1);
            this.e = aVar;
            this.f = g1Var;
        }

        public final void b(int i) {
            this.e.b().setSelectAudio(i);
            ee.p<Integer, AudioInfoBean, td.t> pVarQ = this.f.q();
            if (pVarQ != null) {
                pVarQ.invoke(Integer.valueOf(this.e.a()), this.e.b().getSelectAduio());
            }
            this.f.notifyDataSetChanged();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return td.t.a;
        }
    }

    public long getItemId(int i) {
        return i;
    }

    public g1() {
        super(R.layout.item_select_subtitle_audio_audio, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: p, reason: from bridge method before code generation */
    public void e(c9.g gVar, nc.a aVar) {
        f1 f1Var;
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(aVar, "bean");
        TextView textView = (TextView) gVar.a(R.id.tvSource);
        RecyclerView recyclerView = (RecyclerView) gVar.a(R.id.rvAudioList);
        if (aVar.c()) {
            textView.setVisibility(0);
            textView.setText(h().getString(R.string.source, Integer.valueOf(aVar.a() + 1)));
            textView.setSelected(this.e == aVar.a());
        } else {
            textView.setVisibility(8);
        }
        if (recyclerView.getLayoutManager() == null) {
            LinearLayoutManagerTV linearLayoutManagerTV = new LinearLayoutManagerTV(h());
            linearLayoutManagerTV.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManagerTV);
            f1Var = new f1();
            f1Var.setHasStableIds(true);
            recyclerView.setAdapter(f1Var);
        } else {
            RecyclerView.h adapter = recyclerView.getAdapter();
            f1 f1Var2 = adapter instanceof f1 ? (f1) adapter : null;
            if (f1Var2 == null) {
                f1Var2 = new f1();
            }
            f1Var = f1Var2;
        }
        f1Var.t(aVar.b().getSelectAudio());
        f1Var.u(this.e == aVar.a());
        f1Var.s(new a(aVar, this));
        f1Var.l(aVar.b().getAudioInfoList());
    }

    public final ee.p<Integer, AudioInfoBean, td.t> q() {
        return this.f;
    }

    public final void r(ee.p<? super Integer, ? super AudioInfoBean, td.t> pVar) {
        this.f = pVar;
    }

    public final void s(int i) {
        this.e = i;
    }
}
