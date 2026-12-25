package ia;

import com.module.view.SelectionView;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e1 implements Action {
    public final /* synthetic */ SelectionView a;
    public final /* synthetic */ ee.a b;

    public /* synthetic */ e1(SelectionView selectionView, ee.a aVar) {
        this.a = selectionView;
        this.b = aVar;
    }

    public final void run() {
        SelectionView.f(this.a, this.b);
    }
}
