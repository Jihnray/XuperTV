package t6;

import com.interactive.brasiliptv.ui.activity.WelcomeActivity;
import ee.l;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class g implements Consumer {
    public final /* synthetic */ l a;

    public /* synthetic */ g(l lVar) {
        this.a = lVar;
    }

    public final void accept(Object obj) {
        WelcomeActivity.b6(this.a, obj);
    }
}
