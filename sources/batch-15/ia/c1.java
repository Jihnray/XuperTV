package ia;

import com.module.view.SelectionView;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c1 implements Consumer {
    public final /* synthetic */ ee.l a;

    public /* synthetic */ c1(ee.l lVar) {
        this.a = lVar;
    }

    public final void accept(Object obj) {
        SelectionView.d(this.a, obj);
    }
}
