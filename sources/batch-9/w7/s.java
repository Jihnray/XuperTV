package w7;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.login.R;
import core.request.result.UserInfo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s extends e9.e {
    private View G0;
    private ee.a<td.t> I0;
    public Map<Integer, View> J0 = new LinkedHashMap();
    private final String F0 = s.class.getSimpleName();
    private String H0 = "";

    public void C9() {
        this.J0.clear();
    }

    public View F9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.J0;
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

    private final void G9() {
        ((Button) F9(R.id.mBtnClose)).setOnClickListener(new View.OnClickListener() { // from class: w7.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s.H9(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H9(s sVar, View view) {
        kotlin.jvm.internal.k.f(sVar, "this$0");
        sVar.m9();
    }

    private final void X0() {
        TextView textView = (TextView) F9(R.id.mTextSuccess);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String strG7 = g7(R.string.phone_binding_success);
        kotlin.jvm.internal.k.e(strG7, "getString(R.string.phone_binding_success)");
        String str = String.format(strG7, Arrays.copyOf(new Object[]{this.H0}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(Html.fromHtml(str));
        TextView textView2 = (TextView) F9(R.id.mTextAccount);
        String strG8 = g7(R.string.phone_binding_account);
        kotlin.jvm.internal.k.e(strG8, "getString(R.string.phone_binding_account)");
        Object[] objArr = new Object[1];
        UserInfo userInfoX = eb.e0.a.x();
        objArr[0] = userInfoX != null ? userInfoX.getUserId() : null;
        String str2 = String.format(strG8, Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        textView2.setText(Html.fromHtml(str2));
    }

    public final void I9(ee.a<td.t> aVar) {
        this.I0 = aVar;
    }

    public final void J9(String str) {
        kotlin.jvm.internal.k.f(str, "mobile");
        this.H0 = str;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_bind_phone_success, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        G9();
        X0();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void Q7() {
        super.Q7();
        ee.a<td.t> aVar = this.I0;
        if (aVar != null) {
            aVar.invoke();
        }
        C9();
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(bd.b.j(980), bd.b.g(640));
        }
    }
}
