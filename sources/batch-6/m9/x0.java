package m9;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.module.R;
import com.module.event.CloseDialogEvent;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.view.LoadingView;
import core.request.result.FreeDataBean;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import java.util.LinkedHashMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x0 extends e9.e implements va.a0 {
    private View G0;
    private long H0;
    private Toast I0;
    public Map<Integer, View> K0 = new LinkedHashMap();
    private String F0 = x0.class.getSimpleName();
    private final td.f J0 = td.g.a(new a(this));

    public void C9() {
        this.K0.clear();
    }

    public View H9(int i) {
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

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    private final cb.f0 N9() {
        return (cb.f0) this.J0.getValue();
    }

    private final void O9() {
        ((Button) H9(R.id.start_to_use)).setOnClickListener(new u0(this));
        ((Button) H9(R.id.use_redeem_code)).setOnClickListener(new v0(this));
        ((Button) H9(R.id.login_with_account)).setOnClickListener(new w0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P9(x0 x0Var, View view) {
        kotlin.jvm.internal.k.f(x0Var, "this$0");
        x0Var.a();
        x0Var.N9().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q9(x0 x0Var, View view) {
        kotlin.jvm.internal.k.f(x0Var, "this$0");
        new ib.d(x0Var.z6(), com.swlauthnew.R.style.dialog, eb.e0.a.o()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R9(x0 x0Var, View view) {
        kotlin.jvm.internal.k.f(x0Var, "this$0");
        aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            androidx.fragment.app.e eVarZ6 = x0Var.z6();
            kotlin.jvm.internal.k.c(eVarZ6);
            androidx.fragment.app.o oVarA4 = eVarZ6.a4();
            kotlin.jvm.internal.k.e(oVarA4, "activity!!.supportFragmentManager");
            aa.a.a.a(aVar, oVarA4, true, null, c.e, 4, null);
        }
    }

    private final void a() {
        ((LoadingView) H9(R.id.mLoadingView)).setVisibility(0);
    }

    private final void b() {
        ((LoadingView) H9(R.id.mLoadingView)).setVisibility(8);
    }

    public final void M9() {
        ca.h.j.a().w();
        androidx.fragment.app.e eVarZ6 = z6();
        if (eVarZ6 != null) {
            v2.e.a("nuf");
            l9.e eVar = l9.e.a;
            String strH = m2.c.h(G6());
            kotlin.jvm.internal.k.e(strH, "getPackageName(context)");
            l9.e.f(eVar, eVarZ6, strH, false, false, 12, null);
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_new_user_first, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void OnEventCloseDialog(CloseDialogEvent closeDialogEvent) {
        kotlin.jvm.internal.k.f(closeDialogEvent, "event");
        m9();
    }

    public void c2(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        b();
    }

    public void i8(View view, Bundle bundle) {
        GetAuthInfoResultData data;
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        TextView textView = (TextView) H9(R.id.tx_free_trial);
        androidx.fragment.app.e eVarZ6 = z6();
        String string = null;
        if (eVarZ6 != null) {
            int i = R.string.dialog_free_experience;
            Object[] objArr = new Object[1];
            GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
            if (getAuthInfoResultG != null && (data = getAuthInfoResultG.getData()) != null) {
                string = data.getGetFreeAuthDays();
            }
            objArr[0] = string;
            string = eVarZ6.getString(i, objArr);
        }
        textView.setText(string);
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            dialogP9.setOnKeyListener(new b(this));
        }
        w9(false);
        O9();
        re.c.d().r(this);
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
        re.c.d().v(this);
    }

    public void U1(FreeDataBean freeDataBean) {
        b();
        re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
        m9();
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(980), bd.b.g(620));
        }
    }
}
