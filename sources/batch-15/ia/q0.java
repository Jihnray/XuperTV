package ia;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class q0 implements DialogInterface.OnKeyListener {
    public final /* synthetic */ r0 a;

    public /* synthetic */ q0(r0 r0Var) {
        this.a = r0Var;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return r0.c(this.a, dialogInterface, i, keyEvent);
    }
}
