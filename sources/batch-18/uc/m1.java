package uc;

import com.vod.ui.activity.VodDetailsActivity;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class m1 implements ObservableOnSubscribe {
    public final /* synthetic */ VodDetailsActivity a;

    public /* synthetic */ m1(VodDetailsActivity vodDetailsActivity) {
        this.a = vodDetailsActivity;
    }

    public final void subscribe(ObservableEmitter observableEmitter) {
        VodDetailsActivity.Y5(this.a, observableEmitter);
    }
}
