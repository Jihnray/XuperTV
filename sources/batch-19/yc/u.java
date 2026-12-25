package yc;

import com.vod.view.PosterView;
import core.request.result.RecommendList;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class u implements ObservableOnSubscribe {
    public final /* synthetic */ RecommendList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ u(RecommendList recommendList, ArrayList arrayList, ArrayList arrayList2) {
        this.a = recommendList;
        this.b = arrayList;
        this.c = arrayList2;
    }

    public final void subscribe(ObservableEmitter observableEmitter) {
        PosterView.b(this.a, this.b, this.c, observableEmitter);
    }
}
