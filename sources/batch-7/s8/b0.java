package s8;

import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import com.module.event.UpdateRestrictStateEvent;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.UserInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b0 extends c<m8.q> implements m8.r {
    private List<String> G0;
    private i8.v H0;
    private int I0;
    private c<?> J0;
    public Map<Integer, View> K0 = new LinkedHashMap();
    private boolean B0 = true;
    private final td.f C0 = td.g.a(e.e);
    private final td.f D0 = td.g.a(d.e);
    private final td.f E0 = td.g.a(f.e);
    private final td.f F0 = td.g.a(a.e);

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

    public void k9() {
        this.K0.clear();
    }

    protected void o9() {
    }

    private final l W9() {
        return (l) this.F0.getValue();
    }

    private final l X9() {
        return (l) this.D0.getValue();
    }

    private final v Y9() {
        return (v) this.C0.getValue();
    }

    private final e1 Z9() {
        return (e1) this.E0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ba(b0 b0Var) {
        kotlin.jvm.internal.k.f(b0Var, "this$0");
        RecyclerView recyclerView = (RecyclerView) b0Var.S9(R.id.recyclerView);
        View childAt = recyclerView != null ? recyclerView.getChildAt(b0Var.I0) : null;
        if (childAt == null) {
            return;
        }
        childAt.setSelected(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ca(b0 b0Var) {
        kotlin.jvm.internal.k.f(b0Var, "this$0");
        RecyclerView recyclerView = (RecyclerView) b0Var.S9(R.id.recyclerView);
        View childAt = recyclerView != null ? recyclerView.getChildAt(0) : null;
        if (childAt == null) {
            return;
        }
        childAt.setSelected(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void da(int i) {
        if (this.I0 != i) {
            if (i == 0) {
                this.J0 = Y9();
            } else if (i == 1) {
                this.J0 = X9();
            } else if (i == 2) {
                this.J0 = Z9();
            } else if (i == 3) {
                this.J0 = W9();
            }
            c<?> cVar = this.J0;
            if (cVar != null) {
                F6().m().q(((AutoFrameLayout) S9(R.id.fragmentContainer)).getId(), cVar).h();
            }
        }
        this.I0 = i;
    }

    protected boolean F9() {
        View childAt;
        RecyclerView recyclerView;
        c<?> cVar = this.J0;
        if ((cVar != null && cVar.K9()) && (recyclerView = (RecyclerView) S9(R.id.recyclerView)) != null) {
            recyclerView.post(new z(this));
        }
        c<?> cVar2 = this.J0;
        if (!(cVar2 != null && cVar2.K9())) {
            RecyclerView recyclerView2 = (RecyclerView) S9(R.id.recyclerView);
            if (!((recyclerView2 == null || (childAt = recyclerView2.getChildAt(0)) == null || !childAt.hasFocus()) ? false : true)) {
                return false;
            }
        }
        return true;
    }

    public boolean G9() {
        c<?> cVar = this.J0;
        return cVar != null && cVar.G9();
    }

    public boolean H9() {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mRootLayout);
        return (autoLinearLayout != null ? autoLinearLayout.getFocusedChild() : null) != null;
    }

    public boolean J9() {
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) S9(R.id.mRootLayout);
        return autoLinearLayout != null && autoLinearLayout.getVisibility() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048 */
    public void M9() {
        boolean z;
        View childAt;
        View childAt2;
        RecyclerView recyclerView = (RecyclerView) S9(R.id.recyclerView);
        if (recyclerView != null && (childAt2 = recyclerView.getChildAt(0)) != null) {
            childAt2.requestFocus();
        }
        List<String> list = this.G0;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    ud.j.l();
                }
                int i3 = R.id.recyclerView;
                RecyclerView recyclerView2 = (RecyclerView) S9(i3);
                if (recyclerView2 != null && (childAt = recyclerView2.getChildAt(i)) != null) {
                    z = childAt.isSelected();
                }
                if (z) {
                    RecyclerView recyclerView3 = (RecyclerView) S9(i3);
                    View childAt3 = recyclerView3 != null ? recyclerView3.getChildAt(i) : null;
                    if (childAt3 != null) {
                        childAt3.setSelected(false);
                    }
                }
                i = i2;
            }
        }
    }

    /* JADX INFO: renamed from: aa, reason: from bridge method before code generation */
    public m8.q w9() {
        return new o8.u(this, this);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i == 4) {
            RecyclerView recyclerView = (RecyclerView) S9(R.id.recyclerView);
            if (!(recyclerView != null && recyclerView.hasFocus())) {
                c<?> cVar = this.J0;
                if (cVar != null ? cVar.onKeyDown(i, keyEvent) : false) {
                    return true;
                }
            }
        }
        if (i == 20) {
            int i2 = R.id.recyclerView;
            RecyclerView recyclerView2 = (RecyclerView) S9(i2);
            if (recyclerView2 != null && recyclerView2.hasFocus()) {
                c<?> cVar2 = this.J0;
                if ((cVar2 == null || cVar2.I9()) ? false : true) {
                    RecyclerView recyclerView3 = (RecyclerView) S9(i2);
                    View childAt = recyclerView3 != null ? recyclerView3.getChildAt(this.I0) : null;
                    if (childAt != null) {
                        childAt.setSelected(false);
                    }
                } else {
                    i8.v vVar = this.H0;
                    if (vVar != null) {
                        vVar.x(true);
                    }
                    c<?> cVar3 = this.J0;
                    if (cVar3 != null) {
                        cVar3.L9();
                    }
                }
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void updateRestrictStateEvent(UpdateRestrictStateEvent updateRestrictStateEvent) {
        kotlin.jvm.internal.k.f(updateRestrictStateEvent, "event");
        X0();
    }

    public boolean v9() {
        return this.B0;
    }

    public int y9() {
        return R.layout.fragment_my_list;
    }

    private final void X0() {
        String restrictedStatus;
        List<String> list;
        String string = a7().getString(R.string.personal_recorde);
        kotlin.jvm.internal.k.e(string, "resources.getString(R.string.personal_recorde)");
        String string2 = a7().getString(R.string.personal_my_collection);
        kotlin.jvm.internal.k.e(string2, "resources.getString(R.st…g.personal_my_collection)");
        String string3 = a7().getString(R.string.personal_my_list);
        kotlin.jvm.internal.k.e(string3, "resources.getString(R.string.personal_my_list)");
        this.G0 = ud.j.i(new String[]{string, string2, string3});
        UserInfo userInfoX = eb.e0.a.x();
        if (userInfoX != null) {
            restrictedStatus = userInfoX.getRestrictedStatus();
        } else {
            restrictedStatus = null;
        }
        if (kotlin.jvm.internal.k.a(restrictedStatus, "1")) {
            k2.a aVar = k2.a.a;
            if ((aVar.a().H() || aVar.a().r()) && (list = this.G0) != null) {
                String string4 = a7().getString(R.string.personal_my_favorite_adult);
                kotlin.jvm.internal.k.e(string4, "resources.getString(R.st…rsonal_my_favorite_adult)");
                list.add(string4);
            }
        }
        int i = R.id.recyclerView;
        RecyclerView recyclerView = (RecyclerView) S9(i);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(K8(), 0, false));
        }
        i8.v vVar = new i8.v();
        this.H0 = vVar;
        vVar.n(this.G0);
        RecyclerView recyclerView2 = (RecyclerView) S9(i);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.H0);
        }
        i8.v vVar2 = this.H0;
        if (vVar2 != null) {
            vVar2.w(new c(this));
        }
        RecyclerView recyclerView3 = (RecyclerView) S9(i);
        if (recyclerView3 != null) {
            recyclerView3.post(new a0(this));
        }
    }

    public void l9() {
        X0();
        v vVar = new v();
        this.J0 = vVar;
        F6().m().q(((AutoFrameLayout) S9(R.id.fragmentContainer)).getId(), vVar).h();
        O9(new b(this));
    }
}
