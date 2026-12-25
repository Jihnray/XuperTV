package w7;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.login.R;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.view.AutoCompleteEditView;
import com.module.view.AutoEmailCompleteRecyclerView;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.LoginResult;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y extends e9.e implements View.OnClickListener, q9.c {
    private View G0;
    private Disposable J0;
    public Map<Integer, View> K0 = new LinkedHashMap();
    private final String F0 = y.class.getSimpleName();
    private String H0 = "";
    private final td.f I0 = td.g.a(new a());

    static final class a extends kotlin.jvm.internal.l implements ee.a<s9.b> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.b invoke() {
            return new s9.b(y.this);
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
            ((DialogBottomBar) y.this.J9(R.id.mBottomBar)).e();
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<ArrayList<String>, td.t> {
        final /* synthetic */ kotlin.jvm.internal.s f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(kotlin.jvm.internal.s sVar) {
            super(1);
            this.f = sVar;
        }

        public final void b(ArrayList<String> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "it");
            ca.w wVar = ca.w.a;
            String strX = wVar.x(y.this.H0);
            this.f.a = strX != null ? arrayList.contains(strX) : false;
            if (!ca.c.b(y.this.H0)) {
                y yVar = y.this;
                String strG7 = yVar.g7(R.string.account_incorrect_email);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.account_incorrect_email)");
                yVar.U9(strG7, false);
                return;
            }
            String strE = wVar.E();
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.k.e(locale, "getDefault()");
            String lowerCase = strE.toLowerCase(locale);
            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String str = y.this.H0;
            Locale locale2 = Locale.getDefault();
            kotlin.jvm.internal.k.e(locale2, "getDefault()");
            String lowerCase2 = str.toLowerCase(locale2);
            kotlin.jvm.internal.k.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (kotlin.jvm.internal.k.a(lowerCase, lowerCase2)) {
                y yVar2 = y.this;
                String strG8 = yVar2.g7(R.string.account_same_with_service_email);
                kotlin.jvm.internal.k.e(strG8, "getString(R.string.accou…_same_with_service_email)");
                yVar2.U9(strG8, false);
                return;
            }
            if (this.f.a) {
                ((TextView) y.this.J9(R.id.mTextGetCode)).setEnabled(false);
                y.this.P9().T(y.this.H0);
            } else {
                y yVar3 = y.this;
                String strG9 = yVar3.g7(R.string.account_not_suport_email);
                kotlin.jvm.internal.k.e(strG9, "getString(R.string.account_not_suport_email)");
                yVar3.U9(strG9, false);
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
            if (wa.b.d(arrayList) || y.this.z6() == null) {
                return;
            }
            androidx.fragment.app.e eVarZ6 = y.this.z6();
            kotlin.jvm.internal.k.c(eVarZ6);
            if (eVarZ6.isFinishing()) {
                return;
            }
            ((AutoEmailCompleteRecyclerView) y.this.J9(R.id.mRvCompleteList)).setCompleteList(arrayList);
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
            boolean z = false;
            String strO9 = y.O9(y.this, false, 1, null);
            TextView textView = (TextView) y.this.J9(R.id.mTextGetCode);
            if (strO9.length() > 0) {
                Editable text = ((EditText) y.this.J9(R.id.mEditPassword)).getText();
                kotlin.jvm.internal.k.e(text, "mEditPassword.text");
                if (text.length() > 0) {
                    z = true;
                }
            }
            textView.setEnabled(z);
        }
    }

    public static final class f implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean z = false;
            String strO9 = y.O9(y.this, false, 1, null);
            TextView textView = (TextView) y.this.J9(R.id.mTextGetCode);
            if (strO9.length() > 0) {
                Editable text = ((EditText) y.this.J9(R.id.mEditPassword)).getText();
                kotlin.jvm.internal.k.e(text, "mEditPassword.text");
                if (text.length() > 0) {
                    z = true;
                }
            }
            textView.setEnabled(z);
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        final /* synthetic */ kotlin.jvm.internal.u f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(kotlin.jvm.internal.u uVar) {
            super(1);
            this.f = uVar;
        }

        public final void b(Long l) {
            TextView textView = (TextView) y.this.J9(R.id.mTextGetCode);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = y.this.g7(R.string.dialog_verification_send_time);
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

    static final class i extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final i e = new i();

        i() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    private final void Z9() {
        this.H0 = O9(this, false, 1, null);
        String string = me.l.f0(((EditText) J9(R.id.mEditPassword)).getText().toString()).toString();
        Editable text = ((EditText) J9(R.id.mEditVerificationCode)).getText();
        kotlin.jvm.internal.k.e(text, "mEditVerificationCode.text");
        String string2 = me.l.f0(text).toString();
        if (TextUtils.isEmpty(N9(false))) {
            String strG7 = g7(R.string.personal_email_or_verification_code_empty);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.perso…_verification_code_empty)");
            U9(strG7, false);
            return;
        }
        if (TextUtils.isEmpty(string2)) {
            String strG8 = g7(R.string.personal_verification_code_empty);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.perso…_verification_code_empty)");
            U9(strG8, false);
            return;
        }
        if (!ca.c.d(string)) {
            String strG9 = g7(R.string.password_format_wrong);
            kotlin.jvm.internal.k.e(strG9, "getString(R.string.password_format_wrong)");
            U9(strG9, false);
            return;
        }
        if (TextUtils.isEmpty(N9(false))) {
            String strG10 = g7(R.string.email_input_must_not_empty);
            kotlin.jvm.internal.k.e(strG10, "getString(R.string.email_input_must_not_empty)");
            U9(strG10, false);
        } else if (!ca.c.b(this.H0)) {
            String strG11 = g7(R.string.account_incorrect_email);
            kotlin.jvm.internal.k.e(strG11, "getString(R.string.account_incorrect_email)");
            U9(strG11, false);
        } else {
            if (!TextUtils.isEmpty(string2)) {
                P9().I0(k2.a.a.a().Y(string), this.H0, string2);
                return;
            }
            String strG12 = g7(R.string.phone_please_input_verifitation_code);
            kotlin.jvm.internal.k.e(strG12, "getString(R.string.phone…_input_verifitation_code)");
            U9(strG12, false);
        }
    }

    public void C9() {
        this.K0.clear();
    }

    public View J9(int i2) {
        View viewFindViewById;
        Map<Integer, View> map = this.K0;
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

    static final class g extends kotlin.jvm.internal.l implements ee.a<td.t> {

        static final class a extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
            final /* synthetic */ y e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(y yVar) {
                super(1);
                this.e = yVar;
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

        g() {
            super(0);
        }

        public final void b() {
            aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
            if (aVar != null) {
                androidx.fragment.app.o oVarF6 = y.this.F6();
                kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
                aa.a.a.a(aVar, oVarF6, true, null, new a(y.this), 4, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    private final String N9(boolean z) {
        return me.l.m(((AutoCompleteEditView) J9(R.id.mEditNewEmail)).getText().toString(), " ", "", false, 4, null);
    }

    static /* synthetic */ String O9(y yVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        return yVar.N9(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final s9.b P9() {
        return (s9.b) this.I0.getValue();
    }

    private final String Q9(String str) {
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
    public static final void S9(y yVar, View view) {
        Resources resources;
        kotlin.jvm.internal.k.f(yVar, "this$0");
        int i2 = R.id.mTextGetCode;
        CharSequence text = ((TextView) yVar.J9(i2)).getText();
        Context contextG6 = yVar.G6();
        if (kotlin.jvm.internal.k.a(text, (contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code))) {
            kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
            String strO9 = O9(yVar, false, 1, null);
            yVar.H0 = strO9;
            ca.w wVar = ca.w.a;
            if (!wa.b.f(wVar.x(strO9))) {
                Context contextG7 = yVar.G6();
                if (contextG7 != null) {
                    wVar.Q(contextG7, yVar.new c(sVar));
                    return;
                }
                return;
            }
            if (!ca.c.b(yVar.H0)) {
                String strG7 = yVar.g7(R.string.account_incorrect_email);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.account_incorrect_email)");
                yVar.U9(strG7, false);
                return;
            }
            String strE = wVar.E();
            Locale locale = Locale.getDefault();
            kotlin.jvm.internal.k.e(locale, "getDefault()");
            String lowerCase = strE.toLowerCase(locale);
            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String str = yVar.H0;
            Locale locale2 = Locale.getDefault();
            kotlin.jvm.internal.k.e(locale2, "getDefault()");
            String lowerCase2 = str.toLowerCase(locale2);
            kotlin.jvm.internal.k.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (!kotlin.jvm.internal.k.a(lowerCase, lowerCase2)) {
                ((TextView) yVar.J9(i2)).setEnabled(false);
                yVar.P9().T(yVar.H0);
            } else {
                String strG8 = yVar.g7(R.string.account_same_with_service_email);
                kotlin.jvm.internal.k.e(strG8, "getString(R.string.accou…_same_with_service_email)");
                yVar.U9(strG8, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T9(y yVar, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(yVar, "this$0");
        if (keyEvent.getAction() != 0 || i2 != 20) {
            return false;
        }
        int i3 = R.id.mRvCompleteList;
        if (((AutoEmailCompleteRecyclerView) yVar.J9(i3)).getVisibility() == 0 && !((AutoEmailCompleteRecyclerView) yVar.J9(i3)).e()) {
            ((AutoEmailCompleteRecyclerView) yVar.J9(i3)).requestFocus();
            return true;
        }
        int i4 = R.id.mTextGetCode;
        if (((TextView) yVar.J9(i4)).isEnabled()) {
            ((TextView) yVar.J9(i4)).requestFocus();
        } else {
            ((Button) yVar.J9(R.id.mBtnConfirm)).requestFocus();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U9(String str, boolean z) {
        ((DialogBottomBar) J9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    private final void V9(int i2) {
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.a = i2;
        Observable observableObserveOn = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(((long) i2) + 1).observeOn(AndroidSchedulers.mainThread());
        final h hVar = new h(uVar);
        Consumer consumer = new Consumer() { // from class: w7.t
            public final void accept(Object obj) {
                y.W9(hVar, obj);
            }
        };
        final i iVar = i.e;
        this.J0 = observableObserveOn.subscribe(consumer, new Consumer() { // from class: w7.u
            public final void accept(Object obj) {
                y.X9(iVar, obj);
            }
        }, new Action() { // from class: w7.v
            public final void run() {
                y.Y9(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y9(y yVar) {
        Resources resources;
        kotlin.jvm.internal.k.f(yVar, "this$0");
        TextView textView = (TextView) yVar.J9(R.id.mTextGetCode);
        Context contextG6 = yVar.G6();
        textView.setText((contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code));
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_change_email, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void Q7() {
        Disposable disposable = this.J0;
        if (disposable != null) {
            kotlin.jvm.internal.k.c(disposable);
            if (!disposable.isDisposed()) {
                Disposable disposable2 = this.J0;
                kotlin.jvm.internal.k.c(disposable2);
                disposable2.dispose();
            }
        }
        super.Q7();
        C9();
    }

    public final void R9() {
        Button button = (Button) J9(R.id.mBtnConfirm);
        kotlin.jvm.internal.k.e(button, "mBtnConfirm");
        ca.c0.m(button, this);
        ((Button) J9(R.id.mBtnCancel)).setOnClickListener(this);
        ((Button) J9(R.id.mBtnClose)).setOnClickListener(this);
        long jCurrentTimeMillis = ((long) 180) - ((System.currentTimeMillis() - x7.a.a.e("key_verifycode_bind_time")) / ((long) 1000));
        if (jCurrentTimeMillis > 0) {
            V9((int) jCurrentTimeMillis);
        }
        ((EditText) J9(R.id.mEditVerificationCode)).addTextChangedListener(new b());
        ((TextView) J9(R.id.mTextGetCode)).setOnClickListener(new View.OnClickListener() { // from class: w7.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                y.S9(this.a, view);
            }
        });
        Context contextG6 = G6();
        if (contextG6 != null) {
            int i2 = R.id.mRvCompleteList;
            ((AutoEmailCompleteRecyclerView) J9(i2)).setLayoutManager(new LinearLayoutManager(contextG6));
            AutoEmailCompleteRecyclerView autoEmailCompleteRecyclerView = (AutoEmailCompleteRecyclerView) J9(i2);
            Dialog dialogP9 = p9();
            autoEmailCompleteRecyclerView.c(dialogP9 != null ? dialogP9.getWindow() : null, (AutoCompleteEditView) J9(R.id.mEditNewEmail));
            ca.w.a.Q(contextG6, new d());
        }
        int i3 = R.id.mEditNewEmail;
        ((AutoCompleteEditView) J9(i3)).addTextChangedListener(new e());
        ((EditText) J9(R.id.mEditPassword)).addTextChangedListener(new f());
        ((AutoCompleteEditView) J9(i3)).setOnKeyListener(new View.OnKeyListener() { // from class: w7.x
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
                return y.T9(this.a, view, i4, keyEvent);
            }
        });
    }

    public void a() {
        ((LoadingView) J9(R.id.mLoadingView)).setVisibility(0);
        ((Button) J9(R.id.mBtnConfirm)).setClickable(false);
    }

    public void b() {
        ((LoadingView) J9(R.id.mLoadingView)).setVisibility(8);
        ((Button) J9(R.id.mBtnConfirm)).setClickable(true);
    }

    public void h() {
        ((EditText) J9(R.id.mEditVerificationCode)).requestFocus();
        ((TextView) J9(R.id.mTextGetCode)).setEnabled(true);
        x7.a.h("key_verifycode_bind_time", System.currentTimeMillis());
        V9(180);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R.string.email_verifycode_sent);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.email_verifycode_sent)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{Q9(O9(this, false, 1, null))}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        U9(str, true);
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        ((TextView) J9(R.id.mTextGetCode)).setEnabled(false);
        R9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        ((EditText) J9(R.id.mEditPassword)).setTransformationMethod(new PasswordTransformationMethod());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x007f */
    public void j(String str) {
        String strC;
        kotlin.jvm.internal.k.f(str, "errCode");
        ((TextView) J9(R.id.mTextGetCode)).setEnabled(true);
        if (kotlin.jvm.internal.k.a(str, "aaa100077")) {
            Context contextG6 = G6();
            k0 k0Var = contextG6 != null ? new k0(contextG6, new g()) : null;
            if (k0Var != null) {
                k0Var.show();
                return;
            }
            return;
        }
        switch (str) {
            case "portal100073":
                strC = g7(R.string.email_verify_code_failed);
                break;
            case "aaa100003":
                strC = g7(R.string.email_input_not_exist);
                break;
            case "aaa100012":
                strC = g7(R.string.personal_incorrect_password);
                break;
            case "portal400001":
                strC = g7(R.string.account_not_suport_email);
                break;
            default:
                ca.e1 e1Var = ca.e1.a;
                Context contextG7 = G6();
                kotlin.jvm.internal.k.c(contextG7);
                strC = ca.e1.c(e1Var, contextG7, str, null, 4, null);
                break;
        }
        kotlin.jvm.internal.k.e(strC, "if (errCode == PortalErr…ext!!, errCode)\n        }");
        if (strC.length() > 0) {
            U9(strC, false);
        }
    }

    public void j3() {
        ((AutoRelativeLayout) J9(R.id.mLayoutChangeEmail)).setVisibility(4);
        ((AutoRelativeLayout) J9(R.id.mLayoutSuccess)).setVisibility(0);
        x7.a.h("key_verifycode_bind_time", 0L);
        ((Button) J9(R.id.mBtnClose)).requestFocus();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id == R.id.mBtnConfirm) {
            Z9();
            return;
        }
        boolean z = true;
        if (id != R.id.mBtnCancel && id != R.id.mBtnClose) {
            z = false;
        }
        if (z) {
            n9();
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
            window.setLayout(bd.b.j(980), bd.b.g(880));
        }
    }
}
