package w7;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import com.login.R;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c1 extends e9.e implements View.OnClickListener {
    private View G0;
    private ee.a<td.t> H0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private final String F0 = c1.class.getSimpleName();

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

    public final void F9(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "dialogCallback");
        this.H0 = aVar;
    }

    public final void G9() {
        ((Button) E9(R.id.mBtnReLogin)).setOnClickListener(this);
        ((Button) E9(R.id.mBtnExit)).setOnClickListener(this);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_relogin_tip, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        G9();
        super.i8(view, bundle);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id == R.id.mBtnReLogin) {
            ee.a<td.t> aVar = this.H0;
            if (aVar != null) {
                aVar.invoke();
            }
            m9();
            return;
        }
        if (id == R.id.mBtnExit) {
            m9();
            v2.e.a("rlogin");
            l9.e eVar = l9.e.a;
            Context contextG6 = G6();
            kotlin.jvm.internal.k.c(contextG6);
            String strH = m2.c.h(G6());
            kotlin.jvm.internal.k.e(strH, "getPackageName(context)");
            l9.e.f(eVar, contextG6, strH, false, false, 12, null);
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
            window.setLayout(bd.b.j(980), bd.b.g(520));
        }
    }
}
