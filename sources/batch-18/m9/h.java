package m9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import ca.s1;
import cb.p1;
import com.module.R;
import com.module.view.DialogBottomBar;
import com.module.view.LoadingView;
import core.request.result.BaseResult;
import core.request.result.UserInfo;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h extends e9.e implements va.c1 {
    private View F0;
    private i9.d.a G0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private final td.f H0 = td.h.a(new a());

    static final class a extends kotlin.jvm.internal.l implements ee.a<p1> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final p1 invoke() {
            return new p1(h.this);
        }
    }

    public static final class b implements i9.e.a {
        b() {
        }

        public void a3() {
            i9.d.a aVar = h.this.G0;
            if (aVar != null) {
                aVar.x();
            }
        }

        public void f2() {
            i9.d.a aVar = h.this.G0;
            if (aVar != null) {
                aVar.cancel();
            }
        }

        public void s2() {
            i9.d.a aVar = h.this.G0;
            if (aVar != null) {
                aVar.n0();
            }
        }

        public void m0() {
            i9.e.a.a.a(this);
        }
    }

    public void C9() {
        this.I0.clear();
    }

    public View I9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.I0;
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

    private final void I() {
        ((LoadingView) I9(R.id.mLoadingView)).setVisibility(8);
    }

    private final p1 K9() {
        return (p1) this.H0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L9(h hVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(hVar, "this$0");
        if (z) {
            ((DialogBottomBar) hVar.I9(R.id.mBottomBar)).e();
        }
    }

    private final void N9() {
        ((Button) I9(R.id.mButtonConfirm)).setOnClickListener(new View.OnClickListener() { // from class: m9.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.O9(this.a, view);
            }
        });
        ((Button) I9(R.id.mButtonCancel)).setOnClickListener(new View.OnClickListener() { // from class: m9.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.P9(this.a, view);
            }
        });
        ((TextView) I9(R.id.mTvForget)).setOnClickListener(new View.OnClickListener() { // from class: m9.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.Q9(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O9(h hVar, View view) {
        kotlin.jvm.internal.k.f(hVar, "this$0");
        String string = me.l.f0(((EditText) hVar.I9(R.id.mEtInput)).getText().toString()).toString();
        if (ca.c.d(string)) {
            hVar.a();
            hVar.K9().b(k2.a.a.a().Y(string));
        } else {
            String strG7 = hVar.g7(R.string.password_format_wrong);
            kotlin.jvm.internal.k.e(strG7, "getString(R.string.password_format_wrong)");
            hVar.R9(strG7, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P9(h hVar, View view) {
        kotlin.jvm.internal.k.f(hVar, "this$0");
        hVar.m9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q9(h hVar, View view) {
        kotlin.jvm.internal.k.f(hVar, "this$0");
        eb.e0 e0Var = eb.e0.a;
        UserInfo userInfoX = e0Var.x();
        if (kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getBindMail() : null, "0")) {
            UserInfo userInfoX2 = e0Var.x();
            if (kotlin.jvm.internal.k.a(userInfoX2 != null ? userInfoX2.getBindMobile() : null, "0")) {
                s1.h(hVar.G6(), hVar.g7(R.string.personal_please_link_email), new int[0]);
                return;
            }
        }
        aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            androidx.fragment.app.o oVarO6 = hVar.O6();
            kotlin.jvm.internal.k.c(oVarO6);
            aa.a.a.b(aVar, oVarO6, false, 2, null);
        }
        hVar.m9();
    }

    private final void R9(String str, boolean z) {
        ((DialogBottomBar) I9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    private final void a() {
        ((LoadingView) I9(R.id.mLoadingView)).setVisibility(0);
    }

    public final void M9(i9.d.a aVar) {
        this.G0 = aVar;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_check_login_pwd, viewGroup, false);
        this.F0 = viewInflate;
        return viewInflate;
    }

    @Override // va.c1
    public void U0(String str) {
        String strC;
        kotlin.jvm.internal.k.f(str, "errCode");
        I();
        if (kotlin.jvm.internal.k.a(str, "aaa100012")) {
            strC = g7(R.string.personal_incorrect_password);
        } else {
            ca.e1 e1Var = ca.e1.a;
            Context contextG6 = G6();
            kotlin.jvm.internal.k.c(contextG6);
            strC = ca.e1.c(e1Var, contextG6, str, null, 4, null);
        }
        kotlin.jvm.internal.k.e(strC, "if (errCode == PortalErr…ext!!, errCode)\n        }");
        if (strC.length() > 0) {
            R9(strC, false);
        }
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        int i = R.id.mEtInput;
        ((EditText) I9(i)).requestFocus();
        ((EditText) I9(i)).setTransformationMethod(new PasswordTransformationMethod());
        ((EditText) I9(i)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: m9.d
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                h.L9(this.a, view2, z);
            }
        });
        N9();
    }

    @Override // va.c1
    public void r3(BaseResult baseResult) {
        kotlin.jvm.internal.k.f(baseResult, "bean");
        I();
        j9.e.a.e("");
        j9.d dVarA = j9.d.d.a();
        androidx.fragment.app.o oVarO6 = O6();
        kotlin.jvm.internal.k.c(oVarO6);
        j9.d.p(dVarA, oVarO6, new b(), false, false, 12, null);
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
            window.setLayout(bd.b.j(980), bd.b.g(600));
        }
    }
}
