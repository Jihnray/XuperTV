package wc;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.p1;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.vod.R;
import core.request.result.PersonDetailInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mc.u2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y extends wc.d<qc.e> implements qc.f {
    private int A0;
    private boolean B0;
    private TextView D0;
    private TextView E0;
    private ViewGroup F0;
    private l G0;
    private boolean I0;
    private boolean z0;
    public Map<Integer, View> J0 = new LinkedHashMap();
    private String C0 = "";
    private final td.f H0 = td.h.a(d.e);

    public static final class a implements mc.b1 {
        a() {
        }

        @Override // mc.b1
        public boolean a(View view, int i, KeyEvent keyEvent, c9.g gVar) {
            kotlin.jvm.internal.k.f(view, "v");
            kotlin.jvm.internal.k.f(keyEvent, "event");
            kotlin.jvm.internal.k.f(gVar, "holder");
            if (keyEvent.getAction() == 0 && i == 22) {
                y yVar = y.this;
                int i2 = R.id.mVgvShowResult;
                if (((VerticalGridView) yVar.H9(i2)).getSelectedPosition() + 1 == y.this.O9().getItemCount()) {
                    new ca.b().a(view).start();
                    return true;
                }
                if (gVar.getAdapterPosition() % 5 != 4) {
                    return false;
                }
                ((VerticalGridView) y.this.H9(i2)).setSelectedPosition(gVar.getAdapterPosition() + 1);
                return true;
            }
            if (keyEvent.getAction() == 0 && i == 21) {
                if (gVar.getAdapterPosition() % 5 != 0) {
                    return false;
                }
                l lVar = y.this.G0;
                if (lVar != null) {
                    lVar.D0();
                }
                return true;
            }
            if (keyEvent.getAction() != 0 || i != 20) {
                if (keyEvent.getAction() != 0 || i != 19 || ((VerticalGridView) y.this.H9(R.id.mVgvShowResult)).getSelectedPosition() >= 5) {
                    return false;
                }
                l lVar2 = y.this.G0;
                if (lVar2 != null) {
                    lVar2.J();
                }
                return true;
            }
            y yVar2 = y.this;
            int i3 = R.id.mVgvShowResult;
            if (((VerticalGridView) yVar2.H9(i3)).getSelectedPosition() + 1 == y.this.O9().getItemCount()) {
                new ca.b().b(view).start();
                return true;
            }
            if (y.this.A0 <= 0) {
                return false;
            }
            int i4 = y.this.A0 % 5;
            if (((VerticalGridView) y.this.H9(i3)).getSelectedPosition() < y.this.A0 - (i4 != 0 ? i4 : 5)) {
                return false;
            }
            new ca.b().b(view).start();
            return true;
        }

        @Override // mc.b1
        public void b(PersonDetailInfo personDetailInfo, int i) {
            kotlin.jvm.internal.k.f(personDetailInfo, "data");
            p1.a.w(((qc.e) y.this.u9()).x(), 2);
            if (personDetailInfo.getName() == null) {
                ca.i.a.b(((qc.e) y.this.u9()).x(), "", "", i + 1);
            } else {
                ca.i iVar = ca.i.a;
                String strX = ((qc.e) y.this.u9()).x();
                String name = personDetailInfo.getName();
                kotlin.jvm.internal.k.c(name);
                iVar.b(strX, "", name, i + 1);
            }
            l lVar = y.this.G0;
            if (lVar != null) {
                lVar.M2(personDetailInfo);
            }
        }
    }

    public static final class b extends RecyclerView.u {
        b() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
            Context contextG6 = y.this.G6();
            if (contextG6 == null || m0.e.a(contextG6)) {
                return;
            }
            if (i == 0) {
                com.bumptech.glide.c.u(contextG6).q();
            } else if (i == 1 || i == 2) {
                com.bumptech.glide.c.u(contextG6).p();
            }
        }
    }

    public static final class c extends com.open.leanback.widget.j {
        c() {
        }

        public void a(RecyclerView recyclerView, RecyclerView.f0 f0Var, int i, int i2) {
            int itemCount;
            super.a(recyclerView, f0Var, i, i2);
            RecyclerView.h adapter = ((VerticalGridView) y.this.H9(R.id.mVgvShowResult)).getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            if (itemCount < y.this.A0 && !y.this.B0 && i >= itemCount - 10) {
                y.this.B0 = true;
                ((qc.e) y.this.u9()).t();
            }
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<u2> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u2 invoke() {
            return new u2();
        }
    }

    public View H9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.J0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // wc.d
    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    @Override // wc.d
    public void k9() {
        this.J0.clear();
    }

    @Override // qc.f
    public void m() {
        this.B0 = false;
        O9().d();
        if (this.F0 == null) {
            View viewInflate = ((ViewStub) H9(R.id.mVsNoResult)).inflate();
            kotlin.jvm.internal.k.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            this.F0 = (ViewGroup) viewInflate;
        }
        ViewGroup viewGroup = this.F0;
        kotlin.jvm.internal.k.c(viewGroup);
        viewGroup.setVisibility(0);
        TextView textView = this.E0;
        if (textView != null) {
            textView.setText("(0)");
        }
        p1.a.F(((qc.e) u9()).x(), 2);
    }

    protected void o9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u2 O9() {
        return (u2) this.H0.getValue();
    }

    private final void Q9() {
        if (this.z0) {
            return;
        }
        this.z0 = true;
        O9().w(new a());
        int i = R.id.mVgvShowResult;
        ((VerticalGridView) H9(i)).setItemAnimator(null);
        ((VerticalGridView) H9(i)).setAdapter(O9());
        VerticalGridView verticalGridView = (VerticalGridView) H9(i);
        kotlin.jvm.internal.k.e(verticalGridView, "mVgvShowResult");
        ca.c0.p(verticalGridView, true, false, null, 6, null);
        ((VerticalGridView) H9(i)).addOnScrollListener(new b());
        ((VerticalGridView) H9(i)).setOnChildViewHolderSelectedListener(new c());
        if (wa.b.f(this.C0)) {
            G9(this.C0);
            this.C0 = "";
        }
    }

    @Override // wc.d
    public void E9(TextView textView, TextView textView2) {
        kotlin.jvm.internal.k.f(textView, "navView");
        kotlin.jvm.internal.k.f(textView2, "numView");
        this.D0 = textView;
        this.E0 = textView2;
    }

    @Override // wc.d
    public void G9(String str) {
        kotlin.jvm.internal.k.f(str, "keyword");
        if (z9()) {
            ((qc.e) u9()).c(str);
        } else {
            this.C0 = str;
        }
    }

    public void N9(l lVar) {
        kotlin.jvm.internal.k.f(lVar, "parent");
        this.G0 = lVar;
    }

    /* JADX INFO: renamed from: P9, reason: from bridge method before code generation */
    public qc.e w9() {
        return new sc.d0(this, this);
    }

    @Override // qc.f
    public void Q() {
        TextView textView = this.E0;
        if (textView != null) {
            textView.setText("");
        }
        O9().d();
        ViewGroup viewGroup = this.F0;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    @Override // qc.f
    public void a() {
        ((LoadingView) H9(R.id.mLvLoading)).setVisibility(0);
    }

    @Override // qc.f
    public void b() {
        ((LoadingView) H9(R.id.mLvLoading)).setVisibility(8);
    }

    @Override // qc.f
    public void i(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.B0 = false;
        l lVar = this.G0;
        if (lVar != null) {
            lVar.B0(str);
        }
    }

    public void l9() {
        TextView textView = this.D0;
        if (textView == null) {
            return;
        }
        textView.setText(K8().getString(R.string.search_type_cast));
    }

    @Override // qc.f
    public void q(List<PersonDetailInfo> list) {
        kotlin.jvm.internal.k.f(list, "data");
        this.B0 = false;
        O9().b(list);
    }

    @Override // qc.f
    public void t(List<PersonDetailInfo> list, int i) {
        kotlin.jvm.internal.k.f(list, "data");
        this.B0 = false;
        O9().l(list);
        this.A0 = i;
        TextView textView = this.E0;
        if (textView == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        int i2 = this.A0;
        sb2.append(i2 > 999 ? "999+" : Integer.valueOf(i2));
        sb2.append(')');
        textView.setText(sb2.toString());
    }

    public boolean v9() {
        return this.I0;
    }

    public int y9() {
        return R.layout.frag_vod_director;
    }

    @Override // wc.d
    public boolean F9() {
        if (O9().getItemCount() > 0) {
            return ((VerticalGridView) H9(R.id.mVgvShowResult)).requestFocus();
        }
        return false;
    }

    public void g8() {
        super.g8();
        Q9();
    }
}
