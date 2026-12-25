package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import com.login.R;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import core.request.result.LoginResult;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m1 extends e9.e implements View.OnClickListener, View.OnFocusChangeListener, va.p, va.y0 {
    private View F0;
    public Map<Integer, View> M0 = new LinkedHashMap();
    private final td.f G0 = td.g.a(new a());
    private final td.f H0 = td.g.a(new b());
    private String I0 = "";
    private String J0 = "";
    private String K0 = "";
    private String L0 = "";

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.s> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.s invoke() {
            return new cb.s(m1.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<cb.l1> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.l1 invoke() {
            return new cb.l1(m1.this, null, 2, null);
        }
    }

    public void C9() {
        this.M0.clear();
    }

    public View E9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.M0;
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

    public void J9() {
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    private final void F9() {
        this.L0 = me.l.f0(((EditText) E9(R.id.mEtPwd)).getText().toString()).toString();
        String string = me.l.f0(((EditText) E9(R.id.mEtConfirmPwd)).getText().toString()).toString();
        if (TextUtils.isEmpty(this.L0) || !ca.c.c(this.L0)) {
            String strG7 = g7(R.string.password_format_wrong);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.password_format_wrong)");
            P9(strG7, false);
        } else if (TextUtils.isEmpty(string) || !ca.c.c(string)) {
            String strG8 = g7(R.string.confirm_password_wrong);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.confirm_password_wrong)");
            P9(strG8, false);
        } else if (TextUtils.equals(this.L0, string)) {
            I9();
            L9(this.L0, string);
        } else {
            String strG9 = g7(R.string.personal_password_inconsistent);
            kotlin.jvm.internal.k.e(strG9, "getString(R.string.personal_password_inconsistent)");
            P9(strG9, false);
        }
    }

    private final cb.s G9() {
        return (cb.s) this.G0.getValue();
    }

    private final cb.l1 H9() {
        return (cb.l1) this.H0.getValue();
    }

    private final void I9() {
        ((DialogBottomBar) E9(R.id.mBottomBar)).e();
    }

    private final void L9(String str, String str2) {
        if (TextUtils.isEmpty(this.I0) || TextUtils.isEmpty(this.J0) || TextUtils.isEmpty(this.K0)) {
            return;
        }
        K9(true);
        G9().b(this.I0, this.J0, this.K0, "3", k2.a.a.a().Y(str));
    }

    private final void M9() {
        String strD = kd.c.d(this.I0, k2.a.a.a().o());
        l2.a aVar = l2.a.a;
        d9.b.a aVar2 = d9.b.d;
        aVar.c(aVar2.a(), "user_account_PHONE", strD);
        aVar.c(aVar2.a(), "user_account_EMAIL", "");
    }

    private final void P9(String str, boolean z) {
        ((DialogBottomBar) E9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    public void K1() {
        eb.e0 e0Var = eb.e0.a;
        e0Var.o0(k2.a.a.a().Y(this.L0));
        cb.l1.h(H9(), "3", this.I0, e0Var.z(), "1", this.J0, null, null, 96, null);
    }

    public final void K9(boolean z) {
        ((LoadingView) E9(R.id.mLoadingView)).setVisibility(z ? 0 : 8);
    }

    public void L4(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        K9(false);
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strC = ca.e1.c(e1Var, contextG6, str, null, 4, null);
        if (strC.length() > 0) {
            P9(strC, false);
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        J9();
        View viewInflate = layoutInflater.inflate(R.layout.dialog_set_login_pwd_on_retrieve, viewGroup, false);
        this.F0 = viewInflate;
        return viewInflate;
    }

    public void N9() {
        ((Button) E9(R.id.mBtnConfirm)).setOnClickListener(this);
        ((Button) E9(R.id.mBtnCancel)).setOnClickListener(this);
        ((EditText) E9(R.id.mEtPwd)).setOnFocusChangeListener(this);
        ((EditText) E9(R.id.mEtConfirmPwd)).setOnFocusChangeListener(this);
    }

    public final void O9(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "mobile");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "verificationCode");
        this.I0 = str;
        this.J0 = str2;
        this.K0 = str3;
    }

    public void d0(boolean z, String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        K9(false);
        x7.a aVar = x7.a.a;
        androidx.fragment.app.o oVarO6 = O6();
        kotlin.jvm.internal.k.c(oVarO6);
        aVar.p(oVarO6, str);
        n9();
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        N9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.mBtnConfirm;
        if (numValueOf != null && numValueOf.intValue() == i) {
            F9();
            return;
        }
        int i2 = R.id.mBtnCancel;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            n9();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z) {
            I9();
        }
    }

    public void p6(String str, String str2, String str3, String str4, boolean z, LoginResult loginResult) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "userName");
        sb.c cVarT = ob.i.d("http://module_login/ForcePasswordChangeActivity").t(262144);
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        sb.c.q(cVarT, contextG6, null, 2, null);
        n9();
    }

    public void u5(boolean z, String str, String str2, String str3, String str4, LoginResult loginResult) {
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "userName");
        K9(false);
        M9();
        re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
        x7.a aVar = x7.a.a;
        androidx.fragment.app.o oVarO6 = O6();
        kotlin.jvm.internal.k.c(oVarO6);
        x7.a.q(aVar, oVarO6, null, 2, null);
        n9();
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
            window.setLayout(bd.b.j(980), bd.b.g(720));
        }
    }
}
