package m9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import ca.p1;
import com.module.R;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n0 extends Dialog {
    private final int a;
    private final Context b;
    private final ee.a<td.t> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(int i, Context context, ee.a<td.t> aVar) {
        super(context, R.style.InputPasswordDialog);
        kotlin.jvm.internal.k.f(context, "mContext");
        kotlin.jvm.internal.k.f(aVar, "callBack");
        this.a = i;
        this.b = context;
        this.c = aVar;
    }

    private final void c() {
        ((TextView) findViewById(R.id.mBtnLater)).setOnClickListener(new View.OnClickListener() { // from class: m9.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n0.d(this.a, view);
            }
        });
        ((TextView) findViewById(R.id.mBtnBind)).setOnClickListener(new View.OnClickListener() { // from class: m9.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n0.e(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(n0 n0Var, View view) {
        kotlin.jvm.internal.k.f(n0Var, "this$0");
        p1.a.l(false);
        n0Var.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(n0 n0Var, View view) {
        kotlin.jvm.internal.k.f(n0Var, "this$0");
        n0Var.c.invoke();
        p1.a.l(true);
        n0Var.dismiss();
    }

    private final void f() {
        TextView textView = (TextView) findViewById(R.id.mTvTipNormal);
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String string = this.b.getResources().getString(R.string.tip_force_bind_normal);
        kotlin.jvm.internal.k.e(string, "mContext.resources.getSt…ng.tip_force_bind_normal)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this.a)}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        textView.setText(Html.fromHtml(str));
        ((TextView) findViewById(R.id.mBtnBind)).requestFocus();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_force_bind_normal);
        f();
        c();
    }
}
