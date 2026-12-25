package w7;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import cb.g2;
import cb.o2;
import com.login.R;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.BaseResult;
import core.request.result.UserInfo;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o0 extends e9.e implements View.OnClickListener, View.OnFocusChangeListener, va.i1, va.p1 {
    public static final a O0 = new a(null);
    private View G0;
    private ee.a<td.t> M0;
    public Map<Integer, View> N0 = new LinkedHashMap();
    private final String F0 = o0.class.getSimpleName();
    private String H0 = "";
    private String I0 = "";
    private String J0 = "";
    private String K0 = "";
    private a.EnumC0013a L0 = a.EnumC0013a.SET;

    public static final class a {

        /* JADX INFO: renamed from: w7.o0$a$a, reason: collision with other inner class name */
        public enum EnumC0013a {
            SET,
            MODIFY
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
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

    private final void F9() {
        AutoRelativeLayout.a aVar;
        if (this.L0 == a.EnumC0013a.MODIFY) {
            ((TextView) E9(R.id.mDialogTitle)).setText(g7(R.string.personal_modify_login_password));
            ((AutoLinearLayout) E9(R.id.mLayoutSet)).setVisibility(8);
            ((AutoLinearLayout) E9(R.id.mLayoutModify)).setVisibility(0);
            aVar = new AutoRelativeLayout.a(bd.b.j(980), bd.b.g(710));
        } else {
            ((TextView) E9(R.id.mDialogTitle)).setText(g7(R.string.personal_setting_login_password));
            ((AutoLinearLayout) E9(R.id.mLayoutSet)).setVisibility(0);
            ((AutoLinearLayout) E9(R.id.mLayoutModify)).setVisibility(8);
            aVar = new AutoRelativeLayout.a(bd.b.j(980), bd.b.j(560));
        }
        ((AutoLinearLayout) E9(R.id.mLayoutPassword)).setLayoutParams(aVar);
    }

    private final void G9() {
        if (!ca.c.d(this.I0)) {
            String strG7 = g7(R.string.original_password_wrong);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.original_password_wrong)");
            J9(strG7, false);
            TextView textView = (TextView) E9(R.id.mTextInitial);
            kotlin.jvm.internal.k.e(textView, "mTextInitial");
            M9(textView);
            return;
        }
        if (!ca.c.c(this.J0)) {
            String strG8 = g7(R.string.password_format_wrong);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.password_format_wrong)");
            J9(strG8, false);
            TextView textView2 = (TextView) E9(R.id.mTextNew);
            kotlin.jvm.internal.k.e(textView2, "mTextNew");
            M9(textView2);
            return;
        }
        if (!ca.c.c(this.K0)) {
            String strG9 = g7(R.string.confirm_password_wrong);
            kotlin.jvm.internal.k.e(strG9, "getString(R.string.confirm_password_wrong)");
            J9(strG9, false);
            TextView textView3 = (TextView) E9(R.id.mTextConfirm);
            kotlin.jvm.internal.k.e(textView3, "mTextConfirm");
            M9(textView3);
            return;
        }
        if (kotlin.jvm.internal.k.a(this.J0, this.I0)) {
            String strG10 = g7(R.string.pwd_consistent);
            kotlin.jvm.internal.k.e(strG10, "getString(R.string.pwd_consistent)");
            J9(strG10, false);
        } else if (!kotlin.jvm.internal.k.a(this.J0, this.K0)) {
            String strG11 = g7(R.string.personal_password_inconsistent);
            kotlin.jvm.internal.k.e(strG11, "getString(R.string.personal_password_inconsistent)");
            J9(strG11, false);
        } else {
            o2 o2Var = new o2(this);
            k2.a aVar = k2.a.a;
            o2Var.b(aVar.a().Y(this.I0), aVar.a().Y(this.J0));
            I9(true);
        }
    }

    private final void I9(boolean z) {
        ((LoadingView) E9(R.id.mLoadingView)).setVisibility(z ? 0 : 8);
        ((Button) E9(R.id.mBtnConfirm)).setEnabled(!z);
        ((Button) E9(R.id.mBtnCancel)).setEnabled(!z);
        ((TextView) E9(R.id.mTextForget)).setEnabled(!z);
        ((EditText) E9(R.id.mEditPasswordOriginal)).setEnabled(!z);
        ((EditText) E9(R.id.mEditPasswordNew)).setEnabled(!z);
        ((EditText) E9(R.id.mEditPasswordConfirm)).setEnabled(!z);
    }

    private final void J9(String str, boolean z) {
        ((DialogBottomBar) E9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    private final void K9() {
        if (ca.c.c(this.H0)) {
            new g2(this).b(k2.a.a.a().Y(this.H0));
            I9(true);
        } else {
            String strG7 = g7(R.string.password_format_wrong);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.password_format_wrong)");
            J9(strG7, false);
        }
    }

    private final void M9(View view) {
        ObjectAnimator objectAnimatorA = new ca.b().a(view);
        objectAnimatorA.setInterpolator(new LinearInterpolator());
        objectAnimatorA.start();
    }

    private final void N9() {
        Editable text = ((EditText) E9(R.id.mEditPasswordSetInitial)).getText();
        kotlin.jvm.internal.k.e(text, "mEditPasswordSetInitial.text");
        this.H0 = me.l.f0(text).toString();
        Editable text2 = ((EditText) E9(R.id.mEditPasswordOriginal)).getText();
        kotlin.jvm.internal.k.e(text2, "mEditPasswordOriginal.text");
        this.I0 = me.l.f0(text2).toString();
        Editable text3 = ((EditText) E9(R.id.mEditPasswordNew)).getText();
        kotlin.jvm.internal.k.e(text3, "mEditPasswordNew.text");
        this.J0 = me.l.f0(text3).toString();
        Editable text4 = ((EditText) E9(R.id.mEditPasswordConfirm)).getText();
        kotlin.jvm.internal.k.e(text4, "mEditPasswordConfirm.text");
        this.K0 = me.l.f0(text4).toString();
        if (this.L0 == a.EnumC0013a.MODIFY) {
            G9();
        } else {
            K9();
        }
    }

    public final void H9() {
        Button button = (Button) E9(R.id.mBtnSetConfirm);
        kotlin.jvm.internal.k.e(button, "mBtnSetConfirm");
        ca.c0.m(button, this);
        Button button2 = (Button) E9(R.id.mBtnConfirm);
        kotlin.jvm.internal.k.e(button2, "mBtnConfirm");
        ca.c0.m(button2, this);
        ((Button) E9(R.id.mBtnCancel)).setOnClickListener(this);
        ((TextView) E9(R.id.mTextForget)).setOnClickListener(this);
        int i = R.id.mEditPasswordSetInitial;
        ((EditText) E9(i)).setOnFocusChangeListener(this);
        int i2 = R.id.mEditPasswordOriginal;
        ((EditText) E9(i2)).setOnFocusChangeListener(this);
        int i3 = R.id.mEditPasswordNew;
        ((EditText) E9(i3)).setOnFocusChangeListener(this);
        int i4 = R.id.mEditPasswordConfirm;
        ((EditText) E9(i4)).setOnFocusChangeListener(this);
        ((EditText) E9(i)).setTypeface(Typeface.DEFAULT);
        ((EditText) E9(i)).setTransformationMethod(PasswordTransformationMethod.getInstance());
        ((EditText) E9(i2)).setTransformationMethod(PasswordTransformationMethod.getInstance());
        ((EditText) E9(i4)).setTransformationMethod(PasswordTransformationMethod.getInstance());
        ((EditText) E9(i3)).setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    public final void L9(a.EnumC0013a enumC0013a) {
        kotlin.jvm.internal.k.f(enumC0013a, "type");
        this.L0 = enumC0013a;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_password_setting, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void S5(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        I9(false);
        if (kotlin.jvm.internal.k.a(str, "EA7")) {
            String strG7 = g7(R.string.network_timed_out);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.network_timed_out)");
            J9(strG7, false);
        } else {
            String strG8 = g7(R.string.pwd_set_fail);
            kotlin.jvm.internal.k.e(strG8, "getString(R.string.pwd_set_fail)");
            J9(strG8, false);
        }
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        F9();
        H9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        boolean z = true;
        if (id != R.id.mBtnSetConfirm && id != R.id.mBtnConfirm) {
            z = false;
        }
        if (z) {
            N9();
            return;
        }
        if (id == R.id.mBtnCancel) {
            m9();
            return;
        }
        if (id == R.id.mTextForget) {
            eb.e0 e0Var = eb.e0.a;
            UserInfo userInfoX = e0Var.x();
            if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getBindMail() : null, "0")) {
                UserInfo userInfoX2 = e0Var.x();
                if (kotlin.jvm.internal.k.a(userInfoX2 != null ? userInfoX2.getBindMobile() : null, "0")) {
                    ca.s1.h(G6(), g7(R.string.personal_please_link_email), new int[0]);
                    return;
                }
            }
            x7.a aVar = x7.a.a;
            androidx.fragment.app.o oVarO6 = O6();
            kotlin.jvm.internal.k.c(oVarO6);
            x7.a.t(aVar, oVarO6, false, 2, null);
            m9();
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        ((DialogBottomBar) E9(R.id.mBottomBar)).e();
    }

    public void p3(BaseResult baseResult) {
        kotlin.jvm.internal.k.f(baseResult, "bean");
        I9(false);
        ca.s1.h(G6(), g7(R.string.personal_password_modified_successfully), new int[0]);
        eb.e0 e0Var = eb.e0.a;
        k2.a aVar = k2.a.a;
        e0Var.o0(aVar.a().Y(this.J0));
        if (aVar.a().x()) {
            m2.h hVar = m2.h.a;
            hVar.x(hVar.j(), e0Var.z());
        }
        m9();
    }

    public void w5(BaseResult baseResult) {
        kotlin.jvm.internal.k.f(baseResult, "bean");
        I9(false);
        ca.s1.h(G6(), g7(R.string.pwd_set_suc), new int[0]);
        eb.e0 e0Var = eb.e0.a;
        e0Var.o0(k2.a.a.a().Y(this.H0));
        UserInfo userInfoX = e0Var.x();
        if (userInfoX != null) {
            userInfoX.setHasPwd("1");
        }
        re.c.d().m(new RefreshUerInfoDisplayEvent(false, 1, null));
        ee.a<td.t> aVar = this.M0;
        if (aVar != null) {
            aVar.invoke();
        }
        m9();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r4.equals("aaa100028") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (r4.equals("aaa100027") == false) goto L20;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y0(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "errCode"
            kotlin.jvm.internal.k.f(r4, r0)
            r0 = 0
            r3.I9(r0)
            int r1 = r4.hashCode()
            switch(r1) {
                case -338366880: goto L65;
                case -338366875: goto L36;
                case -338366874: goto L2c;
                case 68379: goto L12;
                default: goto L11;
            }
        L11:
            goto L7f
        L12:
            java.lang.String r1 = "EA7"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L1c
            goto L7f
        L1c:
            int r4 = com.login.R.string.network_timed_out
            java.lang.String r4 = r3.g7(r4)
            java.lang.String r1 = "getString(R.string.network_timed_out)"
            kotlin.jvm.internal.k.e(r4, r1)
            r3.J9(r4, r0)
            goto L8e
        L2c:
            java.lang.String r1 = "aaa100028"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L40
            goto L7f
        L36:
            java.lang.String r1 = "aaa100027"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L40
            goto L7f
        L40:
            int r4 = com.module.R.string.error_code_net_type
            java.lang.String r4 = r3.g7(r4)
            int r1 = com.module.R.string.cdn_ee2
            java.lang.String r1 = r3.g7(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            java.lang.String r4 = "2"
            r2.append(r4)
            r2.append(r1)
            java.lang.String r4 = r2.toString()
            r3.J9(r4, r0)
            goto L8e
        L65:
            java.lang.String r1 = "aaa100022"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L6f
            goto L7f
        L6f:
            int r4 = com.login.R.string.original_password_wrong
            java.lang.String r4 = r3.g7(r4)
            java.lang.String r1 = "getString(R.string.original_password_wrong)"
            kotlin.jvm.internal.k.e(r4, r1)
            r3.J9(r4, r0)
            goto L8e
        L7f:
            int r4 = com.login.R.string.pwd_modify_fail
            java.lang.String r4 = r3.g7(r4)
            java.lang.String r1 = "getString(R.string.pwd_modify_fail)"
            kotlin.jvm.internal.k.e(r4, r1)
            r3.J9(r4, r0)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w7.o0.y0(java.lang.String):void");
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        Window window2;
        super.e8();
        if (this.L0 == a.EnumC0013a.MODIFY) {
            Dialog dialogP9 = p9();
            if (dialogP9 != null && (window2 = dialogP9.getWindow()) != null) {
                window2.setLayout(bd.b.j(980), bd.b.j(820));
                return;
            }
            return;
        }
        Dialog dialogP10 = p9();
        if (dialogP10 != null && (window = dialogP10.getWindow()) != null) {
            window.setLayout(bd.b.j(980), bd.b.j(560));
        }
    }
}
