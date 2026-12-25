package m9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.module.R;
import com.module.event.CloseForceBindEvent;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k0 extends Dialog {
    private final Context a;
    private final ee.a<td.t> b;
    private final ee.a<td.t> c;
    private final ee.a<td.t> d;
    private long e;
    private Toast f;

    private final void j() {
        setCancelable(false);
        setOnKeyListener(new a(this));
        int i = R.id.mBtnBind;
        ((TextView) findViewById(i)).requestFocus();
        ((TextView) findViewById(R.id.mBtnLoginOther)).setOnClickListener(new i0(this));
        ((TextView) findViewById(i)).setOnClickListener(new j0(this));
        re.c.d().r(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, ee.a<td.t> aVar, ee.a<td.t> aVar2, ee.a<td.t> aVar3) {
        super(context, R.style.InputPasswordDialog);
        kotlin.jvm.internal.k.f(context, "mContext");
        kotlin.jvm.internal.k.f(aVar, "loginOtherCallBack");
        kotlin.jvm.internal.k.f(aVar2, "bindCallBack");
        kotlin.jvm.internal.k.f(aVar3, "closeCallBack");
        this.a = context;
        this.b = aVar;
        this.c = aVar2;
        this.d = aVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        ca.h.j.a().w();
        v2.e.a("nuf");
        l9.e eVar = l9.e.a;
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        String strH = m2.c.h(getContext());
        kotlin.jvm.internal.k.e(strH, "getPackageName(context)");
        l9.e.f(eVar, context, strH, false, false, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(k0 k0Var, View view) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        k0Var.b.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(k0 k0Var, View view) {
        kotlin.jvm.internal.k.f(k0Var, "this$0");
        k0Var.c.invoke();
    }

    @re.m(threadMode = ThreadMode.MAIN)
    public final void CloseForceBindEvent(CloseForceBindEvent closeForceBindEvent) {
        kotlin.jvm.internal.k.f(closeForceBindEvent, "event");
        this.d.invoke();
        dismiss();
    }

    public final Context i() {
        return this.a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_force_bind);
        j();
    }
}
