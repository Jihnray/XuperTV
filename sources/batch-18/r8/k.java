package r8;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.mine.R;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k extends androidx.fragment.app.d {
    private DialogInterface.OnDismissListener C0;
    public Map<Integer, View> D0 = new LinkedHashMap();

    public void D9() {
        this.D0.clear();
    }

    public View E9(int i) {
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
        D9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G9(k kVar, View view) {
        kotlin.jvm.internal.k.f(kVar, "this$0");
        kVar.n9();
    }

    public final void F9() {
        ((TextView) E9(R.id.mTvConfirm)).setOnClickListener(new View.OnClickListener() { // from class: r8.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k.G9(this.a, view);
            }
        });
    }

    public final void H9(DialogInterface.OnDismissListener onDismissListener) {
        kotlin.jvm.internal.k.f(onDismissListener, "onDismissListener");
        this.C0 = onDismissListener;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_prompt_bind, viewGroup, false);
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        F9();
        super.i8(view, bundle);
        ((TextView) E9(R.id.mTvConfirm)).requestFocus();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.C0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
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
            window.setLayout(bd.b.j(980), bd.b.g(540));
        }
    }
}
