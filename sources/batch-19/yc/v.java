package yc;

import com.vod.view.PosterView;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class v implements Consumer {
    public final /* synthetic */ ee.l a;

    public /* synthetic */ v(ee.l lVar) {
        this.a = lVar;
    }

    public final void accept(Object obj) {
        PosterView.a(this.a, obj);
    }
}
