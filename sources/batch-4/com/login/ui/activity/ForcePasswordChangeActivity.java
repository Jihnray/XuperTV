package com.login.ui.activity;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.o;
import ca.s1;
import cb.o2;
import com.login.R$id;
import com.login.R$layout;
import com.login.R$string;
import com.module.event.LoginSuccessRequestDataEvent;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import com.request.bean.CloseForceChangePwdPageEvent;
import core.request.result.BaseResult;
import core.request.result.LoginResult;
import eb.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import m2.h;
import ob.i;
import org.greenrobot.eventbus.ThreadMode;
import re.c;
import re.m;
import t7.b;
import td.t;
import va.p1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ForcePasswordChangeActivity extends com.module.basemvp.a<t7.a> implements b, View.OnClickListener, View.OnFocusChangeListener, p1 {
    public Map<Integer, View> I = new LinkedHashMap();
    private String F = "";
    private String G = "";
    private String H = "";

    static final class a extends l implements ee.l<LoginResult, t> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f440e = new a();

        a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((LoginResult) obj);
            return t.a;
        }

        public final void b(LoginResult loginResult) {
            c.d().m(new CloseForceChangePwdPageEvent());
            c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
        }
    }

    public View P5(int i) {
        Map<Integer, View> map = this.I;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R$id.mTextForget;
        if (numValueOf != null && numValueOf.intValue() == i) {
            x7.a aVar = x7.a.a;
            o oVarA4 = a4();
            k.e(oVarA4, "this.supportFragmentManager");
            x7.a.t(aVar, oVarA4, false, 2, null);
            return;
        }
        int i2 = R$id.mChangeAccounts;
        if (numValueOf == null || numValueOf.intValue() != i2) {
            int i3 = R$id.mConfirm;
            if (numValueOf != null && numValueOf.intValue() == i3) {
                c6();
                return;
            }
            return;
        }
        aa.a aVar2 = (aa.a) i.e(aa.a.class, new Object[0]);
        if (aVar2 != null) {
            o oVarA5 = a4();
            k.e(oVarA5, "supportFragmentManager");
            aa.a.a.a(aVar2, oVarA5, true, null, a.f440e, 4, null);
        }
    }

    private final void W5() {
        if (!ca.c.d(this.F)) {
            String string = getString(R$string.original_password_wrong);
            k.e(string, "getString(R.string.original_password_wrong)");
            Z5(string, false);
            EditText editText = (EditText) P5(R$id.mOriginalPassword);
            k.e(editText, "mOriginalPassword");
            b6(editText);
            return;
        }
        if (!ca.c.c(this.G)) {
            String string2 = getString(R$string.password_format_wrong);
            k.e(string2, "getString(R.string.password_format_wrong)");
            Z5(string2, false);
            EditText editText2 = (EditText) P5(R$id.mNewPassword);
            k.e(editText2, "mNewPassword");
            b6(editText2);
            return;
        }
        if (!ca.c.c(this.H)) {
            String string3 = getString(R$string.confirm_password_wrong);
            k.e(string3, "getString(R.string.confirm_password_wrong)");
            Z5(string3, false);
            EditText editText3 = (EditText) P5(R$id.mConfirmPassword);
            k.e(editText3, "mConfirmPassword");
            b6(editText3);
            return;
        }
        if (k.a(this.G, this.F)) {
            String string4 = getString(R$string.pwd_consistent);
            k.e(string4, "getString(R.string.pwd_consistent)");
            Z5(string4, false);
        } else if (!k.a(this.G, this.H)) {
            String string5 = getString(R$string.personal_password_inconsistent);
            k.e(string5, "getString(R.string.personal_password_inconsistent)");
            Z5(string5, false);
        } else {
            o2 o2Var = new o2(this);
            k2.a aVar = k2.a.a;
            o2Var.b(aVar.a().Y(this.F), aVar.a().Y(this.G));
            Y5(true);
        }
    }

    private final void Y5(boolean z) {
        ((LoadingView) P5(R$id.mLoadingView)).setVisibility(z ? 0 : 8);
        ((TextView) P5(R$id.mConfirm)).setEnabled(!z);
        ((TextView) P5(R$id.mChangeAccounts)).setEnabled(!z);
        ((TextView) P5(R$id.mTextForget)).setEnabled(!z);
        ((EditText) P5(R$id.mOriginalPassword)).setEnabled(!z);
        ((EditText) P5(R$id.mNewPassword)).setEnabled(!z);
        ((EditText) P5(R$id.mConfirmPassword)).setEnabled(!z);
    }

    private final void Z5(String str, boolean z) {
        ((DialogBottomBar) P5(R$id.mBottomBar)).h(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    private final void b6(View view) {
        ObjectAnimator objectAnimatorA = new ca.b().a(view);
        objectAnimatorA.setInterpolator(new LinearInterpolator());
        objectAnimatorA.start();
    }

    private final void c6() {
        Editable text = ((EditText) P5(R$id.mOriginalPassword)).getText();
        k.e(text, "mOriginalPassword.text");
        this.F = me.l.f0(text).toString();
        Editable text2 = ((EditText) P5(R$id.mNewPassword)).getText();
        k.e(text2, "mNewPassword.text");
        this.G = me.l.f0(text2).toString();
        Editable text3 = ((EditText) P5(R$id.mConfirmPassword)).getText();
        k.e(text3, "mConfirmPassword.text");
        this.H = me.l.f0(text3).toString();
        W5();
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: U5, reason: from bridge method before code generation */
    public t7.a i5() {
        return new u7.a(this, this);
    }

    public final void X5() {
        int i = R$id.mTextForget;
        ((TextView) P5(i)).setOnClickListener(this);
        ((TextView) P5(R$id.mChangeAccounts)).setOnClickListener(this);
        ((TextView) P5(R$id.mConfirm)).setOnClickListener(this);
        int i2 = R$id.mOriginalPassword;
        ((EditText) P5(i2)).setOnFocusChangeListener(this);
        int i3 = R$id.mNewPassword;
        ((EditText) P5(i3)).setOnFocusChangeListener(this);
        int i4 = R$id.mConfirmPassword;
        ((EditText) P5(i4)).setOnFocusChangeListener(this);
        ((EditText) P5(i2)).setTransformationMethod(PasswordTransformationMethod.getInstance());
        ((EditText) P5(i3)).setTransformationMethod(PasswordTransformationMethod.getInstance());
        ((EditText) P5(i4)).setTransformationMethod(PasswordTransformationMethod.getInstance());
        ((TextView) P5(i)).getPaint().setFlags(8);
    }

    @m(threadMode = ThreadMode.MAIN)
    public final void closeForceChangePwdPage(CloseForceChangePwdPageEvent closeForceChangePwdPageEvent) {
        k.f(closeForceChangePwdPageEvent, "event");
        finish();
    }

    @Override // com.module.basemvp.a
    protected int l5() {
        return R$layout.activity_force_password_change;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        ((DialogBottomBar) P5(R$id.mBottomBar)).e();
    }

    public void p3(BaseResult baseResult) {
        k.f(baseResult, "bean");
        Y5(false);
        s1.h(H4(), getString(R$string.personal_password_modified_successfully), new int[0]);
        e0 e0Var = e0.a;
        k2.a aVar = k2.a.a;
        e0Var.o0(aVar.a().Y(this.G));
        if (aVar.a().x()) {
            h hVar = h.a;
            hVar.x(hVar.j(), e0Var.z());
        }
        h5().c0();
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
            r3.Y5(r0)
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
            int r4 = com.login.R$string.network_timed_out
            java.lang.String r4 = r3.getString(r4)
            java.lang.String r1 = "getString(R.string.network_timed_out)"
            kotlin.jvm.internal.k.e(r4, r1)
            r3.Z5(r4, r0)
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
            java.lang.String r4 = r3.getString(r4)
            int r1 = com.module.R.string.cdn_ee2
            java.lang.String r1 = r3.getString(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            java.lang.String r4 = "2"
            r2.append(r4)
            r2.append(r1)
            java.lang.String r4 = r2.toString()
            r3.Z5(r4, r0)
            goto L8e
        L65:
            java.lang.String r1 = "aaa100022"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L6f
            goto L7f
        L6f:
            int r4 = com.login.R$string.original_password_wrong
            java.lang.String r4 = r3.getString(r4)
            java.lang.String r1 = "getString(R.string.original_password_wrong)"
            kotlin.jvm.internal.k.e(r4, r1)
            r3.Z5(r4, r0)
            goto L8e
        L7f:
            int r4 = com.login.R$string.pwd_modify_fail
            java.lang.String r4 = r3.getString(r4)
            java.lang.String r1 = "getString(R.string.pwd_modify_fail)"
            kotlin.jvm.internal.k.e(r4, r1)
            r3.Z5(r4, r0)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.login.ui.activity.ForcePasswordChangeActivity.y0(java.lang.String):void");
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        X5();
        h5().B0();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        v5();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        h5().B0();
    }
}
