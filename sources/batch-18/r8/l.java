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
import core.request.result.AvailableCouponCodeList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l extends e9.e {
    private View F0;
    private i8.h G0;
    private m9.n H0;
    public Map<Integer, View> I0 = new LinkedHashMap();

    public static final class a implements DialogInterface.OnKeyListener {
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent != null && keyEvent.getAction() == 0) {
                    m9.n nVarG9 = l.this.G9();
                    if (nVarG9 != null) {
                        nVarG9.cancel();
                    }
                    return true;
                }
            } else if (i == 23) {
                if (keyEvent != null && keyEvent.getAction() == 0) {
                    Dialog dialogP9 = l.this.p9();
                    if (dialogP9 != null && dialogP9.isShowing()) {
                        m9.n nVarG10 = l.this.G9();
                        if (nVarG10 != null) {
                            nVarG10.a();
                        }
                        return true;
                    }
                }
            }
            return false;
        }

        a() {
        }
    }

    private final void J9() {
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

    private final void F9() {
        int i = R.id.mDialogRv;
        RecyclerView recyclerView = (RecyclerView) E9(i);
        i8.h hVar = this.G0;
        if (hVar == null) {
            kotlin.jvm.internal.k.u("mCouponAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        ((RecyclerView) E9(i)).setLayoutManager(new LinearLayoutManager(G6(), 1, false));
    }

    public final m9.n G9() {
        return this.H0;
    }

    public final void H9(List<AvailableCouponCodeList> list) {
        kotlin.jvm.internal.k.f(list, "data");
        i8.h hVar = new i8.h();
        this.G0 = hVar;
        hVar.n(list);
    }

    public final void I9(m9.n nVar) {
        this.H0 = nVar;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_receivable_coupon, viewGroup, false);
        this.F0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        J9();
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
