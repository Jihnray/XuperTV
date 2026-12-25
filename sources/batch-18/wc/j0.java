package wc;

import android.content.DialogInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class j0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ n1 a;

    public /* synthetic */ j0(n1 n1Var) {
        this.a = n1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        n1.oa(this.a, dialogInterface);
    }
}
