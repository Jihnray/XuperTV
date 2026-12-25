package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.login.R;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.view.AutoCompleteEditView;
import com.module.view.AutoEmailCompleteRecyclerView;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.DeviceData;
import core.request.result.LoginResult;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g extends e9.e implements View.OnClickListener, q9.b, ia.j1.b {
    private View G0;
    private Disposable J0;
    private ee.a<td.t> K0;
    private ia.j1 L0;
    private boolean M0;
    private m9.v N0;
    private boolean O0;
    public Map<Integer, View> P0 = new LinkedHashMap();
    private final String F0 = g.class.getSimpleName();
    private String H0 = "";
    private final td.f I0 = td.g.a(new a());

    static final class a extends kotlin.jvm.internal.l implements ee.a<s9.a> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.a invoke() {
            return new s9.a(g.this);
        }
    }

    public static final class b implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((DialogBottomBar) g.this.K9(R.id.mBottomBar)).e();
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<ArrayList<String>, td.t> {
        final /* synthetic */ kotlin.jvm.internal.s e;
        final /* synthetic */ String f;
        final /* synthetic */ g g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(kotlin.jvm.internal.s sVar, String str, g gVar) {
            super(1);
            this.e = sVar;
            this.f = str;
            this.g = gVar;
        }

        public final void b(ArrayList<String> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "it");
            kotlin.jvm.internal.s sVar = this.e;
            String str = this.f;
            sVar.a = str != null ? arrayList.contains(str) : false;
            if (!ca.c.b(this.g.H0)) {
                g gVar = this.g;
                String strG7 = gVar.g7(R.string.account_incorrect_email);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.account_incorrect_email)");
                gVar.aa(strG7, false);
                return;
            }
            String strE = ca.w.a.E();
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.k.e(locale, "getDefault()");
            String lowerCase = strE.toLowerCase(locale);
            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String str2 = this.g.H0;
            Locale locale2 = Locale.getDefault();
            kotlin.jvm.internal.k.e(locale2, "getDefault()");
            String lowerCase2 = str2.toLowerCase(locale2);
            kotlin.jvm.internal.k.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (kotlin.jvm.internal.k.a(lowerCase, lowerCase2)) {
                g gVar2 = this.g;
                String strG8 = gVar2.g7(R.string.account_same_with_service_email);
                kotlin.jvm.internal.k.e(strG8, "getString(R.string.accou…_same_with_service_email)");
                gVar2.aa(strG8, false);
                return;
            }
            if (this.e.a) {
                ((TextView) this.g.K9(R.id.mTextGetCode)).setEnabled(false);
                this.g.R9().T(this.g.H0);
            } else {
                g gVar3 = this.g;
                String strG9 = gVar3.g7(R.string.account_not_suport_email);
                kotlin.jvm.internal.k.e(strG9, "getString(R.string.account_not_suport_email)");
                gVar3.aa(strG9, false);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<ArrayList<String>, td.t> {
        d() {
            super(1);
        }

        public final void b(ArrayList<String> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "completeList");
            if (wa.b.d(arrayList) || g.this.z6() == null) {
                return;
            }
            androidx.fragment.app.e eVarZ6 = g.this.z6();
            kotlin.jvm.internal.k.c(eVarZ6);
            if (eVarZ6.isFinishing()) {
                return;
            }
            ((AutoEmailCompleteRecyclerView) g.this.K9(R.id.mRvCompleteList)).setCompleteList(arrayList);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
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
            ((TextView) g.this.K9(R.id.mTextGetCode)).setEnabled(!wa.b.c(g.Q9(g.this, false, 1, null)));
        }
    }

    public static final class f implements m9.v.b {
        final /* synthetic */ m9.v b;

        public static final class a implements m9.t0.a {
            final /* synthetic */ g a;

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            a(g gVar) {
                this.a = gVar;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                this.a.R9().x0();
            }
        }

        public static final class b implements m9.t0.a {
            final /* synthetic */ g a;
            final /* synthetic */ m9.v b;

            static final class a extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
                public static final a e = new a();

                a() {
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

            public void b(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
            }

            b(g gVar, m9.v vVar) {
                this.a = gVar;
                this.b = vVar;
            }

            public void a(m9.t0 t0Var) {
                kotlin.jvm.internal.k.f(t0Var, "dialog");
                m9.v vVar = this.a.N0;
                if (vVar != null) {
                    vVar.n9();
                }
                aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
                if (aVar != null) {
                    androidx.fragment.app.o oVarO6 = this.b.O6();
                    kotlin.jvm.internal.k.c(oVarO6);
                    aa.a.a.a(aVar, oVarO6, true, null, a.e, 4, null);
                }
            }
        }

        f(m9.v vVar) {
            this.b = vVar;
        }

        public void Z() {
            m9.v vVar = g.this.N0;
            if (vVar != null) {
                vVar.n9();
            }
            g.this.R9().k();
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
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new a(g.this), false, null, false, 384, null);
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
            ca.d1.j(d1Var, oVarL8, string, "", string2, true, new b(g.this, this.b), false, null, false, 384, null);
        }
    }

    /* JADX INFO: renamed from: w7.g$g, reason: collision with other inner class name */
    static final class C0012g extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
        public static final C0012g e = new C0012g();

        C0012g() {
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

    public static final class h implements m9.t0.a {

        static final class a extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
            public static final a e = new a();

            a() {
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

        public void b(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
        }

        h() {
        }

        public void a(m9.t0 t0Var) {
            kotlin.jvm.internal.k.f(t0Var, "dialog");
            aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
            if (aVar != null) {
                androidx.fragment.app.o oVarO6 = g.this.O6();
                kotlin.jvm.internal.k.c(oVarO6);
                aa.a.a.a(aVar, oVarO6, true, null, a.e, 4, null);
            }
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        final /* synthetic */ kotlin.jvm.internal.u f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(kotlin.jvm.internal.u uVar) {
            super(1);
            this.f = uVar;
        }

        public final void b(Long l) {
            TextView textView = (TextView) g.this.K9(R.id.mTextGetCode);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = g.this.g7(R.string.dialog_verification_send_time);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.dialog_verification_send_time)");
            String str = String.format(strG7, Arrays.copyOf(new Object[]{Integer.valueOf(this.f.a)}, 1));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView.setText(str);
            this.f.a--;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return td.t.a;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final k e = new k();

        k() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    private final void ga() {
        this.H0 = Q9(this, false, 1, null);
        Editable text = ((EditText) K9(R.id.mEditVerificationCode)).getText();
        kotlin.jvm.internal.k.e(text, "mEditVerificationCode.text");
        String string = me.l.f0(text).toString();
        if (TextUtils.isEmpty(P9(false))) {
            String strG7 = g7(R.string.personal_email_or_verification_code_empty);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.perso…_verification_code_empty)");
            aa(strG7, false);
            return;
        }
        if (TextUtils.isEmpty(string)) {
            String strG8 = g7(R.string.personal_verification_code_empty);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.perso…_verification_code_empty)");
            aa(strG8, false);
            return;
        }
        if (TextUtils.isEmpty(P9(false))) {
            String strG9 = g7(R.string.email_input_must_not_empty);
            kotlin.jvm.internal.k.e(strG9, "getString(R.string.email_input_must_not_empty)");
            aa(strG9, false);
        } else if (!ca.c.b(this.H0)) {
            String strG10 = g7(R.string.account_incorrect_email);
            kotlin.jvm.internal.k.e(strG10, "getString(R.string.account_incorrect_email)");
            aa(strG10, false);
        } else {
            if (!TextUtils.isEmpty(string)) {
                R9().G(this.H0, string);
                return;
            }
            String strG11 = g7(R.string.phone_please_input_verifitation_code);
            kotlin.jvm.internal.k.e(strG11, "getString(R.string.phone…_input_verifitation_code)");
            aa(strG11, false);
        }
    }

    public void C9() {
        this.P0.clear();
    }

    public View K9(int i2) {
        View viewFindViewById;
        Map<Integer, View> map = this.P0;
        View view = map.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i2)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    public void P() {
        aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            androidx.fragment.app.o oVarO6 = O6();
            kotlin.jvm.internal.k.c(oVarO6);
            aa.a.a.a(aVar, oVarO6, false, null, C0012g.e, 4, null);
        }
    }

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    public void y4() {
        this.M0 = true;
        s0();
        ia.j1 j1Var = this.L0;
        if (j1Var != null) {
            j1Var.n(S9(Q9(this, false, 1, null)), 0);
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.a<td.t> {

        static final class a extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
            final /* synthetic */ g e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g gVar) {
                super(1);
                this.e = gVar;
            }

            public final void b(LoginResult loginResult) {
                this.e.n9();
                eb.e0.a.Y(true);
                re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((LoginResult) obj);
                return td.t.a;
            }
        }

        i() {
            super(0);
        }

        public final void b() {
            aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
            if (aVar != null) {
                androidx.fragment.app.o oVarF6 = g.this.F6();
                kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
                aa.a.a.a(aVar, oVarF6, true, null, new a(g.this), 4, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    private final String P9(boolean z) {
        return me.l.m(((AutoCompleteEditView) K9(R.id.mEditEmail)).getText().toString(), " ", "", false, 4, null);
    }

    static /* synthetic */ String Q9(g gVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        return gVar.P9(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q9.a R9() {
        return (q9.a) this.I0.getValue();
    }

    private final String S9(String str) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            int iC = me.l.C(str, "@", 0, false, 6, null);
            int i2 = 0;
            int i3 = 0;
            while (i2 < str.length()) {
                char cCharAt = str.charAt(i2);
                int i4 = i3 + 1;
                if (iC + (-3) <= i3 && i3 < iC) {
                    sb.append("*");
                } else {
                    sb.append(cCharAt);
                }
                i2++;
                i3 = i4;
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "emailShow.toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X9(g gVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        if (z) {
            ((DialogBottomBar) gVar.K9(R.id.mBottomBar)).e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y9(g gVar, View view) {
        Resources resources;
        kotlin.jvm.internal.k.f(gVar, "this$0");
        int i2 = R.id.mTextGetCode;
        CharSequence text = ((TextView) gVar.K9(i2)).getText();
        Context contextG6 = gVar.G6();
        if (kotlin.jvm.internal.k.a(text, (contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code))) {
            kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
            String strQ9 = Q9(gVar, false, 1, null);
            gVar.H0 = strQ9;
            ca.w wVar = ca.w.a;
            String strX = wVar.x(strQ9);
            if (!wa.b.f(strX)) {
                Context contextG7 = gVar.G6();
                if (contextG7 != null) {
                    wVar.Q(contextG7, new c(sVar, strX, gVar));
                    return;
                }
                return;
            }
            if (!ca.c.b(gVar.H0)) {
                String strG7 = gVar.g7(R.string.account_incorrect_email);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.account_incorrect_email)");
                gVar.aa(strG7, false);
                return;
            }
            String strE = wVar.E();
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.k.e(locale, "getDefault()");
            String lowerCase = strE.toLowerCase(locale);
            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String str = gVar.H0;
            Locale locale2 = Locale.getDefault();
            kotlin.jvm.internal.k.e(locale2, "getDefault()");
            String lowerCase2 = str.toLowerCase(locale2);
            kotlin.jvm.internal.k.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (!kotlin.jvm.internal.k.a(lowerCase, lowerCase2)) {
                ((TextView) gVar.K9(i2)).setEnabled(false);
                gVar.R9().T(gVar.H0);
            } else {
                String strG8 = gVar.g7(R.string.account_same_with_service_email);
                kotlin.jvm.internal.k.e(strG8, "getString(R.string.accou…_same_with_service_email)");
                gVar.aa(strG8, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z9(g gVar, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        if (keyEvent.getAction() != 0 || i2 != 20) {
            return false;
        }
        int i3 = R.id.mRvCompleteList;
        if (((AutoEmailCompleteRecyclerView) gVar.K9(i3)).getVisibility() == 0 && !((AutoEmailCompleteRecyclerView) gVar.K9(i3)).e()) {
            ((AutoEmailCompleteRecyclerView) gVar.K9(i3)).requestFocus();
            return true;
        }
        int i4 = R.id.mTextGetCode;
        if (((TextView) gVar.K9(i4)).isEnabled()) {
            ((TextView) gVar.K9(i4)).requestFocus();
        } else {
            ((CheckBox) gVar.K9(R.id.mCheckBox)).requestFocus();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void aa(String str, boolean z) {
        ((DialogBottomBar) K9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    private final void ca(int i2) {
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.a = i2;
        Observable observableObserveOn = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(((long) i2) + 1).observeOn(AndroidSchedulers.mainThread());
        final j jVar = new j(uVar);
        Consumer consumer = new Consumer() { // from class: w7.a
            public final void accept(Object obj) {
                g.da(jVar, obj);
            }
        };
        final k kVar = k.e;
        this.J0 = observableObserveOn.subscribe(consumer, new Consumer() { // from class: w7.b
            public final void accept(Object obj) {
                g.ea(kVar, obj);
            }
        }, new Action() { // from class: w7.c
            public final void run() {
                g.fa(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void da(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ea(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fa(g gVar) {
        Resources resources;
        kotlin.jvm.internal.k.f(gVar, "this$0");
        TextView textView = (TextView) gVar.K9(R.id.mTextGetCode);
        Context contextG6 = gVar.G6();
        textView.setText((contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code));
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_bind_email, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void R0(String str) {
        kotlin.jvm.internal.k.f(str, "password");
        R9().k1(Q9(this, false, 1, null), k2.a.a.a().Y(str));
    }

    public void T9() {
        ia.j1 j1Var = this.L0;
        if (j1Var != null) {
            ((AutoRelativeLayout) K9(R.id.mLayoutContainer)).removeView(j1Var);
        }
        ((AutoLinearLayout) K9(R.id.mLayoutBind)).setVisibility(0);
        this.L0 = null;
    }

    public final void U9() {
        Resources resources;
        Resources resources2;
        String string = null;
        if (this.O0) {
            Button button = (Button) K9(R.id.mBtnCancel);
            Context contextG6 = G6();
            if (contextG6 != null && (resources2 = contextG6.getResources()) != null) {
                string = resources2.getString(R.string.personal_bind_mobile);
            }
            button.setText(string);
        } else {
            Button button2 = (Button) K9(R.id.mBtnCancel);
            Context contextG7 = G6();
            if (contextG7 != null && (resources = contextG7.getResources()) != null) {
                string = resources.getString(R.string.dlg_cancel);
            }
            button2.setText(string);
        }
        ((TextView) K9(R.id.mTextGetCode)).setEnabled(false);
    }

    public final void V9(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "callback");
        this.K0 = aVar;
    }

    public final void W9() {
        if (eb.e0.a.D()) {
            ((AutoLinearLayout) K9(R.id.mLayoutPrivacy)).setVisibility(0);
        } else {
            ((AutoLinearLayout) K9(R.id.mLayoutPrivacy)).setVisibility(4);
        }
        Button button = (Button) K9(R.id.mBtnConfirm);
        kotlin.jvm.internal.k.e(button, "mBtnConfirm");
        ca.c0.m(button, this);
        ((Button) K9(R.id.mBtnCancel)).setOnClickListener(this);
        ((TextView) K9(R.id.mTextPolicy)).setOnClickListener(this);
        long jCurrentTimeMillis = ((long) 180) - ((System.currentTimeMillis() - x7.a.a.e("key_verifycode_bind_time")) / ((long) 1000));
        if (jCurrentTimeMillis > 0) {
            ca((int) jCurrentTimeMillis);
        }
        int i2 = R.id.mEditEmail;
        ((AutoCompleteEditView) K9(i2)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: w7.d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                g.X9(this.a, view, z);
            }
        });
        ((EditText) K9(R.id.mEditVerificationCode)).addTextChangedListener(new b());
        ((TextView) K9(R.id.mTextGetCode)).setOnClickListener(new View.OnClickListener() { // from class: w7.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.Y9(this.a, view);
            }
        });
        Context contextG6 = G6();
        if (contextG6 != null) {
            int i3 = R.id.mRvCompleteList;
            ((AutoEmailCompleteRecyclerView) K9(i3)).setLayoutManager(new LinearLayoutManager(contextG6));
            AutoEmailCompleteRecyclerView autoEmailCompleteRecyclerView = (AutoEmailCompleteRecyclerView) K9(i3);
            Dialog dialogP9 = p9();
            autoEmailCompleteRecyclerView.c(dialogP9 != null ? dialogP9.getWindow() : null, (AutoCompleteEditView) K9(i2));
            ca.w.a.Q(contextG6, new d());
        }
        ((AutoCompleteEditView) K9(i2)).addTextChangedListener(new e());
        ((AutoCompleteEditView) K9(i2)).setOnKeyListener(new View.OnKeyListener() { // from class: w7.f
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                return g.Z9(this.a, view, i4, keyEvent);
            }
        });
    }

    public void a() {
        ((LoadingView) K9(R.id.mLoadingView)).setVisibility(0);
        ((Button) K9(R.id.mBtnConfirm)).setEnabled(false);
    }

    public void b() {
        ((LoadingView) K9(R.id.mLoadingView)).setVisibility(8);
        ((Button) K9(R.id.mBtnConfirm)).setEnabled(true);
    }

    public final void ba(boolean z) {
        this.O0 = z;
    }

    public void e() {
        sb.c cVarT = ob.i.d("http://module_login/ForcePasswordChangeActivity").t(262144);
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        sb.c.q(cVarT, contextG6, null, 2, null);
        n9();
    }

    public void h() {
        ((EditText) K9(R.id.mEditVerificationCode)).requestFocus();
        ((TextView) K9(R.id.mTextGetCode)).setEnabled(true);
        x7.a.h("key_verifycode_bind_time", System.currentTimeMillis());
        ca(180);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R.string.email_verifycode_sent);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.email_verifycode_sent)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{S9(Q9(this, false, 1, null))}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        aa(str, true);
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        U9();
        W9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0072 */
    public void j(String str) {
        String strG7;
        kotlin.jvm.internal.k.f(str, "errCode");
        ((TextView) K9(R.id.mTextGetCode)).setEnabled(true);
        if (kotlin.jvm.internal.k.a(str, "aaa100077")) {
            Context contextG6 = G6();
            k0 k0Var = contextG6 != null ? new k0(contextG6, new i()) : null;
            if (k0Var != null) {
                k0Var.show();
                return;
            }
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -396102937) {
            if (iHashCode != -338366941) {
                if (iHashCode == -310215703 && str.equals("portal400001")) {
                    strG7 = g7(R.string.account_not_suport_email);
                } else {
                    ca.e1 e1Var = ca.e1.a;
                    Context contextG7 = G6();
                    kotlin.jvm.internal.k.c(contextG7);
                    strG7 = ca.e1.c(e1Var, contextG7, str, null, 4, null);
                }
            } else if (str.equals("aaa100003")) {
                strG7 = g7(R.string.email_input_not_exist);
            } else {
                ca.e1 e1Var2 = ca.e1.a;
                Context contextG8 = G6();
                kotlin.jvm.internal.k.c(contextG8);
                strG7 = ca.e1.c(e1Var2, contextG8, str, null, 4, null);
            }
        } else if (str.equals("portal100073")) {
            strG7 = g7(R.string.email_verify_code_failed);
        } else {
            ca.e1 e1Var3 = ca.e1.a;
            Context contextG9 = G6();
            kotlin.jvm.internal.k.c(contextG9);
            strG7 = ca.e1.c(e1Var3, contextG9, str, null, 4, null);
        }
        kotlin.jvm.internal.k.e(strG7, "if (errCode == PortalErr…ext!!, errCode)\n        }");
        if (strG7.length() > 0) {
            aa(strG7, false);
        }
    }

    public void l(List<DeviceData> list, String str, boolean z) {
        kotlin.jvm.internal.k.f(list, "deviceList");
        kotlin.jvm.internal.k.f(str, "tempToken");
        if (z) {
            m9.v vVar = this.N0;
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
        vVarB.S9(new f(vVarB));
        this.N0 = vVarB;
    }

    public void o4(String str) {
        kotlin.jvm.internal.k.f(str, "msg");
        if (str.length() == 0) {
            ((DialogBottomBar) K9(R.id.mBottomBar)).e();
        } else {
            aa(str, false);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ee.a<td.t> aVar;
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        Disposable disposable = this.J0;
        if (disposable != null) {
            kotlin.jvm.internal.k.c(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.J0;
                kotlin.jvm.internal.k.c(disposable2);
                disposable2.dispose();
            }
        }
        if (!this.M0 || (aVar = this.K0) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id == R.id.mBtnConfirm) {
            if (!eb.e0.a.D() || ((CheckBox) K9(R.id.mCheckBox)).isChecked()) {
                ga();
                return;
            }
            String strG7 = g7(R.string.personal_please_agree_privacy_policy);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.perso…ase_agree_privacy_policy)");
            aa(strG7, false);
            return;
        }
        if (id != R.id.mBtnCancel) {
            if (id == R.id.mTextPolicy) {
                x7.a aVar = x7.a.a;
                androidx.fragment.app.o oVarF6 = F6();
                kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
                aVar.o(oVarF6);
                return;
            }
            return;
        }
        if (!this.O0) {
            m9();
            return;
        }
        x7.a aVar2 = x7.a.a;
        androidx.fragment.app.o oVarO6 = O6();
        kotlin.jvm.internal.k.c(oVarO6);
        x7.a.k(aVar2, oVarO6, true, null, 4, null);
        m9();
    }

    public void s0() {
        ia.j1 j1Var = this.L0;
        if (j1Var != null) {
            ((AutoRelativeLayout) K9(R.id.mLayoutContainer)).removeView(j1Var);
        }
        ((AutoLinearLayout) K9(R.id.mLayoutBind)).setVisibility(4);
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        ia.j1 j1Var2 = new ia.j1(contextG6, null, 0, 6, null);
        this.L0 = j1Var2;
        j1Var2.setSetPasswordCallback(this);
        ((AutoRelativeLayout) K9(R.id.mLayoutContainer)).addView(this.L0, 1);
    }

    public void w(boolean z) {
        String string;
        String string2;
        m9.v vVar;
        if (z && (vVar = this.N0) != null) {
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
        ca.d1.j(d1Var, oVarL8, string, "", string2, true, new h(), false, null, false, 384, null);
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
            window.setLayout(bd.b.j(980), bd.b.g(736));
        }
    }

    public void m9() {
        ee.a<td.t> aVar;
        super.m9();
        Disposable disposable = this.J0;
        if (disposable != null) {
            kotlin.jvm.internal.k.c(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.J0;
                kotlin.jvm.internal.k.c(disposable2);
                disposable2.dispose();
            }
        }
        if (this.M0 && (aVar = this.K0) != null) {
            aVar.invoke();
        }
    }

    public void n9() {
        ee.a<td.t> aVar;
        super.n9();
        Disposable disposable = this.J0;
        if (disposable != null) {
            kotlin.jvm.internal.k.c(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.J0;
                kotlin.jvm.internal.k.c(disposable2);
                disposable2.dispose();
            }
        }
        if (this.M0 && (aVar = this.K0) != null) {
            aVar.invoke();
        }
    }

    public void onDismiss() {
        n9();
    }

    public void w1() {
        T9();
    }
}
