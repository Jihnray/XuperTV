package av;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ boolean[] a;

    public f0(boolean[] zArr) {
        this.a = zArr;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.a[0] = true;
    }
}
