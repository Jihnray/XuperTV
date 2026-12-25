package m9;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class u implements DialogInterface.OnKeyListener {
    public final /* synthetic */ v a;

    public /* synthetic */ u(v vVar) {
        this.a = vVar;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return v.F9(this.a, dialogInterface, i, keyEvent);
    }
}
