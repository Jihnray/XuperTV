package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.login.R;
import com.module.childlock.view.MarqueTextView;
import com.module.event.CloseDialogEvent;
import com.module.view.AutoFocusedTextView;
import com.module.view.CustomImageTextView;
import com.module.view.LoadingView;
import com.module.view.NationSelectView;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.DeviceData;
import core.request.result.LoginResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u0 extends e9.e implements t7.d, q9.e {
    private m9.v F0;
    private View G0;
    private ee.l<? super LoginResult, td.t> H0;
    private boolean N0;
    public Map<Integer, View> Q0 = new LinkedHashMap();
    private boolean I0 = true;
    private String J0 = "Brazil";
    private String K0 = "55";
    private String L0 = "";
    private String M0 = "";
    private final td.f O0 = td.g.a(new a());
    private final td.f P0 = td.g.a(new b());

    static final class a extends kotlin.jvm.internal.l implements ee.a<s9.d> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.d invoke() {
            u0 u0Var = u0.this;
            Context contextG6 = u0Var.G6();
            kotlin.jvm.internal.k.c(contextG6);
            return new s9.d(u0Var, contextG6);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<u7.b> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u7.b invoke() {
            return new u7.b(u0.this);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            if (u0.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = u0.this.z6();
                kotlin.jvm.internal.k.c(eVarZ6);
                if (eVarZ6.isFinishing()) {
                    return;
                }
                ((AutoFocusedTextView) u0.this.J9(R.id.mTextContact)).setText(u0.this.h7(R.string.account_questions_contact, new Object[]{str}));
            }
        }
    }

    public static final class d implements NationSelectView.b {
        d() {
        }

        public void a(int i, String str, String str2) {
            kotlin.jvm.internal.k.f(str, "nation");
            kotlin.jvm.internal.k.f(str2, "nationCode");
            u0.this.J0 = str;
            u0.this.K0 = str2;
            ((CustomImageTextView) u0.this.J9(R.id.mTextNationCode)).setViewText(str2);
            ca.e1 e1Var = ca.e1.a;
            EditText editText = (EditText) u0.this.J9(R.id.mEditPhoneNum);
            kotlin.jvm.internal.k.e(editText, "mEditPhoneNum");
            e1Var.i(editText, u0.this.J0);
        }
    }

    public static final class e implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ca.e1 e1Var = ca.e1.a;
            EditText editText = (EditText) u0.this.J9(R.id.mEditPhoneNum);
            kotlin.jvm.internal.k.e(editText, "mEditPhoneNum");
            e1Var.a(editText, this, u0.this.J0);
            ((AutoLinearLayout) u0.this.J9(R.id.mLayoutNotify)).setVisibility(8);
        }
    }

    public static final class f implements m9.v.b {
        final /* synthetic */ m9.v b;

        public static final class a implements m9.t0.a {
            final /* synthetic */ u0 a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            a(u0 u0Var) {
                this.a = u0Var;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                this.a.R9().x0();
            }
        }

        public static final class b implements m9.t0.a {
            final /* synthetic */ u0 a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            b(u0 u0Var) {
                this.a = u0Var;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                m9.v vVar = this.a.F0;
                if (vVar != null) {
                    vVar.n9();
                }
            }
        }

        f(m9.v vVar) {
            this.b = vVar;
        }

        public void Z() {
            m9.v vVar = u0.this.F0;
            if (vVar != null) {
                vVar.n9();
            }
            u0.this.R9().A3();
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
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new a(u0.this), false, null, false, 384, null);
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
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new b(u0.this), false, null, false, 384, null);
        }
    }

    public static final class g implements m9.t0.a {
        g() {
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

    public View J9(int i) {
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
        ca(false);
        ee.l<? super LoginResult, td.t> lVar = this.H0;
        if (lVar != null) {
            lVar.invoke(loginResult);
        }
        m9();
        re.c.d().m(new CloseDialogEvent());
    }

    private final s9.d Q9() {
        return (s9.d) this.O0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u7.b R9() {
        return (u7.b) this.P0.getValue();
    }

    private final void T9() {
        x7.a aVar = x7.a.a;
        androidx.fragment.app.o oVarF6 = F6();
        kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
        aVar.s(oVarF6, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X9(u0 u0Var, View view) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        u0Var.N0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y9(u0 u0Var, View view) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        Editable text = ((EditText) u0Var.J9(R.id.mEditPhoneNum)).getText();
        kotlin.jvm.internal.k.e(text, "mEditPhoneNum.text");
        u0Var.L0 = me.l.f0(text).toString();
        Editable text2 = ((EditText) u0Var.J9(R.id.mEditPassword)).getText();
        kotlin.jvm.internal.k.e(text2, "mEditPassword.text");
        u0Var.M0 = me.l.f0(text2).toString();
        if (!u0Var.ea()) {
            u0Var.da(R.string.phone_mumber_invalid, true);
            return;
        }
        if (!ca.c.d(u0Var.M0)) {
            u0Var.da(R.string.personal_password_format, true);
            return;
        }
        String strE = ca.e1.a.e(u0Var.L0, u0Var.J0);
        String strY = k2.a.a.a().Y(u0Var.M0);
        eb.e0.a.b0(u0Var.L0);
        t7.c.a.a(u0Var.R9(), "3", strE, strY, u0Var.K0, null, null, 48, null);
        u0Var.ca(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z9(u0 u0Var, View view) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        u0Var.T9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aa(u0 u0Var, View view) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            androidx.fragment.app.o oVarO6 = u0Var.O6();
            kotlin.jvm.internal.k.c(oVarO6);
            aVar.c(oVarO6, u0Var.I0, "", u0Var.H0);
        }
        u0Var.m9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ba(u0 u0Var, View view) {
        kotlin.jvm.internal.k.f(u0Var, "this$0");
        n2.c cVar = (n2.c) ob.i.e(n2.c.class, new Object[0]);
        if (cVar != null) {
            androidx.fragment.app.o oVarO6 = u0Var.O6();
            kotlin.jvm.internal.k.c(oVarO6);
            cVar.d(oVarO6, u0Var.I0, u0Var.H0);
        }
        u0Var.m9();
    }

    private final void ca(boolean z) {
        ((LoadingView) J9(R.id.mLoadingView)).setVisibility(z ? 0 : 8);
        ((TextView) J9(R.id.mTextLogin)).setEnabled(!z);
        ((TextView) J9(R.id.mTextForgetPwd)).setEnabled(!z);
        ((EditText) J9(R.id.mEditPhoneNum)).setEnabled(!z);
        ((EditText) J9(R.id.mEditPassword)).setEnabled(!z);
        ((NationSelectView) J9(R.id.mNationSelectView)).setEnabled(!z);
        ((ImageView) J9(R.id.mImageAccountLogin)).setEnabled(!z);
        ((ImageView) J9(R.id.mImageSMSLogin)).setEnabled(!z);
    }

    private final void da(int i, boolean z) {
        int i2 = R.id.mLayoutNotify;
        ((AutoLinearLayout) J9(i2)).setVisibility(0);
        int i3 = R.id.mTextNotify;
        ((MarqueTextView) J9(i3)).setText(i);
        if (z) {
            ((AutoLinearLayout) J9(i2)).setBackgroundResource(R.drawable.bg_notify_error);
            ((ImageView) J9(R.id.mImageNotify)).setImageResource(R.mipmap.icon_notify_error);
            MarqueTextView marqueTextView = (MarqueTextView) J9(i3);
            Context contextG6 = G6();
            kotlin.jvm.internal.k.c(contextG6);
            marqueTextView.setTextColor(contextG6.getResources().getColor(R.color.color_333333));
            return;
        }
        ((AutoLinearLayout) J9(i2)).setBackgroundResource(R.drawable.bg_notify_success);
        ((ImageView) J9(R.id.mImageNotify)).setImageResource(R.drawable.icon_notify_success);
        MarqueTextView marqueTextView2 = (MarqueTextView) J9(i3);
        Context contextG7 = G6();
        kotlin.jvm.internal.k.c(contextG7);
        marqueTextView2.setTextColor(contextG7.getResources().getColor(R.color.color_ffffff));
    }

    private final boolean ea() {
        int i = R.id.mEditPhoneNum;
        if (TextUtils.isEmpty(me.l.f0(((EditText) J9(i)).getText().toString()).toString())) {
            return false;
        }
        ca.e1 e1Var = ca.e1.a;
        String strE = e1Var.e(me.l.f0(((EditText) J9(i)).getText().toString()).toString(), this.J0);
        return !TextUtils.isEmpty(strE) && e1Var.j(strE, this.J0);
    }

    private final void g() {
        k9.d dVar = k9.d.a;
        Pair pairA = dVar.a();
        String str = pairA != null ? (String) pairA.first : null;
        if (!(str == null || str.length() == 0)) {
            Pair pairA2 = dVar.a();
            String str2 = pairA2 != null ? (String) pairA2.first : null;
            if (!(str2 == null || str2.length() == 0)) {
                Pair pairA3 = dVar.a();
                kotlin.jvm.internal.k.c(pairA3);
                Object obj = pairA3.first;
                kotlin.jvm.internal.k.e(obj, "Pref.areaInfo!!.first");
                this.J0 = (String) obj;
                Pair pairA4 = dVar.a();
                kotlin.jvm.internal.k.c(pairA4);
                Object obj2 = pairA4.second;
                kotlin.jvm.internal.k.e(obj2, "Pref.areaInfo!!.second");
                this.K0 = (String) obj2;
                ((NationSelectView) J9(R.id.mNationSelectView)).setNationName(this.J0);
                ((CustomImageTextView) J9(R.id.mTextNationCode)).setViewText(this.K0);
                return;
            }
        }
        s9.d dVarQ9 = Q9();
        if (dVarQ9 != null) {
            dVarQ9.I0();
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_phone_login, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public final void S9() {
        ((AutoLinearLayout) J9(R.id.mLayoutNotify)).setVisibility(8);
    }

    public final void U9(ee.l<? super LoginResult, td.t> lVar) {
        this.H0 = lVar;
    }

    public final void V9(boolean z) {
        this.I0 = z;
    }

    public final void W9() {
        int i = R.id.mEditPassword;
        ((EditText) J9(i)).setTypeface(Typeface.DEFAULT);
        ((EditText) J9(i)).setTransformationMethod(new PasswordTransformationMethod());
        int i2 = R.id.mNationSelectView;
        ((NationSelectView) J9(i2)).setOnClickCallback(new View.OnClickListener() { // from class: w7.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u0.X9(this.a, view);
            }
        });
        ((NationSelectView) J9(i2)).setOnItemClickListener(new d());
        ((TextView) J9(R.id.mTextLogin)).setOnClickListener(new View.OnClickListener() { // from class: w7.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u0.Y9(this.a, view);
            }
        });
        ((TextView) J9(R.id.mTextForgetPwd)).setOnClickListener(new View.OnClickListener() { // from class: w7.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u0.Z9(this.a, view);
            }
        });
        ((ImageView) J9(R.id.mImageAccountLogin)).setOnClickListener(new View.OnClickListener() { // from class: w7.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u0.aa(this.a, view);
            }
        });
        ((ImageView) J9(R.id.mImageSMSLogin)).setOnClickListener(new View.OnClickListener() { // from class: w7.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                u0.ba(this.a, view);
            }
        });
        ((EditText) J9(R.id.mEditPhoneNum)).addTextChangedListener(new e());
    }

    public final void X0() {
        if (kotlin.jvm.internal.k.a(eb.e0.a.d(), "")) {
            String str = (String) l2.a.a.a(d9.b.d.a(), "user_account_PHONE", "");
            if (kotlin.jvm.internal.k.a(str, "")) {
                return;
            }
            String strB = kd.c.b(str, k2.a.a.a().o());
            int i = R.id.mEditPhoneNum;
            ((EditText) J9(i)).setText(strB);
            ((EditText) J9(i)).setSelection(((EditText) J9(i)).getText().length());
        }
    }

    public void X3(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "nationCode");
        kotlin.jvm.internal.k.f(str2, "nation");
        if ((str2.length() > 0) && !this.N0 && TextUtils.isEmpty(me.l.f0(((EditText) J9(R.id.mEditPhoneNum)).getText().toString()).toString())) {
            this.K0 = str;
            this.J0 = str2;
            ((NationSelectView) J9(R.id.mNationSelectView)).setNationName(this.J0);
            ((CustomImageTextView) J9(R.id.mTextNationCode)).setViewText(this.K0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r3.equals("aaa100018") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r3.equals("aaa100017") == false) goto L36;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d0(boolean r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r2 = "errCode"
            kotlin.jvm.internal.k.f(r3, r2)
            r2 = 0
            r1.ca(r2)
            int r2 = r3.hashCode()
            r0 = 1
            switch(r2) {
                case -396103091: goto L82;
                case -367474005: goto L72;
                case -338366941: goto L62;
                case -338366906: goto L52;
                case -338366905: goto L48;
                case -338366880: goto L38;
                case -338366661: goto L26;
                case 68379: goto L14;
                default: goto L12;
            }
        L12:
            goto L92
        L14:
            java.lang.String r2 = "EA7"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L1f
            goto L92
        L1f:
            int r2 = com.login.R.string.account_login_timeout
            r1.da(r2, r0)
            goto L97
        L26:
            java.lang.String r2 = "aaa100094"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L30
            goto L92
        L30:
            u7.b r2 = r1.R9()
            r2.I0()
            goto L97
        L38:
            java.lang.String r2 = "aaa100022"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L42
            goto L92
        L42:
            int r2 = com.login.R.string.account_incorrect_account_or_password
            r1.da(r2, r0)
            goto L97
        L48:
            java.lang.String r2 = "aaa100018"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L5c
            goto L92
        L52:
            java.lang.String r2 = "aaa100017"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L5c
            goto L92
        L5c:
            int r2 = com.login.R.string.account_area_invalid
            r1.da(r2, r0)
            goto L97
        L62:
            java.lang.String r2 = "aaa100003"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L6c
            goto L92
        L6c:
            int r2 = com.login.R.string.phone_number_not_exitst
            r1.da(r2, r0)
            goto L97
        L72:
            java.lang.String r2 = "portal200001"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L7c
            goto L92
        L7c:
            int r2 = com.login.R.string.account_version_disable
            r1.da(r2, r0)
            goto L97
        L82:
            java.lang.String r2 = "portal100024"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L8c
            goto L92
        L8c:
            int r2 = com.login.R.string.account_cur_column_invisible
            r1.da(r2, r0)
            goto L97
        L92:
            int r2 = com.login.R.string.account_login_failed
            r1.da(r2, r0)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w7.u0.d0(boolean, java.lang.String):void");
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
        super.i8(view, bundle);
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        S9();
        W9();
        g();
        ca.w.w(ca.w.a, new c(), null, null, 6, null);
        X0();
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
        m9.v vVarA = aVar.a(contextG6, list, str, this.I0);
        vVarA.S9(new f(vVarA));
        this.F0 = vVarA;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        if (this.I0) {
            m9();
        } else {
            P9();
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
        if (contextG6 == null || (string = contextG6.getString(com.module.R.string.login_invaild_text)) == null) {
            string = "";
        }
        Context contextG7 = G6();
        if (contextG7 == null || (string2 = contextG7.getString(com.module.R.string.commmon_refresh_text)) == null) {
            string2 = "";
        }
        ca.d1.j(d1Var, oVarL8, string, "", string2, true, new g(), false, null, false, 384, null);
    }

    private final void P9() {
        m9();
        v2.e.a("pld");
        l9.e eVar = l9.e.a;
        Context contextA = ua.c.b.a();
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
