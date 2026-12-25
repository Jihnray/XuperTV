package f8;

import com.main.ui.activity.HomeActivity;
import ee.l;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b implements Consumer {
    public final /* synthetic */ l a;

    public /* synthetic */ b(l lVar) {
        this.a = lVar;
    }

    public final void accept(Object obj) {
        HomeActivity.X5(this.a, obj);
    }
}
