package ia;

import android.view.View;
import com.module.view.SelectionView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class f1 implements Runnable {
    public final /* synthetic */ SelectionView a;
    public final /* synthetic */ View b;

    public /* synthetic */ f1(SelectionView selectionView, View view) {
        this.a = selectionView;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SelectionView.i(this.a, this.b);
    }
}
