package m9;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.Toast;
import com.module.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k0$a implements DialogInterface.OnKeyListener {
    final /* synthetic */ k0 a;

    /* JADX WARN: Code duplicated, block: B:20:0x0072 */
    /* JADX WARN: Code duplicated, block: B:22:0x007a */
    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Toast toastD;
        if (i != 4) {
            return false;
        }
        if (keyEvent != null && keyEvent.getAction() == 0) {
            if (System.currentTimeMillis() - k0.e(this.a) > 2000) {
                Toast toastD2 = k0.d(this.a);
                if (toastD2 != null) {
                    toastD2.cancel();
                }
                k0 k0Var = this.a;
                k0.f(k0Var, Toast.makeText(k0Var.i(), this.a.i().getResources().getString(R.string.press_again_to_exits), 0));
                u2.a.a(k0.d(this.a));
                if (this.a.getContext() instanceof Activity) {
                    Context context = this.a.getContext();
                    kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type android.app.Activity");
                    if (!((Activity) context).isFinishing()) {
                        toastD = k0.d(this.a);
                        if (toastD != null) {
                            toastD.show();
                        }
                    }
                } else {
                    toastD = k0.d(this.a);
                    if (toastD != null) {
                        toastD.show();
                    }
                }
                k0.g(this.a, System.currentTimeMillis());
            } else {
                Toast toastD3 = k0.d(this.a);
                if (toastD3 != null) {
                    toastD3.cancel();
                }
                k0.c(this.a);
            }
        }
        return true;
    }

    k0$a(k0 k0Var) {
        this.a = k0Var;
    }
}
