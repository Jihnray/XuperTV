package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.login.R;
import com.module.childlock.view.MarqueTextView;
import com.module.event.CloseDialogEvent;
import com.module.view.AutoCompleteEditView;
import com.module.view.AutoEmailCompleteRecyclerView;
import com.module.view.AutoFocusedTextView;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.DeviceData;
import core.request.result.LoginResult;
import core.request.result.UserInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n0 extends e9.e implements t7.d, View.OnClickListener, View.OnFocusChangeListener {
    private View F0;
    private ee.l<? super LoginResult, td.t> G0;
    private String H0;
    private m9.v I0;
    private boolean K0;
    public Map<Integer, View> Q0 = new LinkedHashMap();
    private String J0 = "";
    private final td.f L0 = td.g.a(new a());
    private String M0 = "";
    private String N0 = "";
    private boolean O0 = true;
    private boolean P0 = true;

    static final class a extends kotlin.jvm.internal.l implements ee.a<u7.b> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u7.b invoke() {
            return new u7.b(n0.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        b() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            if (n0.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = n0.this.z6();
                kotlin.jvm.internal.k.c(eVarZ6);
                if (eVarZ6.isFinishing()) {
                    return;
                }
                ((AutoFocusedTextView) n0.this.F9(R.id.mTextContact)).setText(n0.this.h7(R.string.account_questions_contact, new Object[]{str}));
            }
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<ArrayList<String>, td.t> {
        c() {
            super(1);
        }

        public final void b(ArrayList<String> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "completeList");
            if (wa.b.d(arrayList) || n0.this.z6() == null) {
                return;
            }
            androidx.fragment.app.e eVarZ6 = n0.this.z6();
            kotlin.jvm.internal.k.c(eVarZ6);
            if (eVarZ6.isFinishing()) {
                return;
            }
            ((AutoEmailCompleteRecyclerView) n0.this.F9(R.id.mRvCompleteList)).setCompleteList(arrayList);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    public static final class d implements m9.v.b {
        final /* synthetic */ m9.v b;

        public static final class a implements m9.t0.a {
            final /* synthetic */ n0 a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            a(n0 n0Var) {
                this.a = n0Var;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                this.a.J9().x0();
            }
        }

        public static final class b implements m9.t0.a {
            final /* synthetic */ n0 a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            b(n0 n0Var) {
                this.a = n0Var;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                m9.v vVar = this.a.I0;
                if (vVar != null) {
                    vVar.n9();
                }
            }
        }

        d(m9.v vVar) {
            this.b = vVar;
        }

        public void Z() {
            m9.v vVar = n0.this.I0;
            if (vVar != null) {
                vVar.n9();
            }
            n0.this.J9().A3();
        }

        public void a0() {
            String string;
            String string2;
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarL8 = this.b.L8();
            kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
            Context contextG6 = this.b.G6();
            if (contextG6 == null || (string = contextG6.getString(com.module.R.string.operation_failed_tips)) == null) {
                string = "";
            }
            Context contextG7 = this.b.G6();
            if (contextG7 == null || (string2 = contextG7.getString(com.module.R.string.commmon_confirm_text)) == null) {
                string2 = "";
            }
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new a(n0.this), false, null, false, 384, null);
        }

        public void b0() {
            String string;
            String string2;
            ca.d1 d1Var = ca.d1.a;
            androidx.fragment.app.o oVarL8 = this.b.L8();
            kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
            Context contextG6 = this.b.G6();
            if (contextG6 == null || (string = contextG6.getString(com.module.R.string.login_invaild_text)) == null) {
                string = "";
            }
            Context contextG7 = this.b.G6();
            if (contextG7 == null || (string2 = contextG7.getString(com.module.R.string.commmon_refresh_text)) == null) {
                string2 = "";
            }
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new b(n0.this), false, null, false, 384, null);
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

    public void C9() {
        this.Q0.clear();
    }

    public View F9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.Q0;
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
        S9(false);
        ee.l<? super LoginResult, td.t> lVar = this.G0;
        if (lVar != null) {
            lVar.invoke(loginResult);
        }
        m9();
        re.c.d().m(new CloseDialogEvent());
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (!(view != null && view.getId() == R.id.mEditAccount)) {
            if (!(view != null && view.getId() == R.id.mEditPassword)) {
                return;
            }
        }
        if (!wa.b.c(this.J0)) {
            this.J0 = "";
            return;
        }
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) F9(R.id.mLayoutNotify);
        if (autoLinearLayout == null) {
            return;
        }
        autoLinearLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u7.b J9() {
        return (u7.b) this.L0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K9(n0 n0Var, String str) {
        kotlin.jvm.internal.k.f(n0Var, "this$0");
        int i = R.id.mEditAccount;
        if (((AutoCompleteEditView) n0Var.F9(i)) != null) {
            ((AutoCompleteEditView) n0Var.F9(i)).setText(str);
            ((AutoCompleteEditView) n0Var.F9(i)).setSelection(((AutoCompleteEditView) n0Var.F9(i)).getText().length());
        }
    }

    private final boolean L9(String str) {
        if (!this.K0) {
            eb.e0 e0Var = eb.e0.a;
            if (!e0Var.H() && !TextUtils.isEmpty(str) && e0Var.x() != null) {
                if (TextUtils.isEmpty(e0Var.o()) || !kotlin.jvm.internal.k.a(str, e0Var.o())) {
                    UserInfo userInfoX = e0Var.x();
                    if (!TextUtils.isEmpty(userInfoX != null ? userInfoX.getEmail() : null)) {
                        UserInfo userInfoX2 = e0Var.x();
                        if (kotlin.jvm.internal.k.a(str, userInfoX2 != null ? userInfoX2.getEmail() : null)) {
                            return true;
                        }
                    }
                    UserInfo userInfoX3 = e0Var.x();
                    if (!TextUtils.isEmpty(userInfoX3 != null ? userInfoX3.getMobile() : null)) {
                        UserInfo userInfoX4 = e0Var.x();
                        if (kotlin.jvm.internal.k.a(str, userInfoX4 != null ? userInfoX4.getMobile() : null)) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final void M9() {
        String str;
        Editable text = ((AutoCompleteEditView) F9(R.id.mEditAccount)).getText();
        kotlin.jvm.internal.k.e(text, "mEditAccount.text");
        this.M0 = me.l.f0(text).toString();
        Editable text2 = ((EditText) F9(R.id.mEditPassword)).getText();
        kotlin.jvm.internal.k.e(text2, "mEditPassword.text");
        this.N0 = me.l.f0(text2).toString();
        if (TextUtils.isEmpty(this.M0) || TextUtils.isEmpty(this.N0)) {
            T9(R.string.account_incorrect_account_or_password);
            return;
        }
        if (ca.c.a(this.M0) && !ca.c.d(this.N0)) {
            T9(R.string.personal_password_format);
            return;
        }
        if (!ca.c.a(this.M0) && !ca.c.d(this.N0)) {
            T9(R.string.personal_password_format);
            return;
        }
        if (me.l.t(this.M0, "@", false, 2, null) && !ca.c.b(this.M0)) {
            T9(R.string.account_incorrect_email);
            return;
        }
        if (L9(this.M0)) {
            T9(R.string.account_already_login);
            return;
        }
        if (ca.c.a(this.M0)) {
            str = "6";
        } else {
            str = me.l.t(this.M0, "@", false, 2, null) ? "2" : "1";
        }
        String str2 = str;
        String strY = k2.a.a.a().Y(this.N0);
        eb.e0.a.b0(this.M0);
        t7.c.a.a(J9(), str2, this.M0, strY, null, null, null, 56, null);
        S9(true);
        this.K0 = false;
    }

    private final void N9() {
        x7.a aVar = x7.a.a;
        androidx.fragment.app.o oVarF6 = F6();
        kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
        aVar.s(oVarF6, false);
    }

    private final void S9(boolean z) {
        ((LoadingView) F9(R.id.mLoadingView)).setVisibility(z ? 0 : 8);
        ((TextView) F9(R.id.mTextLogin)).setEnabled(!z);
        ((TextView) F9(R.id.mTextForgetPwd)).setEnabled(!z);
        ((AutoCompleteEditView) F9(R.id.mEditAccount)).setEnabled(!z);
        ((EditText) F9(R.id.mEditPassword)).setEnabled(!z);
    }

    private final void T9(int i) {
        ((AutoLinearLayout) F9(R.id.mLayoutNotify)).setVisibility(0);
        ((MarqueTextView) F9(R.id.mTextNotify)).setText(i);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_enable_phone_login, viewGroup, false);
        this.F0 = viewInflate;
        return viewInflate;
    }

    public final void O9(ee.l<? super LoginResult, td.t> lVar) {
        this.G0 = lVar;
    }

    public final void P9(boolean z) {
        this.O0 = z;
    }

    public final void Q9(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        this.K0 = true;
        this.J0 = str;
    }

    public final void R9() {
        ((TextView) F9(R.id.mTextLogin)).setOnClickListener(this);
        ((TextView) F9(R.id.mTextForgetPwd)).setOnClickListener(this);
        ((ImageView) F9(R.id.mImagePhoneLogin)).setOnClickListener(this);
        ((ImageView) F9(R.id.mImageSMSLogin)).setOnClickListener(this);
        int i = R.id.mEditAccount;
        ((AutoCompleteEditView) F9(i)).setOnFocusChangeListener(this);
        int i2 = R.id.mEditPassword;
        ((EditText) F9(i2)).setOnFocusChangeListener(this);
        ((EditText) F9(i2)).setTypeface(Typeface.DEFAULT);
        ((EditText) F9(i2)).setTransformationMethod(new PasswordTransformationMethod());
        Context contextG6 = G6();
        if (contextG6 != null) {
            int i3 = R.id.mRvCompleteList;
            ((AutoEmailCompleteRecyclerView) F9(i3)).setLayoutManager(new LinearLayoutManager(contextG6));
            AutoEmailCompleteRecyclerView autoEmailCompleteRecyclerView = (AutoEmailCompleteRecyclerView) F9(i3);
            Dialog dialogP9 = p9();
            autoEmailCompleteRecyclerView.c(dialogP9 != null ? dialogP9.getWindow() : null, (AutoCompleteEditView) F9(i));
            ca.w.a.Q(contextG6, new c());
        }
    }

    public final void X0() {
        if (kotlin.jvm.internal.k.a(eb.e0.a.d(), "")) {
            l2.a aVar = l2.a.a;
            d9.b.a aVar2 = d9.b.d;
            if (kotlin.jvm.internal.k.a(aVar.a(aVar2.a(), "user_account_EMAIL", ""), "")) {
                return;
            }
            String str = (String) aVar.a(aVar2.a(), "user_account_EMAIL", "");
            this.H0 = str;
            final String strB = kd.c.b(str, k2.a.a.a().o());
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            ((AutoCompleteEditView) F9(R.id.mEditAccount)).postDelayed(new Runnable() { // from class: w7.m0
                @Override // java.lang.Runnable
                public final void run() {
                    n0.K9(this.a, strB);
                }
            }, 500L);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r2.equals("aaa100019") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r2.equals("aaa100018") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r2.equals("aaa100017") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        if (r2.equals("aaa100004") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        T9(com.login.R.string.account_frozen);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009e, code lost:
    
        if (r2.equals("portal100024") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a1, code lost:
    
        T9(com.login.R.string.account_blacklist);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d0(boolean r1, java.lang.String r2) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w7.n0.d0(boolean, java.lang.String):void");
    }

    public void e() {
        sb.c cVarT = ob.i.d("http://module_login/ForcePasswordChangeActivity").t(262144);
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        sb.c.q(cVarT, contextG6, null, 2, null);
        n9();
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        R9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        eb.e0 e0Var = eb.e0.a;
        if (TextUtils.isEmpty(e0Var.j())) {
            ((TextView) F9(R.id.mTextDeviceId)).setVisibility(8);
        } else {
            int i = R.id.mTextDeviceId;
            ((TextView) F9(i)).setVisibility(0);
            TextView textView = (TextView) F9(i);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = g7(R.string.account_device_id);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.account_device_id)");
            String str = String.format(strG7, Arrays.copyOf(new Object[]{e0Var.j()}, 1));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView.setText(str);
        }
        ca.w.w(ca.w.a, new b(), null, null, 6, null);
        ((AutoCompleteEditView) F9(R.id.mEditAccount)).setText("");
        X0();
        if (this.J0.length() > 0) {
            d0(false, this.J0);
        }
    }

    public void l(List<DeviceData> list, String str, boolean z) {
        kotlin.jvm.internal.k.f(list, "deviceList");
        kotlin.jvm.internal.k.f(str, "tempToken");
        if (z) {
            m9.v vVar = this.I0;
            if (vVar != null) {
                vVar.N9(list);
                return;
            }
            return;
        }
        m9.v.a aVar = m9.v.P0;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        m9.v vVarA = aVar.a(contextG6, list, str, this.O0);
        vVarA.S9(new d(vVarA));
        this.I0 = vVarA;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        if (this.O0) {
            m9();
        } else {
            I9();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id == R.id.mTextLogin) {
            M9();
        } else if (id == R.id.mTextForgetPwd) {
            N9();
        } else if (id == R.id.mImagePhoneLogin) {
            n2.c cVar = (n2.c) ob.i.e(n2.c.class, new Object[0]);
            if (cVar != null) {
                androidx.fragment.app.o oVarO6 = O6();
                kotlin.jvm.internal.k.c(oVarO6);
                cVar.e(oVarO6, this.O0, this.G0);
            }
            m9();
        } else if (id == R.id.mImageSMSLogin) {
            n2.c cVar2 = (n2.c) ob.i.e(n2.c.class, new Object[0]);
            if (cVar2 != null) {
                androidx.fragment.app.o oVarO7 = O6();
                kotlin.jvm.internal.k.c(oVarO7);
                cVar2.d(oVarO7, this.O0, this.G0);
            }
            m9();
        }
        this.J0 = "";
    }

    public void w(boolean z) {
        String string;
        String string2;
        m9.v vVar;
        if (z && (vVar = this.I0) != null) {
            vVar.n9();
        }
        ca.d1 d1Var = ca.d1.a;
        androidx.fragment.app.o oVarL8 = L8();
        kotlin.jvm.internal.k.e(oVarL8, "requireFragmentManager()");
        Context contextG6 = G6();
        if (contextG6 == null || (string = contextG6.getString(com.module.R.string.login_invaild_text)) == null) {
            string = "";
        }
        Context contextG7 = G6();
        if (contextG7 == null || (string2 = contextG7.getString(com.module.R.string.commmon_refresh_text)) == null) {
            string2 = "";
        }
        ca.d1.j(d1Var, oVarL8, string, "", string2, true, new e(), false, null, false, 384, null);
    }

    private final void I9() {
        m9();
        v2.e.a("login");
        l9.e eVar = l9.e.a;
        Context contextA = d9.b.d.a();
        String strH = m2.c.h(G6());
        kotlin.jvm.internal.k.e(strH, "getPackageName(context)");
        l9.e.f(eVar, contextA, strH, false, false, 12, null);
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
            window.setLayout(bd.b.j(720), bd.b.g(980));
        }
    }
}
