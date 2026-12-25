package w7;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import com.login.R;
import com.login.ui.activity.ForcePasswordChangeActivity;
import com.module.event.LoginSuccessRequestDataEvent;
import com.request.bean.CloseForceChangePwdPageEvent;
import core.request.result.LoginResult;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f1 extends e9.e {
    private View H0;
    public Map<Integer, View> I0 = new LinkedHashMap();
    private String F0 = "";
    private final String G0 = f1.class.getSimpleName();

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

    public void C9() {
        this.I0.clear();
    }

    public View F9(int i) {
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

    private final void G9() {
        ((Button) F9(R.id.mBtnClose)).setOnClickListener(new View.OnClickListener() { // from class: w7.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f1.H9(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H9(f1 f1Var, View view) {
        kotlin.jvm.internal.k.f(f1Var, "this$0");
        f1Var.n9();
    }

    public final void I9(String str) {
        kotlin.jvm.internal.k.f(str, "errorCode");
        this.F0 = str;
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_reset_password_success, viewGroup, false);
        this.H0 = viewInflate;
        return viewInflate;
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        G9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        androidx.fragment.app.o oVarA4;
        aa.a aVar;
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        if (this.F0.length() > 0) {
            Activity activityD = eb.a.a.d(ForcePasswordChangeActivity.class);
            androidx.appcompat.app.c cVar = activityD instanceof androidx.appcompat.app.c ? (androidx.appcompat.app.c) activityD : null;
            if (cVar != null && (oVarA4 = cVar.a4()) != null && (aVar = (aa.a) ob.i.e(aa.a.class, new Object[0])) != null) {
                aVar.c(oVarA4, false, this.F0, a.e);
            }
        }
        re.c.d().m(new CloseForceChangePwdPageEvent());
        super.onDismiss(dialogInterface);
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
            window.setLayout(bd.b.j(980), bd.b.g(580));
        }
    }
}
