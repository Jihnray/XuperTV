package w7;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.login.R;
import com.login.ui.activity.ForcePasswordChangeActivity;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.view.DialogBottomBar;
import com.module.view.DropDownListView;
import com.module.view.LoadingView;
import com.request.bean.CloseForceChangePwdPageEvent;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.LoginResult;
import core.request.result.UserInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k1 extends e9.e implements View.OnClickListener, q9.d, ia.j1.b {
    private View G0;
    private Disposable M0;
    private ia.j1 N0;
    public Map<Integer, View> O0 = new LinkedHashMap();
    private final String F0 = k1.class.getSimpleName();
    private String H0 = "";
    private String I0 = "";
    private final td.f J0 = td.g.a(new b());
    private String K0 = "";
    private boolean L0 = true;

    static final class a extends kotlin.jvm.internal.l implements ee.l<ArrayList<String>, td.t> {
        a() {
            super(1);
        }

        public final void b(ArrayList<String> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "it");
            if (k1.this.z6() != null) {
                androidx.fragment.app.e eVarZ6 = k1.this.z6();
                if ((eVarZ6 != null ? eVarZ6.isFinishing() : true) || k1.this.r7()) {
                    return;
                }
                k1 k1Var = k1.this;
                int i = R.id.mDpView;
                if (TextUtils.isEmpty(((DropDownListView) k1Var.I9(i)).getText())) {
                    DropDownListView dropDownListView = (DropDownListView) k1.this.I9(i);
                    String str = arrayList.get(0);
                    kotlin.jvm.internal.k.e(str, "it[0]");
                    dropDownListView.setText(str);
                }
                ((DropDownListView) k1.this.I9(i)).f(arrayList);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<s9.c> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s9.c invoke() {
            return new s9.c(k1.this);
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

    public static final class d implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((DialogBottomBar) k1.this.I9(R.id.mBottomBar)).e();
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Long, td.t> {
        final /* synthetic */ kotlin.jvm.internal.u f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(kotlin.jvm.internal.u uVar) {
            super(1);
            this.f = uVar;
        }

        public final void b(Long l) {
            TextView textView = (TextView) k1.this.I9(R.id.mTextGetCode);
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            String strG7 = k1.this.g7(R.string.dialog_verification_send_time);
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

    static final class f extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final f e = new f();

        f() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    static /* synthetic */ String K9(k1 k1Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return k1Var.J9(z);
    }

    private final void X9() {
        this.H0 = K9(this, false, 1, null);
        Editable text = ((EditText) I9(R.id.mEditVerificationCode)).getText();
        kotlin.jvm.internal.k.e(text, "mEditVerificationCode.text");
        this.I0 = me.l.f0(text).toString();
        if (TextUtils.isEmpty(J9(false))) {
            String strG7 = g7(R.string.personal_email_or_verification_code_empty);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.perso…_verification_code_empty)");
            S9(strG7, false);
            return;
        }
        if (TextUtils.isEmpty(this.I0)) {
            String strG8 = g7(R.string.personal_verification_code_empty);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.perso…_verification_code_empty)");
            S9(strG8, false);
            return;
        }
        if (TextUtils.isEmpty(J9(false))) {
            String strG9 = g7(R.string.email_input_must_not_empty);
            kotlin.jvm.internal.k.e(strG9, "getString(R.string.email_input_must_not_empty)");
            S9(strG9, false);
        } else if (!ca.c.b(this.H0)) {
            String strG10 = g7(R.string.account_incorrect_email);
            kotlin.jvm.internal.k.e(strG10, "getString(R.string.account_incorrect_email)");
            S9(strG10, false);
        } else {
            if (!TextUtils.isEmpty(this.I0)) {
                L9().G(this.H0, this.I0);
                return;
            }
            String strG11 = g7(R.string.phone_please_input_verifitation_code);
            kotlin.jvm.internal.k.e(strG11, "getString(R.string.phone…_input_verifitation_code)");
            S9(strG11, false);
        }
    }

    public void C9() {
        this.O0.clear();
    }

    public View I9(int i) {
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

    public void onDismiss() {
        n9();
    }

    private final String J9(boolean z) {
        String email;
        if (this.L0) {
            UserInfo userInfoX = eb.e0.a.x();
            return (userInfoX == null || (email = userInfoX.getEmail()) == null) ? "" : email;
        }
        if (!z) {
            return me.l.m(((EditText) I9(R.id.mEditEmail)).getText().toString(), " ", "", false, 4, null);
        }
        return me.l.m(((EditText) I9(R.id.mEditEmail)).getText().toString(), " ", "", false, 4, null) + ((DropDownListView) I9(R.id.mDpView)).getText();
    }

    private final s9.c L9() {
        return (s9.c) this.J0.getValue();
    }

    private final String M9(String str) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            int iC = me.l.C(str, "@", 0, false, 6, null);
            int i = 0;
            int i2 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i3 = i2 + 1;
                if (iC + (-3) <= i2 && i2 < iC) {
                    sb.append("*");
                } else {
                    sb.append(cCharAt);
                }
                i++;
                i2 = i3;
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "emailShow.toString()");
        return string;
    }

    private final void O9() {
        ca.w wVar = ca.w.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        wVar.Q(contextG6, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R9(k1 k1Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(k1Var, "this$0");
        if (z) {
            ((DialogBottomBar) k1Var.I9(R.id.mBottomBar)).e();
        }
    }

    private final void S9(String str, boolean z) {
        ((DialogBottomBar) I9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    private final void T9(int i) {
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.a = i;
        Observable observableObserveOn = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(((long) i) + 1).observeOn(AndroidSchedulers.mainThread());
        final e eVar = new e(uVar);
        Consumer consumer = new Consumer() { // from class: w7.h1
            public final void accept(Object obj) {
                k1.U9(eVar, obj);
            }
        };
        final f fVar = f.e;
        this.M0 = observableObserveOn.subscribe(consumer, new Consumer() { // from class: w7.i1
            public final void accept(Object obj) {
                k1.V9(fVar, obj);
            }
        }, new Action() { // from class: w7.j1
            public final void run() {
                k1.W9(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V9(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W9(k1 k1Var) {
        Resources resources;
        kotlin.jvm.internal.k.f(k1Var, "this$0");
        TextView textView = (TextView) k1Var.I9(R.id.mTextGetCode);
        Context contextG6 = k1Var.G6();
        textView.setText((contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code));
    }

    public void N1(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.K0 = str;
        ia.j1 j1Var = this.N0;
        if (j1Var != null) {
            j1Var.n(M9(K9(this, false, 1, null)), 1);
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_retrieve_password, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void N9() {
        ia.j1 j1Var = this.N0;
        if (j1Var != null) {
            ((AutoRelativeLayout) I9(R.id.mLayoutContainer)).removeView(j1Var);
        }
        ((AutoRelativeLayout) I9(R.id.mLayoutRetrieve)).setVisibility(0);
        this.N0 = null;
    }

    public final void P9(boolean z) {
        this.L0 = z;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00b1 */
    public final void Q9() {
        String email;
        String email2;
        if (this.L0) {
            eb.e0 e0Var = eb.e0.a;
            UserInfo userInfoX = e0Var.x();
            if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getBindMail() : null, "1")) {
                ((TextView) I9(R.id.mTvEmailTitle)).setVisibility(8);
                ((AutoLinearLayout) I9(R.id.mLayoutEmail)).setVisibility(8);
                int i = R.id.mTvFilledEmail;
                ((TextView) I9(i)).setVisibility(0);
                UserInfo userInfoX2 = e0Var.x();
                String str = "";
                if (userInfoX2 == null || (email = userInfoX2.getEmail()) == null) {
                    email = "";
                }
                this.H0 = email;
                TextView textView = (TextView) I9(i);
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String strG7 = g7(R.string.personal_email_retrieve_tip);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.personal_email_retrieve_tip)");
                Object[] objArr = new Object[1];
                UserInfo userInfoX3 = e0Var.x();
                if (userInfoX3 != null && (email2 = userInfoX3.getEmail()) != null) {
                    str = email2;
                }
                objArr[0] = M9(str);
                String str2 = String.format(strG7, Arrays.copyOf(objArr, 1));
                kotlin.jvm.internal.k.e(str2, "format(format, *args)");
                textView.setText(Html.fromHtml(str2));
                int i2 = R.id.mEditEmail;
                ((EditText) I9(i2)).setEnabled(false);
                ((EditText) I9(i2)).setFocusable(false);
                ((TextView) I9(R.id.mTextGetCode)).requestFocus();
            } else {
                this.L0 = false;
                ((TextView) I9(R.id.mTvEmailTitle)).setVisibility(0);
                ((AutoLinearLayout) I9(R.id.mLayoutEmail)).setVisibility(0);
                ((TextView) I9(R.id.mTvFilledEmail)).setVisibility(8);
                int i3 = R.id.mEditEmail;
                ((EditText) I9(i3)).setEnabled(true);
                ((EditText) I9(i3)).setFocusable(true);
                ((EditText) I9(i3)).requestFocus();
            }
        } else {
            this.L0 = false;
            ((TextView) I9(R.id.mTvEmailTitle)).setVisibility(0);
            ((AutoLinearLayout) I9(R.id.mLayoutEmail)).setVisibility(0);
            ((TextView) I9(R.id.mTvFilledEmail)).setVisibility(8);
            int i4 = R.id.mEditEmail;
            ((EditText) I9(i4)).setEnabled(true);
            ((EditText) I9(i4)).setFocusable(true);
            ((EditText) I9(i4)).requestFocus();
        }
        Button button = (Button) I9(R.id.mBtnNext);
        kotlin.jvm.internal.k.e(button, "mBtnNext");
        ca.c0.m(button, this);
        TextView textView2 = (TextView) I9(R.id.mTextGetCode);
        kotlin.jvm.internal.k.e(textView2, "mTextGetCode");
        ca.c0.m(textView2, this);
        long jCurrentTimeMillis = ((long) 180) - ((System.currentTimeMillis() - x7.a.a.e("key_verifycode_bind_time")) / ((long) 1000));
        if (jCurrentTimeMillis > 0) {
            T9((int) jCurrentTimeMillis);
        }
        ((EditText) I9(R.id.mEditEmail)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: w7.g1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                k1.R9(this.a, view, z);
            }
        });
        ((EditText) I9(R.id.mEditVerificationCode)).addTextChangedListener(new d());
    }

    public void R0(String str) {
        kotlin.jvm.internal.k.f(str, "password");
        L9().C3(K9(this, false, 1, null), k2.a.a.a().Y(str), this.I0);
    }

    public void Y4() {
        this.K0 = "forcePwd";
        sb.c cVarT = ob.i.d("http://module_login/ForcePasswordChangeActivity").t(262144);
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        sb.c.q(cVarT, contextG6, null, 2, null);
        n9();
    }

    public void a() {
        ((LoadingView) I9(R.id.mLoadingView)).setVisibility(0);
        ((Button) I9(R.id.mBtnNext)).setEnabled(false);
        ((EditText) I9(R.id.mEditEmail)).setEnabled(false);
    }

    public void b() {
        ((LoadingView) I9(R.id.mLoadingView)).setVisibility(8);
        ((Button) I9(R.id.mBtnNext)).setEnabled(true);
        ((EditText) I9(R.id.mEditEmail)).setEnabled(true);
    }

    public void h() {
        ((EditText) I9(R.id.mEditVerificationCode)).requestFocus();
        ((TextView) I9(R.id.mTextGetCode)).setEnabled(true);
        x7.a.h("key_verifycode_bind_time", System.currentTimeMillis());
        T9(180);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R.string.email_verifycode_sent);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.email_verifycode_sent)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{M9(K9(this, false, 1, null))}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        S9(str, true);
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        O9();
        Q9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0051 */
    public void j(String str) {
        String strG7;
        kotlin.jvm.internal.k.f(str, "errCode");
        ((TextView) I9(R.id.mTextGetCode)).setEnabled(true);
        int iHashCode = str.hashCode();
        if (iHashCode != -396102937) {
            if (iHashCode != -338366941) {
                if (iHashCode == -310215703 && str.equals("portal400001")) {
                    strG7 = g7(R.string.account_not_suport_email);
                } else {
                    ca.e1 e1Var = ca.e1.a;
                    Context contextG6 = G6();
                    kotlin.jvm.internal.k.c(contextG6);
                    strG7 = ca.e1.c(e1Var, contextG6, str, null, 4, null);
                }
            } else if (str.equals("aaa100003")) {
                strG7 = g7(R.string.email_input_not_exist);
            } else {
                ca.e1 e1Var2 = ca.e1.a;
                Context contextG7 = G6();
                kotlin.jvm.internal.k.c(contextG7);
                strG7 = ca.e1.c(e1Var2, contextG7, str, null, 4, null);
            }
        } else if (str.equals("portal100073")) {
            strG7 = g7(R.string.email_verify_code_failed);
        } else {
            ca.e1 e1Var3 = ca.e1.a;
            Context contextG8 = G6();
            kotlin.jvm.internal.k.c(contextG8);
            strG7 = ca.e1.c(e1Var3, contextG8, str, null, 4, null);
        }
        kotlin.jvm.internal.k.e(strG7, "if (errCode == PortalErr…ext!!, errCode)\n        }");
        if (strG7.length() > 0) {
            S9(strG7, false);
        }
    }

    public void o4(String str) {
        kotlin.jvm.internal.k.f(str, "msg");
        if (str.length() == 0) {
            ((DialogBottomBar) I9(R.id.mBottomBar)).e();
        } else {
            S9(str, false);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        Disposable disposable = this.M0;
        if (disposable != null) {
            kotlin.jvm.internal.k.c(disposable);
            if (disposable.isDisposed()) {
                return;
            }
            Disposable disposable2 = this.M0;
            kotlin.jvm.internal.k.c(disposable2);
            disposable2.dispose();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Resources resources;
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id == R.id.mBtnNext) {
            X9();
            return;
        }
        int i = R.id.mTextGetCode;
        if (id == i) {
            CharSequence text = ((TextView) I9(i)).getText();
            Context contextG6 = G6();
            if (kotlin.jvm.internal.k.a(text, (contextG6 == null || (resources = contextG6.getResources()) == null) ? null : resources.getString(R.string.dialog_get_verification_code))) {
                String strK9 = K9(this, false, 1, null);
                this.H0 = strK9;
                if (ca.c.b(strK9)) {
                    L9().T(this.H0);
                    ((TextView) I9(i)).setEnabled(false);
                } else {
                    String strG7 = g7(R.string.account_incorrect_email);
                    kotlin.jvm.internal.k.e(strG7, "getString(R.string.account_incorrect_email)");
                    S9(strG7, false);
                }
            }
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        androidx.fragment.app.o oVarA4;
        aa.a aVar;
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        if (kotlin.jvm.internal.k.a(this.K0, "isNotLogin")) {
            Activity activityD = eb.a.a.d(ForcePasswordChangeActivity.class);
            androidx.appcompat.app.c cVar = activityD instanceof androidx.appcompat.app.c ? (androidx.appcompat.app.c) activityD : null;
            if (cVar != null && (oVarA4 = cVar.a4()) != null && (aVar = (aa.a) ob.i.e(aa.a.class, new Object[0])) != null) {
                aVar.c(oVarA4, false, this.K0, c.e);
            }
        }
        if ((this.K0.length() > 0) && !kotlin.jvm.internal.k.a(this.K0, "forcePwd")) {
            re.c.d().m(new CloseForceChangePwdPageEvent());
        }
        super.onDismiss(dialogInterface);
    }

    public void s0() {
        ia.j1 j1Var = this.N0;
        if (j1Var != null) {
            ((AutoRelativeLayout) I9(R.id.mLayoutContainer)).removeView(j1Var);
        }
        ((AutoRelativeLayout) I9(R.id.mLayoutRetrieve)).setVisibility(4);
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        ia.j1 j1Var2 = new ia.j1(contextG6, null, 0, 6, null);
        this.N0 = j1Var2;
        j1Var2.setSetPasswordCallback(this);
        ((AutoRelativeLayout) I9(R.id.mLayoutContainer)).addView(this.N0, 1);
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
            window.setLayout(bd.b.j(980), bd.b.g(700));
        }
    }

    public void w1() {
        N9();
    }
}
