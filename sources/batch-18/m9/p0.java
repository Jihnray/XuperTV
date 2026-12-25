package m9;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.module.R;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p0 extends e9.e {
    private final int F0;
    private View H0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private String G0 = p0.class.getSimpleName();

    public void C9() {
        this.I0.clear();
    }

    public View F9(int i) {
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

    public p0(int i) {
        this.F0 = i;
    }

    private final void G9() {
        ((Button) F9(R.id.mBtnConfirm)).setOnClickListener(new View.OnClickListener() { // from class: m9.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p0.H9(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H9(p0 p0Var, View view) {
        kotlin.jvm.internal.k.f(p0Var, "this$0");
        p0Var.n9();
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_free_gift_no_bind, viewGroup, false);
        this.H0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        TextView textView = (TextView) F9(R.id.mTvGiftTips);
        androidx.fragment.app.e eVarZ6 = z6();
        textView.setText(Html.fromHtml(eVarZ6 != null ? eVarZ6.getString(R.string.get_free_gift_days_tips, String.valueOf(this.F0)) : null));
        G9();
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            dialogP9.requestWindowFeature(1);
        }
    }

    public void O7() {
        super.O7();
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(913), bd.b.g(631));
        }
    }
}
