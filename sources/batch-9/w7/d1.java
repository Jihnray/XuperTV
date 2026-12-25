package w7;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.login.R;
import com.module.db.UmengPush;
import com.module.event.LoginSuccessRequestDataEvent;
import core.request.result.LoginResult;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d1 extends e9.e implements View.OnClickListener {
    private View G0;
    private UmengPush H0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private final String F0 = d1.class.getSimpleName();

    static final class a extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
        a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((LoginResult) obj);
            return td.t.a;
        }

        public final void b(LoginResult loginResult) {
            re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
            d1.this.m9();
        }
    }

    private final void H9() {
        aa.a aVar = (aa.a) ob.i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            androidx.fragment.app.o oVarO6 = O6();
            kotlin.jvm.internal.k.c(oVarO6);
            aa.a.a.a(aVar, oVarO6, true, null, new a(), 4, null);
        }
    }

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

    private final void I9() {
        x7.a aVar = x7.a.a;
        androidx.fragment.app.o oVarF6 = F6();
        kotlin.jvm.internal.k.e(oVarF6, "childFragmentManager");
        aVar.s(oVarF6, false);
    }

    public final void J9(UmengPush umengPush) {
        this.H0 = umengPush;
    }

    public final void K9() {
        String strG7;
        ((TextView) E9(R.id.mTvTime)).setText(G9(new Date()));
        TextView textView = (TextView) E9(R.id.mTvIP);
        UmengPush umengPush = this.H0;
        if (umengPush == null || (strG7 = umengPush.getLoginIp()) == null) {
            strG7 = g7(R.string.unknown);
        }
        textView.setText(strG7);
        TextView textView2 = (TextView) E9(R.id.mTvLocation);
        UmengPush umengPush2 = this.H0;
        String loginCity = umengPush2 != null ? umengPush2.getLoginCity() : null;
        if (loginCity == null) {
            loginCity = g7(R.string.unknown);
            kotlin.jvm.internal.k.e(loginCity, "getString(R.string.unknown)");
        }
        UmengPush umengPush3 = this.H0;
        String loginCountry = umengPush3 != null ? umengPush3.getLoginCountry() : null;
        if (loginCountry == null) {
            loginCountry = g7(R.string.unknown);
            kotlin.jvm.internal.k.e(loginCountry, "getString(R.string.unknown)");
        }
        textView2.setText(loginCity + ", " + loginCountry);
        ((Button) E9(R.id.mBtnLoginAnother)).setOnClickListener(this);
        ((Button) E9(R.id.mBtnExit)).setOnClickListener(this);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_remote_login, viewGroup, false);
        this.G0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        K9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        F9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id = view.getId();
        if (id == R.id.mBtnLoginAnother) {
            H9();
        } else if (id == R.id.mBtnExit) {
            I9();
        }
    }

    private final void F9() {
        m9();
        v2.e.a("remote");
        l9.e eVar = l9.e.a;
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String strH = m2.c.h(G6());
        kotlin.jvm.internal.k.e(strH, "getPackageName(context)");
        l9.e.f(eVar, contextG6, strH, false, false, 12, null);
    }

    @SuppressLint({"SimpleDateFormat"})
    private final String G9(Date date) {
        if (m2.i.f()) {
            String str = new SimpleDateFormat("dd-MM-yyyy HH:mm").format(date);
            kotlin.jvm.internal.k.e(str, "{\n            val simple…at.format(date)\n        }");
            return str;
        }
        String str2 = new SimpleDateFormat("MM-dd-yyyy HH:mm").format(date);
        kotlin.jvm.internal.k.e(str2, "{\n            val simple…at.format(date)\n        }");
        return str2;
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
            window.setLayout(bd.b.j(1012), bd.b.g(672));
        }
    }
}
