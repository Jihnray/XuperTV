package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import com.module.R;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import core.request.result.DeviceData;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.LoginResult;
import core.request.result.UserInfo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n1 extends e9.e implements View.OnClickListener, View.OnFocusChangeListener, va.l, t7.d {
    private m9.v F0;
    private View G0;
    private ee.a<td.t> M0;
    public Map<Integer, View> N0 = new LinkedHashMap();
    private String H0 = "";
    private String I0 = "";
    private String J0 = "";
    private final td.f K0 = td.g.a(new a());
    private final td.f L0 = td.g.a(new b());

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.m> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.m invoke() {
            return new cb.m(n1.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<u7.b> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u7.b invoke() {
            return new u7.b(n1.this);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((LoginResult) obj);
            return td.t.a;
        }

        public final void b(LoginResult loginResult) {
            re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
        }
    }

    public static final class d implements m9.v.b {
        final /* synthetic */ m9.v b;

        public static final class a implements m9.t0.a {
            final /* synthetic */ n1 a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            a(n1 n1Var) {
                this.a = n1Var;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                this.a.K9().x0();
            }
        }

        public static final class b implements m9.t0.a {
            final /* synthetic */ n1 a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            b(n1 n1Var) {
                this.a = n1Var;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                m9.v vVar = this.a.F0;
                if (vVar != null) {
                    vVar.n9();
                }
            }
        }

        d(m9.v vVar) {
            this.b = vVar;
        }

        public void Z() {
            m9.v vVar = n1.this.F0;
            if (vVar != null) {
                vVar.n9();
            }
            n1.this.K9().A3();
        }

        public void a0() {
            String string;
            String string2;
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarL8 = this.b.L8();
            kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
            Context contextG6 = this.b.G6();
            if (contextG6 == null || (string = contextG6.getString(R.string.operation_failed_tips)) == null) {
                string = "";
            }
            Context contextG7 = this.b.G6();
            if (contextG7 == null || (string2 = contextG7.getString(R.string.commmon_confirm_text)) == null) {
                string2 = "";
            }
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new a(n1.this), false, null, false, 384, null);
        }

        public void b0() {
            String string;
            String string2;
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarL8 = this.b.L8();
            kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
            Context contextG6 = this.b.G6();
            if (contextG6 == null || (string = contextG6.getString(R.string.login_invaild_text)) == null) {
                string = "";
            }
            Context contextG7 = this.b.G6();
            if (contextG7 == null || (string2 = contextG7.getString(R.string.commmon_refresh_text)) == null) {
                string2 = "";
            }
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new b(n1.this), false, null, false, 384, null);
        }
    }

    public static final class e implements m9.t0.a {
        e() {
        }

        public void a(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
        }

        public void b(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
        }
    }

    private final void H9(String str) {
        M9(true);
        J9().b(this.H0, this.I0, this.J0, k2.a.a.a().Y(str));
    }

    public void C9() {
        this.N0.clear();
    }

    public View E9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.N0;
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

    public void Z4(boolean z, LoginResult loginResult) {
        M9(false);
        re.c.d().m(new LoginSuccessRequestDataEvent(true, true, loginResult));
        n9();
    }

    public void j6() {
        M9(false);
        eb.e0 e0Var = eb.e0.a;
        if (e0Var.L()) {
            ab.a aVar = ab.a.a;
            if (aVar.d() > 0 && e0Var.D()) {
                ca.o1 o1Var = ca.o1.a;
                d9.b.a aVar2 = d9.b.d;
                Context contextA = aVar2.a();
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String string = aVar2.a().getString(com.login.R.string.get_bind_gift_days_tips);
                if (string == null) {
                    string = "";
                }
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(aVar.d())}, 1));
                kotlin.jvm.internal.k.e(str, "format(format, *args)");
                Spanned spannedFromHtml = Html.fromHtml(str);
                kotlin.jvm.internal.k.e(spannedFromHtml, "fromHtml(String.format(A…    SPConstant.giftDays))");
                ca.o1.c(o1Var, contextA, spannedFromHtml, 1, 0, 8, null);
            }
        }
        GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
        GetAuthInfoResultData data = getAuthInfoResultG != null ? getAuthInfoResultG.getData() : null;
        if (data != null) {
            data.setBindMobile("1");
        }
        UserInfo userInfoX = e0Var.x();
        if (userInfoX != null) {
            userInfoX.setBindMobile("1");
        }
        UserInfo userInfoX2 = e0Var.x();
        if (userInfoX2 != null) {
            userInfoX2.setMobile(this.H0);
        }
        UserInfo userInfoX3 = e0Var.x();
        if (userInfoX3 != null) {
            userInfoX3.setAreaCode(this.I0);
        }
        ee.a<td.t> aVar3 = this.M0;
        if (aVar3 == null) {
            x7.a aVar4 = x7.a.a;
            androidx.fragment.app.o oVarO6 = O6();
            kotlin.jvm.internal.k.c(oVarO6);
            x7.a.m(aVar4, oVarO6, ca.e1.a.f(this.H0, this.I0, false), null, 4, null);
        } else if (aVar3 != null) {
            aVar3.invoke();
        }
        String strD = kd.c.d(this.H0, k2.a.a.a().o());
        l2.a aVar5 = l2.a.a;
        d9.b.a aVar6 = d9.b.d;
        aVar5.c(aVar6.a(), "user_account_PHONE", strD);
        aVar5.c(aVar6.a(), "user_account_EMAIL", "");
        t7.c.a.a(K9(), "3", this.H0, e0Var.z(), this.I0, null, null, 48, null);
    }

    private final void I9() {
        String string = me.l.f0(((EditText) E9(com.login.R.id.mEtPwd)).getText().toString()).toString();
        String string2 = me.l.f0(((EditText) E9(com.login.R.id.mEtConfirmPwd)).getText().toString()).toString();
        if (TextUtils.isEmpty(string) || !ca.c.c(string)) {
            String strG7 = g7(com.login.R.string.password_format_wrong);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.password_format_wrong)");
            Q9(strG7, false);
        } else if (TextUtils.isEmpty(string2) || !ca.c.c(string2)) {
            String strG8 = g7(com.login.R.string.confirm_password_wrong);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.confirm_password_wrong)");
            Q9(strG8, false);
        } else if (TextUtils.equals(string, string2)) {
            L9();
            H9(string);
        } else {
            String strG9 = g7(com.login.R.string.personal_password_inconsistent);
            kotlin.jvm.internal.k.e(strG9, "getString(R.string.personal_password_inconsistent)");
            Q9(strG9, false);
        }
    }

    private final cb.m J9() {
        return (cb.m) this.K0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u7.b K9() {
        return (u7.b) this.L0.getValue();
    }

    private final void L9() {
        ((DialogBottomBar) E9(com.login.R.id.mBottomBar)).e();
    }

    private final void P9() {
        Button button = (Button) E9(com.login.R.id.mBtnConfirm);
        kotlin.jvm.internal.k.e(button, "mBtnConfirm");
        ca.c0.m(button, this);
        ((Button) E9(com.login.R.id.mBtnCancel)).setOnClickListener(this);
        ((EditText) E9(com.login.R.id.mEtPwd)).setOnFocusChangeListener(this);
        ((EditText) E9(com.login.R.id.mEtConfirmPwd)).setOnFocusChangeListener(this);
    }

    private final void Q9(String str, boolean z) {
        ((DialogBottomBar) E9(com.login.R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    public final void M9(boolean z) {
        ((LoadingView) E9(com.login.R.id.mLoadingView)).setVisibility(z ? 0 : 8);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(com.login.R.layout.dialog_set_login_pwd_on_visitor, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public final void N9(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "realPhone");
        kotlin.jvm.internal.k.f(str2, "nationCode");
        kotlin.jvm.internal.k.f(str3, "verificationCode");
        this.H0 = str;
        this.I0 = str2;
        this.J0 = str3;
    }

    public final void O9(ee.a<td.t> aVar) {
        this.M0 = aVar;
    }

    public void d0(boolean z, String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        M9(false);
        aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            androidx.fragment.app.o oVarO6 = O6();
            kotlin.jvm.internal.k.c(oVarO6);
            aa.a.a.a(aVar, oVarO6, r9(), null, c.e, 4, null);
        }
        n9();
    }

    public void e() {
        sb.c cVarT = ob.i.d("http://module_login/ForcePasswordChangeActivity").t(262144);
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        sb.c.q(cVarT, contextG6, null, 2, null);
        n9();
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        P9();
    }

    public void l(List<DeviceData> list, String str, boolean z) {
        kotlin.jvm.internal.k.f(list, "deviceList");
        kotlin.jvm.internal.k.f(str, "tempToken");
        if (z) {
            m9.v vVar = this.F0;
            if (vVar != null) {
                vVar.N9(list);
                return;
            }
            return;
        }
        m9.v.a aVar = m9.v.P0;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        m9.v vVarB = m9.v.a.b(aVar, contextG6, list, str, false, 8, null);
        vVarB.S9(new d(vVarB));
        this.F0 = vVarB;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = com.login.R.id.mBtnConfirm;
        if (numValueOf != null && numValueOf.intValue() == i) {
            I9();
            return;
        }
        int i2 = com.login.R.id.mBtnCancel;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            m9();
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
            L9();
        }
    }

    public void w(boolean z) {
        String string;
        String string2;
        m9.v vVar;
        if (z && (vVar = this.F0) != null) {
            vVar.n9();
        }
        ca.d1 d1Var = ca.d1.a;
        androidx.fragment.app.o oVarL8 = L8();
        kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
        Context contextG6 = G6();
        if (contextG6 == null || (string = contextG6.getString(R.string.login_invaild_text)) == null) {
            string = "";
        }
        Context contextG7 = G6();
        if (contextG7 == null || (string2 = contextG7.getString(R.string.commmon_refresh_text)) == null) {
            string2 = "";
        }
        ca.d1.j(d1Var, oVarL8, string, "", string2, true, new e(), false, null, false, 384, null);
    }

    public void x2(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        M9(false);
        ca.e1 e1Var = ca.e1.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strG7 = g7(com.login.R.string.phone_bind_failed);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_bind_failed)");
        Q9(e1Var.b(contextG6, str, strG7), false);
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, com.login.R.style.InputPasswordDialog);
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
