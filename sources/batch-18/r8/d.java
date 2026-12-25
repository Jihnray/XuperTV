package r8;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mine.R;
import core.request.result.CouponCodeList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.a0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends e9.e {
    private List<CouponCodeList> F0;
    private View G0;
    private i8.g H0;
    public Map<Integer, View> I0;

    public static final class a implements DialogInterface.OnKeyListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i == 23) {
                if (keyEvent != null && keyEvent.getAction() == 0) {
                    Dialog dialogP9 = d.this.p9();
                    if (dialogP9 != null && dialogP9.isShowing()) {
                        d.this.m9();
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private final void G9() {
        w9(true);
    }

    public void C9() {
        this.I0.clear();
    }

    public View E9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.I0;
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
        C9();
    }

    public d(List<CouponCodeList> list) {
        kotlin.jvm.internal.k.f(list, "data");
        this.I0 = new LinkedHashMap();
        this.F0 = list;
    }

    private final void F9() {
        this.H0 = new i8.g();
        int i = R.id.mDialogRv;
        RecyclerView recyclerView = (RecyclerView) E9(i);
        i8.g gVar = this.H0;
        i8.g gVar2 = null;
        if (gVar == null) {
            kotlin.jvm.internal.k.u("mCouponAdapter");
            gVar = null;
        }
        recyclerView.setAdapter(gVar);
        ((RecyclerView) E9(i)).setLayoutManager(new LinearLayoutManager(G6(), 1, false));
        i8.g gVar3 = this.H0;
        if (gVar3 == null) {
            kotlin.jvm.internal.k.u("mCouponAdapter");
        } else {
            gVar2 = gVar3;
        }
        List<CouponCodeList> list = this.F0;
        kotlin.jvm.internal.k.d(list, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.CouponCodeList>");
        gVar2.n(a0.b(list));
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_received_coupon, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        G9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        F9();
        int i = R.id.mDialogRv;
        ((RecyclerView) E9(i)).requestFocus();
        if (((RecyclerView) E9(i)).getChildAt(0) != null) {
            ((RecyclerView) E9(i)).getChildAt(0).requestFocus();
        }
        Dialog dialogP10 = p9();
        if (dialogP10 != null) {
            dialogP10.setOnKeyListener(new a());
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(931), bd.b.g(781));
        }
    }
}
