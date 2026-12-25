package s8;

import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.google.gson.reflect.TypeToken;
import com.mine.R;
import com.module.event.UpdateCouponReceiveStatus;
import com.module.view.LoadingView;
import com.widget.recyclerView.LinearLayoutManagerTV;
import com.widget.recyclerView.RecyclerViewTV;
import com.widget.utils.SimpleItemDecoration;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.AvailableCouponCodeList;
import core.request.result.CouponCodeList;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f extends s8.c<m8.e> implements m8.f {
    public static final a L0 = new a(null);
    private static boolean M0;
    private boolean B0;
    public boolean D0;
    private List<String> E0;
    private int G0;
    public r8.l I0;
    public r8.d J0;
    public Map<Integer, View> K0 = new LinkedHashMap();
    public String C0 = "";
    private final td.f F0 = td.h.a(e.e);
    private final SimpleItemDecoration H0 = new SimpleItemDecoration(bd.b.j(1), true, false, 4, null);

    static final class b extends kotlin.jvm.internal.l implements ee.p<Integer, CouponCodeList, td.t> {
        b() {
            super(2);
        }

        public final void b(int i, CouponCodeList couponCodeList) {
            kotlin.jvm.internal.k.f(couponCodeList, "bean");
            f.this.G0 = i;
            if (kotlin.jvm.internal.k.a(couponCodeList.getStatus(), "0")) {
                f.L0.a(true);
                Fragment fragmentT6 = f.this.T6();
                y yVar = fragmentT6 instanceof y ? (y) fragmentT6 : null;
                if (yVar != null) {
                    yVar.P9(0, true);
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Number) obj).intValue(), (CouponCodeList) obj2);
            return td.t.a;
        }
    }

    public static final class d implements m9.n {
        d() {
        }

        public void a() {
            ((m8.e) f.this.u9()).h1();
        }

        public void cancel() {
            f.this.X5();
            f.this.X9().m9();
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<i8.d> {
        public static final e e = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final i8.d invoke() {
            return new i8.d();
        }
    }

    @Override // s8.c
    protected boolean F9() {
        return false;
    }

    @Override // s8.c
    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public View S9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.K0;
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

    @Override // m8.f
    public void h2(List<CouponCodeList> list) {
        if ((list != null ? list.size() : 0) <= 0) {
            D4();
            return;
        }
        kotlin.jvm.internal.k.c(list);
        for (CouponCodeList couponCodeList : list) {
        }
        aa();
        V9().n(list);
        if (this.D0) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    ud.l.l();
                }
                arrayList.add(list.get(i).getId());
                i = i2;
            }
            List<String> list2 = this.E0;
            if (list2 == null) {
                kotlin.jvm.internal.k.u("mCouponIdList");
                list2 = null;
            }
            int i3 = 0;
            for (Object obj2 : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    ud.l.l();
                }
                String str = (String) obj2;
                if (arrayList.contains(str)) {
                    arrayList.remove(str);
                }
                i3 = i4;
            }
            ArrayList arrayList2 = new ArrayList();
            int i5 = 0;
            for (Object obj3 : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    ud.l.l();
                }
                CouponCodeList couponCodeList2 = (CouponCodeList) obj3;
                if (arrayList.contains(couponCodeList2.getId())) {
                    arrayList2.add(couponCodeList2);
                }
                i5 = i6;
            }
            da(new r8.d(arrayList2));
            if (wa.b.g(arrayList2)) {
                r8.d dVarW9 = W9();
                androidx.fragment.app.o oVarF6 = F6();
                kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
                dVarW9.B9(oVarF6, "ReceivedCouponDialog");
            }
            this.D0 = false;
        }
    }

    @Override // s8.c
    public void k9() {
        this.K0.clear();
    }

    protected void o9() {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(boolean z) {
            f.M0 = z;
        }
    }

    public static final class c extends TypeToken<List<String>> {
        c() {
        }
    }

    private final i8.d V9() {
        return (i8.d) this.F0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z9(f fVar) {
        View childAt;
        kotlin.jvm.internal.k.f(fVar, "this$0");
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) fVar.S9(R.id.mRvList);
        if (recyclerViewTV == null || (childAt = recyclerViewTV.getChildAt(0)) == null) {
            return;
        }
        childAt.requestFocus();
    }

    private final void aa() {
        LoadingView loadingView = (LoadingView) S9(R.id.mLoadingView);
        if (loadingView != null) {
            loadingView.setVisibility(8);
        }
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mLLEmpty);
        if (autoLinearLayout != null) {
            autoLinearLayout.setVisibility(8);
        }
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) S9(R.id.mRvList);
        if (recyclerViewTV == null) {
            return;
        }
        recyclerViewTV.setVisibility(0);
    }

    private final void ba() {
        ((Button) S9(R.id.mShowCouponBtn)).setOnClickListener(new View.OnClickListener() { // from class: s8.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.ca(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ca(f fVar, View view) {
        kotlin.jvm.internal.k.f(fVar, "this$0");
        fVar.fa();
    }

    @Override // m8.f
    public void D4() {
        LoadingView loadingView = (LoadingView) S9(R.id.mLoadingView);
        if (loadingView != null) {
            loadingView.setVisibility(8);
        }
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mLLEmpty);
        if (autoLinearLayout != null) {
            autoLinearLayout.setVisibility(0);
        }
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) S9(R.id.mRvList);
        if (recyclerViewTV == null) {
            return;
        }
        recyclerViewTV.setVisibility(8);
    }

    @Override // m8.f
    public void F0(List<AvailableCouponCodeList> list) {
        if (list != null) {
            ea(new r8.l());
            X9().I9(new d());
            X9().H9(list);
            if (M0) {
                M0 = false;
                X5();
            } else {
                r8.l lVarX9 = X9();
                androidx.fragment.app.o oVarF6 = F6();
                kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
                lVarX9.B9(oVarF6, "ReceivableCouponDialog");
            }
        }
    }

    @Override // s8.c
    public boolean G9() {
        View childAt;
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mLlCouponGetHint);
        if (autoLinearLayout != null && autoLinearLayout.hasFocus()) {
            return true;
        }
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) S9(R.id.mRvList);
        return recyclerViewTV != null && (childAt = recyclerViewTV.getChildAt(0)) != null && childAt.hasFocus();
    }

    @Override // m8.f
    public void I() {
        LoadingView loadingView = (LoadingView) S9(R.id.mLoadingView);
        if (loadingView == null) {
            return;
        }
        loadingView.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 */
    /* JADX WARN: Code duplicated, block: B:26:? */
    @Override // s8.c
    public boolean J9() {
        LoadingView loadingView;
        boolean z;
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) S9(R.id.mRvList);
        if (recyclerViewTV != null && recyclerViewTV.getVisibility() == 0) {
            loadingView = (LoadingView) S9(R.id.mLoadingView);
            if (loadingView == null && loadingView.getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        } else {
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mLlCouponGetHint);
            if (autoLinearLayout != null && autoLinearLayout.getVisibility() == 0) {
                loadingView = (LoadingView) S9(R.id.mLoadingView);
                if (loadingView == null) {
                    z = false;
                } else {
                    z = false;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // s8.c
    public boolean K9() {
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) S9(R.id.mRvList);
        if (recyclerViewTV != null && recyclerViewTV.hasFocus()) {
            return true;
        }
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mLlCouponGetHint);
        return autoLinearLayout != null && autoLinearLayout.hasFocus();
    }

    @Override // s8.c
    public void L9() {
        RecyclerViewTV recyclerViewTV;
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mLlCouponGetHint);
        if (autoLinearLayout != null && autoLinearLayout.getVisibility() == 0) {
            Button button = (Button) S9(R.id.mShowCouponBtn);
            if (button != null) {
                button.requestFocus();
                return;
            }
            return;
        }
        int i = R.id.mRvList;
        RecyclerViewTV recyclerViewTV2 = (RecyclerViewTV) S9(i);
        if (!(recyclerViewTV2 != null && recyclerViewTV2.getVisibility() == 0) || (recyclerViewTV = (RecyclerViewTV) S9(i)) == null) {
            return;
        }
        recyclerViewTV.post(new Runnable() { // from class: s8.d
            @Override // java.lang.Runnable
            public final void run() {
                f.Z9(this.a);
            }
        });
    }

    @Override // m8.f
    public void P4(String str) {
        kotlin.jvm.internal.k.f(str, "msg");
        int iHashCode = str.hashCode();
        if (iHashCode == -1867169789) {
            if (str.equals("success")) {
                eb.e0 e0Var = eb.e0.a;
                e0Var.Z(false);
                e0Var.b();
                e0Var.h0(0);
                re.c.d().m(new UpdateCouponReceiveStatus());
                String string = a7().getString(R.string.coupons_retrieve_success);
                kotlin.jvm.internal.k.e(string, "resources.getString(R.st…coupons_retrieve_success)");
                Toast.makeText(G6(), string, 0).show();
                X9().m9();
                X5();
                return;
            }
            return;
        }
        if (iHashCode != -1787829842) {
            if (iHashCode == -1281977283 && str.equals("failed")) {
                if (eb.e0.a.t() > 2) {
                    String string2 = a7().getString(R.string.coupons_retrieve_failed_again);
                    kotlin.jvm.internal.k.e(string2, "resources.getString(R.st…ns_retrieve_failed_again)");
                    Toast.makeText(G6(), string2, 1).show();
                    return;
                } else {
                    String string3 = a7().getString(R.string.coupons_retrieve_failed);
                    kotlin.jvm.internal.k.e(string3, "resources.getString(R.st….coupons_retrieve_failed)");
                    Toast.makeText(G6(), string3, 0).show();
                    return;
                }
            }
            return;
        }
        if (str.equals("noQualification")) {
            String string4 = a7().getString(R.string.coupons_activity_expired);
            kotlin.jvm.internal.k.e(string4, "resources.getString(R.st…coupons_activity_expired)");
            Toast.makeText(G6(), string4, 0).show();
            eb.e0 e0Var2 = eb.e0.a;
            e0Var2.b();
            re.c.d().m(new UpdateCouponReceiveStatus());
            e0Var2.h0(0);
            e0Var2.Z(false);
            X9().m9();
            X5();
        }
    }

    public final r8.d W9() {
        r8.d dVar = this.J0;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.k.u("mCouponDialog");
        return null;
    }

    @Override // m8.f
    public void X5() {
        if (eb.e0.a.G()) {
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mLlCouponGetHint);
            if (autoLinearLayout != null) {
                autoLinearLayout.setVisibility(0);
            }
            AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) S9(R.id.mLayoutCouponTips);
            if (autoLinearLayout2 == null) {
                return;
            }
            autoLinearLayout2.setVisibility(8);
            return;
        }
        AutoLinearLayout autoLinearLayout3 = (AutoLinearLayout) S9(R.id.mLayoutCouponTips);
        if (autoLinearLayout3 != null) {
            autoLinearLayout3.setVisibility(0);
        }
        AutoLinearLayout autoLinearLayout4 = (AutoLinearLayout) S9(R.id.mLlCouponGetHint);
        if (autoLinearLayout4 == null) {
            return;
        }
        autoLinearLayout4.setVisibility(8);
    }

    public final r8.l X9() {
        r8.l lVar = this.I0;
        if (lVar != null) {
            return lVar;
        }
        kotlin.jvm.internal.k.u("mReceivableCouponDialog");
        return null;
    }

    /* JADX INFO: renamed from: Y9, reason: from bridge method before code generation */
    public m8.e w9() {
        return new o8.h(this, this);
    }

    @Override // m8.f
    public void a() {
        LoadingView loadingView = (LoadingView) S9(R.id.mLoadingView);
        if (loadingView == null) {
            return;
        }
        loadingView.setVisibility(0);
    }

    public final void da(r8.d dVar) {
        kotlin.jvm.internal.k.f(dVar, "<set-?>");
        this.J0 = dVar;
    }

    public final void ea(r8.l lVar) {
        kotlin.jvm.internal.k.f(lVar, "<set-?>");
        this.I0 = lVar;
    }

    public void l9() {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mLayoutCouponTips);
        if (autoLinearLayout != null) {
            autoLinearLayout.setVisibility(0);
        }
        V9().setHasStableIds(true);
        int i = R.id.mRvList;
        RecyclerViewTV recyclerViewTV = (RecyclerViewTV) S9(i);
        if (recyclerViewTV != null) {
            recyclerViewTV.setHasFixedSize(true);
        }
        RecyclerViewTV recyclerViewTV2 = (RecyclerViewTV) S9(i);
        if (recyclerViewTV2 != null) {
            recyclerViewTV2.setLayoutManager(new LinearLayoutManagerTV(G6(), 1, false));
        }
        RecyclerViewTV recyclerViewTV3 = (RecyclerViewTV) S9(i);
        if (recyclerViewTV3 != null) {
            recyclerViewTV3.setAdapter(V9());
        }
        RecyclerViewTV recyclerViewTV4 = (RecyclerViewTV) S9(i);
        if (recyclerViewTV4 != null) {
            recyclerViewTV4.addItemDecoration(this.H0);
        }
        V9().x(new b());
        if (this.D0) {
            if (this.C0.length() > 0) {
                Object objFromJson = v2.d.a().fromJson(this.C0, new c().getType());
                kotlin.jvm.internal.k.e(objFromJson, "getJsoner().fromJson(cou…eList<String>>() {}.type)");
                this.E0 = (List) objFromJson;
            } else {
                this.E0 = new ArrayList();
            }
        }
        ba();
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.fragment_coupon;
    }

    private final void fa() {
        if (X9() != null) {
            r8.l lVarX9 = X9();
            androidx.fragment.app.o oVarF6 = F6();
            kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
            lVarX9.B9(oVarF6, "ReceivableCouponDialog");
            return;
        }
        String string = a7().getString(R.string.coupons_activity_expired);
        kotlin.jvm.internal.k.e(string, "resources.getString(R.st…coupons_activity_expired)");
        Toast.makeText(G6(), string, 0).show();
    }

    public void e8() {
        super.e8();
        ((m8.e) u9()).M2();
    }
}
