package wc;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.vod.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k extends e9.d<qc.a> implements qc.b {
    public static final a F0 = new a(null);
    private int A0;
    private int B0;
    private boolean C0;
    private boolean D0;
    private mc.o0 y0;
    public Map<Integer, View> E0 = new LinkedHashMap();
    private String z0 = "";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final k a(String str) {
            kotlin.jvm.internal.k.f(str, "concreteColumnCode");
            k kVar = new k();
            Bundle bundle = new Bundle();
            bundle.putString("key_concrete_column_code", str);
            kVar.T8(bundle);
            return kVar;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<Boolean> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke() {
            ee.a aVarU9 = k.this.u9();
            if (aVarU9 != null) {
                aVarU9.invoke();
            }
            return Boolean.TRUE;
        }
    }

    public static final class c extends com.open.leanback.widget.j {
        c() {
        }

        public void a(RecyclerView recyclerView, RecyclerView.f0 f0Var, int i, int i2) {
            super.a(recyclerView, f0Var, i, i2);
            if (k.this.A0 < k.this.B0 && !k.this.C0 && i >= k.this.A0 - 2) {
                k.this.C0 = true;
                qc.a aVarD9 = k.D9(k.this);
                if (aVarD9 != null) {
                    aVarD9.Q();
                }
            }
        }
    }

    public static final class d implements m9.t0.a {
        public void b(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
        }

        d() {
        }

        public void a(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
            ca.h.j.a().w();
            v2.e.a("nuf");
            Context contextG6 = k.this.G6();
            if (contextG6 != null) {
                k kVar = k.this;
                l9.e eVar = l9.e.a;
                String strH = m2.c.h(kVar.G6());
                kotlin.jvm.internal.k.e(strH, "getPackageName(context)");
                l9.e.f(eVar, contextG6, strH, false, false, 12, null);
            }
        }
    }

    private final void J9() {
        this.C0 = false;
        qc.a aVar = (qc.a) v9();
        if (aVar != null) {
            aVar.f3(this.z0);
        }
        qc.a aVar2 = (qc.a) v9();
        if (aVar2 != null) {
            aVar2.w0();
        }
    }

    public View A9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.E0;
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

    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    @Override // qc.b
    public void b6() {
        this.A0 = 0;
    }

    public void k9() {
        this.E0.clear();
    }

    public void l9() {
    }

    public void p9() {
    }

    private final void H9() {
        int i = R.id.mListView;
        ((VerticalGridView) A9(i)).setClipChildren(false);
        ((VerticalGridView) A9(i)).setClipToPadding(false);
    }

    /* JADX INFO: renamed from: I9, reason: from bridge method before code generation */
    public qc.a x9() {
        return new sc.u(this, this);
    }

    @Override // qc.b
    public void K2(nc.d dVar) {
        kotlin.jvm.internal.k.f(dVar, "homeVodExtra");
        mc.o0 o0Var = this.y0;
        if (o0Var != null) {
            o0Var.j(dVar);
        }
    }

    @Override // qc.b
    public void N4(nc.d dVar) {
        kotlin.jvm.internal.k.f(dVar, "homeVodExtra");
        mc.o0 o0Var = this.y0;
        if (o0Var != null) {
            o0Var.g(dVar);
        }
    }

    public boolean U4() {
        int i = R.id.mListView;
        VerticalGridView verticalGridView = (VerticalGridView) A9(i);
        if (verticalGridView != null && verticalGridView.getVisibility() == 0) {
            mc.o0 o0Var = this.y0;
            if ((o0Var != null ? o0Var.getItemCount() : 0) > 0) {
                VerticalGridView verticalGridView2 = (VerticalGridView) A9(i);
                if ((verticalGridView2 != null ? verticalGridView2.hasFocus() : false) && ((LoadingView) A9(R.id.mLoadingView)).getVisibility() != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // qc.b
    public void W5() {
        ((VerticalGridView) A9(R.id.mListView)).setVisibility(0);
        ArrayList<nc.d> arrayList = new ArrayList<>();
        arrayList.add(new nc.d(0, nc.e.e(), null, null, null, false, 48, null));
        mc.o0 o0Var = this.y0;
        if (o0Var != null) {
            o0Var.i(arrayList);
        }
    }

    public boolean X4() {
        VerticalGridView verticalGridView = (VerticalGridView) A9(R.id.mListView);
        return verticalGridView != null && verticalGridView.getVisibility() == 0;
    }

    @Override // qc.b
    public void Z5(ArrayList<nc.d> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "homeVodExtras");
        ((VerticalGridView) A9(R.id.mListView)).setVisibility(0);
        mc.o0 o0Var = this.y0;
        if (o0Var != null) {
            o0Var.i(arrayList);
        }
    }

    @Override // qc.b
    public void h3(ArrayList<nc.d> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "homeVodExtras");
        mc.o0 o0Var = this.y0;
        if (o0Var != null) {
            o0Var.a(arrayList);
        }
    }

    @Override // qc.b
    public void n4(int i) {
        this.A0 += i;
    }

    @Override // qc.b
    public void n5(boolean z) {
        ((LoadingView) A9(R.id.mLoadingView)).setVisibility(z ? 0 : 8);
    }

    public int n9() {
        return R.layout.fragment_home_vod;
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i != 4 && (i != 21 || !K9())) {
            return false;
        }
        ee.a aVarT9 = t9();
        if (aVarT9 == null) {
            return true;
        }
        aVarT9.invoke();
        return true;
    }

    @Override // qc.b
    public void r5(boolean z) {
        this.C0 = z;
    }

    public boolean w9() {
        return this.D0;
    }

    @Override // qc.b
    public void y2(int i) {
        this.B0 = i;
    }

    public static final /* synthetic */ qc.a D9(k kVar) {
        return (qc.a) kVar.v9();
    }

    @Override // qc.b
    public void J4() {
        boolean zIsFinishing;
        String string;
        String string2;
        if (z6() != null) {
            androidx.fragment.app.e eVarZ6 = z6();
            if (eVarZ6 != null) {
                zIsFinishing = eVarZ6.isFinishing();
            } else {
                zIsFinishing = true;
            }
            if (!zIsFinishing && !r7()) {
                ca.d1 d1Var = ca.d1.a;
                androidx.fragment.app.o oVarF6 = F6();
                kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
                StringBuilder sb2 = new StringBuilder();
                Context contextG6 = G6();
                String string3 = null;
                if (contextG6 != null) {
                    string = contextG6.getString(com.module.R.string.error_code_net_type);
                } else {
                    string = null;
                }
                sb2.append(string);
                sb2.append('2');
                Context contextG7 = G6();
                if (contextG7 != null) {
                    string3 = contextG7.getString(com.module.R.string.cdn_ee2);
                }
                sb2.append(string3);
                String string4 = sb2.toString();
                if (string4 == null) {
                    string4 = "";
                }
                Context contextG8 = G6();
                if (contextG8 == null || (string2 = contextG8.getString(com.module.R.string.commmon_exit_text)) == null) {
                    string2 = "";
                }
                ca.d1.j(d1Var, oVarF6, string4, "", string2, true, new d(), false, null, false, 384, null);
            }
        }
    }

    public boolean K9() {
        Activity activity;
        View currentFocus;
        Context contextG6 = G6();
        View viewFocusSearch = null;
        if (contextG6 instanceof Activity) {
            activity = (Activity) contextG6;
        } else {
            activity = null;
        }
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            viewFocusSearch = currentFocus.focusSearch(17);
        }
        if (viewFocusSearch == null || viewFocusSearch.getId() != R.id.mRlTabItem) {
            return false;
        }
        return true;
    }

    public boolean T2() {
        if (X4()) {
            return ((VerticalGridView) A9(R.id.mListView)).requestFocus();
        }
        return false;
    }

    public void m9() {
        String string;
        Bundle bundleE6 = E6();
        String str = "";
        if (bundleE6 != null) {
            string = bundleE6.getString("key_concrete_column_code", "");
        } else {
            string = null;
        }
        if (string != null) {
            str = string;
        }
        this.z0 = str;
        Context contextG6 = G6();
        if (contextG6 != null) {
            mc.o0 o0Var = new mc.o0(contextG6, new b());
            this.y0 = o0Var;
            kotlin.jvm.internal.k.c(o0Var);
            o0Var.h(this.z0);
            int i = R.id.mListView;
            VerticalGridView verticalGridView = (VerticalGridView) A9(i);
            kotlin.jvm.internal.k.e(verticalGridView, "mListView");
            ca.c0.p(verticalGridView, true, false, null, 6, null);
            ((VerticalGridView) A9(i)).setAdapter(this.y0);
            ((VerticalGridView) A9(i)).setOnChildViewHolderSelectedListener(new c());
        }
    }

    public void o9() {
        H9();
        J9();
    }

    public void q9() {
        H9();
    }

    @Override // qc.b
    public void w0() {
        W5();
    }
}
