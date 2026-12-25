package c8;

import android.content.DialogInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class h implements DialogInterface.OnDismissListener {
    public final /* synthetic */ r a;

    public /* synthetic */ h(r rVar) {
        this.a = rVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        r.W3(this.a, dialogInterface);
    }
}
