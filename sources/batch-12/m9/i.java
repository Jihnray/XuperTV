package m9;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.module.R$id;
import com.module.R$layout;
import com.module.R$string;
import com.module.R$style;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends e9.e implements View.OnClickListener {
    private View G0;
    private a H0;
    private boolean L0;
    public Map<Integer, View> O0 = new LinkedHashMap();
    private final String F0 = i.class.getSimpleName();
    private String I0 = "";
    private String J0 = "";
    private String K0 = "";
    private boolean M0 = true;
    private String N0 = "";

    public interface a {
        void a(i iVar);

        void b(i iVar);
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

    public final void F9(boolean z) {
        this.L0 = z;
    }

    public final void G9(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "dialogCallback");
        this.H0 = aVar;
    }

    public final void H9(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.k.f(str, "msg");
        kotlin.jvm.internal.k.f(str2, "firstStr");
        kotlin.jvm.internal.k.f(str3, "secondStr");
        kotlin.jvm.internal.k.f(str4, "titleStr");
        this.I0 = str;
        this.J0 = str2;
        this.K0 = str3;
        this.N0 = str4;
    }

    public final void I9(boolean z) {
        this.M0 = z;
    }

    public final void J9() {
        if (!TextUtils.isEmpty(this.N0)) {
            ((TextView) E9(R$id.mDialogTitle)).setText(this.N0);
        }
        int i = R$id.mBtnFirst;
        ((Button) E9(i)).setVisibility(this.L0 ? 8 : 0);
        ((TextView) E9(R$id.mDialogContent)).setText(this.I0);
        ((Button) E9(i)).setText(this.J0);
        int i2 = R$id.mBtnSecond;
        ((Button) E9(i2)).setText(this.K0);
        ((Button) E9(i)).setOnClickListener(this);
        ((Button) E9(i2)).setOnClickListener(this);
        ((AutoRelativeLayout) E9(R$id.mLayoutBind)).setOnClickListener(this);
        ((AutoRelativeLayout) E9(R$id.mLayoutLogin)).setOnClickListener(this);
        w9(this.M0);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R$layout.dialog_common_tip, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        J9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
        if (this.L0) {
            ((Button) E9(R$id.mBtnSecond)).requestFocus();
        } else {
            ((Button) E9(R$id.mBtnFirst)).requestFocus();
        }
        if (kotlin.jvm.internal.k.a(this.J0, g7(R$string.account_binding)) && kotlin.jvm.internal.k.a(this.K0, g7(R$string.account_login))) {
            ((AutoLinearLayout) E9(R$id.mLayoutCommon)).setVisibility(8);
            ((AutoLinearLayout) E9(R$id.mLayoutBindOrLogin)).setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id == R$id.mBtnFirst || id == R$id.mLayoutBind) {
            a aVar = this.H0;
            if (aVar != null) {
                aVar.b(this);
            }
            m9();
            return;
        }
        if (id == R$id.mBtnSecond || id == R$id.mLayoutLogin) {
            a aVar2 = this.H0;
            if (aVar2 != null) {
                aVar2.a(this);
            }
            m9();
        }
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R$style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(980), bd.b.g(580));
        }
    }
}
