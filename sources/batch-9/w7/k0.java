package w7;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.login.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k0 extends Dialog {
    private final Context a;
    private final ee.a<td.t> b;

    private final void c() {
        setCancelable(true);
        int i = R.id.mBtnGoToLogin;
        ((TextView) findViewById(i)).requestFocus();
        ((TextView) findViewById(R.id.mBtnBack)).setOnClickListener(new View.OnClickListener() { // from class: w7.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k0.d(this.a, view);
            }
        });
        ((TextView) findViewById(i)).setOnClickListener(new View.OnClickListener() { // from class: w7.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k0.e(this.a, view);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, ee.a<td.t> aVar) {
        super(context, R.style.InputPasswordDialog);
        kotlin.jvm.internal.k.f(context, "mContext");
        kotlin.jvm.internal.k.f(aVar, "gotoLoginCallBack");
        this.a = context;
        this.b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(k0 k0Var, View view) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        k0Var.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(k0 k0Var, View view) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        k0Var.b.invoke();
        k0Var.dismiss();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_email_binded);
        c();
    }
}
