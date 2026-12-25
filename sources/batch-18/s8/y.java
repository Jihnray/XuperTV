package s8;

import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y extends s8.c<m8.o> implements m8.p {
    private boolean B0;
    private i8.v C0;
    private int D0;
    private s8.c<?> E0;
    private List<String> F0;
    private int G0;
    public Map<Integer, View> J0 = new LinkedHashMap();
    private final td.f H0 = td.h.a(d.e);
    private final td.f I0 = td.h.a(c.e);

    static final class a extends kotlin.jvm.internal.l implements ee.p<Integer, Boolean, td.t> {
        a() {
            super(2);
        }

        public final void b(int i, boolean z) {
            i8.v vVar = y.this.C0;
            if (vVar != null) {
                vVar.x(z);
            }
            y.this.G0 = i;
            y.this.P9(i, false);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
            return td.t.a;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<td.t> {
        b() {
            super(0);
        }

        public final void b() {
            ((RecyclerView) y.this.S9(R.id.recyclerView)).getChildAt(y.this.D0).requestFocus();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<f> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final f invoke() {
            return new f();
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<u0> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u0 invoke() {
            return new u0();
        }
    }

    @Override // s8.c
    public /* synthetic */ void Q7() {
        super.Q7();
        k9();
    }

    public View S9(int i) {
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

    @Override // s8.c
    public void k9() {
        this.J0.clear();
    }

    protected void o9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W9(y yVar) {
        kotlin.jvm.internal.k.f(yVar, "this$0");
        RecyclerView recyclerView = (RecyclerView) yVar.S9(R.id.recyclerView);
        View childAt = recyclerView != null ? recyclerView.getChildAt(0) : null;
        if (childAt == null) {
            return;
        }
        childAt.setSelected(true);
    }

    private final f X9() {
        return (f) this.I0.getValue();
    }

    private final u0 Y9() {
        return (u0) this.H0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aa(y yVar) {
        kotlin.jvm.internal.k.f(yVar, "this$0");
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) yVar.S9(i);
        View childAt = recyclerView != null ? recyclerView.getChildAt(1) : null;
        if (childAt != null) {
            childAt.setSelected(true);
        }
        RecyclerView recyclerView2 = (RecyclerView) yVar.S9(i);
        View childAt2 = recyclerView2 != null ? recyclerView2.getChildAt(0) : null;
        if (childAt2 == null) {
            return;
        }
        childAt2.setSelected(false);
    }

    @Override // s8.c
    protected boolean F9() {
        View childAt;
        s8.c<?> cVar = this.E0;
        if (!(cVar != null && cVar.K9())) {
            RecyclerView recyclerView = (RecyclerView) S9(R.id.recyclerView);
            if (!((recyclerView == null || (childAt = recyclerView.getChildAt(0)) == null || !childAt.hasFocus()) ? false : true)) {
                return false;
            }
        }
        return true;
    }

    @Override // s8.c
    public boolean G9() {
        s8.c<?> cVar = this.E0;
        return cVar != null && cVar.G9();
    }

    @Override // s8.c
    public boolean H9() {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mRootLayout);
        return (autoLinearLayout != null ? autoLinearLayout.getFocusedChild() : null) != null;
    }

    @Override // s8.c
    public boolean J9() {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mRootLayout);
        return autoLinearLayout != null && autoLinearLayout.getVisibility() == 0;
    }

    @Override // s8.c
    public void M9() {
        View childAt;
        View childAt2;
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) S9(i);
        if (recyclerView != null && (childAt2 = recyclerView.getChildAt(0)) != null) {
            childAt2.requestFocus();
        }
        RecyclerView recyclerView2 = (RecyclerView) S9(i);
        View childAt3 = recyclerView2 != null ? recyclerView2.getChildAt(0) : null;
        if (childAt3 != null) {
            childAt3.setSelected(false);
        }
        RecyclerView recyclerView3 = (RecyclerView) S9(i);
        if ((recyclerView3 == null || (childAt = recyclerView3.getChildAt(1)) == null || !childAt.isSelected()) ? false : true) {
            RecyclerView recyclerView4 = (RecyclerView) S9(i);
            View childAt4 = recyclerView4 != null ? recyclerView4.getChildAt(1) : null;
            if (childAt4 == null) {
                return;
            }
            childAt4.setSelected(false);
        }
    }

    @Override // s8.c
    public void P9(int i, boolean z) {
        View childAt;
        if (this.D0 == i) {
            return;
        }
        if (i == 0) {
            this.E0 = Y9();
        } else if (i == 1) {
            this.E0 = X9();
        }
        s8.c<?> cVar = this.E0;
        if (cVar != null) {
            F6().m().q(((AutoFrameLayout) S9(R.id.fragmentContainer)).getId(), cVar).h();
        }
        this.D0 = i;
        if (z) {
            if (i != 0) {
                RecyclerView recyclerView = (RecyclerView) S9(R.id.recyclerView);
                if (recyclerView != null) {
                    recyclerView.post(new Runnable() { // from class: s8.x
                        @Override // java.lang.Runnable
                        public final void run() {
                            y.aa(this.a);
                        }
                    });
                    return;
                }
                return;
            }
            int i2 = R.id.recyclerView;
            RecyclerView recyclerView2 = (RecyclerView) S9(i2);
            if (recyclerView2 != null && (childAt = recyclerView2.getChildAt(0)) != null) {
                childAt.requestFocus();
            }
            RecyclerView recyclerView3 = (RecyclerView) S9(i2);
            View childAt2 = recyclerView3 != null ? recyclerView3.getChildAt(1) : null;
            if (childAt2 == null) {
                return;
            }
            childAt2.setSelected(false);
        }
    }

    /* JADX INFO: renamed from: Z9, reason: from bridge method before code generation */
    public m8.o w9() {
        return new o8.t(this, this);
    }

    @Override // s8.c
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i == 22 && !((RecyclerView) S9(R.id.recyclerView)).hasFocus()) {
            s8.c<?> cVar = this.E0;
            if (cVar != null ? cVar.onKeyDown(i, keyEvent) : false) {
                return true;
            }
        }
        if (i == 20) {
            int i2 = R.id.recyclerView;
            if (((RecyclerView) S9(i2)).hasFocus()) {
                s8.c<?> cVar2 = this.E0;
                if (cVar2 != null && cVar2.J9()) {
                    i8.v vVar = this.C0;
                    if (vVar != null) {
                        vVar.x(true);
                    }
                    s8.c<?> cVar3 = this.E0;
                    if (cVar3 != null) {
                        cVar3.L9();
                    }
                } else {
                    i8.v vVar2 = this.C0;
                    if (vVar2 != null) {
                        vVar2.x(false);
                    }
                    View childAt = ((RecyclerView) S9(i2)).getChildAt(this.D0);
                    if (childAt != null) {
                        childAt.setSelected(false);
                    }
                }
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.fragment_member_center;
    }

    public void l9() {
        String string = a7().getString(R.string.personal_package_charge);
        kotlin.jvm.internal.k.e(string, "resources.getString(R.st….personal_package_charge)");
        String string2 = a7().getString(R.string.coupons_center);
        kotlin.jvm.internal.k.e(string2, "resources.getString(R.string.coupons_center)");
        this.F0 = ud.l.i(string, string2);
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) S9(i);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(K8(), 0, false));
        }
        i8.v vVar = new i8.v();
        this.C0 = vVar;
        vVar.n(this.F0);
        RecyclerView recyclerView2 = (RecyclerView) S9(i);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.C0);
        }
        i8.v vVar2 = this.C0;
        if (vVar2 != null) {
            vVar2.w(new a());
        }
        RecyclerView recyclerView3 = (RecyclerView) S9(i);
        if (recyclerView3 != null) {
            recyclerView3.post(new Runnable() { // from class: s8.w
                @Override // java.lang.Runnable
                public final void run() {
                    y.W9(this.a);
                }
            });
        }
        u0 u0VarY9 = Y9();
        this.E0 = u0VarY9;
        if (u0VarY9 != null) {
            F6().m().q(((AutoFrameLayout) S9(R.id.fragmentContainer)).getId(), u0VarY9).h();
        }
        O9(new b());
    }
}
