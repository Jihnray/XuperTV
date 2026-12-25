package i9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import androidx.fragment.app.o;
import com.module.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends androidx.fragment.app.d implements View.OnClickListener {
    private e.a D0;
    private DialogInterface.OnDismissListener E0;
    public Map<Integer, View> F0 = new LinkedHashMap();
    private final String C0 = "AttentionDialog";

    public void C9() {
        this.F0.clear();
    }

    public View D9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.F0;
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

    public final void E9() {
        ((Button) D9(R.id.mButtonCancel)).setOnClickListener(this);
        ((Button) D9(R.id.mButtonConfirm)).setOnClickListener(this);
    }

    public final void F9(DialogInterface.OnDismissListener onDismissListener) {
        k.f(onDismissListener, "onDismissListener");
        this.E0 = onDismissListener;
    }

    public final void G9(e.a aVar) {
        k.f(aVar, "passwordCallback");
        this.D0 = aVar;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_attention, viewGroup, true);
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        k.f(view, "view");
        E9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        ((Button) D9(R.id.mButtonConfirm)).requestFocus();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        e.a aVar = this.D0;
        if (aVar != null) {
            k.c(aVar);
            aVar.f2();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k.f(view, "v");
        int id2 = view.getId();
        if (id2 == R.id.mButtonConfirm) {
            n9();
            j9.d dVarA = j9.d.d.a();
            Context contextG6 = G6();
            k.d(contextG6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            o oVarA4 = ((androidx.fragment.app.e) contextG6).a4();
            k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
            j9.d.p(dVarA, oVarA4, this.D0, false, false, 12, null);
            return;
        }
        if (id2 == R.id.mButtonCancel) {
            e.a aVar = this.D0;
            if (aVar != null) {
                k.c(aVar);
                aVar.f2();
            }
            n9();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.E0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void g8() {
        Window window;
        super.g8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            window = dialogP9.getWindow();
        } else {
            window = null;
        }
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = bd.b.j(820);
            int iG = bd.b.g(480);
            attributes.height = iG;
            window.setLayout(attributes.width, iG);
        }
    }
}
