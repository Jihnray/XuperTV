package p6;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import ca.c0;
import ca.p1;
import ca.s1;
import com.interactive.brasiliptv.R;
import kotlin.jvm.internal.k;
import m2.c;
import td.t;
import v2.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends Dialog implements View.OnClickListener {
    private Context a;
    private ee.a<t> b;

    private final void b() {
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        Button button = (Button) findViewById(R.id.mBtnSet);
        k.e(button, "mBtnSet");
        c0.m(button, this);
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: p6.a
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                b.c(this.a, dialogInterface);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, ee.a<t> aVar) {
        super(context, com.fczx.xuper.R.style.InputPasswordDialog);
        k.f(context, "mContext");
        k.f(aVar, "callback");
        this.a = context;
        this.b = aVar;
        setContentView(com.fczx.xuper.R.layout.dialog_permission);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(b bVar, DialogInterface dialogInterface) {
        k.f(bVar, "this$0");
        e.a("p");
        l9.e eVar = l9.e.a;
        Context context = bVar.getContext();
        k.e(context, "context");
        String strH = c.h(bVar.a);
        k.e(strH, "getPackageName(mContext)");
        l9.e.f(eVar, context, strH, false, false, 12, null);
        bVar.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k.f(view, "v");
        if (view.getId() == com.fczx.xuper.R.id.mBtnSet) {
            try {
                Intent intent = new Intent();
                intent.addFlags(268435456);
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", c.h(this.a), null));
                this.a.startActivity(intent);
            } catch (Exception unused) {
                p1.a.D();
                s1.h(getContext(), getContext().getString(com.fczx.xuper.R.string.you_have_not_granted_app_permissions), new int[0]);
            }
            this.b.invoke();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        TextView textView = (TextView) findViewById(R.id.mTvWay);
        if (Build.VERSION.SDK_INT >= 33) {
            string = this.a.getString(com.fczx.xuper.R.string.storage_permission_to_set_tip_new);
        } else {
            string = this.a.getString(com.fczx.xuper.R.string.storage_permission_to_set_tip);
        }
        textView.setText(string);
        b();
    }
}
