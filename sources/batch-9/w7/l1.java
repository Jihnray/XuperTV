package w7;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.login.R;
import com.module.view.DialogBottomBar;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.UserInfo;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l1 extends e9.e implements View.OnClickListener, View.OnFocusChangeListener {
    private View F0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private final ca.b G0 = new ca.b();
    private boolean H0 = true;

    public void C9() {
        this.I0.clear();
    }

    public View E9(int i) {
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

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.mLLEmail;
        if (numValueOf != null && numValueOf.intValue() == i) {
            UserInfo userInfoX = eb.e0.a.x();
            if (!kotlin.jvm.internal.k.a(userInfoX != null ? userInfoX.getBindMail() : null, "1") && this.H0) {
                String strG7 = g7(R.string.retrieve_not_bind_email);
                kotlin.jvm.internal.k.e(strG7, "getString(R.string.retrieve_not_bind_email)");
                H9(strG7, false);
                return;
            } else {
                x7.a aVar = x7.a.a;
                androidx.fragment.app.o oVarO6 = O6();
                kotlin.jvm.internal.k.c(oVarO6);
                aVar.r(oVarO6, this.H0);
                m9();
                return;
            }
        }
        int i2 = R.id.mLLPhone;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            UserInfo userInfoX2 = eb.e0.a.x();
            if (!kotlin.jvm.internal.k.a(userInfoX2 != null ? userInfoX2.getBindMobile() : null, "1") && this.H0) {
                String strG8 = g7(R.string.retrieve_not_bind_phone);
                kotlin.jvm.internal.k.e(strG8, "getString(R.string.retrieve_not_bind_phone)");
                H9(strG8, false);
            } else {
                x7.a aVar2 = x7.a.a;
                androidx.fragment.app.o oVarO7 = O6();
                kotlin.jvm.internal.k.c(oVarO7);
                aVar2.n(oVarO7, this.H0);
                m9();
            }
        }
    }

    private final void G9() {
        int i = R.id.mLLEmail;
        ((AutoLinearLayout) E9(i)).setOnClickListener(this);
        ((AutoLinearLayout) E9(i)).setOnFocusChangeListener(this);
        int i2 = R.id.mLLPhone;
        ((AutoLinearLayout) E9(i2)).setOnClickListener(this);
        ((AutoLinearLayout) E9(i2)).setOnFocusChangeListener(this);
    }

    private final void H9(String str, boolean z) {
        ((DialogBottomBar) E9(R.id.mBottomBar)).g(str, z ? DialogBottomBar.a.a : DialogBottomBar.a.b);
    }

    public final void F9(boolean z) {
        this.H0 = z;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_select_retrieve_method, viewGroup, false);
        this.F0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        G9();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        kotlin.jvm.internal.k.f(view, "v");
        if (z) {
            this.G0.c(view, 1.1f);
        } else {
            this.G0.f(view, 1.1f);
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
            window.setLayout(bd.b.j(980), bd.b.g(700));
        }
    }
}
