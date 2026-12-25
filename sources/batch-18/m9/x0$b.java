package m9;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.Toast;
import com.module.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x0$b implements DialogInterface.OnKeyListener {
    final /* synthetic */ x0 a;

    /* JADX WARN: Code duplicated, block: B:20:0x006a */
    /* JADX WARN: Code duplicated, block: B:22:0x0072 */
    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Toast toastI9;
        if (i != 4) {
            return false;
        }
        if (keyEvent != null && keyEvent.getAction() == 0) {
            if (System.currentTimeMillis() - x0.J9(this.a) > 2000) {
                Toast toastI10 = x0.I9(this.a);
                if (toastI10 != null) {
                    toastI10.cancel();
                }
                x0 x0Var = this.a;
                x0.K9(x0Var, Toast.makeText(x0Var.z6(), this.a.g7(R.string.press_again_to_exits), 0));
                u2.a.a(x0.I9(this.a));
                if (this.a.G6() instanceof Activity) {
                    Context contextG6 = this.a.G6();
                    kotlin.jvm.internal.k.d(contextG6, "null cannot be cast to non-null type android.app.Activity");
                    if (!((Activity) contextG6).isFinishing()) {
                        toastI9 = x0.I9(this.a);
                        if (toastI9 != null) {
                            toastI9.show();
                        }
                    }
                } else {
                    toastI9 = x0.I9(this.a);
                    if (toastI9 != null) {
                        toastI9.show();
                    }
                }
                x0.L9(this.a, System.currentTimeMillis());
            } else {
                Toast toastI11 = x0.I9(this.a);
                if (toastI11 != null) {
                    toastI11.cancel();
                }
                this.a.M9();
                androidx.fragment.app.e eVarZ6 = this.a.z6();
                if (eVarZ6 != null) {
                    eVarZ6.finish();
                }
            }
        }
        return true;
    }

    x0$b(x0 x0Var) {
        this.a = x0Var;
    }
}
