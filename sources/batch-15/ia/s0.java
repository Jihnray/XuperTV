package ia;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.module.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s0 extends Dialog implements View.OnClickListener {
    private final void a() {
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        ((Button) findViewById(R.id.mBtnSet)).setOnClickListener(this);
        ((Button) findViewById(R.id.mBtnLater)).setOnClickListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(Context context) {
        super(context, R.style.InputPasswordDialog);
        kotlin.jvm.internal.k.f(context, "context");
        setContentView(R.layout.dialog_not_keep_activities);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kotlin.jvm.internal.k.f(view, "v");
        int id2 = view.getId();
        if (id2 != R.id.mBtnSet) {
            if (id2 == R.id.mBtnLater) {
                dismiss();
                return;
            }
            return;
        }
        getContext().startActivity(new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS"));
        v2.e.a("nkad");
        l9.e eVar = l9.e.a;
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        String strH = m2.c.h(getContext());
        kotlin.jvm.internal.k.e(strH, "getPackageName(context)");
        l9.e.f(eVar, context, strH, false, false, 12, null);
        dismiss();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a();
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
    }
}
