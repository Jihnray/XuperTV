package ia;

import android.view.View;
import com.module.view.VodSelectionView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class o1 implements Runnable {
    public final /* synthetic */ VodSelectionView a;
    public final /* synthetic */ View b;

    public /* synthetic */ o1(VodSelectionView vodSelectionView, View view) {
        this.a = vodSelectionView;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VodSelectionView.g(this.a, this.b);
    }
}
