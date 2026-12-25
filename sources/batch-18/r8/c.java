package r8;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import com.mine.R;
import com.module.event.AccountLogoutEvent;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c extends e9.e {
    private View F0;
    public Map<Integer, View> G0 = new LinkedHashMap();

    public void C9() {
        this.G0.clear();
    }

    public View G9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.G0;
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

    private final void H9() {
        ((Button) G9(R.id.mBtnConfirm)).setOnClickListener(new View.OnClickListener() { // from class: r8.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.I9(this.a, view);
            }
        });
        ((Button) G9(R.id.mBtnCancel)).setOnClickListener(new View.OnClickListener() { // from class: r8.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.J9(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I9(c cVar, View view) {
        kotlin.jvm.internal.k.f(cVar, "this$0");
        cVar.m9();
        re.c.d().m(new AccountLogoutEvent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J9(c cVar, View view) {
        kotlin.jvm.internal.k.f(cVar, "this$0");
        cVar.m9();
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_logout_tip, viewGroup, false);
        this.F0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        H9();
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
            window.setLayout(bd.b.j(865), bd.b.g(541));
        }
    }
}
