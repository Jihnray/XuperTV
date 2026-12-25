package p7;

import android.app.Dialog;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import androidx.fragment.app.Fragment;
import com.common.utils.mark.live.LiveReserveRootView;
import com.live.R;
import com.live.bean.ReserveDate;
import com.live.db.ReservationList;
import com.widget.custom.MemoryListView;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l7.b3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z1 extends g9.d<j7.g> implements j7.h {
    private o7.d A0;
    private boolean C0;
    private f7.k0 y0;
    private f7.l0 z0;
    public Map<Integer, View> D0 = new LinkedHashMap();
    private String B0 = "HomeLive";

    public static final class a implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            z1.this.T9(i);
        }
    }

    public static final class b implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            z1.this.U9(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U9(int i) {
    }

    public View K9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.D0;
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

    public void k9() {
        this.D0.clear();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        return false;
    }

    private final void Q9(int i) {
        f7.l0 l0Var = this.z0;
        ((j7.g) u9()).m3(l0Var != null ? l0Var.a(i) : null);
    }

    private final void W9() {
        int i = R.id.mIvReserveClear;
        ((ImageView) K9(i)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.t1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return z1.X9(this.a, view, i2, keyEvent);
            }
        });
        int i2 = R.id.mLvDate;
        ((MemoryListView) K9(i2)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.u1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return z1.Y9(this.a, view, i3, keyEvent);
            }
        });
        int i3 = R.id.mLvEpg;
        ((MemoryListView) K9(i3)).setOnKeyListener(new View.OnKeyListener() { // from class: p7.v1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                return z1.Z9(this.a, view, i4, keyEvent);
            }
        });
        ((MemoryListView) K9(i2)).setOnItemSelectedListener(new a());
        ((MemoryListView) K9(i3)).setOnItemSelectedListener(new b());
        ((MemoryListView) K9(i3)).setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: p7.w1
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i4, long j) {
                z1.aa(this.a, adapterView, view, i4, j);
            }
        });
        ((ImageView) K9(i)).setOnClickListener(new View.OnClickListener() { // from class: p7.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z1.ba(this.a, view);
            }
        });
    }

    private final void X0() {
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        int i = R.id.mLvDate;
        MemoryListView memoryListView = (MemoryListView) K9(i);
        kotlin.jvm.internal.k.e(memoryListView, "mLvDate");
        this.y0 = new f7.k0(contextG6, memoryListView);
        ((MemoryListView) K9(i)).setAdapter((ListAdapter) this.y0);
        Context contextG7 = G6();
        kotlin.jvm.internal.k.c(contextG7);
        this.z0 = new f7.l0(contextG7);
        ((MemoryListView) K9(R.id.mLvEpg)).setAdapter((ListAdapter) this.z0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X9(z1 z1Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(z1Var, "this$0");
        kotlin.jvm.internal.k.e(view, "v");
        kotlin.jvm.internal.k.e(keyEvent, "event");
        return z1Var.P9(view, i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y9(z1 z1Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(z1Var, "this$0");
        kotlin.jvm.internal.k.e(view, "v");
        kotlin.jvm.internal.k.e(keyEvent, "event");
        return z1Var.R9(view, i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z9(z1 z1Var, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(z1Var, "this$0");
        kotlin.jvm.internal.k.e(view, "v");
        kotlin.jvm.internal.k.e(keyEvent, "event");
        return z1Var.S9(view, i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aa(z1 z1Var, AdapterView adapterView, View view, int i, long j) {
        kotlin.jvm.internal.k.f(z1Var, "this$0");
        z1Var.Q9(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ba(z1 z1Var, View view) {
        kotlin.jvm.internal.k.f(z1Var, "this$0");
        z1Var.da();
    }

    private final void da() {
        int selectedItemPosition = ((MemoryListView) K9(R.id.mLvDate)).getSelectedItemPosition();
        if (selectedItemPosition < 0) {
            return;
        }
        f7.k0 k0Var = this.y0;
        String strA = k0Var != null ? k0Var.a(selectedItemPosition) : null;
        if (wa.b.c(strA)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        kotlin.jvm.internal.k.c(strA);
        String strSubstring = strA.substring(8);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring);
        sb.append('/');
        String strSubstring2 = strA.substring(5, 7);
        kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring2);
        sb.append('/');
        String strSubstring3 = strA.substring(0, 4);
        kotlin.jvm.internal.k.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(strSubstring3);
        String string = sb.toString();
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R.string.dialog_clear_tip_format);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.dialog_clear_tip_format)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{string}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        o7.d dVarE9 = o7.d.E9(2, str, false);
        this.A0 = dVarE9;
        if (dVarE9 != null) {
            dVarE9.F9(new o7.d.b() { // from class: p7.y1
                public final void a() {
                    z1.ea(this.a);
                }
            });
        }
        o7.d dVar = this.A0;
        if (dVar != null) {
            androidx.fragment.app.e eVarZ6 = z6();
            kotlin.jvm.internal.k.c(eVarZ6);
            dVar.I9(eVarZ6.a4(), "ReservationListFragment_Clear");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ea(z1 z1Var) {
        kotlin.jvm.internal.k.f(z1Var, "this$0");
        j7.g gVar = (j7.g) z1Var.u9();
        f7.k0 k0Var = z1Var.y0;
        gVar.O1(k0Var != null ? k0Var.a(((MemoryListView) z1Var.K9(R.id.mLvDate)).getSelectedItemPosition()) : null);
    }

    public void D0(List<ReserveDate> list) {
        kotlin.jvm.internal.k.f(list, "datas");
        f7.k0 k0Var = this.y0;
        if (k0Var != null) {
            k0Var.c(list);
        }
    }

    public void E4(List<ReservationList> list) {
        kotlin.jvm.internal.k.f(list, "datas");
        f7.l0 l0Var = this.z0;
        if (l0Var != null) {
            l0Var.b(list);
        }
    }

    public final String N9() {
        return this.B0;
    }

    /* JADX INFO: renamed from: O9, reason: from bridge method before code generation */
    public j7.g w9() {
        return new b3(this, this);
    }

    public void U5() {
        o7.d dVar = this.A0;
        if (dVar != null) {
            dVar.m9();
        }
        this.A0 = null;
        f7.l0 l0Var = this.z0;
        if (l0Var != null) {
            l0Var.b(null);
        }
        f7.k0 k0Var = this.y0;
        if (k0Var != null) {
            k0Var.d(-1);
        }
        ((MemoryListView) K9(R.id.mLvDate)).requestFocus();
    }

    public final void ca() {
        ((MemoryListView) K9(R.id.mLvDate)).requestFocus();
    }

    protected void o9() {
        ((LiveReserveRootView) K9(R.id.mRootView)).setVisibility(0);
    }

    public void u2() {
        f7.l0 l0Var = this.z0;
        if (l0Var != null) {
            l0Var.notifyDataSetChanged();
        }
    }

    public boolean v9() {
        return this.C0;
    }

    public int y9() {
        return R.layout.fragment_live_reserve;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025 */
    private final boolean P9(View view, int i, KeyEvent keyEvent) {
        int count;
        if (keyEvent.getAction() == 0) {
            switch (i) {
                case 19:
                    return true;
                case 20:
                    f7.k0 k0Var = this.y0;
                    if (k0Var != null) {
                        count = k0Var.getCount();
                    } else {
                        count = 0;
                    }
                    if (count <= 0) {
                        return true;
                    }
                    break;
                case 21:
                    ((MemoryListView) K9(R.id.mLvDate)).requestFocus();
                    return true;
                case 22:
                    return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final boolean R9(View view, int i, KeyEvent keyEvent) {
        int count;
        int count2;
        int action = keyEvent.getAction();
        int count3 = 0;
        if (action == 0) {
            switch (i) {
                case 19:
                    f7.k0 k0Var = this.y0;
                    if (k0Var != null) {
                        count = k0Var.getCount();
                    } else {
                        count = 0;
                    }
                    if (count <= 0 || ((MemoryListView) K9(R.id.mLvDate)).getSelectedItemPosition() == 0) {
                        return true;
                    }
                    break;
                case 20:
                    f7.k0 k0Var2 = this.y0;
                    if (k0Var2 != null) {
                        count2 = k0Var2.getCount();
                    } else {
                        count2 = 0;
                    }
                    if (count2 <= 0) {
                        return true;
                    }
                    int selectedItemPosition = ((MemoryListView) K9(R.id.mLvDate)).getSelectedItemPosition();
                    f7.k0 k0Var3 = this.y0;
                    kotlin.jvm.internal.k.c(k0Var3);
                    if (selectedItemPosition == k0Var3.getCount() - 1) {
                        return true;
                    }
                    break;
                case 21:
                    Fragment fragmentT6 = T6();
                    kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
                    ((e1) fragmentT6).pa();
                    return true;
                case 22:
                    f7.k0 k0Var4 = this.y0;
                    if (k0Var4 != null) {
                        count3 = k0Var4.getCount();
                    }
                    if (count3 <= 0) {
                        return true;
                    }
                    int i2 = R.id.mLvEpg;
                    if (((MemoryListView) K9(i2)).getAdapter().getCount() > 0) {
                        f7.k0 k0Var5 = this.y0;
                        if (k0Var5 != null) {
                            k0Var5.d(((MemoryListView) K9(R.id.mLvDate)).getSelectedItemPosition());
                        }
                        ((MemoryListView) K9(i2)).requestFocus();
                    }
                    return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final boolean S9(View view, int i, KeyEvent keyEvent) {
        int count;
        if (keyEvent.getAction() == 0) {
            switch (i) {
                case 20:
                    f7.l0 l0Var = this.z0;
                    if (l0Var != null) {
                        count = l0Var.getCount();
                    } else {
                        count = 0;
                    }
                    if (count <= 0) {
                        return true;
                    }
                    int selectedItemPosition = ((MemoryListView) K9(R.id.mLvEpg)).getSelectedItemPosition();
                    f7.l0 l0Var2 = this.z0;
                    kotlin.jvm.internal.k.c(l0Var2);
                    if (selectedItemPosition == l0Var2.getCount() - 1) {
                        return true;
                    }
                    break;
                case 21:
                    f7.k0 k0Var = this.y0;
                    if (k0Var != null) {
                        k0Var.d(-1);
                    }
                    ((MemoryListView) K9(R.id.mLvDate)).requestFocus();
                    return true;
                case 22:
                    return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T9(int i) {
        String strA;
        j7.g gVar = (j7.g) u9();
        f7.k0 k0Var = this.y0;
        if (k0Var != null) {
            strA = k0Var.a(i);
        } else {
            strA = null;
        }
        gVar.D2(strA);
    }

    private final void V9() {
        Dialog dialogP9;
        ((j7.g) u9()).e3();
        o7.d dVar = this.A0;
        boolean z = false;
        if (dVar != null && (dialogP9 = dVar.p9()) != null && dialogP9.isShowing()) {
            z = true;
        }
        if (z) {
            o7.d dVar2 = this.A0;
            if (dVar2 != null) {
                dVar2.m9();
            }
            this.A0 = null;
        }
    }

    public void T7(boolean z) {
        super.T7(z);
        if (z) {
            V9();
            f7.k0 k0Var = this.y0;
            if (k0Var != null) {
                k0Var.d(-1);
            }
            ((MemoryListView) K9(R.id.mLvEpg)).setSelectionTriggerItemSelect(0);
            return;
        }
        ((j7.g) u9()).W();
        ((MemoryListView) K9(R.id.mLvDate)).setSelectionTriggerItemSelect(0);
        T9(0);
    }

    public void l9() {
        Fragment fragmentT6 = T6();
        kotlin.jvm.internal.k.d(fragmentT6, "null cannot be cast to non-null type com.live.ui.fragment.LiveContentFrag");
        this.B0 = ((e1) fragmentT6).Ga();
        W9();
        X0();
    }
}
