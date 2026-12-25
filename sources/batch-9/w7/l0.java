package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.login.R;
import com.module.view.AutoCompleteEditView;
import com.module.view.AutoEmailCompleteRecyclerView;
import com.module.view.AutoFocusedTextView;
import com.module.view.LoadingView;
import core.request.result.DeviceData;
import core.request.result.LoginResult;
import core.request.result.UserInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l0 extends e9.e implements t7.d, View.OnClickListener, TextWatcher {
    private View G0;
    private ee.l<? super LoginResult, td.t> H0;
    private m9.v J0;
    public Map<Integer, View> O0 = new LinkedHashMap();
    private final String F0 = l0.class.getSimpleName();
    private final td.f I0 = td.g.a(new a());
    private String K0 = "";
    private String L0 = "";
    private String M0 = "";
    private boolean N0 = true;

    static final class a extends kotlin.jvm.internal.l implements ee.a<u7.b> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u7.b invoke() {
            return new u7.b(l0.this);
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
            if (l0.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = l0.this.z6();
                kotlin.jvm.internal.k.c(eVarZ6);
                if (eVarZ6.isFinishing()) {
                    return;
                }
                ((TextView) l0.this.E9(R.id.tvEmail)).setText(l0.this.h7(R.string.account_questions_contact, new Object[]{str}));
            }
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<ArrayList<String>, td.t> {
        c() {
            super(1);
        }

        public final void b(ArrayList<String> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "completeList");
            if (wa.b.d(arrayList) || l0.this.z6() == null) {
                return;
            }
            androidx.fragment.app.e eVarZ6 = l0.this.z6();
            kotlin.jvm.internal.k.c(eVarZ6);
            if (eVarZ6.isFinishing()) {
                return;
            }
            ((AutoEmailCompleteRecyclerView) l0.this.E9(R.id.mRvCompleteList)).setCompleteList(arrayList);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    public static final class d implements m9.v.b {
        final /* synthetic */ m9.v b;

        public static final class a implements m9.t0.a {
            final /* synthetic */ l0 a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            a(l0 l0Var) {
                this.a = l0Var;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                this.a.I9().x0();
            }
        }

        public static final class b implements m9.t0.a {
            final /* synthetic */ l0 a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            b(l0 l0Var) {
                this.a = l0Var;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                m9.v vVar = this.a.J0;
                if (vVar != null) {
                    vVar.n9();
                }
            }
        }

        d(m9.v vVar) {
            this.b = vVar;
        }

        public void Z() {
            m9.v vVar = l0.this.J0;
            if (vVar != null) {
                vVar.n9();
            }
            l0.this.I9().A3();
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
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new a(l0.this), false, null, false, 384, null);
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
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new b(l0.this), false, null, false, 384, null);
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
        this.O0.clear();
    }

    public View E9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.O0;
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
        Q9(false);
        ee.l<? super LoginResult, td.t> lVar = this.H0;
        if (lVar != null) {
            lVar.invoke(loginResult);
        }
        m9();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u7.b I9() {
        return (u7.b) this.I0.getValue();
    }

    private final boolean J9(String str) {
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
        return false;
    }

    private final void K9() {
        String str;
        Editable text = ((AutoCompleteEditView) E9(R.id.mEditAccount)).getText();
        kotlin.jvm.internal.k.e(text, "mEditAccount.text");
        this.L0 = me.l.f0(text).toString();
        Editable text2 = ((EditText) E9(R.id.mEditPassword)).getText();
        kotlin.jvm.internal.k.e(text2, "mEditPassword.text");
        this.M0 = me.l.f0(text2).toString();
        if (TextUtils.isEmpty(this.L0) || TextUtils.isEmpty(this.M0)) {
            String string = a7().getString(R.string.account_incorrect_account_or_password);
            kotlin.jvm.internal.k.e(string, "resources.getString(R.st…rect_account_or_password)");
            R9(string, false);
            return;
        }
        if (ca.c.a(this.L0) && !ca.c.d(this.M0)) {
            String string2 = a7().getString(R.string.personal_password_format);
            kotlin.jvm.internal.k.e(string2, "resources.getString(R.st…personal_password_format)");
            R9(string2, false);
            return;
        }
        if (!ca.c.d(this.M0)) {
            String string3 = a7().getString(R.string.personal_password_format);
            kotlin.jvm.internal.k.e(string3, "resources.getString(R.st…personal_password_format)");
            R9(string3, false);
            return;
        }
        if (me.l.t(this.L0, "@", false, 2, null) && !ca.c.b(this.L0)) {
            String string4 = a7().getString(R.string.account_incorrect_email);
            kotlin.jvm.internal.k.e(string4, "resources.getString(R.st….account_incorrect_email)");
            R9(string4, false);
        } else {
            if (J9(this.L0)) {
                String string5 = a7().getString(R.string.account_already_login);
                kotlin.jvm.internal.k.e(string5, "resources.getString(R.st…ng.account_already_login)");
                R9(string5, false);
                return;
            }
            if (ca.c.a(this.L0)) {
                str = "6";
            } else {
                str = me.l.t(this.L0, "@", false, 2, null) ? "2" : "1";
            }
            String str2 = str;
            String strY = k2.a.a.a().Y(this.M0);
            eb.e0.a.b0(this.L0);
            t7.c.a.a(I9(), str2, this.L0, strY, null, null, null, 56, null);
            Q9(true);
        }
    }

    private final void L9() {
        x7.a aVar = x7.a.a;
        androidx.fragment.app.o oVarF6 = F6();
        kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
        aVar.s(oVarF6, false);
    }

    private final void Q9(boolean z) {
        ((LoadingView) E9(R.id.mLoadingView)).setVisibility(z ? 0 : 8);
        ((Button) E9(R.id.mBtnLogin)).setEnabled(!z);
        ((TextView) E9(R.id.mTextRetrieve)).setEnabled(!z);
        ((AutoCompleteEditView) E9(R.id.mEditAccount)).setEnabled(!z);
        ((EditText) E9(R.id.mEditPassword)).setEnabled(!z);
    }

    private final void R9(String str, boolean z) {
        Resources resourcesA7;
        int i;
        int i2 = R.id.mTextNotify;
        ((AutoFocusedTextView) E9(i2)).setText(str);
        AutoFocusedTextView autoFocusedTextView = (AutoFocusedTextView) E9(i2);
        if (z) {
            resourcesA7 = a7();
            i = R.color.color_339900;
        } else {
            resourcesA7 = a7();
            i = R.color.color_ffaa00;
        }
        autoFocusedTextView.setTextColor(resourcesA7.getColor(i));
        ((AutoFocusedTextView) E9(i2)).setVisibility(0);
    }

    public final void M9(ee.l<? super LoginResult, td.t> lVar) {
        this.H0 = lVar;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_login, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public final void N9(boolean z) {
        this.N0 = z;
    }

    public final void O9(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        this.K0 = str;
    }

    public final void P9() {
        ((Button) E9(R.id.mBtnLogin)).setOnClickListener(this);
        ((TextView) E9(R.id.mTextRetrieve)).setOnClickListener(this);
        ((AutoCompleteEditView) E9(R.id.mEditAccount)).addTextChangedListener(this);
        int i = R.id.mEditPassword;
        ((EditText) E9(i)).addTextChangedListener(this);
        ((EditText) E9(i)).setTypeface(Typeface.DEFAULT);
        ((EditText) E9(i)).setTransformationMethod(new PasswordTransformationMethod());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (r4.equals("aaa100018") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
    
        if (r4.equals("aaa100017") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
    
        if (r4.equals("portal100024") == false) goto L35;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d0(boolean r3, java.lang.String r4) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w7.l0.d0(boolean, java.lang.String):void");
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
        P9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        eb.e0 e0Var = eb.e0.a;
        if (TextUtils.isEmpty(e0Var.j())) {
            ((TextView) E9(R.id.mTextDeviceId)).setVisibility(8);
        } else {
            int i = R.id.mTextDeviceId;
            ((TextView) E9(i)).setVisibility(0);
            TextView textView = (TextView) E9(i);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = g7(R.string.account_device_id);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.account_device_id)");
            String str = String.format(strG7, Arrays.copyOf(new Object[]{e0Var.j()}, 1));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView.setText(str);
        }
        ca.w wVar = ca.w.a;
        ca.w.w(wVar, new b(), null, null, 6, null);
        int i2 = R.id.mEditAccount;
        ((AutoCompleteEditView) E9(i2)).setText("");
        Context contextG6 = G6();
        if (contextG6 != null) {
            int i3 = R.id.mRvCompleteList;
            ((AutoEmailCompleteRecyclerView) E9(i3)).setLayoutManager(new LinearLayoutManager(contextG6));
            AutoEmailCompleteRecyclerView autoEmailCompleteRecyclerView = (AutoEmailCompleteRecyclerView) E9(i3);
            Dialog dialogP10 = p9();
            autoEmailCompleteRecyclerView.c(dialogP10 != null ? dialogP10.getWindow() : null, (AutoCompleteEditView) E9(i2));
            wVar.Q(contextG6, new c());
        }
        if (this.K0.length() > 0) {
            d0(false, this.K0);
        }
    }

    public void l(List<DeviceData> list, String str, boolean z) {
        kotlin.jvm.internal.k.f(list, "deviceList");
        kotlin.jvm.internal.k.f(str, "tempToken");
        if (z) {
            m9.v vVar = this.J0;
            if (vVar != null) {
                vVar.N9(list);
                return;
            }
            return;
        }
        m9.v.a aVar = m9.v.P0;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        m9.v vVarA = aVar.a(contextG6, list, str, this.N0);
        vVarA.S9(new d(vVarA));
        this.J0 = vVarA;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        if (this.N0) {
            m9();
        } else {
            H9();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id == R.id.mBtnLogin) {
            K9();
        } else if (id == R.id.mTextRetrieve) {
            L9();
        }
        this.K0 = "";
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (wa.b.c(this.K0)) {
            ((AutoFocusedTextView) E9(R.id.mTextNotify)).setText("");
        }
    }

    public void w(boolean z) {
        String string;
        String string2;
        m9.v vVar;
        if (z && (vVar = this.J0) != null) {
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

    private final void H9() {
        m9();
        l9.e eVar = l9.e.a;
        ua.c.a aVar = ua.c.b;
        Context contextA = aVar.a();
        String strH = m2.c.h(aVar.a());
        kotlin.jvm.internal.k.e(strH, "getPackageName(\n                BaseApp.context)");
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
            window.setLayout(bd.b.j(892), bd.b.g(632));
        }
    }
}
